/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.utilities;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.jcboe.otpreauthorization.model.request.UserDetailDTO;
import com.jcboe.otpreauthorization.model.response.EmployeeInfo;
import com.jcboe.otpreauthorization.model.response.EmployeeNameResponse;

/*
 * 
 * Date: 26-May-2023
 * Class: Utility.java
 * Purpose: Utility class use for all application common methods.
 *
 */

@Component
public class UtilityTimeSheetEntry {

	/*
	 * 
	 * Date: 26-May-2023 Method: printJson Purpose: printJson method use for print
	 * into a json data.
	 *
	 */
	public String printJson(Object response) {
		ExclusionStrategy strategy = new ExclusionStrategy() {
			@Override
			public boolean shouldSkipField(FieldAttributes field) {
				return false;
			}

			@Override
			public boolean shouldSkipClass(Class<?> clazz) {
				return false;
			}
		};

		Gson gson = new GsonBuilder().addSerializationExclusionStrategy(strategy).setPrettyPrinting().create();

		return gson.toJson(response);

	}

	/*
	 * 
	 * Date: 26-May-2023 Method: stringToXmlFormat Purpose: stringToXmlFormat method
	 * use for convert a list to xml format.
	 *
	 */

	public String stringToXmlFormat(Object object) throws JsonProcessingException {

		XmlMapper xmlMapper = new XmlMapper();
		return xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsString(object);

	}

	/*
	 * 
	 * Date: 26-May-2023 Method: replaceSubject Purpose: replaceSubject method
	 * replace the value of a html content.
	 *
	 */

	public String replaceSubject(String subject, UserDetailDTO userDetailsDbCallResp) {
		if (!StringUtils.isEmpty(userDetailsDbCallResp.getFirstName())
				&& !StringUtils.isEmpty(userDetailsDbCallResp.getLastName())) {

			return StringUtils.replaceEach(subject, new String[] { "{EMP_FIRST_NAME}", "{EMP_LAST_NAME}" },
					new String[] { StringUtils.defaultString(userDetailsDbCallResp.getFirstName()),
							StringUtils.defaultString(userDetailsDbCallResp.getLastName()) });
		} else {
			return "";
		}
	}

	/*
	 * 
	 * Date: 26-May-2023 Method: templateReplacers Purpose: templateReplacers method
	 * replace the value of a html content.
	 *
	 */

	public Map<String, String> templateReplacers(Map<String, String> replacers, UserDetailDTO userDetailsDbCallResp,
			String link, String appName) {

		replacers.put("{EMP_ID}", StringUtils.defaultString(String.valueOf(userDetailsDbCallResp.getEmployeeId())));
		replacers.put("{EMP_FIRST_NAME}", StringUtils.defaultString(userDetailsDbCallResp.getFirstName()));
		replacers.put("{EMP_LAST_NAME}", StringUtils.defaultString(userDetailsDbCallResp.getLastName()));

		replacers.put("{APPLICATION_NAME}", StringUtils.defaultString(String.valueOf(appName)));
		replacers.put("{APPLICATION_HYPER_LINK}", StringUtils.defaultString(link));

		return replacers;
	}

