package fishmoxy;

import java.awt.Color;

public enum CartridgeType {
    // short name, normal (non-HP) body color, HP body color
    // Colors sourced from Wikipedia
    LTO1("L1", Color.BLACK, new Color(0x114488)),
    LTO2("L2", new Color(0xaa55aa), new Color(0x992233)),
    LTO3("L3", new Color(0x667799), new Color(0xffdd22)),
    LTO4("L4", new Color(0x556666), new Color(0x00ad66)),
    LTO5("L5", new Color(0x992233), new Color(0x0088cc)),
    LTO6("L6", Color.BLACK, new Color(0xaa55aa)),
    LTO7("L7", new Color(0xaa55aa), new Color(0x444455)),
    LTO8("L8", new Color(0x992233), new Color(0x00ad66)),
    LTO9("L9", new Color(0x556666), new Color(0x0088cc)),
    LTO10_30("LA", Color.BLACK, new Color(0xaa55aa)),
    LTO10_40("PA", Color.BLACK, new Color(0xaa55aa)),

    LTO3WORM("LT", LTO3.bodyColor(), LTO3.bodyColorHP()),
    LTO4WORM("LU", LTO4.bodyColor(), LTO4.bodyColorHP()),
    LTO5WORM("LV", LTO5.bodyColor(), LTO5.bodyColorHP()),
    LTO6WORM("LW", LTO6.bodyColor(), LTO6.bodyColorHP()),
    LTO7WORM("LX", LTO7.bodyColor(), LTO7.bodyColorHP()),
    LTO8WORM("LY", LTO8.bodyColor(), LTO8.bodyColorHP()),
    LTO9WORM("LZ", LTO9.bodyColor(), LTO9.bodyColorHP()),
    LTO10WORM_30("LH", LTO10_30.bodyColor(), LTO10_30.bodyColorHP()),
    // LTO-10 WORM 40TB cartridges do not exist (yet)

    LTO7_TYPEM("M8", LTO7.bodyColor(), LTO7.bodyColorHP()),

    // I can't find this in the spec, but some OEMs do it, so it's probably fine
    // Before you even think about using this, read your tape library's manual
    // and figure out how the cleaning tape is supposed to be barcoded
    // On my Dell TL4000 you are supposed to use the format CLNxxxLx
    // for example, CLNU00L1, then you would not use this cart type
    CLEAN("CU", new Color(0xffffff), new Color(0xff8833));

    private final String shortName;
    private final Color bodyColor;
    private final Color bodyColorHP;

    CartridgeType(String newBarcodeID, Color newBodyColor, Color newBodyColorHP) {
	this.shortName = newBarcodeID;
	this.bodyColor = newBodyColor;
	this.bodyColorHP = newBodyColorHP;
    }

    public String barcodeID() {
	return this.shortName;
    }

    public Color bodyColor() {
	return this.bodyColor; // afaik Color is not mutable so this is safe
    }

    public Color bodyColorHP() {
	return this.bodyColorHP;
    }

    @Override
    public String toString() {
	return this.barcodeID();
    }

    public static CartridgeType getByShortName(final String shortName) {
	// shoutouts to https://softwareengineering.stackexchange.com/a/445638
	// iterating through it every time sounded like a bad idea bit this person
	// said that hashmap is probably faster only for a really huge enum

	for (CartridgeType c : values()) {
	    if (c.shortName.equals(shortName)) {
		return c;
	    }
	}
	throw new IllegalArgumentException("no cartridge type exists for shortName " + shortName);
    }

}
