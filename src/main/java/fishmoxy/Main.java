package fishmoxy;

import java.io.File;

public class Main {

    public static void main(String[] args) {
	Cartridge myLabel = new Cartridge("cube00L5");
	System.out.println(myLabel);

	Theme defaultTheme = new Theme();
	defaultTheme.writeThemeFile(new File("/Users/cubeb/DefaultTheme.fishmoxtheme"));

	LabelSheet labelsheet = new LabelSheet(new File("/Users/cubeb/My_New_LTO_Labels.pdf"));

	Theme cubeTheme = new Theme(new File("/Users/cubeb/Cube.fishmoxtheme"));

	Theme cleanTheme = new Theme(new File("/Users/cubeb/Clean.fishmoxtheme"));

	Theme triopticPastel = new Theme(new File("/Users/cubeb/TriOpticPastel.fishmoxtheme"));
	Theme triopticStandard = new Theme(new File("/Users/cubeb/TriOpticStandard.fishmoxtheme"));
	Theme triopticVibrant = new Theme(new File("/Users/cubeb/TriOpticVibrant.fishmoxtheme"));

	Theme ansiTheme = new Theme(new File("/Users/cubeb/ANSIWindowsConsoleHex.fishmoxtheme"));

	labelsheet.AddLabel(new Cartridge("CLNU00L1"), cleanTheme);
	// labelsheet.AddLabel(new Cartridge("CLNU00CU"), cleanTheme);

	labelsheet.AddLabel(new Cartridge("081239L7"), cubeTheme);
	labelsheet.AddLabel(new Cartridge("081239M8"), cubeTheme);

	// sadfasdfasdfasdfasdfasddfads
	labelsheet.AddLabel(new Cartridge("123456M8"), cubeTheme);

	for (int i = 0; i < 15; i++) {
	    labelsheet.AddLabel(new Cartridge(String.format("CUBE%02d", i) + "L5"), cubeTheme);
	}

	for (int i = 0; i < 0x100; i++) {
	    labelsheet.AddLabel(new Cartridge(String.format("%06x", i) + "M8"), ansiTheme);
	}

	labelsheet.close();

	CustomBarcode barcodeTest = new CustomBarcode();
	barcodeTest.AddString("FORTNITEBATTLEPASS");
	System.out.println(barcodeTest.toString());

    }

}
