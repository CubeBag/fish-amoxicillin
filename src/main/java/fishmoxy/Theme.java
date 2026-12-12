package fishmoxy;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

import org.json.JSONObject;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfWriter;

public class Theme {
    private JSONObject theme;

    public Theme() {
	this.theme = new JSONObject();

	JSONObject bgColors = new JSONObject();
	bgColors.put("0", "#BB282E");
	bgColors.put("1", "#FAE54A");
	bgColors.put("2", "#9AC653");
	bgColors.put("3", "#01A5E2");
	bgColors.put("4", "#9EAAB6");
	bgColors.put("5", "#D97E35");
	bgColors.put("6", "#E27B99");
	bgColors.put("7", "#67A945");
	bgColors.put("8", "#F6B855");
	bgColors.put("9", "#705A81");

	this.theme.put("BG-Colors", bgColors);

	JSONObject textColors = new JSONObject();

	this.theme.put("Text-Colors", textColors);

	this.theme.put("Theme-Name", "Default");

    }

    public Theme(File themeFile) {
	try {
	    BufferedReader in = new BufferedReader(new FileReader(themeFile));
	    StringBuilder fileContent = new StringBuilder();
	    String nextLine;
	    while ((nextLine = in.readLine()) != null) {
		fileContent.append(nextLine);
		fileContent.append("\n");
	    }

	    this.theme = new JSONObject(fileContent.toString());

	} catch (FileNotFoundException e) {
	    e.printStackTrace();
	    throw new IllegalArgumentException("file not found: " + themeFile);
	} catch (IOException e) {
	    e.printStackTrace();
	    throw new IllegalArgumentException("io exceptiuon: " + themeFile);
	}
    }

    public void writeThemeFile(File themeFile) {

	try {
	    PrintWriter out;
	    out = new PrintWriter(themeFile);
	    out.println(this.theme.toString());
	    out.close();
	} catch (FileNotFoundException e) {
	    e.printStackTrace();
	    throw new IllegalArgumentException("file not found: " + themeFile);
	}

    }

    public void previewThemePDF(File themePreviewPDF) {
	try {
	    Document document = new Document(new Rectangle(PageSize.LETTER.getWidth(), PageSize.LETTER.getHeight()), 0, 0, 0, 0);
	    PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(themePreviewPDF));
	    document.open();

	    // TODO: rest of the fuckling owl

	} catch (FileNotFoundException e) {
	    e.printStackTrace();
	    throw new IllegalArgumentException("file not found " + themePreviewPDF.toString());
	} catch (DocumentException e) {
	    e.printStackTrace();
	    throw new IllegalArgumentException("document exception (WTF????) " + themePreviewPDF.toString());
	}

    }

    public BaseColor getBgColor(String text) {
	JSONObject bgColors = this.theme.getJSONObject("BG-Colors");

	if (!bgColors.has(text)) {
	    return BaseColor.WHITE;
	} else {
	    return ColorUtils.hexCodeToiTextBaseColor(bgColors.getString(text));
	}
    }

    public BaseColor getTextColor(String text) {
	JSONObject textColors = this.theme.getJSONObject("Text-Colors");

	if (!textColors.has(text)) {
	    return BaseColor.BLACK;
	} else {
	    return ColorUtils.hexCodeToiTextBaseColor(textColors.getString(text));
	}
    }

    public void setBgColor(String text, String color) {
	JSONObject bgColors = this.theme.getJSONObject("BG-Colors");

	bgColors.put(text, color);
    }

    public void setTextColor(String text, String color) {
	JSONObject textColors = this.theme.getJSONObject("Text-Colors");

	textColors.put(text, color);
    }

}
