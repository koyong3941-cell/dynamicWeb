package com.kh.web.member.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.web.member.model.dto.MemberDto;

/**
 * Servlet implementation class MyPageController
 */
@WebServlet("/mypage.do")
public class MyPageController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
 
    public MyPageController() {
        super();

    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		MemberDto member = (MemberDto)session.getAttribute("userInfo");
		// 가장 좋은 방법은 DB에서 조회된 내용을 다시 담아주는 방법: 항상 최신 데이터로 응답해주어야 함
		
		if(member != null) {
			request.getRequestDispatcher("/WEB-INF/views/member/my_page.jsp").forward(request, response);
		} else {
			request.setAttribute("message", "잘못된 요청 입니다.");
			System.out.println("잘못된 요청 확인");
			request.getRequestDispatcher("/WEB-INF/views/member/fail_page.jsp").forward(request, response);
		}
		
		
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doGet(request, response);
	}

}
