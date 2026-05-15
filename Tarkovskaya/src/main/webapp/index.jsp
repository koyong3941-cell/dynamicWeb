<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome to the Arena</title>
<!-- JavaScript -->
<script src="//cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/alertify.min.js"></script>
<!-- CSS -->
<link rel="stylesheet" href="//cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/css/alertify.min.css"/>
<!-- Default theme -->
<link rel="stylesheet" href="//cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/css/themes/default.min.css"/>
<!-- Semantic UI theme -->
<link rel="stylesheet" href="//cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/css/themes/semantic.min.css"/>
<!-- Bootstrap theme -->
<link rel="stylesheet" href="//cdn.jsdelivr.net/npm/alertifyjs@1.14.0/build/css/themes/bootstrap.min.css"/>
<style>
   
  body, html {
        margin: 0;
        padding: 0;
        background-color: #000;
        width: 100%;
        height: 100%;
        overflow: hidden;
    }

#main-1 { flex: 1.5; }
#content_2 { flex: 6; display: flex; flex-direction: column; }
#main-3 { flex: 2.5; }
#background::-webkit-scrollbar { display: none; }

</style>
<link rel="stylesheet" href="resources/CSS/background.css"/>
<link rel="stylesheet" href="resources/CSS/logo.css"/>
<link rel="stylesheet" href="resources/CSS/util2.css"/>
<link rel="stylesheet" href="resources/CSS/footer.css"/>
<link rel="stylesheet" href="resources/CSS/button.css"/>
<link rel="stylesheet" href="resources/CSS/header.css"/>
<link rel="stylesheet" href="resources/CSS/login.css"/>
<link rel="stylesheet" href="resources/CSS/register.css"/>

</head>
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<body>
<c:if test = "${ not empty alertMsg }">
	<script>
		alertify.success('${ alertMsg }');

	</script>
</c:if>
    <div id="background">
        
        <!-- 첫 번째 페이지 -->
        <div id="wrap">
            <header>
                <div id="header_1"><div id="logo2"></div></div>
                <div id="header_2">
                    <a href="#">Expansions</a>
                    <a href="#">News</a>
                    <a href="http://localhost:8087/tar/support.bo">Support</a>
                    <a href="http://localhost:8087/tar/forums.bo?page=1">Forums</a>
                </div>
                <div id="header_3">
                <c:choose>
                <c:when test="${ empty userInfo }">
    	<button type="button" onclick="openModal('loginModal')">Login</button>
    	</c:when>
    <c:otherwise>
    	<button type="button" id = "btn-id" onclick="location.href='http://localhost:8087/tar/mypage.do'">${ userInfo.userId }</button>
    	<button type="button" id = "btn-logout" onclick="location.href='http://localhost:8087/tar/logout.do'">LogOut</button>
    </c:otherwise>
    </c:choose>
</div>


            </header>
            
            <main>
                <div id="main-1"></div>
                <div id="content_2">
                    <div class="main-logo-box"></div>
                </div>
                    <div id="hero">
                        <div id=""></div>
                        <div id="hero-title"></div>
                        <div id="hero-sub"></div>
                    </div>
                    <div id="lect"></div>
                <div id="main-3"></div>
            </main>
            <div class="main-btns">
                        <button class="btn-purchase">Purchase <span class="icon">✔</span></button>
                        <button type="button" class="btn-trailer" onclick="window.open('https://youtu.be/JQNT0sSCQVQ?si=3mSBbEbyQS0cpebN')">Trailer <span class="icon">▷</span></button>
                    </div>
        </div>

        <!-- 두 번째 페이지  -->
        <div class="section2">
            <video autoplay muted loop playsinline class="back-video">
        <source src="resources/image/mainvideo.mp4" type="video/mp4">
    </video>
            <div class="feature-container">
                <h2 class="section-title">BETS ARE <span style="color: #d34e4e;">MADE</span></h2>
                <div class="feature-grid">
                    <p style="font-size: 20px; color: #ccc;">Play the competitive PvPvE first-person shooter with tactical team modes.<br>
                        EFT: Arena perfectly combines the hardcore mechanics of Escape from Tarkov and fast-paced gameplay of<br> session matches.</p>
                </div>
            </div>
        </div>

    <!-- 세 번째 페이지  -->   

       <div class="section3">
            <div class="feature-container2">
                <h2 class="section-title">CUSTOM <span style="color: #d34e4e;">PRESET</span> SYSTEM</h2>
                <div class="feature-grid2">
                    <p style="font-size: 20px; color: #ccc;">You can create a unique in-game preset by customizing<br> equipment, weapons, attachments, plate carrier contents, and<br> appearance for each class..</p>
                </div>
            </div>
        </div>
    
        <!-- 네 번째 페이지  -->   

       <div class="section4">
            <div class="feature-container3">
                <h2 class="section-title">WE'VE <span style="color: #d34e4e;">REWRITTEN</span><br> THE STANDARDS</h2>
                <div class="feature-grid3">
                    <p style="font-size: 20px; color: #ccc;">1000+ models of equipment and weapons, brought as close to reality as possible.<br> Comprehensive weapon customization: infinite combinations of sights, gadgets, and accessories to create unique builds.</p>
                </div>
            </div>
            <footer>
           <div id="footer_1">
               <div id="footer_2">
                   <p id="p_2">
                       © 2015-2026 BATTLESTATE GAMES LIMITED. All rights reserved.
                   </p>
               </div>
           </div>
    </footer>
        </div>

    </div>  <!-- background 끝 -->
    

    <!-- 로그인 모달 -->
