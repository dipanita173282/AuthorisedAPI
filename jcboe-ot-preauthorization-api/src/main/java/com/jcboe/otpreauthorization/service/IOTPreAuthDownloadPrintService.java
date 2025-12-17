/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.service;
import com.jcboe.otpreauthorization.model.request.OTPreAuthPrintContentReq;
import com.jcboe.otpreauthorization.model.response.PrintResponseDTO;
/*
*
* Date: 11-11-2025
* Interface: IOTPreAuthDownloadPrintService.java
* Purpose: For defining the IOTPreAuthDownloadPrintService service
*
*/
public interface IOTPreAuthDownloadPrintService {
	PrintResponseDTO getOTPreAuthPrintContentProcess ( OTPreAuthPrintContentReq req);
}
