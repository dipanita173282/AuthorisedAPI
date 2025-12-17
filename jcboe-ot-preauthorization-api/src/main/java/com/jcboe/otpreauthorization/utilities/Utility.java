/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.utilities;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.itextpdf.html2pdf.HtmlConverter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/*
 * 
 * Date: 06-Dec-2022
 * Class: Utility.java
 * Purpose: Utility class use for all application common methods.
 *
 */
@Component
public class Utility {
	public Utility() {
		// default constructor
	}

	@Value("${temp-file-path:}")
	private String tempFilePath;
	private final Logger logger = LogManager.getLogger(Utility.class);

	/*
	 * 
	 * Date: 06-Dec-2022 Method: stringToXmlFormat Purpose: stringToXmlFormat method
	 * use for convert a list to xml format.
	 *
	 */
	public String stringToXmlFormat(Object object) throws JsonProcessingException {

		XmlMapper xmlMapper = new XmlMapper();
		return xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsString(object);

	}

	public String generateFolderCounter(String folderPath) {

		String dateString = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
		String fileName = dateString;
		int counter = 1;

		while (new File(folderPath, fileName).exists()) {
			fileName = dateString + "_" + counter;
			counter++;
		}
		return fileName;
	}

	/*
	 * 
	 * Date: 06-Dec-2022 Method: printJson Purpose: printJson method use for print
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
	 * Date: 06-Dec-2022 Method: responseDate Purpose: responseDate method formatted
	 * date.
	 *
	 */
	public String responseDate(LocalDateTime now) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");
		return now.format(formatter);

	}
	
	public Date covertToDate(String date) {
		SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
		Date formattedDate = null;
		try {
			formattedDate = formatter.parse(date);
		} catch (ParseException e) {
			 logger.error("Failed to parse date: {}", date, e);
		}
		return formattedDate;
	}

	public String covertDateToString(LocalDateTime now, String pattern) {

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);

		return now.format(formatter);
	}

	/*
	 * 
	 * Date: 06-Dec-2022 Method: checkDateFormat Purpose: checkDateFormat method
	 * check date format date.
	 *
	 */
	public boolean checkDateFormat(String dateValue, String pattern) {
		Date date = null;

		try {
			SimpleDateFormat sdf = new SimpleDateFormat(pattern);
			date = sdf.parse(dateValue);
			return dateValue.equals(sdf.format(date));
		} catch (ParseException e) {
			return false;
		}
	}

	/*
	 * 
	 * Date: 06-Dec-2022 Method: generatePDF Purpose: generatePDF method generate a
	 * pdf
	 *
	 */
	public String generatePDF(String inputHtmlPath, String outputPdfPath) {

		try {

			File parent = new File(new File(outputPdfPath).getParent());

			if (!parent.exists()) {
				parent.mkdirs();
			}
			HtmlConverter.convertToPdf(new File(inputHtmlPath), new File(outputPdfPath));
			File pdfOriginalFile = new File(outputPdfPath);
			return pdfOriginalFile.getAbsolutePath();
		} catch (IOException e) {
			return null;
		}
	}

	/*
	 * 
	 * Date: 06-Dec-2022 Method: changeDateFormatPattern Purpose:
	 * changeDateFormatPattern method checking the date format
	 *
	 */
	public String changeDateFormatPattern(String startDateString, String inputPattern, String opPattern) {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat(inputPattern);
			SimpleDateFormat sdf2 = new SimpleDateFormat(opPattern);
			return sdf2.format(sdf.parse(startDateString));
		} catch (ParseException e) {
			return startDateString;
		}
	}

	public <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
		Set<Object> seen = ConcurrentHashMap.newKeySet();
		return t -> seen.add(keyExtractor.apply(t));
	}

}
