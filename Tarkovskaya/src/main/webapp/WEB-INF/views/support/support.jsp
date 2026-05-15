<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>TAR | SUPPORT CENTER</title>
   <link rel="stylesheet" href="resources/CSS/support.css"/>
</head>
<body>

<div class="support-wrapper">
    <!-- Header -->
    <header class="support-header">
        <h1>User Support</h1>
        <div class="status-badge">SYSTEM STATUS: OPERATIONAL</div>
    </header>

    <!-- 1. HQ Notices (Tactical Briefing) -->
    <section class="notices-section">
        <h2 class="section-title">Briefing / Notices</h2>
        <div class="notice-list">
            <c:choose>
                <c:when test="${not empty noticeList}">
                    <c:forEach var="n" items="${noticeList}">
                        <div class="notice-item ${n.important eq 'Y' ? 'highlight' : ''}">
                            <span class="notice-date">${n.enrollDate}</span>
                            <span class="notice-tag">[${n.category}]</span>
                            <a href="detail.no?num=${n.noticeNo}" class="notice-link">${n.noticeTitle}</a>
                        </div>
                    </c:forEach> <%-- 닫기 태그 추가 완료 --%>
                </c:when>
                <c:otherwise>
                    <!-- 임시 데이터 -->
                    <div class="notice-item highlight">
                        <span class="notice-date">2026.05.13</span>
                        <span class="notice-tag">[URGENT]</span>
                        <a href="#" class="notice-link">Backend server stabilization maintenance notice</a>
                    </div>
                    <div class="notice-item">
                        <span class="notice-date">2026.05.10</span>
                        <span class="notice-tag">[PATCH]</span>
                        <a href="#" class="notice-link">Technical update 0.14.5.0 patch notes</a>
                    </div>
                </c:otherwise>
            </c:choose> <%-- 닫기 태그 추가 완료 --%>
        </div>
    </section>

    <!-- 2. Popular Questions -->
    <section class="knowledge-base">
        <h2 class="section-title">Help Center / Support	</h2>
        <div class="faq-container">
            <a href="#" class="faq-item">
                <span class="faq-category">UPGRADE</span>
                <span class="faq-title">How to buy an upgrade for your edition?</span>
                <span class="faq-arrow">▶</span>
            </a>
            <a href="#" class="faq-item">
                <span class="faq-category">REGION</span>
                <span class="faq-title">Region access & Geographic restrictions info</span>
                <span class="faq-arrow">▶</span>
            </a>
            <a href="#" class="faq-item">
                <span class="faq-category">DOWNLOAD</span>
                <span class="faq-title">How to download and install the game launcher?</span>
                <span class="faq-arrow">▶</span>
            </a>
            <a href="#" class="faq-item">
                <span class="faq-category">SPECS</span>
                <span class="faq-title">System requirements for Escape from Tarkov</span>
                <span class="faq-arrow">▶</span>
            </a>
        </div>
    </section>

    <!-- 3. Submit Ticket Form -->
    <section class="ticket-section">
        <h2 class="section-title">Submit a Request</h2>
        <form action="${pageContext.request.contextPath}/support/submit.do" method="post">
            <div class="input-group">
                <label>OPERATOR IDENTITY</label>
                <input type="text" name="userId" value="${userInfo.userId}" readonly placeholder="LOG IN REQUIRED">
            </div>

            <div class="input-group">
                <label>CATEGORY OF INCIDENT</label>
                <select name="category">
                    <option value="TECHNICAL">TECHNICAL ISSUES / CRASHES</option>
                    <option value="ACCOUNT">ACCOUNT SECURITY / 2FA</option>
                    <option value="PURCHASE">PURCHASE & BILLING</option>
                    <option value="REPORT">REPORT CHEATER / BUG</option>
                </select>
            </div>

            <div class="input-group">
                <label>INCIDENT DETAILS</label>
                <textarea name="message" rows="8" placeholder="DESCRIBE YOUR ISSUE IN DETAIL..."></textarea>
            </div>

            <button type="submit" class="btn-submit">Transmit Signal</button>
        </form>
        <div class="warning-footer">
            Critical error: Misuse of this terminal will result in access revocation.
        </div>
    </section>

    <a href="${pageContext.request.contextPath}/index.jsp" class="back-link">
        [ RETURN TO MAIN ]
    </a>
</div>

</body>
</html>