package utils;

import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.nio.file.Files;
import java.nio.file.Path;

public final class ConfigReader {
    private static final ObjectMapper mapper = new ObjectMapper()
            .configure(JsonReadFeature.ALLOW_TRAILING_COMMA.mappedFeature(), true)
            .configure(JsonReadFeature.ALLOW_SINGLE_QUOTES.mappedFeature(), true);

    private ConfigReader() {}

    public static String getValue(String fileName, String key) {
        try {
            Path path = Path.of("src/test/resources", fileName);
            String content = Files.readString(path);
            JsonNode node = mapper.readTree(content);
            JsonNode value = node.get(key);
            return value != null ? value.asText() : null;
        } catch (Exception e) {
            throw new RuntimeException("Failed to read key '" + key + "' from " + fileName, e);
        }
    }
}
