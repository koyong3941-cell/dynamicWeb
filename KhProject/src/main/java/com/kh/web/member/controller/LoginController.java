package com.kh.web.member.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.web.member.model.dto.MemberDto;
import com.kh.web.member.model.service.MemberService;

@WebServlet("/login.do")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public LoginController() {
        super();

    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		
		String userId = request.getParameter("userId");
		String userPwd = request.getParameter("userPwd");
		
		System.out.println("====== [입력값 체크] ======");
	    System.out.println("ID : " + userId);
	    System.out.println("==========================");

		MemberDto member = new MemberDto();
		
		member.setUserId(userId);
		member.setUserPwd(userPwd);

		MemberDto loginMember = new MemberService().login(member); // 전통적인 session 방식 로그인 규모가 작은 프로젝트에서 구현됨
		/* request: 해당 Request를 포워딩한 응답 JSP 까지만 사용 가능
		 * session : 모든 JSP와 Servlet에서 값을 꺼내서 쓸 수 있는 저장소 생명주기: 세션의 값이 지워지기 전까지(브라우저 종료 or 서버 꺼짐 or 코드변경)*/ 
		if(loginMember != null) {
			/*request.setAttribute("userInfo", loginMember);
			System.out.println("로그인 성공");
			session */
		// 세션 로그인 방식(서버 메모리에 자원 저장)
		HttpSession session = request.getSession();
		session.setAttribute("userInfo", loginMember);
		session.setAttribute("alertMsg","로그인 성공");
		response.sendRedirect("/kh");
			
		} else {
			request.setAttribute("message", "로그인에 실패했습니다.");
			request.getRequestDispatcher("/WEB-INF/views/common/fail_page.jsp").forward(request, response);
		}
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
