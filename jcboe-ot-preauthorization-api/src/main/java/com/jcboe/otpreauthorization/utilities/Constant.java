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
 * Date: 10-11-2025
 * Class: Constant.java
 * Purpose: Constant class use for any constant value set.
 *
 */
public class Constant {
	private Constant() {

	}

	public static final String SALT_AES = "WhsyhWoVw3nVNx3G";
	public static final String SALT_AES_FOR_IMPERSONATE = "141adasoftware00";

	public static final String ZIP_ENCRYPTION_PSWRD = "Plikster$Faptzel";

	public static final String DATABASE_ERROR_CODE = "Database Error";
	public static final String DATABASE_ERROR_MSG = "Oops. It seems that the Server is Down";
	public static final String DATA_NOT_FOUND_MSG = "We could not locate relevant data";
	public static final String INTERNAL_ERROR_CODE = "Internal Server Error";
	public static final String INTERNAL_ERROR_MSG = "API execution error";
	public static final String DATABASE_ERROR = "Exception occured while interacting with database: ";
	public static final String LOCATION_ID = "LocationID";
	public static final String STATUS = "STATUS";
	public static final String UPDATED_BY = "UpdatedBy";
	public static final String CREATED_BY = "createdBy";
	public static final String CREATED_BY_CAPS = "CreatedBy";
	public static final String EMPLOYEE_ID = "employeeID";
	public static final String EMPLOYEE_ID_CAPS = "EmployeeID";
	public static final String P_CREATED_BY = "p_createdby";
	public static final String P_EMPL_ID = "p_empid";
	public static final String IS_ACTIVE = "p_isactive";
	public static final String P_EMPLOYEE_ID = "p_employeeid";
	public static final String P_INDICATOR = "p_indicator";
	public static final String ACTIVITY_CODE = "ActivityCode";
	public static final String ACTIVITY_NAME = "ActivityName";
	public static final String POSTED_BY = "PostedBy";
	public static final String REVERTED_BY = "RevertedBy";
	public static final String APPROVED_BY = "ApprovedBy";
	public static final String REJECTED_BY = "RejectedBy";
	public static final String DEPT_CODE = "DeptCode";
	public static final String DEPT_NAME = "DeptName";
	public static final String LINE_BREAK = "<br/>";
	public static Map<String, String> MESSAGE_MAP = new LinkedHashMap<String, String>();// NOSONAR
	public static final String OTPA_REF = "OTPA";
	public static final String TIME_MGMT_ROLE_REF = "RLR";

	public static final String OTPA_RFS = "RFS";
	public static final String OTPA_NRF = "NRF";
	public static final String OTPA_RAS = "RAS";
	public static final String OTPA_RAN = "RAN";
	public static final String OTPA_RDS = "RDS";
	public static final String OTPA_RUS = "RUS";
	
	public static final String OTPA_EEA = "EEA";
	public static final String OTPA_EES = "EES";
	public static final String OTPA_UNG = "UNG";
	public static final String OTPA_URG = "URG";
	public static final String OTPA_EFN = "EFN";
	public static final String OTPA_EFR = "EFR";
	public static final String OTPA_INP = "INP";
	public static final String OTPA_EFX = "EFX";
	public static final String OTPA_OPA = "OPA";


	public static final String PRINT_API_REF = "OTPR";

	public static final String OTPR_PCF = "PCF";
	public static final String OTPR_NCF = "NCF";

	public static final String DATE_FORMAT = "MM/dd/yyyy";

