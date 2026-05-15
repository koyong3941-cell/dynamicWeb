<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>TAR | NEW DATA UPLOAD</title>
    <!-- Google Fonts: Oswald -->
    <link href="https://fonts.googleapis.com/css2?family=Oswald:wght@400;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="resources/CSS/forums.css"/> <!-- 기존 통합 CSS 활용 -->
    <link rel="stylesheet" href="resources/CSS/insert-form.css"/>
</head>
<body>
    <div id="wrap">
        <header class="support-header" style="background: rgba(0,0,0,0.8); padding: 20px 40px; border-bottom: 2px solid #3d3d3c;">
            <div id="logo" style="font-family: 'Oswald'; font-size: 28px; letter-spacing: 4px; color: #e5e5e5;">NEW DATA ENTRY</div>
            <div id="header_3">
                <span style="color: #9a8866; font-family: 'Oswald';">[SOURCE: ${ userInfo.userId }]</span>
            </div>
        </header>

        <div class="support-wrapper write-container">
            <h2 class="section-title">Operational Report</h2>

            <form action="insertPost.do" method="post">
                <!-- User Identification -->
                <input type="hidden" name="userNo" value="${ userInfo.userNo }">
                
                <table class="write-table">
                    <tr>
                        <th>Subject</th>
                        <td>
                            <input type="text" name="boardTitle" class="input-field" 
                                   placeholder="Enter data title..." required>
                        </td>
                    </tr>
                    <tr>
                        <th>Log Content</th>
                        <td>
                            <textarea name="boardContent" rows="15" class="textarea-field" 
                                      placeholder="Transmitting operational logs..." required></textarea>
                        </td>
                    </tr>
                </table>

                <div class="btn-group">
                    <button type="button" class="btn-cancel" onclick="history.back();">ABORT MISSION</button>
                    <button type="submit" class="btn-write" style="float:none;">SUBMIT DATA</button>
                </div>
            </form>
        </div>
    </div>
</body>
</html>