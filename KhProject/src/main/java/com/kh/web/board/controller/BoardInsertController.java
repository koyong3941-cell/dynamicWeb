package com.kh.web.board.controller;

import java.io.File;
import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.servlet.ServletFileUpload;

import com.kh.web.board.model.dto.AttachmentDto;
import com.kh.web.board.model.dto.BoardDto;
import com.kh.web.board.model.service.BoardService;
import com.kh.web.common.MyRenamePolicy;
import com.kh.web.member.model.dto.MemberDto;
import com.oreilly.servlet.MultipartRequest;

@WebServlet("/insert.do")
public class BoardInsertController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public BoardInsertController() {
        super();

    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// String boardTitle = request.getParameter("boardTitle");
		// System.out.println(boardTitle);
		
		// form태그로 요청 시 multipart/form-data 형식으로 요청한다면 request.getparameter로 요청 시 전달값을 뽑아낼 수 있음
		HttpSession session = request.getSession();
		MemberDto member = (MemberDto)session.getAttribute("userInfo");
		
		if(member == null) {
			session.setAttribute("message","글 쓰기는 로그인 이후 가능합니다.");
			response.sendRedirect("/kh/fail.do");
			return;
		}
		
		//요즘 일반적인 방법 : 테이블에 컬럼(ROLE) 만들기 > ADMIN / USER
		// 1) 요청이 multipart 방식으로 왔는지 확인
		if(ServletFileUpload.isMultipartContent(request)) {
			// System.out.println("요청");
			
			// 2) 파일 전송 시 필요한 세팅
			// 2-1) 파일 용량 제한 8bit > byte > kbyte > mbyte > gbyte > tbyte
			
			int maxSize = 1024 * 1024 * 10;
			
			// 2-2) 서버의 파일을 저장할 경로를 얻어내야 함
			// PageContext
			// HttpSevletRequest 요청 받은 서블릿 ~ 응답 리턴 시점(JSP)
			// HttpSession 전체 서블릿(세션주기)
			// ServletContext => getRealPath()
			// request.getsevletcontext
			ServletContext application = session.getServletContext();
			String savePath = application.getRealPath("/resources/board_upfiles");
			// 동적으로 실제 경로 확인
			// WAR 파일 배포 시 파일이 사라짐(실무에서는 쓰면 안됨)
			
			// 3. 파일 업로드
			/*
			 * MultipartRequest 객체로 변환
			 * new MultipartRequest(request, 저장경로, 용량제한, 인코딩 방식, 수정해주는 rename);
			 * 
			 * 생성자를 호출하면 자동으로 파일이 업로드
			 * 
			 * 일반적으로 파일의 경우 반드시 파일명을 변경해서 업로드
			 * 
			 * 똑같은 파일명을 방지하기 위해서 파일명에 한글, 특수문자, 공백문자 포함될 경우 서버 문제 발생
			 */
			MultipartRequest multiRequest = new MultipartRequest(request, savePath, maxSize, "UTF-8", new MyRenamePolicy());
			
			System.out.println(savePath);
			
			String boardTitle = multiRequest.getParameter("boardTitle");

			String boardContent = multiRequest.getParameter("boardContent");
		
			Long userNo = member.getUserNo();
			
			BoardDto board = new BoardDto();
			
			board.setBoardTitle(boardTitle);
			board.setBoardContent(boardContent);
			board.setUserNo(userNo);
			AttachmentDto at = null;
			//첨부 파일 있는지 없는지 판별해줌
			// System.out.println(multiRequest.getOriginalFileName("upfile"));
			
			if(multiRequest.getOriginalFileName("upfile") != null) {
				//첨부파일 존재 
				at = new AttachmentDto();
				
				at.setOriginalName(multiRequest.getOriginalFileName("upfile"));
				at.setChangeName(multiRequest.getFilesystemName("upfile"));
				at.setFilePath("/resources/board_upfiles");
				at.setBoardType("C");
				at.setFileLevel(2);
			
			}
			
			int result = new BoardService().insertBoard(board, at);
			
			if(result > 0) {
				response.sendRedirect("/kh/boards.do?page=1");
			} else {
				
				if(at != null) {
					new File(savePath + "/" + at.getChangeName() ).delete();
				}
				
				session.setAttribute("message", "게시글 작성 실패");
				response.sendRedirect("/kh/");
			}
		}	
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
