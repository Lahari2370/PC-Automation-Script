package com.Qa.Pcat.Utilities;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;

import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.*;
import com.itextpdf.layout.*;
import com.itextpdf.layout.element.*;
import com.itextpdf.layout.properties.*;

public class EnhancedPdfReportManager {
	
	private static ThreadLocal<List<StepInfo>> steps =
	        ThreadLocal.withInitial(ArrayList::new);

	private static ThreadLocal<ScenarioMeta> meta =
	        ThreadLocal.withInitial(ScenarioMeta::new);

	// ---------- STORE META ----------
	public static void setScenarioMeta(String browser, String env,
	                                   String tags, String user) {
	    ScenarioMeta m = meta.get();
	    m.browser = browser;
	    m.environment = env;
	    m.tags = tags;
	    m.user = user;
	}

	// ---------- STORE STEP ----------
	public static void addStep(String step, String status, String base64) {
	    steps.get().add(new StepInfo(step, status, base64));
	}

	// ---------- GENERATE PDF ----------
	// durationText should be like "2 min 15 sec"
	public static String generatePdf(String scenarioName, String durationText) {
	    String filePath = "";
	    try {
	        String timestamp = java.time.LocalDateTime.now()
	                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

	        String cleanName = scenarioName.replaceAll("[^a-zA-Z0-9]", "_");

	        // PDF folder inside Spark report folder for relative link
	        File dir = new File("./PcalcExtentReports/PdfReports/");
	        if (!dir.exists()) dir.mkdirs();

	        filePath = "./PcalcExtentReports/PdfReports/" + cleanName + "_" + timestamp + ".pdf";

	        PdfWriter writer = new PdfWriter(filePath);
	        PdfDocument pdf = new PdfDocument(writer);
	        Document doc = new Document(pdf);

	        ScenarioMeta m = meta.get();

	        // Current Date
	        String currentDate = LocalDateTime.now()
	                .format(DateTimeFormatter.ofPattern("dd-MMM-yyyy"));

	        // ---------- HEADER ----------
	        doc.add(new Paragraph("AUTOMATION EXECUTION REPORT")
	                .setFont(PdfFontFactory.createFont(com.itextpdf.io.font.constants.StandardFonts.HELVETICA_BOLD))
	                .setFontSize(18)
	                .setTextAlignment(TextAlignment.CENTER));

	        doc.add(new Paragraph("Scenario : " + scenarioName)
	                .setFont(PdfFontFactory.createFont(com.itextpdf.io.font.constants.StandardFonts.HELVETICA_BOLD)));

	        doc.add(new Paragraph("Date : " + currentDate));
	        doc.add(new Paragraph("Duration : " + durationText));
	        doc.add(new Paragraph("Browser : " + m.browser));
	        doc.add(new Paragraph("Environment : " + m.environment));
	        doc.add(new Paragraph("Tags : " + m.tags));
	        doc.add(new Paragraph("Executed By : " + m.user));
	        doc.add(new Paragraph("\n"));

	        // ---------- TABLE ----------
	        Table table = new Table(UnitValue.createPercentArray(new float[]{1, 4, 5}))
	                .useAllAvailableWidth();
	        table.addHeaderCell("Step");
	        table.addHeaderCell("Gherkin Step");
	        table.addHeaderCell("Screenshot");

	        int index = 1;
	        for (StepInfo s : steps.get()) {
	            table.addCell(String.valueOf(index++));
	            Paragraph p = new Paragraph(s.step);
	            p.setFontColor("FAILED".equalsIgnoreCase(s.status) ? ColorConstants.RED : ColorConstants.GREEN);
	            table.addCell(p);

	            byte[] imgBytes = Base64.getDecoder()
	                    .decode(s.base64.replace("data:image/png;base64,", ""));
	            Image img = new Image(ImageDataFactory.create(imgBytes));
	            img.setAutoScale(true);
	            img.setMaxHeight(300);
	            table.addCell(new Cell().add(img));
	        }

	        doc.add(table);
	        doc.close();

	        // Cleanup ThreadLocal for parallel execution
	        steps.remove();
	        meta.remove();

	        System.out.println("PDF Generated: " + filePath);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return filePath; // return path to attach in Extent report
	}

	// ---------- INNER CLASSES ----------
	private static class StepInfo {
	    String step, status, base64;
	    StepInfo(String s, String st, String b) {
	        step = s;
	        status = st;
	        base64 = b;
	    }
	}

	private static class ScenarioMeta {
	    String browser = "";
	    String environment = "";
	    String tags = "";
	    String user = "";
	}
}
