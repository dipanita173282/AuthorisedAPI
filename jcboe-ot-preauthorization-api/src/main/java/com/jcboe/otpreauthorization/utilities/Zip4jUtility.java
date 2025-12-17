/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.utilities;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/*
 * 
 * Date: 06-Dec-2022
 * Class: Zip4jUtility.java
 * Purpose: Zip4jUtility class use for compress a file and decompress a password.
 *
 */
@Component
public class Zip4jUtility {

	public Zip4jUtility() {
	}

	@Value("${temp-file-path}")
	private String tempDir;

}
