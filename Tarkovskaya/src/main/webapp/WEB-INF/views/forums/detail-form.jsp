<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>TAR | OPERATIONAL LOG DETAIL</title>
    <!-- Google Fonts: Oswald -->
    <link href="https://fonts.googleapis.com/css2?family=Oswald:wght@400;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="resources/CSS/forums.css"/> <!-- 통합 CSS 불러오기 -->
    <link rel="stylesheet" href="resources/CSS/detail.css"/>
</head>
<body>
    <div id="wrap">
        <header class="support-header" style="background: rgba(0,0,0,0.8); padding: 20px 40px; border-bottom: 2px solid #3d3d3c;">
            <div id="logo" style="font-family: 'Oswald'; font-size: 28px; letter-spacing: 4px; color: #e5e5e5;">DATA LOG DECRYPTION</div>
            <div id="header_3">
                <span style="color: #9a8866; font-family: 'Oswald';">OPERATOR: ${ userInfo.userId != null ? userInfo.userId : 'GUEST' }</span>
            </div>
        </header>

        <div class="support-wrapper detail-container">
            <h2 class="section-title">Encrypted Operational Log</h2>

            <!-- 메타 정보 바 -->
            <div class="info-bar">
                <div class="info-item"><span>CONTENT NO.</span> ${ forums.boardNo }</div>
                <div class="info-item"><span>WRITER.</span> ${ forums.userId }</div>
                <div class="info-item"><span>TIMESTAMP.</span> ${ forums.createDate }</div>
            </div>

            <!-- 제목 및 본문 -->
            <div class="detail-title">${ forums.boardTitle }</div>
            <div class="detail-content">${ forums.boardContent }</div>

            <!-- 하단 버튼 영역 -->
            <div class="detail-btns">
    <!-- 클래스명을 btn-return으로 변경 -->
    <button type="button" class="btn-return" onclick="location.href='forums.bo?page=1';">
        RETURN TO LIST
    </button>
    
    <c:if test="${ not empty userInfo and (userInfo.userNo == forums.userNo) }">
        <div class="edit-delete-group">
            <button type="button" class="btn-write" style="min-width:120px;"
                    onclick="location.href='updateForm.do?bno=${ forums.boardNo }';">MODIFY LOG</button>
            <button type="button" class="btn-cancel btn-delete" style="min-width:120px;"
                    onclick="if(confirm('Are you sure you want to terminate this data?')) location.href='deletePost.do?bno=${ forums.boardNo }';">
                TERMINATE
            </button>
        </div>
    </c:if>
</div>
        </div>
    </div>
</body>
</html>