package fishmoxy;

public class Cartridge {

    private char[] tapeID; // length 6
    private CartridgeType cartType;

    /**
     * Creates a Label object from a full 8-character text, which is composed of
     * 6-character tape cartridge ID plus 2-character tape type. For example,
     * calling this constructor with string "009063L5" generates a Label with label
     * text "009063" and tape type "L5" (an LTO-5 rewritable tape)
     *
     * @param fullBarcodeText Full 8-character string for your label text
     */
    public Cartridge(String fullBarcodeText) {
	this(fullBarcodeText.substring(0, 6), CartridgeType.getByShortName(fullBarcodeText.substring(6, 8)));

	// bottom line won't ever run because i'm an idiot
	if (fullBarcodeText.length() != 8) {
	    throw new IllegalArgumentException(
		    "this constructor expects a tape ID of length 6, but your string was " + this.tapeID);
	}
    }

    /**
     * Creates a Label object from the 6-character alphanumeric cartridge ID and
     * your specified enum. For example, call this constructor with tapeID "009063"
     * and cartType {@code CartridgeType.LTO5} to create a Label whose barcode reads
     * "009063L5".
     *
     * @param tapeID   6-character alphanumeric label text
     * @param cartType enum of type {@code CartridgeType} for your cartridge
     */
    public Cartridge(String newTapeID, CartridgeType cartType) {
	if (newTapeID.length() != 6) {
	    throw new IllegalArgumentException(
		    "this constructor expects a tape ID of length 6, but your string was " + this.tapeID);
	}
	this.tapeID = new char[6];

	for (int i = 0; i < 6; i++) {
	    this.tapeID[i] = Character.toUpperCase(newTapeID.charAt(i));
	    if (!Character.isLetterOrDigit(this.tapeID[i]) && this.tapeID[i] != ' ') {
		// allowed characters are letters, digits, and space
		throw new IllegalArgumentException("character " + i + " was " + newTapeID.substring(i, i + 1)
			+ " which is not a letter, number, or space.");
	    }
	}
	this.cartType = cartType;

    }

    @Override
    public String toString() {
	// return new String(this.tapeID) + this.cartType.barcodeID();
	return this.shortID() + this.cartType;

    }

    public String shortID() {
	return new String(this.tapeID);
    }

    public String cartType() {
	return this.cartType.barcodeID();
    }

}
