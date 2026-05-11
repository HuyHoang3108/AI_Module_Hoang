package ai;

import ai.model.AIResult;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

public class AIResultParser {

    /**
     * Parse chuỗi JSON thành object AIResult
     */
    public AIResult parse(String json) {
        // 1. Kiểm tra json null hoặc rỗng
        if (json == null || json.trim().isEmpty()) {
            throw new IllegalArgumentException("JSON không được null hoặc rỗng.");
        }
        
        try {
            Gson gson = new Gson();
            // 2. Dùng Gson parse json thành AIResult
            AIResult result = gson.fromJson(json, AIResult.class);
            
            // 3. Nếu parse ra null
            if (result == null) {
                throw new RuntimeException("Không thể parse JSON thành AIResult.");
            }
            return result;
            
        } catch (JsonSyntaxException e) {
            // 4. Bắt lỗi JsonSyntaxException
            System.err.println("Lỗi cú pháp JSON: " + e.getMessage());
            throw new RuntimeException("Không thể parse JSON thành AIResult.", e);
        }
    }
}
