<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>JSTL</title>
</head>
<body>
<h3>test</h3>

<% request.setAttribute("abc",10); %>
<h4>JSTL core library</h4>
<p>
JSP 상에서 조건문, 반복문 등의 로직과 관련된 태그들을 제공함 
</p>

<h5>속성 추가하기(Attribute 추가)</h5>
<pre> 
활용 빈도 낮음 
	&lt; c:set var="키 값" value= "리터럴 값"
	- Scope에 새로운 Attribute를 추가할 수 있는 태그
	- Scope 속성 생략 시 pageScope에 담김

	<c:set var = "num1" value = "10"/>
	<c:set var = "num2" value = "20"/>
	<c:set var="result" value="100" scope="request"/>
	
	set태그로 선언한 Attribute는 el구문을 이용해 출력
		
	num1: ${ num1 }<br>
	num2: ${ num2 }<br>
	result 의 값 : ${ result }


활용빈도 중간
* 속성 삭제(&lt;c:remove var ="제거 속성" scope="스코프영역")
	스코프 영역에서 속성을 제거하는 태그
	스코프 속성을 작성하지 않으면 해당 Attribute를 모두 제거
	
	<c:remove var ="result" scope ="request"/>	

 
 활용빈도 낮지만 살다가 필요함
 * 출력(&lt;c:out value = "출력할 값" default="기본값" escapeXml="t/f"/)
 num1:<c:out value="${num1}"/> 
  requestScope result: ${ requestScope.result }<br>
 out태그: <c:out value="${requestScope.result}" default = "존재하지 않음" />
 </pre>
 <h3> 조건문 </h3>
  <pre>
 활용빈도 높음
 &lt;c:if test="조건식">조건식이 true일 경우 출력할 내용
 &lt;/c:if>
 
 <c:if test="${ num1 lt num2 }">
 <strong>num1이 num2보다 작습니다.</strong>
 </c:if>
 </pre>
 <h3>choose, when, otherwise</h3>
 <pre>
 	활용빈도 : 매우 높음
 	&lt;c:choose>
 		&lt;c:when test = "조건1">
 			출력내용1
 		&lt;/c:when>
 		&lt;c:when test = "조건2	">
 			출력내용2
 		&lt;/c:when>
 		&lt;c:otherwise>
 			출력내용3
 		&lt;/c:otherwise>
 	&lt;/c:choose>
 
 </pre>
 <c:set var = "point" value = "400"/>
 회원포인트가 400일 경우 회원 등급 :
 <c:choose>
 	<c:when test = "${ point le 100 }">
 	일반회원
 	</c:when>
 	<c:when test = "${ point le 300 }">
 	우수회원
 	</c:when>
 	<c:otherwise>
 	완전체회원
 	</c:otherwise>
 </c:choose>

<h3>반복문</h3>
<pre>
활용빈도 : 매우 높음

for loop문
&lt;c:forEach var ="속성명" begin="초기값" end="끝값" step = "증가치">

향상된 for문
&lt;c:forEach var ="속성명" items="순차적으로 접근할 배열" / 컬렉션 varStatus="상태값">
반복시킬내용
&lt;/c:forEach>

var로 선언된 제어변수의 경우 반드시 el 구문으로 접근해야한다.
</pre>

<c:forEach var = "i" begin = "0" end="9">
${ i }		
</c:forEach>

<c:forEach var = "i" begin = "0" end="5">
<h${ i }>제목 크기 별 for로 크기 조절</h${ i }>		
</c:forEach>

<table border = "1">
<thead>
<tr>
<th>순번</th>
<th>이름</th>
<th>나이</th>
<th>주소</th>
</tr>
</thead>
<tbody>
	<c:choose>	
		<c:when test = "${ empty persons }">
		<tr>
		<th colspan = "4">조회결과가 없습니다.</th>
		<tr>
		</c:when>
		<c:otherwise>
			<c:forEach var = "p" items="${ persons }" varStatus ="s" >
			<tr>
			<td>${s.count}</td>
			<td>${p.name}</td>
			<td>${p.age}</td>
			<td>${p.address}</td>
			</tr>
			</c:forEach> 
		</c:otherwise>
	</c:choose>
	<tfoot>
		<tr>
			<th colspan="3">총 합</th>
			<th>${ person.size() } 명</th>
		</tr>
	</tfoot>
</tbody>
</table>

<h5>forTokens</h5>
사용빈도: 간혹가다

<c:set var="device" value="컴퓨터,핸드폰,TV/에어컨.냉장고-세탁기"/>
<ul>
<c:forTokens var ="d" items="${device}" delims=",/.">
<li> ${ d } </li>
</c:forTokens>
</ul>


</body>
</html>