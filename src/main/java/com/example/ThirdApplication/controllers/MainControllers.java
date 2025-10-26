package com.example.ThirdApplication.controllers;

import java.time.Instant;
import java.util.Date;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.ThirdApplication.mainServices.ManServices;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
public class MainControllers {
	
	private final ManServices manServices;

	public MainControllers(ManServices manServices) {
		this.manServices = manServices;
	}

	@Tag(name="User" , description = "User Management")
	@Operation(summary = "Manages Users" , description = "This api is used to fetch user")
	@RequestMapping(method = RequestMethod.POST , value="/fetchName")
	public String fetchName() throws InterruptedException, ExecutionException
	{
		System.out.println("before 1 time is "+Date.from(Instant.now()));
		CompletableFuture<String> name= manServices.getName();
		CompletableFuture<String> surname= manServices.getSurName();
		System.out.println("after 1 time is "+Date.from(Instant.now()));
		System.out.println("controller thread is "+Thread.currentThread().getName());
		String res = name.get()+surname.get();
		System.out.println("afteer result time is "+Date.from(Instant.now()));
		return res;
	}
	
	

}
