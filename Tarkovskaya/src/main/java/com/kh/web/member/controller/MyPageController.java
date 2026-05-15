package com.kh.web.member.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.web.member.model.dto.GoodsDto;
import com.kh.web.member.model.dto.TarMemberDto;
import com.kh.web.member.model.service.MemberService;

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
		//  세션의 userNo를 바탕으로 user own 테이블에서 굿즈 테이블 조인하여 상품 뽑고 상품에 맞는 이미지 + 상품 이름을 뿌려야함
		// 보내줘야 할 것은  userNo
		HttpSession session = request.getSession();
		
		TarMemberDto loginMember = (TarMemberDto)session.getAttribute("userInfo");
		
		Long userNo = loginMember.getUserNo();
		

		GoodsDto memberGoods = new MemberService().selectMemberGoods(userNo);
		
		// request.setAttribute("userInfo", loginMember);
		request.setAttribute("memberGoods", memberGoods);
		request.getRequestDispatcher("WEB-INF/views/mypage/mypage.jsp").forward(request, response);
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
