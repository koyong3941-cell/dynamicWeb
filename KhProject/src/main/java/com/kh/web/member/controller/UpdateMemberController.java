package com.kh.web.member.controller;

import java.io.IOException;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.web.member.model.dto.MemberDto;
import com.kh.web.member.model.service.MemberService;

/**
 * Servlet implementation class UpdateMemberController
 */
@WebServlet("/update.me")
public class UpdateMemberController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UpdateMemberController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// request.setCharacterEncoding("UTF-8");
		String userNo = request.getParameter("userNo");
		String userName = request.getParameter("userName");
		String email = request.getParameter("email");
		
		HttpSession session = request.getSession();
		
		MemberDto member = new MemberDto();
		
		Long no = ((MemberDto)request.getSession().getAttribute("userInfo")).getUserNo();
		
		//Map
		/*
		Map<String, String> map = new HashMap();
		map.put("userName", userName);
		map.put("email", email);
		map.put("userNo", String.valueOf(userNo)); */
		
		Map<String, String> map = Map.of("userName", userName, "email", email, "userNo", String.valueOf(no));
		
		//service 
		
		MemberDto result = new MemberService().updateMember(map);
		
		if (result != null) {
			session.setAttribute("userInfo", result);
			request.getRequestDispatcher("/WEB-INF/views/member/my_page.jsp").forward(request, response);
		} else {
			System.out.println("계정 수정 실패");
			request.setAttribute("message", "정보 수정 실패");
			// request.getRequestDispatcher("/WEB-INF/views/common/fail_page.jsp").forward(request, response);
			response.sendRedirect("/kh/fail.do");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
