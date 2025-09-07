package com.bookstore.utils;

import io.restassured.path.json.JsonPath;
import lombok.extern.slf4j.Slf4j;
import net.minidev.json.JSONObject;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

@Slf4j
public class JsonRequestBody {
    public static JSONObject getJsonFromFile(String jsonFileName, String testDataKey) {
        JSONObject bodyRequest = new JSONObject();
        try {
            InputStream is = new FileInputStream("src/test/resources/testdata/" + jsonFileName + ".json");
            JsonPath jsonPath = JsonPath.from(is);
            bodyRequest.putAll(jsonPath.get(testDataKey));
        } catch (IOException e) {
            log.error("File not found " + e);
        }
        return bodyRequest;
    }
}
