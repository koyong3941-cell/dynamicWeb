package com.kh.web.member.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.web.member.model.dto.TarMemberDto;
import com.kh.web.member.model.service.MemberService;


@WebServlet("/insert.me")
public class JoinController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public JoinController() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// post 인코딩 설정
		request.setCharacterEncoding("UTF-8");
		// request 객체로부터 값 요청
		String userId = request.getParameter("userId");
		String userPwd = request.getParameter("userPwd");
		// 가공
		TarMemberDto member = new TarMemberDto(userId, userPwd);
		// 요청처리 > 서비스 단으로 던짐
		int result = new MemberService().insertMember(member);
		
		// 회원가입 요청 성공 유무로 응답화면 지정
		if(result > 0) {
			response.sendRedirect("/tar");
		} else {
			request.setAttribute("failMessage", "Please check your information and try again.");
			request.getRequestDispatcher("index.jsp").forward(request, response);
		} 
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doGet(request, response);
	}

}