	public static final String AUTHENTICATION_REQUIRED = "TIMEMGMTAuthentication";
	public static final String EMAIL_HOST = "TIMEMGMTEmailHost";
	public static final String EMAIL_PORT = "TIMEMGMTEmailPort";
	public static final String SENDER_MAIL = "TIMEMGMTSenderMail";
	public static final String SENDER_MAIL_PASSWORD = "TIMEMGMTSenderMailPassword";
	public static final String MAIL_TEMPLATE_PATH = "TIMEMGMTMailTemplatePath";
	public static final String APPROVAL_MAIL_SUBJECT = "APRVMailSubject";
	public static final String APPROVAL_MAIL_TEMPLATE = "APRVMailTemplate";
	public static final String SUBMITFAPPROVAL_MAIL_SUBJECT = "SFAMailSubject";
	public static final String SUBMITFAPPROVAL_MAIL_TEMPLATE = "SFAMailTemplate";
	public static final String DNY_MAIL_TEMPLATE = "DYMailTemplate";
	public static final String DNY_MAIL_SUBJECT = "DYMailSubject";
	public static final String MAIL_SEND_INDICATOR = "MailSendIndicator";
	public static final String APP_FORM_TEMPLATE = "TSAppFormTemplate";
	public static final String TS_F_PATH = "TSFPath";
	public static final String REVIEW_MAIL_SUBJECT = "RVWMailSubject";
	public static final String REVIEW_MAIL_TEMPLATE = "RVWMailTemplate";
	public static final String TSR_MAIL_TEMPLATE = "TSRMailTemplate";
	public static final String TSR_MAIL_SUBJECT = "TSRMailSubject";
	public static final String SPR_MAIL_TEMPLATE = "SPRMailTemplate";
	public static final String SPR_MAIL_SUBJECT = "SPRMailSubject";
	public static final String SUBMIT_MAIL_SUBJECT = "SBMMailSubject";
	public static final String SUBMIT_MAIL_TEMPLATE = "SBMMailTemplate";
	public static final String EPD_MAIL_SUBJECT = "EPDMailSubject";
	public static final String EPD_MAIL_TEMPLATE = "EPDMailTemplate";
	public static final String DL_MAIL_SUBJECT = "DLMailSubject";
	public static final String DL_MAIL_TEMPLATE = "DLMailTemplate";
	public static final String APPROVER2_MAIL_TEMPLATE = "SBM1MailTemplate";
	public static final String APPROVER2_MAIL_SUBJECT = "SBM1MailSubject";

	public static final String MAIL_CONFIG_KEYS = "TIMEMGMTMailTemplatePath,TIMEMGMTEmailHost,TIMEMGMTEmailPort,TIMEMGMTSenderMail,"
			+ "TIMEMGMTAuthentication,TIMEMGMTSenderMailPassword,RVWMailTemplate,RVWMailSubject,APRVMailTemplate,APRVMailSubject,"
			+ "DYMailTemplate,DYMailSubject,MailSendIndicator,SFAMailTemplate,SFAMailSubject,TSRMailTemplate,TSRMailSubject,SPRMailTemplate,"
			+ "SPRMailSubject,SBMMailSubject,SBMMailTemplate,EPDMailSubject,EPDMailTemplate,DLMailSubject,DLMailTemplate,SBM1MailTemplate,SBM1MailSubject";

	public static final String LINE_BREAK_FRONT = "\n";

	public static Map<String, String> getMessageMap() {
		return MESSAGE_MAP;
	}

	public static void setMessageMap(Map<String, String> messageMap) {
		MESSAGE_MAP = messageMap;
	}

	public static final String DIST_HOLI_FILE_UPLOAD_API_REF = "DHA";

	public static final String DHA_UUF = "UUF";
	public static final String DHA_TYM = "TYM";
	public static final String DHA_FUS = "FUS";

	public static final String HOLIDAY_DETAIL_API_REF = "HAR";

	public static final String HAR_RCF = "RCF";
	public static final String HAR_NRF = "NRF";

	public static final String HOLIDAY_LOC_API_REF = "HCR";

	public static final String HCR_RCF = "RCF";
	public static final String HCR_NRF = "NRF";

	public static final String HOLIDAY_UPDATE_API_REF = "HUD";

	public static final String HUD_INS = "INS";
	public static final String HUD_UPS = "UPS";
	public static final String HUD_DLS = "DLS";
	public static final String HUD_UNR = "UNR";
	public static final String HUD_DFE = "DFE";
	public static final String HUD_IHD = "IHD";
	public static final String HUD_AMT = "AMT";
	public static final String HUD_HMM = "HMM";
	public static final String HUD_HGZ = "HGZ";
	public static final String HUD_AMF = "AMF";
	public static final String HUD_IVI = "IVI";
	public static final String HUD_RAE = "RAE";

	public static final String DHA_UTI = "UTI";
	public static final String DHA_TMD = "TMD";

