<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Мои сообщения</title>
    <link rel="stylesheet" href="/webjars/bootstrap/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <div class="row">
        <div class="col-md-12">
            <h1>Мои сообщения</h1>
            <p>
                <a href="/chat" class="btn btn-secondary">Вернуться в чат</a>
                <a href="/logout" class="btn btn-outline-danger">Выйти</a>
            </p>
        </div>
    </div>
    <div class="row mt-3">
        <div class="col-md-12">
            <table class="table table-striped table-bordered">
                <thead class="thead-dark">
                <tr>
                    <th>Сообщение</th>
                    <th>Дата отправки</th>
                    <th>Действие</th>
                </tr>
                </thead>
                <tbody>
                <#if messages?has_content>
                    <#list messages as msg>
                        <tr>
                            <td>${msg.content}</td>
                            <td>${msg.sentAt}</td>
                            <td>
                                <form method="post" action="/chat/${msg.id}/delete" onsubmit="return confirm('Вы уверены, что хотите удалить это сообщение?');">
                                    <button type="submit" class="btn btn-danger btn-sm">Удалить</button>
                                </form>
                            </td>
                        </tr>
                    </#list>
                <#else>
                    <tr>
                        <td colspan="3" class="text-center">У вас ещё нет сообщений. Напишите что-нибудь в общем чате!</td>
                    </tr>
                </#if>
                </tbody>
            </table>
        </div>
    </div>
</div>
</body>
</html>