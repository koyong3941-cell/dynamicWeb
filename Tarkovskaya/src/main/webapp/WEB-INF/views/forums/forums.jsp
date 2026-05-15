<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>TAR | OPERATIONAL FORUMS</title>
    <!-- Google Fonts: Oswald 추가 -->
    <link href="https://fonts.googleapis.com/css2?family=Oswald:wght@400;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="resources/CSS/support.css"/>
    <link rel="stylesheet" href="resources/CSS/forums.css"/>
</head>
<body>
    <div id="wrap">
        <header class="support-header" style="background: rgba(0,0,0,0.8); padding: 20px 40px; border-bottom: 2px solid #3d3d3c;">
            <div id="logo" style="font-family: 'Oswald'; font-size: 28px; letter-spacing: 4px; color: #e5e5e5;">COMMUNITY FORUMS</div>
            <div id="header_3">
                <c:choose>
                    <c:when test="${ empty userInfo }">
                        <button type="button" class="btn-status" onclick="openModal('loginModal')">LOGIN REQUIRED</button>
                    </c:when>
                    <c:otherwise>
                        <span style="margin-right:15px; font-weight:bold; color:#9a8866;">[OPERATOR: ${ userInfo.userId }]</span>
                        <button type="button" class="btn-logout" 
                                onclick="location.href='${pageContext.request.contextPath}/logout.do'">LOGOUT</button>
                    </c:otherwise>
                </c:choose>
            </div>
        </header>

        <div class="support-wrapper forum-main-container">
            <h2 class="section-title">Operational Data Stream</h2>
            
            <table class="forum-table">
                <thead>
                    <tr>
                        <th width="80">SEQ</th>
                        <th>SUBJECT</th>
                        <th width="150">SOURCE</th>
                        <th width="120">TIMESTAMP</th>
                        <th width="80">LOGS</th>
                    </tr>
                </thead>
                <tbody>
                    <c:choose>
                        <c:when test="${ empty forums }">
                            <tr>
                                <td colspan="5" class="empty-msg">"NO ACTIVE DATA STREAM FOUND."</td>
                            </tr>
                        </c:when>
                        <c:otherwise>
                            <c:forEach var="f" items="${ forums }">
                                <tr onclick="location.href='detail.do?boardNo=${f.boardNo}'">
                                    <td>${ f.boardNo }</td>
                                    <td class="title-left">${ f.boardTitle }</td>
                                    <td class="writer-col">${ f.userId }</td>
                                    <td>${ f.createDate }</td>
                                    <td>${ f.count }</td>
                                </tr>
                            </c:forEach>
                        </c:otherwise>
                    </c:choose>
                </tbody>
            </table>
            
            <div class="action-footer">
                <!-- 로그인한 사용자만 포스팅 버튼 노출 -->
                <c:if test="${ !empty userInfo }">
                    <a href="insertForm.do" class="btn-write">NEW POST</a>
                </c:if>

                <!-- 페이징 영역 -->
                <div class="paging-area">
                    <c:if test="${ pi.currentPage ne 1 }">
                        <button class="p-btn" onclick="location.href='forums.bo?page=1'">≪</button>
                        <button class="p-btn" onclick="location.href='forums.bo?page=${pi.currentPage-1}'">＜</button>
                    </c:if>

                    <c:forEach var="i" begin="${ pi.startPage }" end="${ pi.endPage }">
                        <button class="p-btn ${ i eq pi.currentPage ? 'active' : '' }" 
                                onclick="location.href='forums.bo?page=${i}'">${ i }</button>
                    </c:forEach>
                    
                    <c:if test="${ pi.currentPage ne pi.maxPage }">
                        <button class="p-btn" onclick="location.href='forums.bo?page=${pi.currentPage+1}'">＞</button>
                        <button class="p-btn" onclick="location.href='forums.bo?page=${pi.maxPage}'">≫</button>
                    </c:if>
                </div>
            </div>
        </div>
    </div>
</body>
</html>