package com.example.ThirdApplication.mainServices;

import java.util.concurrent.CompletableFuture;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class ManServices {
	
	
	@Async
	public CompletableFuture<String> getName()
	{
		System.out.println("Entering getName "+Thread.currentThread().getName());
		try {
			Thread.sleep(12000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Returning getName "+Thread.currentThread().getName());
		return CompletableFuture.completedFuture("obul");
	}
	
	@Async
	public CompletableFuture<String> getSurName()
	{
		System.out.println("Entering getSurName "+Thread.currentThread().getName());
		try {
			Thread.sleep(12000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Returning getSurName "+Thread.currentThread().getName());
		return CompletableFuture.completedFuture("reddy");
	}

}
