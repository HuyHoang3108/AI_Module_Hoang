package ai;

import ai.model.AIResult;

public class AIController {
    
    /**
     * Cổng vào chính cho UI/DB sau này gọi.
     */
    public AIResult generateFromText(String problemTitle, String problemStatement) {
        // 1. Kiểm tra problemStatement
        if (problemStatement == null || problemStatement.trim().isEmpty()) {
            throw new IllegalArgumentException("Nội dung đề bài không được rỗng.");
        }
        
        // 2. Kiểm tra problemTitle
        if (problemTitle == null || problemTitle.trim().isEmpty()) {
            problemTitle = "Untitled Problem";
        }
        
        // 3. Tạo AIService
        AIService aiService = new AIService();
        
        // 4. Lấy raw JSON
        String rawJson = aiService.generateRawResult(problemTitle, problemStatement);
        
        // 5. Tạo AIResultParser
        AIResultParser parser = new AIResultParser();
        
        // 6. Parse JSON để lấy AIResult
        AIResult result = parser.parse(rawJson);
        
        // 7. Trả về AIResult
        return result;
    }
}
