package com.kh.web.member.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/logout.do")
public class LogOutController extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public LogOutController() {
        super();
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	// 로그인 > 인증에 성공한 사용자 정보를 서버 측에 저장
	// 로그아웃 > 인증에 성공한 사용자 정보를 서버 측에서 제거
		HttpSession session = request.getSession();
		session.removeAttribute("userInfo"); // 세션 객체는 유지됨 (메모리 점유)	
		// session.invalidate(); // 즉시 메모리 해제 (자원 효율적)
		session.setAttribute("alertMsg","로그아웃 성공");
		response.sendRedirect("/kh");
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