	public static final String HUD_HDM = "HDM";
	public static final String HUD_HNM = "HNM";
	public static final String HUD_HTM = "HTM";

	public static final String DHA_TNF = "TNF";
	public static final String DHA_HDM = "HDM";
	public static final String DHA_HNM = "HNM";
	public static final String DHA_HTM = "HTM";
	public static final String DHA_IDF = "IDF";

	public static final String TIM_EIMR = "EIMR";
	public static final String TIM_INVC = "INVC";
	public static final String TIM_EINE = "EINE";
	public static final String TIM_INVD = "INVD";
	public static final String TIM_INVL = "INVL";
	public static final String TIM_INVA = "INVA";
	public static final String TIM_CML = "CML";
	public static final String TIM_DTC = "DTC";
	public static final String LINE_BREAK_THREE = "<br/><br/><br/>";
	public static final String LINE_BREAK_TWO = "<br/><br/>";

	public static final String DHA_ILI = "ILI";
	public static final String DHA_ILO = "ILO";
	public static final String DHA_RUS = "RUS";
	public static final String DHA_NRI = "NRI";

	public static final String DHA_UID = "UID";
	public static final String DHA_RIN = "RIN";
	public static final String DHA_INVC = "INVC";

	public static final String HOLIDAY_CSV_HEADER_NAMES = "HolidayDate,HolidayName,HolidayType,LocationID,Location,SchoolYear,HolidayActive";

	public static final String TIM_UUR = "UUR";
	public static final String TIM_TCD = "TCD";
	public static final String TIM_ITC = "ITC";
	public static final String TIM_AML = "AML";
	public static final String TIM_OIM = "OIM";
	public static final String TIM_ABD = "ABD";
	public static final String TIM_ADL = "ADL";

	public static final String TIM_RIM = "RIM";
	public static final String TIM_AMD = "AMD";
	public static final String TIM_HLC = "HLC";
	public static final String TIM_THA = "THA";

	public static final String TIM_UNC = "UNC";
	public static final String TIM_UAC = "UAC";
	public static final String TIM_UIS = "UIS";
	public static final String TIM_UUS = "UUS";
	public static final String TIM_UDS = "UDS";
	public static final String TIM_URF = "URF";
	public static final String TIM_URNF = "URNF";

	public static final String TIM_NFL = "NFL";
	public static final String TIM_UNIM = "UNIM";
	public static final String TIM_CNF = "CNF";
	public static final String TIM_LCHF = "LCHF";
	public static final String TIM_SPW = "SPW";
	public static final String TIM_RPP = "RPP";
	public static final String TIM_NCR = "NCR";
	public static final String TIM_LNV = "LNV";
	public static final String TIM_FNV = "FNV";
	public static final String TIM_UNA = "UNA";
	public static final String EAR_ABD = "ABD";
	public static final String EAR_NTR = "NTR";
	public static final String EAR_TCR = "TCR";
	public static final String TIM_WDL = "WDL";
	public static final String TIM_APRN = "APRN";
	public static final String TIM_CDE = "CDE";

	public static final String TIME_MGMT_IMPERSONATION_API_REF = "IPS";
	public static final String IPS_RFS = "RFS";
	public static final String IPS_RNF = "RNF";
	public static final String IPS_EMR = "EMR";
	public static final String IPS_EMN = "EMN";
	public static final String TIM_ETBB = "ETBB";
	public static final String TIM_PSI = "PSI";
	public static final String TIM_PDCN = "PDCN";
	public static final String TIM_ATU = "ATU";
	public static final String TIM_ATD = "ATD";
	public static final String TIM_TSPN = "TSPN";
	public static final String TIM_TSDN = "TSDN";
	public static final String TIM_PIS = "PIS";
	public static final String TIM_PDA = "PDA";
	public static final String TIM_HLDS = "HLDS";
	public static final String TIM_HLDR = "HLDR";
	public static final String TIM_TSCS = "TSCS";
	public static final String TIM_HLDRR = "HLDRR";
	public static final String ACT_RATE_ACT_REF = "RATE";
	public static final String RATE_RCF = "RCF";
	public static final String RATE_NRF = "NRF";

	public static final String UPD_ACT_RATE_REF = "UDR";

