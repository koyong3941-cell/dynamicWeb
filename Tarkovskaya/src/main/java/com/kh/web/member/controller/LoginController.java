package com.kh.web.member.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.web.member.model.dto.TarMemberDto;
import com.kh.web.member.model.service.MemberService;

@WebServlet("/login.do")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
 
    public LoginController() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		String userId = request.getParameter("userId");
		String userPwd = request.getParameter("userPwd");
		
		System.out.println("====== [입력값 체크] ======");
	    System.out.println("ID : " + userId);
	    System.out.println("==========================");
	    
	    TarMemberDto member = new TarMemberDto();
	    
	    member.setUserId(userId);
	    member.setUserPwd(userPwd);
	    
	    TarMemberDto loginMember = new MemberService().loginMember(member);
	    
	    if(loginMember != null) {

	    session.setAttribute("userInfo", loginMember);
	    response.sendRedirect("/tar/");
	    }
	    else {
	    	response.sendRedirect("/tar/");
	    	session.setAttribute("alertMsg","로그인 성공");
	    }
	   
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
