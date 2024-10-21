package persistence;

import model.ListofBakedGoods;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// represents a reader that reads ListofBakedGoods from data stored in file

public class JsonReader {

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        // stub
    }

    // EFFECTS: reads ListofBakedGoods from file and returns it;
    // throws IOException if an error occurs reading data from file
    public ListofBakedGoods read() throws IOException {
        return null;
        // stub
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        return ""; // stub
    }

    // EFFECTS: parses listofBakedGoods from JSON object and returns it
    private ListofBakedGoods parseWorkRoom(JSONObject jsonObject) {
        return new ListofBakedGoods();// stub
    }

    // MODIFIES: Baking Analytics
    // EFFECTS: parses BakedGoods from JSON object and adds them to ListofBakedGoods
    private void addBakedGoods(ListofBakedGoods b, JSONObject jsonObject) {
        // stub
    }

    // MODIFIES: BakingAnalytics
    // EFFECTS: parses a baked Good from JSON object and adds it to
    // ListOfBakedofGoods
    private void addBakedGood(ListofBakedGoods bakedGoods, JSONObject jsonObject) {
        // stub
    }
}
