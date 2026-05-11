package ai;

public class AIService {

    /**
     * Giả lập việc gửi prompt cho AI và nhận về JSON kết quả.
     * Phiên bản này CHƯA gọi API thật.
     */
    public String generateRawResult(String problemTitle, String problemStatement) {
        // 1. Gọi PromptBuilder để tạo prompt
        String prompt = PromptBuilder.buildGenerateTestcasePrompt(problemTitle, problemStatement);
        
        // 2. In prompt ra console
        System.out.println("===== PROMPT GỬI CHO AI =====");
        System.out.println(prompt);
        System.out.println("=============================\n");
        
        // 3. Trả về JSON mẫu cố định giả lập kết quả AI
        String mockJsonResponse = "{\n" +
            "  \"problemTitle\": \"Tổng mảng\",\n" +
            "  \"problemSummary\": \"Cho n số nguyên, hãy tính tổng của n số đó.\",\n" +
            "  \"inputFormat\": \"Dòng đầu chứa số nguyên n. Dòng thứ hai chứa n số nguyên.\",\n" +
            "  \"outputFormat\": \"In ra tổng của n số nguyên.\",\n" +
            "  \"constraints\": \"1 <= n <= 100000, -10^9 <= ai <= 10^9\",\n" +
            "  \"testcases\": [\n" +
            "    {\n" +
            "      \"name\": \"Test nhỏ\",\n" +
            "      \"input\": \"3\\n1 2 3\",\n" +
            "      \"output\": \"6\",\n" +
            "      \"type\": \"small\",\n" +
            "      \"explanation\": \"Tổng của 1, 2, 3 là 6.\"\n" +
            "    },\n" +
            "    {\n" +
            "      \"name\": \"Test biên n nhỏ nhất với số dương\",\n" +
            "      \"input\": \"1\\n5\",\n" +
            "      \"output\": \"5\",\n" +
            "      \"type\": \"edge\",\n" +
            "      \"explanation\": \"Kiểm tra n nhỏ nhất và phần tử dương.\"\n" +
            "    },\n" +
            "    {\n" +
            "      \"name\": \"Test biên n nhỏ nhất với số âm\",\n" +
            "      \"input\": \"1\\n-7\",\n" +
            "      \"output\": \"-7\",\n" +
            "      \"type\": \"edge\",\n" +
            "      \"explanation\": \"Kiểm tra n nhỏ nhất và phần tử âm.\"\n" +
            "    },\n" +
            "    {\n" +
            "      \"name\": \"Test có cả số âm và số dương\",\n" +
            "      \"input\": \"4\\n-1 5 -3 2\",\n" +
            "      \"output\": \"3\",\n" +
            "      \"type\": \"tricky\",\n" +
            "      \"explanation\": \"Kiểm tra mảng có cả số âm và số dương.\"\n" +
            "    },\n" +
            "    {\n" +
            "      \"name\": \"Test tổng bằng 0\",\n" +
            "      \"input\": \"3\\n-5 0 5\",\n" +
            "      \"output\": \"0\",\n" +
            "      \"type\": \"special\",\n" +
            "      \"explanation\": \"Các giá trị triệt tiêu nhau làm tổng bằng 0.\"\n" +
            "    },\n" +
            "    {\n" +
            "      \"name\": \"Test số lớn dương\",\n" +
            "      \"input\": \"2\\n1000000000 1000000000\",\n" +
            "      \"output\": \"2000000000\",\n" +
            "      \"type\": \"large\",\n" +
            "      \"explanation\": \"Kiểm tra tổng vượt giới hạn int 32-bit, cần dùng long long.\"\n" +
            "    },\n" +
            "    {\n" +
            "      \"name\": \"Test số lớn âm\",\n" +
            "      \"input\": \"2\\n-1000000000 -1000000000\",\n" +
            "      \"output\": \"-2000000000\",\n" +
            "      \"type\": \"large\",\n" +
            "      \"explanation\": \"Kiểm tra tổng âm nhỏ hơn giới hạn int 32-bit.\"\n" +
            "    },\n" +
            "    {\n" +
            "      \"name\": \"Test nhiều phần tử nhỏ\",\n" +
            "      \"input\": \"6\\n1 -1 2 -2 3 -3\",\n" +
            "      \"output\": \"0\",\n" +
            "      \"type\": \"tricky\",\n" +
            "      \"explanation\": \"Kiểm tra nhiều phần tử có tổng bằng 0.\"\n" +
            "    }\n" +
            "  ],\n" +
            "  \"sampleSolution\": {\n" +
            "    \"language\": \"cpp\",\n" +
            "    \"sourceCode\": \"#include <iostream>\\nusing namespace std;\\n\\nint main() {\\n    int n;\\n    cin >> n;\\n    long long sum = 0;\\n    for (int i = 0; i < n; i++) {\\n        long long a;\\n        cin >> a;\\n        sum += a;\\n    }\\n    cout << sum << endl;\\n    return 0;\\n}\"\n" +
            "  },\n" +
            "  \"checker\": {\n" +
            "    \"needed\": false,\n" +
            "    \"description\": \"Bài này có output duy nhất nên không cần checker.\",\n" +
            "    \"language\": \"\",\n" +
            "    \"sourceCode\": \"\"\n" +
            "  }\n" +
            "}";
            
        return mockJsonResponse;
    }
}
