package com.example.ThirdApplication.config;


import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@Configuration
public class ThreadPoolCOnfig {
	
	private final static int corePoolSize=4;
	private final static int maxPoolSize=10;
	private final static int keepAliveTime=5;
	private final static int queueCapacity=4;
	
	@Bean
	public ThreadPoolTaskExecutor threadPoolExecutor()
	{
		ThreadFactoryClass factoryClass = 
				new ThreadFactoryClass("obulreddy-thread");
		BlockingQueue<Runnable> blockingQueue = new LinkedBlockingQueue<>(queueCapacity);
		
		ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
		
		executor.setCorePoolSize(corePoolSize);
		executor.setMaxPoolSize(maxPoolSize);
		executor.setKeepAliveSeconds((int)TimeUnit.MINUTES.toSeconds(keepAliveTime));
		executor.setQueueCapacity(queueCapacity);
		executor.setThreadFactory(factoryClass);
		executor.setRejectedExecutionHandler(new ThreadPoolExecutor.AbortPolicy());
		executor.initialize();
		
//		ThreadPoolExecutor executor = 
//				new ThreadPoolExecutor(corePoolSize, maxPoolSize, keepAliveTime, 
//						TimeUnit.MINUTES, blockingQueue , factoryClass , new ThreadPoolExecutor.AbortPolicy());
		
		return executor;
	}

}
