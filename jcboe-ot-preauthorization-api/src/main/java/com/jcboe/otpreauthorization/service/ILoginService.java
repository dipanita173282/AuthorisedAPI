/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.service;

import com.jcboe.otpreauthorization.model.request.OTPreAuthorizationLoginRequest;
import com.jcboe.otpreauthorization.model.request.UserLoginRequest;
import com.jcboe.otpreauthorization.model.response.CommonResponseDTO;
import com.jcboe.otpreauthorization.model.response.UsrNameResponse;

/*
*
* Date: 05-NOVMBER-2023
* Interface: IUserLoginService.java
* Purpose: For defining the TimeSheetEntryController service
*
*/

public interface ILoginService {

	CommonResponseDTO otpreauthorizationLogin(OTPreAuthorizationLoginRequest loginRequest);

	UsrNameResponse userDetailsName(UserLoginRequest usrRequest);
}
