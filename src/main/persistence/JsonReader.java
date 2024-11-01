package persistence;

import model.BakedGood;
import model.ListofBakedGoods;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

import exception.NegativeNumberException;

// represents a reader that reads ListofBakedGoods from data stored in file
// inspired by https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git

public class JsonReader {

    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads ListofBakedGoods from file and returns it;
    // throws IOException if an error occurs reading data from file
    public ListofBakedGoods read() throws IOException, NegativeNumberException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseWorkRoom(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses listofBakedGoods from JSON object and returns it
    private ListofBakedGoods parseWorkRoom(JSONObject jsonObject) throws NegativeNumberException {
        String name = jsonObject.getString("My Bakery");
        ListofBakedGoods bakedGoods = new ListofBakedGoods(name);
        addBakedGoods(bakedGoods, jsonObject);
        return bakedGoods;
    }

    // MODIFIES: Baking Analytics
    // EFFECTS: parses BakedGoods from JSON object and adds them to ListofBakedGoods
    private void addBakedGoods(ListofBakedGoods bakedGoods, JSONObject jsonObject) throws NegativeNumberException {
        JSONArray jsonArray = jsonObject.getJSONArray("List of Baked Goods");
        for (Object json : jsonArray) {
            JSONObject nextBakedGood = (JSONObject) json;
            addBakedGood(bakedGoods, nextBakedGood);

        }
    }

    // MODIFIES: BakingAnalytics
    // EFFECTS: parses a baked Good from JSON object and adds it to
    // ListOfBakedofGoods
    private void addBakedGood(ListofBakedGoods bakedGoods, JSONObject jsonObject) throws NegativeNumberException {
        String name = jsonObject.getString("name");
        String dietaryClass = jsonObject.getString("dietaryClass");
        int prepTime = jsonObject.getInt("prepTime");
        Double price = jsonObject.getDouble("price");
        int dailySales = jsonObject.getInt("dailySales");
        int costofPrep = jsonObject.getInt("costofPrep");

        BakedGood b = new BakedGood(name, price);
     

        bakedGoods.addBakedGood(b);
        b.setCostOfPreparation(costofPrep);
        b.setDailySalesVolume(dailySales);
        b.setDietaryClassification(dietaryClass);
        b.setPrepTime(prepTime);

    }
}
