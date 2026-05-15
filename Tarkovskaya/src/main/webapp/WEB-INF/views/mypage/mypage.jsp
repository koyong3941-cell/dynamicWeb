<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>TAR | MY PROFILE</title>
    <link rel="stylesheet" href="resources/CSS/support.css"/>
    <link rel="stylesheet" href="resources/CSS/mypage.css"/>
</head>
<body>

<div class="support-wrapper mypage-wrapper">
    <!-- Header -->
    <header class="support-header">
        <h1>Operator Profile</h1>
        <div class="status-badge">LEVEL: ACTIVE DUTY</div>
    </header>

    <!-- Info Section -->
    <section class="info-section">
        <h2 class="section-title">Identity Records</h2>
        <div class="info-container">
            <div class="input-group">
                <label>OPERATOR ID</label>
                <input type="text" value="${ sessionScope.userInfo.userId }" readonly>
            </div>

            <div class="input-group">
                <label>ACCESS PASSWORD</label>
                <input type="password" value="${ sessionScope.userInfo.userPwd }" readonly>
                <div class="warning-footer" style="text-align: left; margin-top: 5px;">
                    * Encrypted for security purposes.
                </div>
            </div>
        </div>
    </section>

    <!-- Inventory / Goods Section -->
    <section class="inventory-section">
        <h2 class="section-title">Equipped Edition</h2>
        <div class="image-area">
            <c:choose>
                <c:when test="${ not empty memberGoods }">
                    <div class="goods-header">
                        <h3>${ memberGoods.goodsTitle }</h3>
                    </div>
                    <img src="${pageContext.request.contextPath}/resources/image/goods_no${ memberGoods.goodsNo }.jpg" 
                         alt="Edition Image" class="status-img">
                </c:when>
                
                <c:otherwise>
                    <div class="empty-inventory">
                        <h3>"Your Edition inventory is currently empty."</h3>
                        <img src="${pageContext.request.contextPath}/resources/image/purchase.jpg" 
                             alt="Purchase Required" class="status-img">
                        
                        <div class="btn-area">
                            <button type="button" class="btn-submit" 
                                    onclick="location.href='${pageContext.request.contextPath}/store.do'">
                                Obtain New Edition (Store)
                            </button>
                        </div>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </section>

    <!-- Footer Action -->
    <div style="margin-top: 50px; text-align: center;">
        <a href="${pageContext.request.contextPath}" class="back-link">[ RETURN TO HQ ]</a>
    </div>
</div>

</body>
</html>