	public static final String UDR_RIS = "RIS";
	public static final String UDR_RDS = "RDS";
	public static final String UDR_IVD = "IVD";
	public static final String UDR_IRI = "IRI";
	public static final String UDR_SRE = "SRE";
	public static final String UDR_IAI = "IAI";
	public static final String UDR_IIN = "IIN";
	public static final String UDR_UNO = "UNO";
	public static final String UDR_CDR = "CDR";
	public static final String UDR_MDR = "MDR";
	public static final String TIM_RCC = "RCC";
	public static final String TIM_RCCC = "RCCC";
	public static final String RECAL_RATE_REF = "RCR";
	public static final String RCR_RUS = "RUS";
	public static final String RCR_UNR = "UNR";

	public static final String URF_API_REF = "URF";
	public static final String URF_EIM = "EIM";
	public static final String URF_AIM = "AIM";
	public static final String URF_RFS = "RFS";
	public static final String URF_RNF = "RNF";
	public static final String URF_RUS = "RUS";
	public static final String URF_UNR = "UNR";
	public static final String URF_RIS = "RIS";
	public static final String URF_RAE = "RAE";

	public static final String UAR_UAM = "UAM";
	public static final String UAR_UAU = "UAU";
	public static final String UAR_IEI = "UAU";
	public static final String UAR_INI = "UAU";
	public static final String UAR_RIA = "RIA";
	public static final String UAR_RIUA = "RIUA";
	public static final String UAR_NRIA = "NRIA";
	public static final String UAR_NUIA = "NUIA";
	public static final String UAR_FTC = "FTC";
	public static final String TIM_TNE = "TNE";

	public static final String MANUAL_ENTRY_API_REF = "MAR";
	public static final String MAR_UND = "UND";
	public static final String MAR_RIS = "RIS";
	public static final String MAR_RDS = "RDS";
	public static final String MAR_IVD = "IVD";
	public static final String TIM_WUM = "WUM";
	public static final String TIM_RCN = "RCN";
	public static final String TIM_RCI = "RCI";
	public static final String TIM_HDL = "HDL";
	public static final String TIM_DWC = "DWC";
	public static final String TIM_DSA = "DSA";
	public static final String TIM_DWA = "DWA";
	public static final String MAR_RAS = "RAS";
	public static final String MAR_RFS = "RFS";
	public static final String MAR_NRF = "RNF";
	public static final String DELETE_MUL_TS_API_REF = "DMR";
	public static final String DMR_RDS = "RDS";

	public static final String ACTIVITY_UNION_API_REF = "ACU";
	public static final String ACU_UND = "UND";
	public static final String ACU_RIS = "RIS";
	public static final String ACU_RUS = "RUS";
	public static final String ACU_RFS = "RFS";
	public static final String ACU_RNF = "RNF";
	public static final String TIM_RTS = "RTS";
	public static final String TIM_SNA = "SNA";
	public static final String TIM_DVS = "DVS";
	public static final String TIM_DVE = "DVE";
	public static final String TIM_ULS = "ULS";
	public static final String TIM_ULE = "ULE";
	public static final String TIM_LIS = "LIS";
	public static final String TIM_LIE = "LIE";
	public static final String TIM_LIV = "LIV";
	public static final String TIM_RTC = "RTC";
	public static final String TIM_THC = "THC";
	public static final String TIM_EOC = "EOC";
	public static final String TIM_CNA = "CNA";
	public static final String TIM_PDL = "PDL";
	public static final String TIM_CGL = "CGL";
	public static final String TIM_A2M = "A2M";
	public static final String UAR_UAAP = "UAAP";

	public static final String GET_USR_ACT_LOC_API_REF = "GUR";
	public static final String GUR_RCF = "RCF";
	public static final String GUR_NRF = "NRF";
	public static final String GUR_RUS = "RUS";
	public static final String GUR_UTU = "UTU";
	public static final String GUR_RAP = "RAP";
	public static final String GUR_USA = "USA";
	public static final String GUR_NRU = "NRU";

