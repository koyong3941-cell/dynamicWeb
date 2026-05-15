<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>실패용 페이지</title>
<style>
	h1{
		color : red;
		font-size : 64px;
		text-align : center;
		height : 600px;
		line-height : 600px;
	}
</style>
</head>
<body>

	<jsp:include page="../include/header.jsp" />
	<h1>베리베리 중요★★★★★★★★★★★★★★★★★★★★★★★★★★★★★</h1>
	
	<h2>AJAX</h2>
	<pre>
	
	AJAX == Asynchronous JavaScript And Xml
	
	"페이지를 새로고침 하지 않고 서버와 데이터를 주고 받을 수 있음(비동기 통신)"
	
	앞에서 개발한 방식은 동기방식
	동기 방식:
	1. 사용자가 요청 보냄
	2. 서버가 요청을 받아서 전체 HTML을 응답
	3. 브라우저가 응답 받은 HTML 데이터를 처음부터 끝까지 렌더링
	
	비동기 방식 :
	1. 사용자가 요청 보냄	
	2. JavaScript 기술을 이용해 필요 데이터만 서버 전송
	3. 서버는 Json / xml 데이터만 응답
	4. JavaScript 이용해 필요한 부분만 갱신
	세미 프로젝트는 비동기 방식으로 구현해야 한다.	
	</pre>
	
	<hr>
	<h3>AJAX 장점</h3>
	
	장점 : 
	1. 사용자 경험 ▲
	2. 서버의 부하가 
	3. 네트워크 트래픽 절약
	
	단점:
	1. SEO(검색 노출)에 취약
	2. 브라우저 히스토리 관리 복잡
	3. JavaScript 의존성이 큼
	4. 보안취약점 증가(XSS)
	
	SPA(Single Page Application)
	React, Vue, Angular > JavaScript/AJAX 기반 라이브러리 및 프레임워크
	
	<h2>JSON</h2>
	<pre>
		JSON == JavaScript Obeject Notation
		사람이 읽기 쉽고 파싱하기 쉬운 텍스트 기반이라 가볍다
		*!문법이 엄격함 * 무조건 ""처리
		{
			"name" : "예찬"
		}
		
		장점: 가독성이 좋다, 데이터 자체가 가볍다, 파싱 속도 빠름, 언어 독립적, JavaScript 네이티브 지원
		단점: 주석 못 씀, 날짜 타입 없음(문자열 처리), 함수 불가능
		웹 개발의 표준 데이터 형식
		REST API의 기본 포멧 > 설정파일 XML > JSON(YAML이 인기 더 많음)
	</pre>
	<hr>
	<pre>
	
	AJAX 사용방법
	1. XMLHTTPRequest 객체 생성해서 사용하는 방법 > 해당 방법으로는 개발하지 않을 것.
	2. JQuery를 사용해 ajax 메서드 호출 방법 
	3. fetch API 활용하여 fetch 호출
	4. React 배울 때 Axios라는 라이브러리를 설치해 사용하는 방법
	
	</pre>
	<h4>jQuery를 이용한 ajax 활용</h4>
	<h5>요청을 보내고 응답 받아오기</h5>
	
	<div class="form-group">
	<div class="form-controll">
	<button class = "btn btn-sm btn-primary" onclick = "fn1();">can you help me out plz?</button>
	</div>
	</div>
	응답: <label id = "output1">아직 응답 없음</label>
	
	<script>
		function fn1(){
			
			// location.href = 'http://localhost:8085/kh/ajax.do'
			
			$.ajax({
				url : 'http://localhost:8085/kh/ajax1.do',
				type : 'get', 
				success : result => {
					console.log('성공!');
					document.querySelector('#output1').innerHTML = result;
				},
				error : result => {
					console.log('요청실패!');
					document.querySelector('#output2').innerHTML = result;
				},
				complete : () =>{
					console.log('성공실패 무조건');
				}
			});
		}
	
	</script>
	
	<hr>
	
	<h3>게시글 번호를 보내서 게시글 정보 받아오기</h3>
	
	게시글 번호:<input type = "number" id = "boardNo"/>
	
	<button onclick="infoBoard();">게시글 주세요</button>
	
	<hr>
	
	게시글 제목:<label id = "title">현재 응답 없음</label><br>
	게시글 내용:<label id = "content">현재 응답 없음</label><br>

	<script>
		function infoBoard(){
			$.ajax({
				url : 'http://localhost:8085/kh/ajax2.do',
				type : 'get',
				data : {
					boardNo : document.querySelector('#boardNo').value
				},
				success : result => {
					console.log(result);
					document.querySelector('#title').innerHTML = result.boardTitle;
					document.querySelector('#content').innerHTML = result.boardContent;
				}, 
				error : e =>{
					console.log(e);
				}
				
			})
		}
	
	</script>
	
	<h3>사진 게시판 사진 조회</h3>
	<button class=  "btn btn-lg btn-dange">사진 게시글을 조회해보자</button>
	<div id = "result" style="width= 80%; height: 300px; margin: auto;"></div>	
	<button class=  "btn btn-lg btn-dange" onclick="img();">사진 게시글을 조회</button>
	
	<script>
		function img(){
			
			$.ajax({
				url : 'http://localhost:8085/kh/ajax3.do',
				type : 'get',
				success : result => {
					console.log(result);
					
					const el = 	result.map( e => {
						`<div>
							<label>글 번호: \${e.boardNo}</label>
							<div><img src ="\${e.src}" width="120" height="70"/></div>
							<p>제목:\${e.boardTitle}</p>
						</div>
						`
						).join('');
						
						document.querySelector('#result').innerHTML = el;
					}
				});
			}
		}
	</script>
	
	
	
	
	
	
	
	
	
	<jsp:include page="../include/footer.jsp" />
	
</body>
</html>