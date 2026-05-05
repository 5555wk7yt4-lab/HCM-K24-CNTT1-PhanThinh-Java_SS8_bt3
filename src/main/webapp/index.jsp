<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>FinTech - Withdraw API Demo</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        h1 { color: #333; }
        .section { margin: 20px 0; padding: 15px; background: #f5f5f5; border-radius: 5px; }
        button { padding: 10px 20px; margin: 5px; background: #007bff; color: white; border: none; cursor: pointer; border-radius: 3px; }
        button:hover { background: #0056b3; }
        textarea { width: 100%; height: 150px; font-family: monospace; }
        .response { background: #e7f3ff; padding: 10px; margin-top: 10px; border-radius: 3px; }
    </style>
</head>
<body>
<h1>🏦 FinTech - Withdraw API Demo</h1>

<div class="section">
    <h2>📝 Test Custom Validator: @MultipleOfTenThousand</h2>
    <p><strong>Quy tắc:</strong> Số tiền rút phải >= 50.000 VNĐ và bội số 10.000 VNĐ</p>

    <h3>✅ Test Case Hợp Lệ:</h3>
    <button onclick="testWithdraw(100000, 'VCCB')">✅ Test 100.000 VNĐ</button>
    <button onclick="testWithdraw(50000, 'BIDV')">✅ Test 50.000 VNĐ (Min)</button>
    <button onclick="testWithdraw(1000000, 'ACB')">✅ Test 1.000.000 VNĐ</button>

    <h3>❌ Test Case Không Hợp Lệ (Bẫy):</h3>
    <button onclick="testWithdraw(55000, 'VCCB')">❌ Test 55.000 VNĐ (Không bội số)</button>
    <button onclick="testWithdraw(30000, 'VCCB')">❌ Test 30.000 VNĐ (Dưới min)</button>
    <button onclick="testWithdraw(-50000, 'VCCB')">❌ Test -50.000 VNĐ (Âm)</button>
    <button onclick="testWithdraw(null, 'VCCB')">❌ Test null (Null)</button>

    <h3>Response:</h3>
    <textarea id="responseArea" readonly placeholder="Response sẽ hiển thị ở đây..."></textarea>
</div>

<div class="section">
    <h2>🔗 Các Link Khác:</h2>
    <a href="hello-servlet" style="display: inline-block; padding: 10px 15px; background: #28a745; color: white; text-decoration: none; border-radius: 3px;">Hello Servlet Demo</a>
</div>

<script>
function testWithdraw(amount, bankId) {
    const responseArea = document.getElementById('responseArea');
    responseArea.value = '⏳ Đang gửi yêu cầu...';

    const requestBody = {
        withdraw_amount: amount,
        bank_id: bankId
    };

    fetch('/api/withdraw', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(requestBody)
    })
    .then(response => response.json())
    .then(data => {
        responseArea.value = JSON.stringify(data, null, 2);
    })
    .catch(error => {
        responseArea.value = '❌ Lỗi: ' + error.message;
    });
}
</script>
</body>
</html>