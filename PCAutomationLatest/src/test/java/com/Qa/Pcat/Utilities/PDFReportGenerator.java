package com.Qa.Pcat.Utilities;

import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;

public class PDFReportGenerator {

	public static void generatePDF(String scenarioName) throws IOException {
		String screenshotsPath = System.getProperty("user.dir") + "/test-output/screenshots/" + scenarioName;
		File screenshotsDir = new File(screenshotsPath);

		if (!screenshotsDir.exists() || screenshotsDir.listFiles() == null) {
			System.out.println("No screenshots found for scenario: " + scenarioName);
			return;
		}

		File[] images = screenshotsDir.listFiles((dir, name) -> name.toLowerCase().endsWith(".png"));

		// Sort by file name to ensure correct order
		Arrays.sort(images, Comparator.comparing(File::getName));

		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		String pdfPath = System.getProperty("user.dir") + "/test-output/pdfReports/" + scenarioName + "_" + timestamp
				+ ".pdf";
		new File(System.getProperty("user.dir") + "/test-output/pdfReports/").mkdirs();

		PdfWriter writer = new PdfWriter(pdfPath);
		PdfDocument pdf = new PdfDocument(writer);
		Document document = new Document(pdf);

		for (File img : images) {
			String stepTitle = img.getName().replace(".png", "").replace("_", " ");
			PdfFont boldFont = PdfFontFactory.createFont(com.itextpdf.io.font.constants.StandardFonts.HELVETICA_BOLD);
			Paragraph stepParagraph = new Paragraph("Step: " + stepTitle).setFont(boldFont).setFontSize(12);
			document.add(stepParagraph);
			ImageData data = ImageDataFactory.create(img.getAbsolutePath());
			Image image = new Image(data).scaleToFit(500, 500);
			document.add(image);
			document.add(new Paragraph("\n")); // Add space between steps
		}

		document.close();
		System.out.println("PDF report generated: " + pdfPath);
	}
}
