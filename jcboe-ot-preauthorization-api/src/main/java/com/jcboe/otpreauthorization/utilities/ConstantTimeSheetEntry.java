/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.utilities;

import java.util.LinkedHashMap;
import java.util.Map;

/*
 * 
 * Date: 26-May-2023
 * Class: Constant.java
 * Purpose: Constant class use for any constant value set.
 *
 */

public class ConstantTimeSheetEntry {
	private ConstantTimeSheetEntry() {

	}

	private static String senderMail;

	public static String getSenderMail() {
		return senderMail;
	}

	public static void setSenderMail(String senderMail) {
		ConstantTimeSheetEntry.senderMail = senderMail;
	}

	public static final String SALT_AES = "WhsyhWoVw3nVNx3G";

	private static Map<String, String> MESSAGE_MAP = new LinkedHashMap<String, String>();// NOSONAR

	public static Map<String, String> getMessageMap() {
		return MESSAGE_MAP;
	}

	public static void setMessageMap(Map<String, String> messageMap) {
		MESSAGE_MAP = messageMap;
	}

	public static final String DATE_PATTERN = "MM/dd/yyyy";
	public static final String DATE_TIME_PATTERN = "MM/dd/yyyy HH:mm:ss";

	public static final String DATABASE_ERROR_CODE = "Database Error";
	public static final String DATABASE_ERROR_MSG = "Oops. It seems that the Server is Down";
	public static final String DATA_NOT_FOUND_MSG = "We could not locate relevant data";
	public static final String INTERNAL_ERROR_CODE = "Internal Server Error";
	public static final String INTERNAL_ERROR_MSG = "An unanticipated error occurred.";

	public static final String AUTHENTICATION_REQUIRED = "TIMEMGMTAuthentication";
	public static final String EMAIL_HOST = "TIMEMGMTEmailHost";
	public static final String EMAIL_PORT = "TIMEMGMTEmailPort";
	public static final String SENDER_MAIL = "TIMEMGMTSenderMail";
	public static final String SENDER_MAIL_PASSWORD = "TIMEMGMTSenderMailPassword";

	public static final String MAIL_TEMPLATE_PATH = "TIMEMGMTMailTemplatePath";

	public static final String EMPLOYEE_USER_EMAIL_TEMPLATE = "TMSELoginTemplate";
	public static final String EMPLOYEE_USER_EMAIL_SUBJECT = "TMSELoginSubject";

	public static final String UREG_URL_SUFFIX = "TMSELoginSUFFIX";

	public static final String UREG_LOGIN_USERLINK = "LoginUserLink";
	public static final String UREG_TIMEMGMT_LOGIN_USERLINK = "TIMEMGMTLoginUserLink";

	public static final String UREG_TIMEMGMT_URL_SUFFIX = "TIMEMGMTLoginSUFFIX";

	public static final String TLA_API_REF = "TLA";

	public static final String TLA_UTE = "UTE";
	public static final String TLA_NMF = "NMF";
	public static final String TLA_NSF = "NSF";
	public static final String TLA_MSS = "MSS";
	public static final String TLA_MNS = "MNS";
	public static final String TLA_ENE = "ENE";
	public static final String TLA_ENR = "ENR";
	public static final String TLA_DNF = "DNF";
	public static final String TLA_FNM = "FNM";
	public static final String TLA_LNM = "LNM";
	public static final String TLA_ANE = "ANE";
	public static final String TLA_LLE = "LLE";
	public static final String TLA_DNE = "DNE";
	public static final String TLA_DIS = "DIS";
	public static final String TLA_DUS = "DUS";
	public static final String TLA_DDS = "DDS";
	public static final String TLA_UIM = "UIM";
	public static final String TLA_DGM = "DGM";
	public static final String TLA_VAS = "VAS";
	public static final String TLA_VAF = "VAF";
	public static final String TLA_LEX = "LEX";
	public static final String TLA_LGS = "LGS";
	public static final String TLA_UPM = "UPM";
	public static final String TLA_ICP = "ICP";
	public static final String TLA_UDM = "UDM";
	public static final String TLA_OPM = "OPM";
	public static final String TLA_NPM = "NPM";
	public static final String TLA_CPM = "CPM";
	public static final String TLA_PPS = "PPS";
	public static final String TLA_ONW = "ONW";
	public static final String TLA_NCW = "NCW";
	public static final String TLA_OPI = "OPI";
	public static final String TLA_AIM = "AIM";
	public static final String TLA_TSI = "TSI";
	public static final String TLA_DTM = "DTM";
	public static final String TLA_EIM = "EIM";
	public static final String TLA_RFS = "RFS";
	public static final String TLA_RNF = "RNF";
	public static final String TLA_ETM = "ETM";
	public static final String TLA_STM = "STM";
	public static final String TLA_BTG = "BTG";
	public static final String TLA_ADM = "ADM";
	public static final String TLA_ENF = "ENF";
	public static final String TLA_ILN = "ILN";
	public static final String TLA_ILP = "ILP";
	public static final String TLA_HLD = "HLD";
	public static final String TLA_NAE = "NAE";

