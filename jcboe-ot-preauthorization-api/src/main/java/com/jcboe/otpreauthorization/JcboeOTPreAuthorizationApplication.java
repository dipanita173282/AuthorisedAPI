/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableCaching
@EnableScheduling
/*
 * 
 * Date: 03-Dec-2022 Class: JcboeTimemgmtApplication.java Purpose: Main method
 * used to execute the Springboot API project.
 *
 */
public class JcboeOTPreAuthorizationApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(JcboeOTPreAuthorizationApplication.class, args);
	}

}
