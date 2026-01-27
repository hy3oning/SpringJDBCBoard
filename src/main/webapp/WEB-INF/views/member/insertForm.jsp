<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원가입</title>

<style>
body {
	font-family: Arial, Helvetica, sans-serif;
	background-color: #f5f6f7;
}

.container {
	width: 420px;
	margin: 60px auto;
	padding: 30px;
	background-color: #fff;
	border-radius: 8px;
	box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
}

h2 {
	text-align: center;
	margin-bottom: 25px;
}

.form-group {
	margin-bottom: 15px;
}

label {
	display: block;
	font-weight: bold;
	margin-bottom: 5px;
}

input {
	width: 100%;
	padding: 10px;
	box-sizing: border-box;
	border: 1px solid #ccc;
	border-radius: 4px;
}

input:focus {
	outline: none;
	border-color: #4a90e2;
}

.btn {
	width: 100%;
	padding: 12px;
	background-color: #4a90e2;
	color: white;
	border: none;
	border-radius: 4px;
	font-size: 16px;
	cursor: pointer;
}

.btn:hover {
	background-color: #357abd;
}
</style>
</head>

<body>

	<div class="container">
		<h2>회원가입</h2>

		<form action="/member/insert" method="post">

			<div class="form-group">
				<label for="id">아이디</label> <input type="text" id="id" name="id"
					required>
			</div>

			<div class="form-group">
				<label for="password">비밀번호</label> <input type="password"
					id="password" name="password" required>
			</div>

			<div class="form-group">
				<label for="name">이름</label> <input type="text" id="name"
					name="name" required>
			</div>

			<div class="form-group">
				<label for="birth">생년월일</label> <input type="date" id="birth"
					name="birth">
			</div>

			<div class="form-group">
				<label for="phone">전화번호</label> <input type="text" id="phone"
					name="phone" placeholder="010-0000-0000">
			</div>

			<div class="form-group">
				<label for="email">이메일</label> <input type="email" id="email"
					name="email">
			</div>

			<div class="form-group">
				<label for="address">주소</label> <input type="text" id="address"
					name="address">
			</div>

			<button type="submit" class="btn">가입하기</button>

		</form>
	</div>

</body>
</html>