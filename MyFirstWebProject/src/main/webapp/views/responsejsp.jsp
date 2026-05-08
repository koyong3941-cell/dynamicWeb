<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
 <%
 	// 이 구문을 스크립틀릿이라고 함.
 	// 자바 코드를 쓸 수 있음
 	
 	//현재 JSP상에서 출력해줄 값 => request의 Attribute로 set해서 전달 받음
 	
 	// request.getAttribute("name값") : Object
 	
 	String name = (String)request.getAttribute("name");
 	String gender = (String)request.getAttribute("gender");
 	String city = (String)request.getAttribute("city");
 	int age = (int)request.getAttribute("age");
 	double height = (double)request.getAttribute("age");
 	String[] foods = (String[])request.getAttribute("foods");
 %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>응답페이지</title>
</head>
<body>
	<h1>Hello JSP!</h1>
	<PRE>
	자바이지만 기존 서블렛 코드를 보이지 않게 변환한 것
	</PRE>
	<h3><%= name %>님의 정보</h3>
	이름: <%= name %>
	
	성별: 
	<% if("선택 안 함".equals(gender)){ %>
	 선택 안 함 <br>
	<% }  else if("남자".equals(gender)) {%>
		남자<br>
	<% } else{%>
		여성
	<% } %>
	
	좋아하는 음식 
	<% if(foods == null) { %>
	    안 고름
			<% } else { %>
    	<ul>
        	<% for(int i = 0; i < foods.length; i++){ %>
    	<li><%= foods[i] %></li>
    	<% } %>
        </ul>
        <% } %>
</body>
</html>