	public static final String LINE_BEARK = "<br/>";

	public static final String OTC_API_REF = "OTC";
	public static final String OTC_IUT = "IUT";
	public static final String OTC_JEM = "JEM";
	public static final String OTC_UTS = "UTS";
	public static final String OTC_OCS = "OCS";
	public static final String OTC_ISTI = "ISTI";
	public static final String OTC_IEI = "IEI";
	public static final String OTC_IFN = "IFN";
	public static final String OTC_ILN = "ILN";
	public static final String OTC_IDB = "IDB";
	public static final String OTC_IVF = "IVF";
	public static final String OTC_FNL = "FNL";
	public static final String OTC_FND = "FND";
	public static final String OTC_LND = "LND";
	public static final String OTC_FNLD = "FNLD";
	public static final String OTC_EVP = "EVP";
	public static final String OTC_EAR = "EAR";
	public static final String OTC_EDM = "EDM";
	public static final String OTC_EMT = "EMT";
	public static final String OTC_LDM = "LDM";
	public static final String OTC_IRP = "IRP";
	public static final String OTC_UTSR = "UTSR";
	public static final String OTC_EIM = "EIM";

	public static final String OTC_AID = "AID";
	public static final String OTC_UIM = "UIM";
	public static final String OTC_UTM = "UTM";
	public static final String OTC_ENR = "ENR";
	public static final String OTC_ERI = "ERI";
	public static final String OTC_RPS = "RPS";
	public static final String OTC_RPA = "RPA";
	public static final String OTC_CSM = "CSM";
	public static final String OTC_PAC = "PAC";
	public static final String OTC_PRS = "PRS";
	public static final String OTC_RFS = "RFS";

	public static final String DUMMY_OTP_MAIL_KEY = "DummyOTPMail";
	public static final String EMP_OTP_VALIDITY = "EmployeeOTPValidity";
	public static final String EMPLOYEE_MAIL_SUBJECT = "UREGEmployeeMailSubject";
	public static final String EMPLOYEE_MAIL_TEMPLATE = "UREGEmployeeMailTemplate";

	public static final String UREG_API_REF = "UREG";

	public static final String UREG_IUT = "IUT";
	public static final String UREG_SINV = "SINV";
	public static final String UREG_EINV = "EINV";
	public static final String UREG_SNF = "SNF";
	public static final String UREG_ENF = "ENF";
	public static final String UREG_PRN = "PRN";
	public static final String UREG_EAR = "EAR";
	public static final String UREG_EAV = "EAV";
	public static final String UREG_EAVV = "EAVV";
	public static final String UREG_OTCIN = "OTCIN";
	public static final String UREG_OTCI = "OTCI";
	public static final String UREG_EMT = "EMT";
	public static final String UREG_DDM = "DDM";
	public static final String UREG_LDM = "LDM";
	public static final String UREG_SAR = "SAR";
	public static final String UREG_REGS = "REGS";
	public static final String UREG_REGU = "REGU";

	public static final String FORGOT_PSW_USER_EMAIL_TEMPLATE_EMPLOYEE = "ForgotPswEmpMailTemplate";
	public static final String FORGOT_PSW_USER_EMAIL_TEMPLATE_EMPLOYEE_APP = "ForgotPswEmpMailTemplateApp";
	public static final String FORGOT_PSW_USER_EMAIL_SUBJECT_EMPLOYEE = "ForgotPswEmpMailSubject";

	public static final String LINE_BREAK = "<br/>";
	public static final String TLA_ABD = "ABD";
	public static final String TLA_THA = "THA";
	public static final String TLA_EOW = "EOW";
	public static final String TLA_LNV = "LNV";
	public static final String TLA_FNV = "FNV";

	public static final String TSE_API_REF = "TSE";

	public static final String TSE_EIM = "EIM";
	public static final String TSE_DTM = "DTM";
	public static final String TSE_TSI = "TSI";
	public static final String TSE_RCF = "RCF";
	public static final String TSE_NRF = "NRF";

	public static final String TLA_SBM = "SBM";

	public static final String TLA_RCN = "RCN";

	public static final String LOC_EMP_ACT_API_REF = "LEA";
	public static final String LEA_RCF = "RCF";
	public static final String LEA_NRF = "NRF";
	public static final String LEA_EIM = "EIM";
	public static final String LEA_AIM = "AIM";

	public static final String IUS_API_REF = "IUS";

	public static final String IUS_EIM = "EIM";
	public static final String IUS_RUS = "RUS";
	public static final String IUS_UPR = "UPR";

	public static final String SOD_API_REF = "SOD";
	public static final String SOD_RFS = "RFS";
	public static final String SOD_ENF = "ENF";
	public static final String TLA_NAS = "NAS";

	public static final String TLA_ETE = "ETE";
	public static final String TLA_UKDN = "UKDN";
	
	public static final String TLA_NPR = "NPR";
	
	public static final String TLA_UKND = "UKND";
	public static final String TLA_UKSN = "UKSN";
	public static final String TLA_UKSE = "UKSE";
	public static final String TLA_UKDI = "UKDI";
	
	
	
	

}
