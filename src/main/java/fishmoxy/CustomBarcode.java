package fishmoxy;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

public class CustomBarcode {

    // THIS SHIT RIPPED STRAIGHT FROM PROXMOX LABEL GENERATOR BAYBEEEEEEEEE
    // and i think this is necessarily mutable if i change one of the objects inside
    // so i'm just gonna make everything private

    private static final JSONObject CODE39_CODES = new JSONObject("{\n"
	    + "    \"1\": ['B', 's', 'b', 'S', 'b', 's', 'b', 's', 'B'],\n"
	    + "    \"A\": ['B', 's', 'b', 's', 'b', 'S', 'b', 's', 'B'],\n"
	    + "    \"K\": ['B', 's', 'b', 's', 'b', 's', 'b', 'S', 'B'],\n"
	    + "    \"U\": ['B', 'S', 'b', 's', 'b', 's', 'b', 's', 'B'],\n"
	    + "\n"
	    + "    \"2\": ['b', 's', 'B', 'S', 'b', 's', 'b', 's', 'B'],\n"
	    + "    \"B\": ['b', 's', 'B', 's', 'b', 'S', 'b', 's', 'B'],\n"
	    + "    \"L\": ['b', 's', 'B', 's', 'b', 's', 'b', 'S', 'B'],\n"
	    + "    \"V\": ['b', 'S', 'B', 's', 'b', 's', 'b', 's', 'B'],\n"
	    + "\n"
	    + "    \"3\": ['B', 's', 'B', 'S', 'b', 's', 'b', 's', 'b'],\n"
	    + "    \"C\": ['B', 's', 'B', 's', 'b', 'S', 'b', 's', 'b'],\n"
	    + "    \"M\": ['B', 's', 'B', 's', 'b', 's', 'b', 'S', 'b'],\n"
	    + "    \"W\": ['B', 'S', 'B', 's', 'b', 's', 'b', 's', 'b'],\n"
	    + "\n"
	    + "    \"4\": ['b', 's', 'b', 'S', 'B', 's', 'b', 's', 'B'],\n"
	    + "    \"D\": ['b', 's', 'b', 's', 'B', 'S', 'b', 's', 'B'],\n"
	    + "    \"N\": ['b', 's', 'b', 's', 'B', 's', 'b', 'S', 'B'],\n"
	    + "    \"X\": ['b', 'S', 'b', 's', 'B', 's', 'b', 's', 'B'],\n"
	    + "\n"
	    + "    \"5\": ['B', 's', 'b', 'S', 'B', 's', 'b', 's', 'b'],\n"
	    + "    \"E\": ['B', 's', 'b', 's', 'B', 'S', 'b', 's', 'b'],\n"
	    + "    \"O\": ['B', 's', 'b', 's', 'B', 's', 'b', 'S', 'b'],\n"
	    + "    \"Y\": ['B', 'S', 'b', 's', 'B', 's', 'b', 's', 'b'],\n"
	    + "\n"
	    + "    \"6\": ['b', 's', 'B', 'S', 'B', 's', 'b', 's', 'b'],\n"
	    + "    \"F\": ['b', 's', 'B', 's', 'B', 'S', 'b', 's', 'b'],\n"
	    + "    \"P\": ['b', 's', 'B', 's', 'B', 's', 'b', 'S', 'b'],\n"
	    + "    \"Z\": ['b', 'S', 'B', 's', 'B', 's', 'b', 's', 'b'],\n"
	    + "\n"
	    + "    \"7\": ['b', 's', 'b', 'S', 'b', 's', 'B', 's', 'B'],\n"
	    + "    \"G\": ['b', 's', 'b', 's', 'b', 'S', 'B', 's', 'B'],\n"
	    + "    \"Q\": ['b', 's', 'b', 's', 'b', 's', 'B', 'S', 'B'],\n"
	    + "    \"-\": ['b', 'S', 'b', 's', 'b', 's', 'B', 's', 'B'],\n"
	    + "\n"
	    + "    \"8\": ['B', 's', 'b', 'S', 'b', 's', 'B', 's', 'b'],\n"
	    + "    \"H\": ['B', 's', 'b', 's', 'b', 'S', 'B', 's', 'b'],\n"
	    + "    \"R\": ['B', 's', 'b', 's', 'b', 's', 'B', 'S', 'b'],\n"
	    + "    \".\": ['B', 'S', 'b', 's', 'b', 's', 'B', 's', 'b'],\n"
	    + "\n"
	    + "    \"9\": ['b', 's', 'B', 'S', 'b', 's', 'B', 's', 'b'],\n"
	    + "    \"I\": ['b', 's', 'B', 's', 'b', 'S', 'B', 's', 'b'],\n"
	    + "    \"S\": ['b', 's', 'B', 's', 'b', 's', 'B', 'S', 'b'],\n"
	    + "    \" \": ['b', 'S', 'B', 's', 'b', 's', 'B', 's', 'b'],\n"
	    + "\n"
	    + "    \"0\": ['b', 's', 'b', 'S', 'B', 's', 'B', 's', 'b'],\n"
	    + "    \"J\": ['b', 's', 'b', 's', 'B', 'S', 'B', 's', 'b'],\n"
	    + "    \"T\": ['b', 's', 'b', 's', 'B', 's', 'B', 'S', 'b'],\n"
	    + "    \"*\": ['b', 'S', 'b', 's', 'B', 's', 'B', 's', 'b'],\n"
	    + "};");

    private List<Character> barcode;

    public CustomBarcode() {
	this.barcode = new ArrayList<Character>(70);

	this.AddString("*");
    }

    public void AddString(String s) {
	for (int i = 0; i < s.length(); i++) {
	    JSONArray nextSequence = CODE39_CODES.getJSONArray(s.substring(i, i + 1));
	    for (int k = 0; k < nextSequence.length(); k++) {
		this.barcode.add(nextSequence.getString(k).charAt(0));
	    }
	    this.barcode.add('s');
	}
    }

    @Override
    public String toString() {
	StringBuilder preS = new StringBuilder();

	JSONArray startStopSequence = CODE39_CODES.getJSONArray("*");

	// asterisk at beginning is already done we don't need it

	// main text
	for (int i = 0; i < this.barcode.size(); i++) {

	    preS.append(this.barcode.get(i));

	}

	// asterisk at end
	for (int k = 0; k < startStopSequence.length(); k++) {
	    preS.append(startStopSequence.getString(k).charAt(0));
	}

	preS.reverse();
	return preS.toString();
    }

    public int size() {
	int width = 0;
	String barcodeSequence = this.toString();
	for (int i = 0; i < barcodeSequence.length(); i++) {
	    char thisChar = barcodeSequence.charAt(i);
	    if (Character.isUpperCase(thisChar)) {
		width += 2;
	    } else {
		width += 1;
	    }
	}
	return width;

    }

}
