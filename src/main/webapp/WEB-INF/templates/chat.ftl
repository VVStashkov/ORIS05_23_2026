<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Чат</title>
    <link rel="stylesheet" href="/webjars/bootstrap/css/bootstrap.min.css">
    <script src="/webjars/jquery/jquery.min.js"></script>
    <script src="/webjars/sockjs-client/sockjs.min.js"></script>
    <script src="/webjars/stomp-websocket/stomp.min.js"></script>
    <script src="/resources/static/message.js"></script>
    <style>
        #messages {
            height: 400px;
            overflow-y: auto;
            border: 1px solid #ccc;
            padding: 10px;
            margin-bottom: 10px;
            background: #f9f9f9;
        }
        .msg {
            border-bottom: 1px solid #eee;
            padding: 5px;
        }
        .author {
            font-weight: bold;
            color: #2c3e50;
        }
        .time {
            font-size: 0.75rem;
            color: #7f8c8d;
            margin-left: 10px;
        }
    </style>
</head>
<body>
<div class="container mt-4">
    <div class="row">
        <div class="col-md-12">
            <h1>Общий чат</h1>
            <p>Вы вошли как <strong>${currentUser.username}</strong>
                | <a href="/logout">Выйти</a>
                | <a href="/chat/my">Мои сообщения</a>
            </p>
        </div>
    </div>
    <div class="row">
        <div class="col-md-12">
            <div id="messages">
                <#if messages?has_content>
                    <#list messages as msg>
                        <div class="msg">
                            <span class="author">${msg.authorUsername}:</span>
                            <span>${msg.content}</span>
                            <span class="time">(${msg.sentAt})</span>
                        </div>
                    </#list>
                <#else>
                    <div class="alert alert-info">Сообщений пока нет</div>
                </#if>
            </div>
        </div>
    </div>
    <div class="row mt-2">
        <div class="col-md-10">
            <input type="text" id="messageInput" class="form-control" placeholder="Ваше сообщение...">
        </div>
        <div class="col-md-2">
            <button id="sendBtn" class="btn btn-primary w-100">Отправить</button>
        </div>
    </div>
</div>

<script>
    const currentUser = "${currentUser.username?js_string}";
</script>
</body>
</html>