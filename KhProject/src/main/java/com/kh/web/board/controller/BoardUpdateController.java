package com.kh.web.board.controller;

import java.io.IOException;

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


@WebServlet("/update.bo")
public class BoardUpdateController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
 
    public BoardUpdateController() {
        super();

    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		if(ServletFileUpload.isMultipartContent(request)) {
			
			// 1. 파일 용량 제한
			int maxSize = 1024 * 1024 * 10;
			// 2. 파일 경로 지정
			String savePath = request.getServletContext().getRealPath("/resources/board_upfiles");
			// multiPart 객체 지정
			
			MultipartRequest multiRequest 
				= new MultipartRequest(request, savePath, maxSize, "UTF-8", new MyRenamePolicy());
			
			// case 1.첨부 파일 없 > BOARD UPDATE AT X
			// 기존 첨부파일 O, 새 첨부파일  BOARD UPDATE AT UPDATE
			// 기존 첨부파일 X , 새 첨부파일이 생김 BOARD UPDATE O AT INSERT
			
			String boardTitle = multiRequest.getParameter("boardTitle");
			String boardContent = multiRequest.getParameter("boardContent");
			Long boardNo = Long.parseLong(multiRequest.getParameter("boardNo"));
			Long userNo = ((MemberDto)request.getSession().getAttribute("userInfo")).getUserNo();
			BoardDto board = new BoardDto();
			board.setBoardNo(boardNo);
			board.setBoardTitle(boardTitle);
			board.setBoardContent(boardContent);
			board.setUserNo(userNo);
			
			AttachmentDto at =null;
			
			if(multiRequest.getOriginalFileName("reUpfile") != null) {
				at = new AttachmentDto();
				at.setOriginalName(multiRequest.getOriginalFileName("reUpfile"));
				at.setChangeName(multiRequest.getFilesystemName("reUpfile"));
				at.setFilePath("/resources/board_upfiles");
				at.setFileLevel(2);
				at.setBoardType("C");
				
				
				
				// INSERT Or UPDATE
				// Insert = 어떤 게시글(보드 REF_BNO)
				// update = 어떤 게시글(FILE_NO)
				if(multiRequest.getParameter("fileNo") != null) {
					at.setFileNo(Long.parseLong(multiRequest.getParameter("fileNo")));
				} else {
					at.setRefBno(boardNo);
				}
			}	
			
			int result = new BoardService().updateBoard(board, at);
			HttpSession session = request.getSession();
			String key = "";
			String value = "";
			String path = "";
			if(result > 0) {
				// http://localhost:8085/kh/detail.bo?boardNo=boardNo
				// key = "alertMsg";
				// value = "게시글 수정성공";
				session.setAttribute("alertMsg", "수정성공");
				response.sendRedirect(request.getContextPath()+ "/detail.bo?boardNo=" +boardNo);
			} else {
				session.setAttribute("message", "게시글 수정 실패");
				response.sendRedirect(request.getContextPath()+ "/fail.do");
			}
		}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		doGet(request, response);
	}

}
