package ai;

import ai.model.AIResult;
import ai.model.TestCase;

public class MainTestAI {

    public static void main(String[] args) {
        // 1. Tạo problemTitle
        String problemTitle = "Tổng mảng";
        
        // 2. Tạo problemStatement
        String problemStatement = "Cho n số nguyên. Hãy tính tổng của n số đó.\n" +
                "Input:\n" +
                "Dòng đầu chứa số nguyên n.\n" +
                "Dòng thứ hai chứa n số nguyên a1, a2, ..., an.\n" +
                "Output:\n" +
                "In ra tổng của n số nguyên.\n" +
                "Constraints:\n" +
                "1 <= n <= 100000\n" +
                "-10^9 <= ai <= 10^9\n";

        try {
            // 3. Tạo AIController
            AIController controller = new AIController();
            
            // 4. Gọi generateFromText
            AIResult result = controller.generateFromText(problemTitle, problemStatement);
            
            // 5. Nếu AIResult null thì in thông báo và kết thúc
            if (result == null) {
                System.out.println("Khong co ket qua AI.");
                return;
            }

            // 6. In kết quả ra console
            System.out.println("===== KET QUA AI DA PARSE =====");
            System.out.println("Ten bai: " + result.getProblemTitle());
            System.out.println("Tom tat: " + result.getProblemSummary());
            System.out.println("Input format: " + result.getInputFormat());
            System.out.println("Output format: " + result.getOutputFormat());
            System.out.println("Constraints: " + result.getConstraints());
            System.out.println();
            
            System.out.println("===== DANH SACH TESTCASE =====");
            if (result.getTestcases() == null || result.getTestcases().isEmpty()) {
                System.out.println("Khong co testcase nao.");
            } else {
                int index = 1;
                for (TestCase tc : result.getTestcases()) {
                    System.out.println("- So thu tu test: " + index);
                    System.out.println("- Ten test: " + tc.getName());
                    System.out.println("- Loai test: " + tc.getType());
                    System.out.println("- Input:\n" + tc.getInput());
                    System.out.println("- Output:\n" + tc.getOutput());
                    System.out.println("- Giai thich: " + tc.getExplanation());
                    System.out.println();
                    index++;
                }
            }
            
            System.out.println("===== SAMPLE SOLUTION =====");
            if (result.getSampleSolution() == null) {
                System.out.println("Khong co sample solution.");
            } else {
                System.out.println("- Ngon ngu: " + result.getSampleSolution().getLanguage());
                System.out.println("- Source code:\n" + result.getSampleSolution().getSourceCode());
            }
            System.out.println();
            
            System.out.println("===== CHECKER =====");
            if (result.getChecker() == null) {
                System.out.println("Khong co checker.");
            } else {
                System.out.println("- Can checker hay khong: " + result.getChecker().isNeeded());
                System.out.println("- Mo ta: " + result.getChecker().getDescription());
                System.out.println("- Ngon ngu: " + result.getChecker().getLanguage());
                System.out.println("- Source code:\n" + result.getChecker().getSourceCode());
            }
            
        } catch (Exception e) {
            System.err.println("Lỗi: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
