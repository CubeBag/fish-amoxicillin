package fishmoxy;

import java.awt.Color;

import com.itextpdf.text.BaseColor;

public class ColorUtils {

    public static BaseColor javaAwtColorToiTextBaseColor(Color c) {
	return new BaseColor(c.getRed(), c.getGreen(), c.getBlue());
    }

    /**
     * @param colorCode hex color in string such as #BB282E or without the pound
     *                  just BB282E
     * @return
     */
    public static BaseColor hexCodeToiTextBaseColor(String colorCode) {
	if (colorCode.length() > 7 || colorCode.length() < 6) {
	    throw new IllegalArgumentException("your color code is sus (" + colorCode + ")");
	}

	String mickey = colorCode;
	if (colorCode.charAt(0) == '#') {
	    mickey = colorCode.substring(1, 7);
	}

	int rgb = Integer.parseInt(mickey, 16);
	// System.out.println(rgb);
	int red = (rgb / 256 / 256) % 256;
	int green = (rgb / 256) % 256;
	int blue = rgb % 256;

	return new BaseColor(red, green, blue);

    }

}
