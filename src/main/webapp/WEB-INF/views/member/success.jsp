<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원가입 완료</title>

<style>
body {
	font-family: Arial, Helvetica, sans-serif;
	background-color: #f5f6f7;
}

.container {
	width: 420px;
	margin: 100px auto;
	padding: 40px;
	background-color: #fff;
	border-radius: 8px;
	text-align: center;
	box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
}

h2 {
	color: #4a90e2;
	margin-bottom: 20px;
}

p {
	font-size: 15px;
	margin-bottom: 30px;
}

.btn {
	display: inline-block;
	padding: 10px 18px;
	background-color: #4a90e2;
	color: white;
	text-decoration: none;
	border-radius: 4px;
	font-size: 14px;
}

.btn:hover {
	background-color: #357abd;
}
</style>
</head>

<body>

	<div class="container">
		<h2>${message}🎉</h2>

		<p>
			환영합니다, <strong>${member.name}</strong> 님!<br> 이제 로그인하실 수 있습니다.
		</p>

		<a href="/member/login" class="btn">로그인 페이지로 이동</a> <a
			href="/member/memberList" class="btn">회원목록으로 이동</a>
	</div>

</body>
</html>