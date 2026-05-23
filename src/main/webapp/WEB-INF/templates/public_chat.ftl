<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Публичная история чата</title>
    <link rel="stylesheet" href="/webjars/bootstrap/css/bootstrap.min.css">
    <style>
        .message-list {
            margin-top: 20px;
        }
        .message-item {
            border-bottom: 1px solid #ddd;
            padding: 8px 0;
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
            <h1>Публичная история сообщений</h1>
            <p>
                <a href="/login" class="btn btn-primary">Войти в чат</a>
                <a href="/register" class="btn btn-secondary">Регистрация</a>
            </p>
        </div>
    </div>
    <div class="row message-list">
        <div class="col-md-12">
            <#if messages?has_content>
                <#list messages as msg>
                    <div class="message-item">
                        <span class="author">${msg.authorUsername}:</span>
                        <span>${msg.content}</span>
                        <span class="time">${msg.sentAt}</span>
                    </div>
                </#list>
            <#else>
                <div class="alert alert-info">Сообщений пока нет. Будьте первым!</div>
            </#if>
        </div>
    </div>
</div>
</body>
</html>