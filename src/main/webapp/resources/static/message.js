let stompClient = null;

function connect() {
    const socket = new SockJS("/ws");
    stompClient = Stomp.over(socket);
    stompClient.connect({}, function(frame) {
        console.log("Connected: " + frame);
        stompClient.subscribe("/topic/messages", function(message) {
            const msg = JSON.parse(message.body);
            appendMessage(msg.authorUsername, msg.content, msg.sentAt);
        });
    }, function(error) {
        console.error("STOMP error", error);
        setTimeout(connect, 5000);
    });
}

function appendMessage(author, content, sentAt) {
    const msgDiv = $("<div class='msg'></div>");
    msgDiv.html(
        "<span class='author'>" + escapeHtml(author) + ":</span> " +
        escapeHtml(content) + " " +
        "<span class='time'>(" + escapeHtml(sentAt) + ")</span>"
    );
    $("#messages").append(msgDiv);
    $("#messages").scrollTop($("#messages")[0].scrollHeight);
}

function escapeHtml(text) {
    if (!text) return "";
    return text.replace(/[&<>]/g, function(m) {
        if (m === '&') return '&amp;';
        if (m === '<') return '&lt;';
        if (m === '>') return '&gt;';
        return m;
    });
}

function sendMessage() {
    const content = $("#messageInput").val();
    if (content && stompClient) {
        stompClient.send("/app/send", {}, content);
        $("#messageInput").val("");
    }
}

$(function() {
    connect();
    $("#sendBtn").click(sendMessage);
    $("#messageInput").keypress(function(e) {
        if (e.which === 13) sendMessage();
    });
});