	public static final String USR_ACT_LOC_API_REF = "ULR";
	public static final String ULR_RUS = "RUS";
	public static final String ULR_AFM = "AFM";
	public static final String ULR_RAE = "RAE";
	public static final String ULR_UPR = "UPR";
	public static final String URF_NRS = "NRS";
	public static final String CHECK_DWNL_PD_API_REF = "CPR";
	public static final String CPR_TIM = "TIM";
	public static final String CPR_RAP = "RAP";
	public static final String CPR_RNP = "RNP";
	public static final String PDH_PD_API_REF = "PDH";
	public static final String PDH_TIM = "NRF";
	public static final String APPROVAL_CHAIN_API_REF = "ACR";
	public static final String ACR_RNF = "RNF";
	public static final String ACR_RFS = "RFS";

	public static final String UALH_ACT_LOC_API_REF = "UALH";
	public static final String UALH_RFS = "RFS";
	public static final String UALH_RAE = "RAE";
	public static final String UALH_NRF = "NRF";

	public static final String UATH_ACT_LOC_API_REF = "UATH";
	public static final String UATH_RFS = "RCF";
	public static final String UATH_NRF = "NRF";
	public static final String PDH_ARN = "ARN";
	public static final String PDH_UND = "UND";
	public static final String EXPORT_DISCARD_API_REF = "EDR"; // Export section discard records
	public static final String EDR_RSD = "RSD";
	public static final String EDR_NRD = "NRD";
	public static final String TIM_UND = "UND";

	public static final String TIM_MIS = "MIS";
	public static final String TIM_MUS = "MUS";
	public static final String TIM_MDS = "MDS";
	public static final String TIM_MDA = "MDA";
	public static final String TIM_MDE = "MDE";
	public static final String TIM_MEE = "MEE";
	public static final String TIM_MAT = "MAT";
	public static final String TIM_MUT = "MUT";
	public static final String TIM_MMI = "MMI";

	public static final String TIM_MCF = "MCF";
	public static final String TIM_MNF = "MNF";
	public static final String TIM_MCDI = "MCDI";
	public static final String TIM_MUDT = "MUDT";

	public static final String GUR_ACF = "ACF";
	public static final String GUR_ANF = "ANF";

	public static final String UAR_RIUL = "RIUL";
	public static final String TIM_ETHA = "ETHA";
	public static final String TIM_ETC = "ETC";
	public static final String TIM_ETE = "ETE";
	public static final String TIM_CTE = "CTE";
	public static final String TIM_UAM = "UAM";
	public static final String TIM_ETO = "ETO";
	public static final String EXPORT_ACTIVITY_API_REF = "EAC";
	public static final String EAC_AES = "AES";
	public static final String EAC_ACN = "ACN";
	public static final String ULR_ETS = "ETS";
	public static final String ULR_EFG = "EFG";
	public static final String TIM_UAMC = "UAMC";
	public static final String ULR_CDR = "CDR";
	public static final String ULR_MAR = "MAR";
	public static final String TIM_THAH = "THAH";
	public static final String TIM_BRL = "BRL";
	public static final String TIM_THHC = "THHC";
	public static final String TIM_THAV = "THAV";
	public static final String TIM_UKN = "UKN";
	public static final String TIM_UKS = "UKS";
	public static final String TIM_UKI = "UKI";
	public static final String TIM_UKND = "UKND";
	public static final String TIM_UKSN = "UKSN";
	public static final String TIM_UKSE = "UKSE";
	public static final String TIM_UKDI = "UKDI";
	public static final String TIM_UKDP = "UKDP";
	public static final String TIM_UKDN = "UKDN";
	public static final String TIM_TSAMT = "TSAMT";

	public static final String TIM_OT_ONPR = "ONPR";
	public static final String TIM_PRJ = "PRJ";
	public static final String TIM_NPP = "NPP";
	public static final String TIM_PLM = "PLM";
	public static final String TIM_NOC = "NOC";

	public static final String TIM_OT_ONPRS = "ONPRS";
	public static final String TIM_PRJS = "PRJS";
	public static final String TIM_NPPS = "NPPS";
	public static final String TIM_PLMS = "PLMS";
	public static final String TIM_NOCS = "NOCS";

	public static final String TIM_NPA = "NPA";
	public static final String TIM_NRPA = "NRPA";
	public static final String TIM_NPR = "NPR";

	public static final String SERCH_TEMP_ACT_DATA_API_REF = "SCR";
	public static final String SCR_RFA = "RFA";
	public static final String SCR_NRF = "NRF";

