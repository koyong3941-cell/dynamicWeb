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

@WebServlet("/detail.do")
public class ForumsDetailController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public ForumsDetailController() {
        super();

    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		Long boardNo = Long.parseLong(request.getParameter("boardNo"));
		TarMemberDto member = (TarMemberDto)session.getAttribute("userInfo");
				
		ForumsDto forums = new ForumsService().selectDetailList(boardNo);
		
		
		
		if(forums == null) {
			response.sendRedirect("/tar/forums.bo?page=1");
			return;
		} 
		request.setAttribute("userInfo", member);
		request.setAttribute("forums", forums);
		request.getRequestDispatcher("WEB-INF/views/forums/detail-form.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
