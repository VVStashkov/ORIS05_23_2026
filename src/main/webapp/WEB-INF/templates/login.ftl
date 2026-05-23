<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Вход</title>
    <link rel="stylesheet" href="/webjars/bootstrap/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-5">
    <h2>Вход</h2>
    <form method="post" action="/login">
        <div class="form-group">
            <label>Имя пользователя</label>
            <input type="text" name="username" class="form-control" required>
        </div>
        <div class="form-group">
            <label>Пароль</label>
            <input type="password" name="password" class="form-control" required>
        </div>
        <button type="submit" class="btn btn-primary">Войти</button>
        <a href="/register" class="btn btn-link">Регистрация</a>
    </form>
</div>
</body>
</html>