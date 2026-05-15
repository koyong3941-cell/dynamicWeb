package com.kh.web.board.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.web.board.model.dto.ForumsDto;
import com.kh.web.board.model.service.ForumsService;
import com.kh.web.member.model.dto.TarMemberDto;

@WebServlet("/insertPost.do")
public class ForumsInsertController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public ForumsInsertController() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		TarMemberDto member = (TarMemberDto)session.getAttribute("userInfo");
		ForumsDto forums = new ForumsDto();
		
		
		if(member == null) {
			response.sendRedirect("/tar/forums.bo?page=1");
	    	session.setAttribute("alertMsg","실패 문구");
		} 
		
		String boardTitle = request.getParameter("boardTitle");
		String boardContent = request.getParameter("boardContent");
		Long userNo = member.getUserNo();
		
		forums.setBoardTitle(boardTitle);
		forums.setBoardContent(boardContent);
		forums.setUserNo(userNo);	
		

		int result = new ForumsService().insertForums(forums);
		
		if(result > 0) {
			response.sendRedirect("/tar/forums.bo?page=1");
	    	session.setAttribute("alertMsg","저장 실패");
	    	return;
		} else {
			response.sendRedirect("/tar/forums.bo?page=1");
	    	session.setAttribute("alertMsg","게시글 저장 완료");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