<div id="loginModal" class="modal-overlay" onclick="closeModal('loginModal', event)">
    <div class="modal-content login-box" onclick="event.stopPropagation()"> 
    <form id="enrollForm" action="${pageContext.request.contextPath}/login.do" method="post">
        <button type="button" class="modal-close" onclick="closeModal('loginModal')">×</button>
        
        <div class="login-form">
            <h2>LOG IN</h2>
            <div class="input-group">
                <input type="text" name = "userId" placeholder="EMAIL OR USERNAME" />
            </div>
            <div class="input-group">
                <input type="password" name="userPwd" placeholder="PASSWORD" />
            </div>
            <button class="btn-purchase login-submit">LOG IN</button>
            <div class="login-footer">
                <span>FORGOT YOUR PASSWORD?</span>
                <!-- 여기서 회원가입 모달을 열도록 수정 -->
                <span class="url-span" onclick="openModal('registerationModal')">SIGN UP</span>
            </div>
        </div>
        </form>
    </div>
</div>

<!-- 회원가입 모달 -->
<div id="registerationModal" class="modal-overlay" onclick="closeModal('registerationModal', event)">
    <div class="modal-content login-box" onclick="event.stopPropagation()"> 
        <form id="enrollForm" action="${pageContext.request.contextPath}/insert.me" method="post">
            <button type="button" class="modal-close" onclick="closeModal('registerationModal')">×</button>
            
            <div class="login-form">
                <h2>SIGN UP</h2>
                <div class="input-group">
                    <input type="text" name="userId" placeholder="EMAIL OR USERNAME" required />
                </div>
                <div class="input-group">
                    <input type="password" name="userPwd" id="password" placeholder="PASSWORD" required />
                </div>
                <div class="input-group">

                    <input type="password" id="password_check" placeholder="CONFIRM PASSWORD" required />

                    <span id="pwChk2" style="font-size: 12px; margin-top: 5px; color: red;"></span>
    				<span style="font-size: 12px;"></span>
                </div>
                
                <!-- 실패 메시지영역 -->
			    <div id="fail-container" style="margin-bottom: 10px; height: 20px;">
			        <c:if test="${not empty failMessage}">
			            <span style="color: #ff4d4d; font-size: 13px; font-weight: bold;">
			                ${failMessage}
			            </span>
			        </c:if>
			    </div>
                <button type="button" class="btn-purchase login-submit" onclick="enrollSubmit();">SIGN UP</button>
            </div>
        </form>
    </div>
</div>

<script>
/**
 * 1. 폼 전송 함수 (중복 전송 방지 및 유효성 검사)
 * $(function(){}) 바깥에 있어야 버튼의 onclick이 작동합니다.
 */
function enrollSubmit() {
    console.log("Submit button clicked!"); // 작동 확인용
    
    // 비밀번호 체크 실행
    if (validatePwd()) {
        const form = document.getElementById("enrollForm");
        if (form) {
            form.submit(); // 드디어 전송
        } else {
            console.error("enrollForm을 찾을 수 없습니다.");
        }
    }
}

/**
 * 2. 비밀번호 일치 검사 (단순 로직)
 */
function validatePwd() {
    const p1 = $("#password").val();
    const p2 = $("#password_check").val();

    if (p1 === "" || p2 === "") {
        alert("Please fill in all password fields.");
        return false;
    }

    if (p1 !== p2) {
        alert("Passwords do not match!");
        $("#password_check").focus();
        return false; 
    }
    return true; 
}

/**
 * 3. 모달 제어 함수들
 */
function openModal(id) {
    const modal = document.getElementById(id);
    if (modal) {
        modal.style.display = 'flex';
        // 모달 열릴 때 첫 번째 입력창에 포커스 (UX 센스)
        $(modal).find('input:first').focus();
    }
}

function closeModal(id, e) {
    const modal = document.getElementById(id);
    if (!modal) return;
    if (!e || e.target === modal || (e.currentTarget && e.currentTarget.tagName === 'BUTTON')) {
        modal.style.display = 'none';
    }
}

/**
 * 4. 페이지 로드 후 실행 (이벤트 바인딩)
 */
$(function() {
    // 실시간 비밀번호 일치 확인
    $("#password, #password_check").on("input", function() {
        const p1 = $("#password").val();      
        const p2 = $("#password_check").val(); 
        const area = $("#pwChk2");            

        if (!p1 || !p2) {
            area.text("");
            return;
        }

        if (p1 === p2) {
            area.text("Password Matched").css("color", "green");
        } else {
            area.text("Password Doesn't Match").css("color", "red");
        }
    });

    // 서버 실패 메시지 처리 (EL 문법 안전하게 처리)
    const hasError = "${not empty failMessage}";
    if(hasError === "true") {
        openModal('registerationModal');
    }
});
</script>
</body>
</html>