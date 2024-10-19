package persistence;

import model.BakingAnalytics;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

public class JsonReader {
      private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
       // stub
    }

    // EFFECTS: reads Baking Analytics from file and returns it;
    // throws IOException if an error occurs reading data from file
    public BakingAnalytics read() throws IOException {
        return null;
      // stub
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
      return ""; // stub
    }

    // EFFECTS: parses BakingAnalytics from JSON object and returns it
    private BakingAnalytics parseWorkRoom(JSONObject jsonObject) {
       return new BakingAnalytics(null);// stub
    }

    // MODIFIES: Baking Analytics
    // EFFECTS: parses Lists of BakedGoods from JSON object and adds them to BakingAnalytics
    private void addBakedGoods(BakingAnalytics b, JSONObject jsonObject) {
      // stub
    }

    // MODIFIES: BakingAnalytics
    // EFFECTS: parses ListofBakedGoods from JSON object and adds it to workroom
    private void addThingy(BakingAnalytics wr, JSONObject jsonObject) {
       // stub
    }
}



