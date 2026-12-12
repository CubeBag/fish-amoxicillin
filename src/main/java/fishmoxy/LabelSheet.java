package fishmoxy;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.Utilities;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfWriter;

public class LabelSheet {

    public static final float LTO_LABEL_WIDTH_MM = 79.f;
    public static final float LTO_LABEL_HEIGHT_MM = 16.9f;

    public static final float EMPTY_SPACE_BETWEEN_LABELS_MM = 0.f;
    public static final float MARGIN_X_MM = 5.f;
    public static final float MARGIN_Y_MM = 5.f;

    private int nextLabelPositionX;
    private int nextLabelPositionY;
    // top left of page is X=0 Y=0

    private Document document;
    private PdfWriter writer;

    public LabelSheet(File destination) {
	System.out.println("The width measure of letter sheet (8.5 inches) is " + PageSize.LETTER.getWidth());
	// ^ this is measured in PostScript Points, not mm

	// width comes before height but i want landscape right now
	this.document = new Document(new Rectangle(PageSize.LETTER.getHeight(), PageSize.LETTER.getWidth()), 0, 0, 0, 0);
	// zeroes are margin size

	this.nextLabelPositionX = 0;
	this.nextLabelPositionY = 0;

	try {

	    this.writer = PdfWriter.getInstance(this.document, new FileOutputStream(destination));
	    this.document.open();

	} catch (FileNotFoundException e) {
	    e.printStackTrace();
	    throw new IllegalArgumentException("File Not Found Exception! (your file was " + destination.toString() + ")");
	} catch (DocumentException e) {
	    e.printStackTrace();
	    throw new IllegalArgumentException("Document Exception! (something went horribly wrong)");
	}

    }

    public void AddLabel(Cartridge cart) {
	this.AddLabel(cart, new Theme());
    }

