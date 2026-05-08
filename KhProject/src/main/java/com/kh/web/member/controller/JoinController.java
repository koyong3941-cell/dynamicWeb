package com.kh.web.member.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.web.member.model.dto.MemberDto;
import com.kh.web.member.model.service.MemberService;


@WebServlet("/join.do")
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
		String userName = request.getParameter("userName");
		String userEmail = request.getParameter("email");
		
		System.out.println("====== [입력값 체크] ======");
	    System.out.println("ID : " + userId);
	    System.out.println("NAME : " + userName);
	    System.out.println("==========================");
		// 가공
		MemberDto member = new MemberDto(userId, userPwd, userName, userEmail);
		// 요청처리 > 서비스 단으로 던짐
		int result = new MemberService().insertMember(member);
		
		// 회원가입 요청 성공 유무로 응답화면 지정
		if(result > 0){
			// 임시방편 request.getRequestDispatcher("/index.jsp").forward(request, response);
			
			//sendRedirect 방식
			// localhost:8085/kh
			response.sendRedirect("/kh");
		} else {
			request.setAttribute("message", "회원가입 실패");
			request.getRequestDispatcher("/WEB-INF/views/common/fail_page.jsp").forward(request, response);
			
			
		}
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
