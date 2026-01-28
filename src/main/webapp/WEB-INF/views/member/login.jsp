<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%@ page language="java" contentType="text/html; charset=UTF-8"
		pageEncoding="UTF-8"%>
	<!DOCTYPE html>

<html>
<head>
<meta charset="UTF-8">
<title>Login</title>

<style>
/* ===== 기본 리셋 ===== */
* {
	box-sizing: border-box;
	font-family: 'Noto Sans KR', sans-serif;
}

body {
	margin: 0;
	background-color: #f5f6f7;
}

/* ===== 전체 컨테이너 ===== */
.login-container {
	width: 400px;
	margin: 100px auto;
	background: #fff;
	border: 1px solid #dadada;
	padding: 40px;
}

/* ===== 로고 ===== */
.logo {
	text-align: center;
	font-size: 36px;
	font-weight: bold;
	color: #03c75a; /* 네이버 초록 */
	margin-bottom: 40px;
}

/* ===== 입력 영역 ===== */
.form-group {
	margin-bottom: 15px;
}

.form-group input {
	width: 100%;
	height: 50px;
	padding: 0 12px;
	border: 1px solid #dadada;
	font-size: 15px;
}

.form-group input:focus {
	outline: none;
	border-color: #03c75a;
}

/* ===== 로그인 버튼 ===== */
.login-btn {
	width: 100%;
	height: 52px;
	background-color: #03c75a;
	border: none;
	color: #fff;
	font-size: 18px;
	font-weight: bold;
	cursor: pointer;
}

.login-btn:hover {
	background-color: #02b150;
}

/* ===== 하단 링크 ===== */
.links {
	margin-top: 20px;
	text-align: center;
	font-size: 13px;
}

.links a {
	color: #888;
	text-decoration: none;
	margin: 0 5px;
}

.links a:hover {
	text-decoration: underline;
}

/* ===== 에러 메시지 ===== */
.error {
	color: red;
	font-size: 13px;
	text-align: center;
	margin-bottom: 10px;
}
</style>
</head>

<body>

<div class="login-container">

    <div class="logo">NAVER</div>

    <!-- 로그인 실패 메시지 -->
    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <form action="login.do" method="post">
        <div class="form-group">
            <input type="text" name="id" placeholder="아이디" required>
        </div>

        <div class="form-group">
            <input type="password" name="password" placeholder="비밀번호"
					required>
        </div>

        <button type="submit" class="login-btn">로그인</button>
    </form>

    <div class="links">
        <a href="/member/insertForm">회원가입</a> |
        <a href="#">아이디 찾기</a> |
        <a href="#">비밀번호 찾기</a>
    </div>

</div>

</body>
</html>
</body>
</html>