package util;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import model.Question;

import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.List;

public class JsonLoader {
    public static List<Question> loadQuestions(String fileName) {
        try (Reader reader = new InputStreamReader(
                JsonLoader.class.getClassLoader().getResourceAsStream(fileName))) {

            Type questionListType = new TypeToken<List<Question>>() {}.getType();
            return new Gson().fromJson(reader, questionListType);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load questions: " + e.getMessage(), e);
        }
    }
}
