package utils;

import org.json.simple.*;
import org.json.simple.parser.*;

import java.io.*;

public class Reader {
    public static JSONObject json(String name) {
        String jsonPath=System.getProperty("user.dir")+"\\src\\main\\java\\testdata\\files\\"+name+".json";

        //read the json file from the specified location
        FileReader reader = null;
        try {
            reader = new FileReader(jsonPath);
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        //define the parser for the json content
        JSONParser jsonParser = new JSONParser();
        //define the JSONObject
        JSONObject obj = null;
        try {
            obj = (JSONObject) jsonParser.parse(reader);
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (ParseException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        return obj;
    }
}
