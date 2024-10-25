package persistence;

import org.json.JSONObject;


// inspired by https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git

public interface Writable {
    // EFFECTS: Returns this as a JSON object
    JSONObject toJson();

}
