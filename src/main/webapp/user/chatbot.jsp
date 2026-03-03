<%-- 
    Document   : chatbot
    Created on : Nov 12, 2025, 11:37:30 PM
    Author     : quoct
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!-- CSS cho Chatbot -->
<style>
    /* Nút tròn nổi bật */
    .chat-btn {
        position: fixed;
        bottom: 20px;
        right: 20px;

        width: 60px;
        height: 60px;
        border-radius: 50%;
        cursor: pointer;
        z-index: 9999;
        transition: transform 0.3s ease, box-shadow 0.3s ease;

        /* Ảnh Chibi (Giữ nguyên) */
        background-image: url('${pageContext.request.contextPath}/images/reyna_chibi.png');
        background-size: cover;
        background-position: center;

        /* --- HIỆU ỨNG MỚI (NHỎ HƠN VÀ ĐÚNG MÀU) --- */
        /* * Kích thước giảm 1/2: 2px, 4px, 6px
         * Màu sắc: Xanh biển -> Hồng -> Tím (Từ trong ra ngoài)
         */
        box-shadow:
            0 0 0 2px rgba(0, 255, 200, 0.4),
            0 0 0 4px rgba(0, 180, 255, 0.3),
            0 0 10px rgba(0, 255, 180, 0.4);
    }

    /* Hiệu ứng khi di chuột vào (cũng nhỏ hơn) */
    .chat-btn:hover {
        transform: scale(1.1);

        /* Kích thước hover: 3px, 6px, 9px */
        box-shadow:
            0 0 0 2px rgba(255, 255, 255, 0.8),
            0 0 10px rgba(0, 191, 255, 0.6),
            0 0 20px rgba(0, 191, 255, 0.3);
    }

    /* Tạo lớp giả (pseudo-element) để làm viền gradient */
    .chat-btn::before {
        content: '';
        position: absolute;
        top: -2px; /* Dịch chuyển ra ngoài một chút */
        left: -2px; /* Dịch chuyển ra ngoài một chút */
        right: -2px; /* Dịch chuyển ra ngoài một chút */
        bottom: -2px; /* Dịch chuyển ra ngoài một chút */
        border-radius: 50%;
        /* Gradient vòng tròn - điều chỉnh màu sắc theo ý muốn */
        background: linear-gradient(45deg, #FF00FF, #00FFFF, #FF0000, #FFFF00, #00FF00); /* Ví dụ: Hồng, Xanh lam, Đỏ, Vàng, Xanh lá */
        background-size: 400% 400%; /* Giúp gradient chuyển động mượt mà hơn */
        z-index: -1; /* Đặt lớp này ra phía sau ảnh chibi */
        animation: gradientShift 4s ease infinite; /* Tạo hiệu ứng chuyển động */
    }

    /* Hiệu ứng chuyển động cho gradient */
    @keyframes gradientShift {
        0% {
            background-position: 0% 50%;
        }
        50% {
            background-position: 100% 50%;
        }
        100% {
            background-position: 0% 50%;
        }
    }

    /* Hiệu ứng hover cho nút */
    .chat-btn:hover {
        transform: scale(1.1);
    }

    /* Đảm bảo hình ảnh chibi không bị ảnh hưởng bởi gradient */
    .chat-btn::after {
        content: '';
        position: absolute;
        top: 0;
        left: 0;
        right: 0;
        bottom: 0;
        border-radius: 50%;
        background-image: inherit; /* Kế thừa ảnh nền từ .chat-btn */
        background-size: inherit;
        background-position: inherit;
        z-index: 0; /* Đảm bảo ảnh chibi nằm trên lớp gradient */
    }

    /* Đảm bảo chữ Reyna không bị ảnh hưởng bởi gradient nếu bạn có thêm chữ */
    .chat-btn span {
        position: relative;
        z-index: 1; /* Đảm bảo chữ nằm trên cùng */
    }

    .chat-btn:hover {
        transform: scale(1.1);
    }
    .chat-btn:hover {
        transform: scale(1.1);
    }
    .chat-btn-icon {
        font-size: 30px;
    }

    /* Cửa sổ chat */
    .chat-window {
        position: fixed;
        bottom: 90px;
        right: 20px;
        width: 350px;
        height: 450px;
        background-color: white;
        border-radius: 10px;
        box-shadow: 0 5px 15px rgba(0,0,0,0.3);
        display: none; /* Mặc định ẩn */
        flex-direction: column;
        z-index: 9999;
        overflow: hidden;
        font-family: Arial, sans-serif;
    }

    /* Header xanh */
    .chat-header {
        background-color: #007bff;
        color: aqua;
        padding: 15px;
        display: flex;
        justify-content: space-between;
        align-items: center;
        font-weight: bold;
    }
    .close-chat {
        background: none;
        border: none;
        color: red;
        font-size: 20px;
        cursor: pointer;
    }

    /* Nội dung chat */
    .chat-body {
        flex: 1;
        padding: 15px;
        overflow-y: auto;
        background-color: #f8f9fa;
        display: flex;
        flex-direction: column;
        gap: 10px;
    }

    /* Tin nhắn */
    .message {
        max-width: 80%;
        padding: 10px 15px;
        border-radius: 15px;
        font-size: 14px;
        line-height: 1.4;
        word-wrap: break-word;
    }
    .bot-message {
        background-color: #e9ecef;
        color: #333;
        align-self: flex-start;
        border-bottom-left-radius: 5px;
    }
    .user-message {
        background-color: #007bff;
        color: white;
        align-self: flex-end;
        border-bottom-right-radius: 5px;
    }

    /* Ô nhập liệu */
    .chat-footer {
        padding: 10px;
        border-top: 1px solid #ddd;
        display: flex;
        gap: 5px;
        background: white;
    }
    .chat-input {
        flex: 1;
        padding: 8px 12px;
        border: 1px solid #ddd;
        border-radius: 20px;
        outline: none;
    }
    .send-btn {
        background-color: transparent;
        border: none;
        color: #007bff;
        font-weight: bold;
        cursor: pointer;
        padding: 0 10px;
    }
    .send-btn:hover {
        color: #0056b3;
    }
</style>

<!-- HTML Chatbot -->
<div class="chat-btn" id="chatBtn" onclick="toggleChat()">
    <%--    <span class="chat-btn-icon">💬</span>--%>
</div>

<%--<div class="chat-header">
    <span>
        <span class="chat-header-avatar" style="background-image: url('${pageContext.request.contextPath}/images/reyna_chibi.png');"></span>
        Reyna
    </span>
    <button class="close-chat" onclick="toggleChat()">×</button>
</div>--%>

<div class="chat-window" id="chatWindow">
    <div class="chat-header">
        <span>Reyna 🤖</span>
        <button class="close-chat" onclick="toggleChat()">×</button>
    </div>
    <div class="chat-body" id="chatBody">
        <div class="message bot-message">
            Xin chào! Mình là trợ lý ảo Reyna. Reyna có thể giúp gì cho bạn về sản phẩm, địa chỉ hay bảo hành không?
        </div>
    </div>
    <div class="chat-footer">
        <input type="text" id="chatInput" class="chat-input" placeholder="Nhập câu hỏi..." onkeypress="handleEnter(event)">
        <button class="send-btn" onclick="sendMessage()">Gửi</button>
    </div>
</div>

<!-- JavaScript Logic -->
<script>
    function toggleChat() {
        var chatWindow = document.getElementById("chatWindow");
        if (chatWindow.style.display === "none" || chatWindow.style.display === "") {
            chatWindow.style.display = "flex";
            document.getElementById("chatInput").focus();
        } else {
            chatWindow.style.display = "none";
        }
    }

    function handleEnter(event) {
        if (event.key === "Enter") {
            sendMessage();
        }
    }

    function sendMessage() {
        var input = document.getElementById("chatInput");
        var message = input.value.trim();
        if (message === "")
            return;

        // 1. Hiện tin nhắn của User lên màn hình
        addMessage(message, "user-message");
        input.value = ""; // Xóa ô nhập

        // 2. Hiện tin nhắn "Đang trả lời..." tạm thời
        var loadingId = "loading-" + Date.now();
        addMessage("Reyna đang suy nghĩ...", "bot-message", loadingId);

        // 3. Gửi đến Servlet (Dùng đường dẫn chuẩn xác)
        // Lưu ý: ${pageContext.request.contextPath} sẽ tự điền /TechHub
        fetch('${pageContext.request.contextPath}/ChatServlet', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded'  // Sửa lỗi: thêm "d" và đúng định dạng
            },
            body: new URLSearchParams({message: message})  // Thêm body để gửi dữ liệu
        })
                .then(response => {
                    if (!response.ok) {
                        throw new Error('Lỗi HTTP: ' + response.status);
                    }
                    return response.json();
                })
                .then(data => {
                    // Xóa tin nhắn loading
                    removeMessage(loadingId);
                    // Thêm tin nhắn bot
                    addMessage(data.reply, "bot-message");
                })
                .catch(error => {
                    removeMessage(loadingId);
                    addMessage("Xin lỗi, có lỗi xảy ra: " + error.message, "bot-message");
                });
    }

    // Hàm thêm tin nhắn (thêm vào để tránh lỗi undefined)
    function addMessage(text, className, id = null) {
        var chatBody = document.getElementById("chatBody");
        var messageDiv = document.createElement("div");
        messageDiv.className = "message " + className;
        if (id)
            messageDiv.id = id;
        messageDiv.textContent = text;
        chatBody.appendChild(messageDiv);
        chatBody.scrollTop = chatBody.scrollHeight; // Cuộn xuống cuối
    }

    // Hàm xóa tin nhắn (thêm vào để tránh lỗi undefined)
    function removeMessage(id) {
        var message = document.getElementById(id);
        if (message)
            message.remove();
    }
</script>