    public void AddLabel(Cartridge cart, Theme theme) {

	PdfContentByte canvas = this.writer.getDirectContent();

	// lower left x, lower left y, upper right x, upper right y
	final float llx = Utilities
		.millimetersToPoints(MARGIN_X_MM + this.nextLabelPositionX * (LTO_LABEL_WIDTH_MM + EMPTY_SPACE_BETWEEN_LABELS_MM));
	final float lly = Utilities
		.millimetersToPoints(MARGIN_Y_MM + this.nextLabelPositionY * (LTO_LABEL_HEIGHT_MM + EMPTY_SPACE_BETWEEN_LABELS_MM));
	final float urx = llx + Utilities.millimetersToPoints(LTO_LABEL_WIDTH_MM);
	final float ury = lly + Utilities.millimetersToPoints(LTO_LABEL_HEIGHT_MM);

	Rectangle rect = new Rectangle(llx, lly, urx, ury);

	rect.setBorder(Rectangle.BOX);
	rect.setBackgroundColor(BaseColor.WHITE);
	rect.setBorderWidth(0.5f);
	canvas.rectangle(rect);

	// barcode time
	CustomBarcode barcode = new CustomBarcode();
	barcode.AddString(cart.toString());
	String barcodeString = barcode.toString(); // placeholder

	float barcode_width_ratio = 0.85f; // barcode width as a percentage of the total label width

	final float barcode_llx = (urx - llx) * (1 - barcode_width_ratio) / 2 + llx;
	final float barcode_lly = lly;
	final float barcode_urx = (urx - llx) * (1 - (0.5f * (1 - barcode_width_ratio))) + llx;
	final float barcode_ury = ury; // these four are for measurements and should NOT be changed

	float barSingleWidth = (barcode_urx - barcode_llx) / barcode.size();
	float currentBar_llx = barcode_llx;
	float currentBar_urx = Float.MAX_VALUE; // this will be done in the loop but i need scope maybe

	for (int i = 0; i < barcodeString.length(); i++) {

	    char currentChar = barcodeString.charAt(i);
	    if (Character.isUpperCase(currentChar)) {
		currentBar_urx = currentBar_llx + 2 * barSingleWidth;
	    } else {
		currentBar_urx = currentBar_llx + 1 * barSingleWidth;
	    }

	    Rectangle sliver = new Rectangle(currentBar_llx, barcode_lly, currentBar_urx, barcode_ury);

	    sliver.setBorder(Rectangle.BOX);
	    if (Character.toLowerCase(currentChar) == 'b') {
		sliver.setBackgroundColor(BaseColor.BLACK);
	    } else {
		sliver.setBackgroundColor(BaseColor.WHITE);
	    }
	    sliver.setBorderWidth(0f);
	    canvas.rectangle(sliver);

	    currentBar_llx = currentBar_urx;
	}

	// human-readable text time

	final float text_llx = (urx - llx) * .05f + llx;
	final float text_lly = (ury - lly) * .67f + lly; // SIX SEVEN!!!
	final float text_urx = (urx - llx) * .95f + llx;
	final float text_ury = ury;

	final int num_of_blocks = 7; // it's always 7

	float blockWidth = (text_urx - text_llx) / num_of_blocks;
	float currentBlock_llx = text_llx;
	float currentBlock_urx = currentBlock_llx + blockWidth;

	for (int i = 0; i < num_of_blocks; i++) { // it's 7

	    // the box
	    Rectangle rect2 = new Rectangle(currentBlock_llx, text_lly, currentBlock_urx, text_ury);

	    rect2.setBorder(Rectangle.BOX);
	    if (i < 6) {
		rect2.setBackgroundColor(theme.getBgColor(cart.shortID().substring(i, i + 1)));
	    } else {
		rect2.setBackgroundColor(theme.getBgColor(cart.cartType()));
	    }

	    rect2.setBorderWidth(0.25f);
	    canvas.rectangle(rect2);

	    // the text

	    final float BASE_ID_FONT_SIZE = 14f;
	    final float CART_TYPE_FONT_SIZE = 9f;

	    final float BASE_ID_FONT_HEIGHT_ADJUSTMENT_PERCENT = 0.85f;
	    final float CART_TYPE_FONT_HEIGHT_ADJUSTMENT_PERCENT = 0.73f;

	    try {
		String thisText = "";

		canvas.beginText();

		BaseFont HelveticaBold = BaseFont.createFont(BaseFont.HELVETICA_BOLD, BaseFont.WINANSI, BaseFont.EMBEDDED);

		float fontHeightAdjustment = BASE_ID_FONT_HEIGHT_ADJUSTMENT_PERCENT;

		if (i < 6) {
		    thisText = cart.shortID().substring(i, i + 1);
		    canvas.setFontAndSize(HelveticaBold, BASE_ID_FONT_SIZE);

		} else {
		    thisText = cart.cartType();
		    canvas.setFontAndSize(HelveticaBold, CART_TYPE_FONT_SIZE);
		    fontHeightAdjustment = CART_TYPE_FONT_HEIGHT_ADJUSTMENT_PERCENT;
		}

		canvas.setColorFill(theme.getTextColor(thisText));

		canvas.showTextAligned(PdfContentByte.ALIGN_CENTER, thisText, (currentBlock_llx + currentBlock_urx) / 2,
			(text_lly * fontHeightAdjustment + text_ury * (1 - fontHeightAdjustment)),
			0);
		canvas.endText();

		// ColumnText category = new ColumnText(canvas);
		// category.setAlignment(Element.ALIGN_CENTER);
		// category.setSimpleColumn(currentBlock_llx, text_lly, currentBlock_urx,
		// text_ury);

		// category.setText(new Phrase("F"));

//		try {
//		    category.go();
//		    System.out.println("GO!!!!!");
//		} catch (DocumentException e) {
//		    // TODO Auto-generated catch block
//		    e.printStackTrace();
//		    throw new IllegalArgumentException("what the fuck");
//		}
	    } catch (DocumentException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	    } catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	    }

	    currentBlock_llx += blockWidth;
	    currentBlock_urx += blockWidth;

	}

	// .

	// increment position properly within size of page
	float next_urx = urx + Utilities.millimetersToPoints(LTO_LABEL_WIDTH_MM);
	float next_ury = (this.document.getPageSize().getWidth() < next_urx)
		? ury + Utilities.millimetersToPoints(LTO_LABEL_HEIGHT_MM + EMPTY_SPACE_BETWEEN_LABELS_MM)
		: ury;

	if (this.document.getPageSize().getHeight() < next_ury + Utilities.millimetersToPoints(MARGIN_Y_MM)) {
	    this.document.newPage();
	    this.nextLabelPositionX = 0;
	    this.nextLabelPositionY = 0;

	} else if (this.document.getPageSize().getWidth() < next_urx + Utilities.millimetersToPoints(MARGIN_X_MM)) {

	    this.nextLabelPositionY++;
	    this.nextLabelPositionX = 0;
	} else {
	    this.nextLabelPositionX++;
	}

    }

    public void close() {
	this.document.close();
    }

}
