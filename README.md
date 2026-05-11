# AI_Module_Demo

## 1. Giới thiệu
Đây là module AI demo cho đồ án PBL. Module này có nhiệm vụ nhận đề bài lập trình thi đấu IOI/ICPC dạng text, tạo prompt gửi cho AI, nhận JSON kết quả, parse JSON thành object Java, và trả ra testcase, sample solution, checker nếu có.

## 2. Chức năng hiện tại
- Nhận đề bài dạng text.
- Tạo prompt gửi cho AI.
- Dùng JSON mẫu để giả lập kết quả AI.
- Parse JSON bằng Gson.
- In danh sách testcase ra console.
- In sample solution.
- In checker.

## 3. Chức năng chưa làm ở bản này
- Chưa gọi Gemini API hoặc ChatGPT API thật.
- Chưa xử lý OCR ảnh đề bài.
- Chưa kết nối giao diện.
- Chưa kết nối cơ sở dữ liệu.
- Chưa kết nối hệ thống chấm code.

## 4. Cấu trúc thư mục
Mô tả:
- ai.MainTestAI: file chạy thử.
- ai.AIController: cổng vào chính cho module AI.
- ai.AIService: tạo prompt và giả lập JSON AI trả về.
- ai.PromptBuilder: xây dựng prompt.
- ai.AIResultParser: parse JSON thành object Java.
- ai.model.AIResult: chứa toàn bộ kết quả AI.
- ai.model.TestCase: chứa một testcase.
- ai.model.SampleSolution: chứa code mẫu.
- ai.model.Checker: chứa thông tin checker.

## 5. Cách chạy trong Eclipse
1. Mở project AI_Module_Demo trong Eclipse.
2. Kiểm tra đã thêm gson-2.10.1.jar vào Build Path.
3. Mở file src/ai/MainTestAI.java.
4. Chuột phải vào file MainTestAI.java.
5. Chọn Run As -> Java Application.
6. Xem kết quả ở tab Console.

## 6. JSON format AI trả về
Ghi format:

{
  "problemTitle": "",
  "problemSummary": "",
  "inputFormat": "",
  "outputFormat": "",
  "constraints": "",
  "testcases": [
    {
      "name": "",
      "input": "",
      "output": "",
      "type": "",
      "explanation": ""
    }
  ],
  "sampleSolution": {
    "language": "cpp",
    "sourceCode": ""
  },
  "checker": {
    "needed": false,
    "description": "",
    "language": "",
    "sourceCode": ""
  }
}

## 7. Hướng tích hợp sau này
- Minh có thể gọi AIController.generateFromText(title, statement) từ giao diện.
- Vũ có thể lấy AIResult để lưu Problem, TestCase, SampleSolution, Checker vào database.
- Mạnh có thể lấy danh sách testcase và sampleSolution để chạy hệ thống chấm.
- Sau này AIService sẽ được sửa để gọi Gemini API hoặc ChatGPT API thật.

## 8. Hướng phát triển tiếp theo
- Tích hợp Gemini API.
- Hỗ trợ OCR ảnh đề bài.
- Sinh checker nâng cao.
- Sinh thêm code mẫu AC/WA/TLE.
- Kết nối với UI, DB và Code Runner của nhóm.
