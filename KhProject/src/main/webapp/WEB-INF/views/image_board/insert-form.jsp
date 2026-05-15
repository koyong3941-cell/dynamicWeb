<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body> 

    <jsp:include page="../include/header.jsp" />

    <div class="outer">

        <h2 align="center">사진게시글 작성하기</h2>
        <br><br>

        <form action="http://localhost:8085/kh/insert.im" 
            enctype="multipart/form-data"
            method="post" id="insert-form" style="width:800px;margin:auto;">
        
            <div class="form-group">
                <label for="usr">제목</label>
                <input type="text" class="form-control" id="usr" name="title">
            </div>

            <div class="form-group">
                <label for="comment">내용</label>
                <textarea class="form-control" name="content" rows="15" id="comment" style="resize:none;"></textarea>
            </div>

            <div class="form-group" align="center" >
                <label>대표이미지</label><br>
                <img width="300" id="title-img" height="180" src="https://kh-academy.co.kr/resources/images/main/logo.svg" alt="대표이미지">
            </div>
            <div class="form-group" align="center" style="display:inline-block">
                <label>상세이미지-1</label><br>
                <img width="250" id="sub-img1" height="180" src="https://kh-academy.co.kr/resources/images/main/logo.svg" alt="상세이미지1">
            </div>
            <div class="form-group" align="center" style="display:inline-block; margin-left:19px;">
                <label>상세이미지-2</label><br>
                <img width="250" id="sub-img2" height="180" src="https://kh-academy.co.kr/resources/images/main/logo.svg" alt="상세이미지2">
            </div>
            <div class="form-group" align="center" style="display:inline-block; margin-left:19px;">
                <label>상세이미지-3</label><br>
                <img width="250" id="sub-img3" height="180" src="https://kh-academy.co.kr/resources/images/main/logo.svg" alt="상세이미지3">
            </div>

            <div id="file-area">
                <input type="file" name="file1" id="file1" required onchange = "loadImg(this, 1)">
                <input type="file" name="file2" id="file2" onchange = "loadImg(this, 2)">
                <input type="file" name="file3" id="file3" onchange = "loadImg(this, 3)">
                <input type="file" name="file4" id="file4" onchange = "loadImg(this, 4)">
            </div>
            <script>
            
            $(fuction(){
            	$('#file-area').hide();
            	
            	$('#title-img').click(() => {
            		$('#file1').click()
            	})
            	$('#sub-img1').click(() => {
            		$('#file2').click()
            	})
            	$('#sub-img2').click(() => {
            		$('#file3').click()
            	})
            	$('#sub-img3').click(() => {
            		$('#file4').click()
            	})
            	
            }
            </script>
            
            
            <script>
            	function loadImg(e, num){
            	// e: 현재 이벤트 발생한 file 요소 객체
            	// num : 몇 번째 요소인지 확인 후 미리보기 할려고 받아옴
            	
            	console.log(e.files);
            	// files 첨부한 파일 정보
            	// fileds.length: 첨부하면 1, 취소 0
            	// 파일이 첨부될 경우 e.files[0]의 파일정보 파악 가능
            	
            	if(e.files.length==1){
            		// 선택된 파일을 읽어서 이미지를 띄울 수 있는 url 생성
            		// 필요한 객체 == FileReader
            		
            		const reader = new FileReader();
            		
            		// reader 메소드 중 파일을 읽어서 url로 만드는 메소드
            		// 파일을 읽는 순간 고유한 url이 생김, url을 미리보기 영역의 img 태그 src 속성값으로 대입할 것
            		reader.readAsDataURL(e.files[0]);
            		
            		// 파일 읽기 완료 시 이벤트 핸들러 정의
            		reader.onload = function(e){
            			console.log(e);
            			
            			const url = e.target.result;
            			
            			switch(num){
            			case 1: $('#title-img').attr('src', url); break;
            			case 2: $('#sub-img1').attr('src', url); break;
            			case 3: $('#sub-img2').attr('src', url); break;
            			case 4: $('#sub-img3').attr('src', url); break;	
            			}
            		}
            		
            	} else {
            		const url = "https://kh-academy.co.kr/resources/images/main/logo.svg";
            		switch(num){
        			case 1: $('#title-img').attr('src', url); break;
        			case 2: $('#sub-img1').attr('src', url); break;
        			case 3: $('#sub-img2').attr('src', url); break;
        			case 4: $('#sub-img3').attr('src', url); break;	
        			}
            	}
            		
            		
            		
            	}
            </script>
           
            <div align="center" style="margin-top:20px">
                <button type="submit" class="btn btn-sm btn-info">등록하기</button>
                <button type="button" class="btn btn-sm btn-secondary"
                onclick="">뒤로가기</button>
            </div>

        </form>
        
    </div>
    
	<jsp:include page="../include/footer.jsp" />

</body>
</html>