	/*
	 * 
	 * Date: 01-July-2023 Method: responseDate Purpose: responseDate method use for
	 * fetch the date time for API.
	 *
	 */
	public String responseDate(LocalDateTime now) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");
		return now.format(formatter);

	}
	/*
	 * 
	 * Date: 01-July-2023 Method: getStringFromDate Purpose: getStringFromDate
	 * method use for get the date.
	 *
	 */
	public String getStringFromDate(Date validUntilDt) {
		DateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm a");
		return dateFormat.format(validUntilDt);

	}

	/*
	 * 
	 * Date: 01-July-2023 Method: replaceSubjectForUserOtp Purpose:
	 * replaceSubjectForUserOtp method use for replace subject in the place holders
	 * of Employee.
	 *
	 */
	public String replaceSubjectForUserOtp(String subject, int otp, EmployeeNameResponse empInfo, String linkName,
			String link, String appName) {
		return StringUtils.replaceEach(subject,
				new String[] { "{ONE_TIME_CODE}", "{STUDENT_FIRST_NAME}", "{STUDENT_LAST_NAME}", "{STUDENT_LOCATION}",
						"{STUDENT_ACCESS_DATE}", "{APPLICATION_LINK}", "{APPLICATION_HYPER_LINK}",
						"{APPLICATION_FORGOT_LINK}", "{APPLICATION_FORGOT_HYPER_LINK}", "{APPLICATION_NAME}",
						"{EMPLOYEE_ID}", "{EMPLOYEE_FIRST_NAME}", "{EMPLOYEE_LAST_NAME}" },
				new String[] { StringUtils.defaultString(Integer.toString(otp)),
						StringUtils.defaultString(empInfo.getFirstName()),
						StringUtils.defaultString(empInfo.getLastName()),
						StringUtils.defaultString(empInfo.getLocationId()),
						StringUtils.defaultString(empInfo.getAccessedOn()), StringUtils.defaultString(linkName),
						StringUtils.defaultString(link), StringUtils.defaultString(linkName),
						StringUtils.defaultString(link), StringUtils.defaultString(appName),
						StringUtils.defaultString(AESTimeSheetEntry.decrypt(empInfo.getEmployeeIdEncrypted(),
								ConstantTimeSheetEntry.SALT_AES)),
						StringUtils.defaultString(empInfo.getFirstName()),
						StringUtils.defaultString(empInfo.getLastName()) });
	}

	/*
	 * 
	 * Date: 01-July-2023 Method: replaceSubjectForUserOtp Purpose:
	 * replaceSubjectForUserOtp method use for replace the templates place holders
	 * of Employee.
	 *
	 */
	public Map<String, String> templateReplacersForUserOtp(Map<String, String> replacers, int otp,
			EmployeeNameResponse empInfo, String linkName, String link, String appName, String validUtil) {

		replacers.put("{ONE_TIME_CODE}", StringUtils.defaultString(Integer.toString(otp)));

		replacers.put("{VALID_UNTIL}", StringUtils.defaultString(validUtil));

		replacers.put("{APPLICATION_LINK}", StringUtils.defaultString(linkName));
		replacers.put("{APPLICATION_HYPER_LINK}", StringUtils.defaultString(link));

		replacers.put("{APPLICATION_FORGOT_LINK}", StringUtils.defaultString(linkName));
		replacers.put("{APPLICATION_FORGOT_HYPER_LINK}", StringUtils.defaultString(link));

		replacers.put("{APPLICATION_NAME}", StringUtils.defaultString(appName));
		replacers.put("{EMPLOYEE_ID}", StringUtils.defaultString(
				AESTimeSheetEntry.decrypt(empInfo.getEmployeeIdEncrypted(), ConstantTimeSheetEntry.SALT_AES)));
		replacers.put("{EMPLOYEE_FIRST_NAME}", StringUtils.defaultString(empInfo.getFirstName()));
		replacers.put("{EMPLOYEE_LAST_NAME}", StringUtils.defaultString(empInfo.getLastName()));

		return replacers;
	}

	public String replaceSubject(String subject, int otp, EmployeeInfo empInfo) {
		try {
			return StringUtils.replaceEach(subject,
					new String[] { "{ONE_TIME_CODE}", "{EMPLOYEE_ID}", "{EMPLOYEE_FIRST_NAME}",
							"{EMPLOYEE_LAST_NAME}" },
					new String[] { StringUtils.defaultString(Integer.toString(otp)),
							StringUtils.defaultString(empInfo.getEmployeeId()),
							StringUtils.defaultString(empInfo.getFirstName()),
							StringUtils.defaultString(empInfo.getLastName()), });

		} catch (RuntimeException e) {
			return "";

		}
	}

	public Map<String, String> templateReplacers(Map<String, String> replacers, int otp, EmployeeInfo empInfo,
			String linkName, String link, String appName, String validUtil, String generatedPassword) {

		replacers.put("{ONE_TIME_CODE}", StringUtils.defaultString(Integer.toString(otp)));

		replacers.put("{EMPLOYEE_LOCATION}", StringUtils.defaultString(empInfo.getLocationId()));

		replacers.put("{VALID_UNTIL}", StringUtils.defaultString(validUtil));

		replacers.put("{APPLICATION_LINK}", StringUtils.defaultString(linkName));
		replacers.put("{APPLICATION_HYPER_LINK}", StringUtils.defaultString(link));

		replacers.put("{APPLICATION_FORGOT_LINK}", StringUtils.defaultString(linkName));
		replacers.put("{APPLICATION_FORGOT_HYPER_LINK}", StringUtils.defaultString(link));

		replacers.put("{APPLICATION_NAME}", StringUtils.defaultString(appName));
		replacers.put("{EMPLOYEE_ID}", StringUtils.defaultString(empInfo.getEmployeeId()));
		replacers.put("{EMPLOYEE_FIRST_NAME}", StringUtils.defaultString(empInfo.getFirstName()));
		replacers.put("{EMPLOYEE_LAST_NAME}", StringUtils.defaultString(empInfo.getLastName()));
		replacers.put("{GENERATED_PASSWORD}", StringUtils.defaultString(generatedPassword));

		return replacers;
	}
}