	public static final String UPDATE_TEMP_ACT_DATA_API_REF = "UAD";
	public static final String UAD_RUS = "RUS";
	public static final String UAD_UUR = "UUR";
	public static final String UAD_ACP = "ACP";
	public static final String UAD_FAC = "FAC";
	public static final String UAD_AVT = "AVT";
	public static final String UAD_ACTV = "ACTV";

	public static final String GENERATE_ACT_SQL_API_REF = "GASF";
	public static final String GASF_UGS = "UGS";
	public static final String GASF_SGS = "SGS";
	public static final String GASF_NSG = "NSG";

	public static final String TEMP_ACT_TABLE_DATA_API_REF = "GTA";
	public static final String GTA_RFS = "RFS";
	public static final String GTA_UNR = "NRF";
	public static final String GTA_APR = "APR";
	public static final String GTA_ADS = "ADS";
	public static final String GTA_UDN = "UDN";

	public static final String ACT_CODE_MARGE_DATA_API_REF = "ACM";
	public static final String ACM_RMS = "RMS";
	public static final String ACM_UMR = "UMR";

	public static final String ACT_CODE_MARGE_HISTORY_DATA_API_REF = "ACH";
	public static final String ACH_RFS = "RFS";
	public static final String ACH_NRF = "NRF";

	public static final String USER_ACT_CODE_MARGE_DATA_API_REF = "UAH";
	public static final String UAH_RFS = "RFS";
	public static final String UAH_NRF = "NRF";

	public static final String PRE_ACT_DATA_API_REF = "PRE";
	public static final String PRE_RFS = "RFS";
	public static final String PRE_UNR = "NRF";

	public static final String GAPA_ACT_DATA_API_REF = "GAPA";
	public static final String GAPA_APR = "RFS";
	public static final String GAPA_UNR = "NRF";

	public static final String UAP_ACT_DATA_API_REF = "UAP";
	public static final String UAP_RFS = "RFS";
	public static final String UAP_UNR = "NRF";

	public static final String UAP_WMS = "WMS";
	public static final String UAP_EMS = "EMS";

	public static final String TIM_QSC = "QSC";
	public static final String TIM_QBR = "QBR";
	public static final String TIM_QVC = "QVC";
	public static final String TIM_QEC = "QEC";

	public static final String ACTIVITY_TMPLT = "ACTIVITY_TMPLT";
	public static final String ACTIVITY_VS_LOC_TMPLT = "ACTIVITY_VS_LOC_TMPLT";
	public static final String ACTIVITY_RATE = "ACTIVITY_RATE";
	public static final String USR_ACTIVITY_VS_LOC_TMPLT = "USR_ACT_VS_LOC_TMPLT";

	public static final String ACT_IMPREPORT_API = "ActImpReportApi ";
	public static final String ACT_IMPTOKEN_API = "ActImpTokenApi";

	public static final String GENERATE_TOKEN_USERNAME = "GENERATE_TOKEN_USERNAME";
	public static final String GENERATE_TOKEN_PASSWORD = "GENERATE_TOKEN_PASSWORD";

	public static final String ACT_CSV_PATH = "ACT_CSV_PATH";
	public static final String ACT_DATA_IND = "ACT_DATA_IND";
	public static final String ACT_DATA_AC = "AC";
	public static final String ACT_DATA_AP = "AP";
	public static final String ACT_DATA_IMPORT_DELIMETER = "ACT_DATA_IMPORT_DELIMETER";
	public static final String API_ERROR_CODE = "API Error";
	public static final String API_ERROR_MSG = "API Execution Error";
	public static final String QUICK_TS_PGLOAD_REF = "QTR";
	public static final String QTR_RFS = "RFS";
	public static final String QUICK_TS_PGDATA_REF = "QTS";
	public static final String QTS_RFS = "RFS";
	
	public static final String USER_ACT_INIT_INSERT_API_REF = "ILC";
	public static final String ILC_NCR = "NCR";
	public static final String ILC_RCC = "RCC";
	public static final String ILC_NRF = "NRF";
	
	public static final String QTSE_DEFAULTPROGRAMABBVR = "QTSE_DefaultProgramAbbvr";


}
