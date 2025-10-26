package com.example.ThirdApplication.config;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.context.annotation.Configuration;

public class ThreadFactoryClass implements ThreadFactory {

	private final String poolName;
	private final ThreadGroup threadGroup;
	private final AtomicInteger atomicInteger = new AtomicInteger(0);

	public ThreadFactoryClass(String poolName) {
		this.poolName = poolName;
		threadGroup = Thread.currentThread().getThreadGroup();
	}

	@Override
	public Thread newThread(Runnable r) {
		String poolname = poolName + " - " + atomicInteger.incrementAndGet();
		Thread thread = new Thread(threadGroup, r, poolname);
		thread.setDaemon(false);
		thread.setPriority(Thread.NORM_PRIORITY);
		return thread;
	}

}
