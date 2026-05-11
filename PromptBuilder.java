package ai;

public class PromptBuilder {

    /**
     * Tạo prompt gửi cho AI.
     * Prompt yêu cầu AI phân tích đề IOI/ICPC và trả về JSON hợp lệ.
     */
    public static String buildGenerateTestcasePrompt(String problemTitle, String problemStatement) {
        if (problemTitle == null || problemTitle.trim().isEmpty()) {
            problemTitle = "Untitled Problem";
        }
        if (problemStatement == null) {
            problemStatement = "";
        }

        StringBuilder prompt = new StringBuilder();
        prompt.append("Bạn là một trợ lý lập trình thi đấu ICPC/IOI.\n");
        prompt.append("Hãy đọc hiểu đề bài sau đây và thực hiện các yêu cầu:\n");
        prompt.append("1. Xác định problemSummary, inputFormat, outputFormat, constraints.\n");
        prompt.append("2. Sinh ít nhất 8 testcase đa dạng.\n");
        prompt.append("3. Testcase phải gồm nhiều loại: small, edge, large, tricky, special.\n");
        prompt.append("4. Mỗi testcase có: name, input, output, type, explanation.\n");
        prompt.append("5. Sinh sampleSolution bằng C++.\n");
        prompt.append("6. Nếu bài có nhiều đáp án đúng thì checker.needed = true và sinh checker.\n");
        prompt.append("   Nếu bài có output duy nhất thì checker.needed = false.\n");
        prompt.append("7. Chỉ trả JSON hợp lệ. Không bọc trong markdown. Không giải thích thêm ngoài JSON.\n\n");
        
        prompt.append("{\n");
        prompt.append("  \"problemTitle\": \"\",\n");
        prompt.append("  \"problemSummary\": \"\",\n");
        prompt.append("  \"inputFormat\": \"\",\n");
        prompt.append("  \"outputFormat\": \"\",\n");
        prompt.append("  \"constraints\": \"\",\n");
        prompt.append("  \"testcases\": [\n");
        prompt.append("    {\n");
        prompt.append("      \"name\": \"\",\n");
        prompt.append("      \"input\": \"\",\n");
        prompt.append("      \"output\": \"\",\n");
        prompt.append("      \"type\": \"\",\n");
        prompt.append("      \"explanation\": \"\"\n");
        prompt.append("    }\n");
        prompt.append("  ],\n");
        prompt.append("  \"sampleSolution\": {\n");
        prompt.append("    \"language\": \"cpp\",\n");
        prompt.append("    \"sourceCode\": \"\"\n");
        prompt.append("  },\n");
        prompt.append("  \"checker\": {\n");
        prompt.append("    \"needed\": false,\n");
        prompt.append("    \"description\": \"\",\n");
        prompt.append("    \"language\": \"\",\n");
        prompt.append("    \"sourceCode\": \"\"\n");
        prompt.append("  }\n");
        prompt.append("}\n\n");
        
        prompt.append("ĐỀ BÀI CẦN PHÂN TÍCH:\n");
        prompt.append("Tên bài: ").append(problemTitle).append("\n");
        prompt.append("Nội dung:\n").append(problemStatement).append("\n");
        
        return prompt.toString();
    }
}
