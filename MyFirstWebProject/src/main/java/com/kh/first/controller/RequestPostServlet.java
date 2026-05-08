package com.kh.first.controller;

import java.io.IOException;
import java.util.Arrays;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class RequestGetServlet
 */
@WebServlet("/post.do")
public class RequestPostServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public RequestPostServlet() {
        super();
    }
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("POST방식도 여기서 호출");
		// 1. 값 뽑고 가공하기
		// 2. 요청처리 서비스단 호출
		// 3. 결과 값 반환(응답 화면 지정)	
		
		// post 방식의 요청일 경우 인코딩 설정이 ISO-8859방식이기 때문에 인코딩 방식을 변경해주어야 함.
		request.setCharacterEncoding("UTF-8");
		String name = request.getParameter("name");
		String gender = request.getParameter("gender");
		int age = Integer.parseInt(request.getParameter("age"));
		double height = Double.parseDouble(request.getParameter("height"));
		String city = request.getParameter("city");
		String[] foods = request.getParameterValues("food");
		
		
		
		System.out.println(name);
		System.out.println(gender);
		System.out.println(age);
		System.out.println(height);
		System.out.println(city);
		System.out.println(Arrays.toString(foods));
		
		
		
		// 2단계 요청처리
		// Service > DAO > DB
	
		// List 나 dto, vo가 잘 돌아온 것을 가정
		
		//3 단계 응답 데이터
		// 유지보수에 굉장히 취약함 > JSP(JavaServer Pages)로 응답페이지 만들기 (== JakartaServerPages로 소유권 이전 및 이름 변경됨)
		
		// 자바 기반의 서버사이드 웹 페이지 생성 기술
		/* 특징: 서버에서 실행되어 동적으로 웹 페이지를 생성할 수 있음.★
		 */
		// -----------------------------------------------------------------------
		// 응답화면(JSP)에서 필요한 데이터를 넘겨줄 것(request에 담아서)
		// attribute > 키 밸류 세트로 묶어서 값을 담을 수 있음
		// request.getAttribute("키","밸류")
		
		request.setAttribute("name", name);
		request.setAttribute("gender", gender);
		request.setAttribute("height", height);
		request.setAttribute("city", city);
		request.setAttribute("age", age);
		request.setAttribute("foods", foods);
		
		// 응답 데이터 생성 과정을 JSP에게 위임(배정)
		
		// 배정 시 필요한 객체 : RequestDispatcher
		
		// request.getRequestDispatcher();
		
		RequestDispatcher view = request.getRequestDispatcher("views/responsejsp.jsp");
		
		view.forward(request, response);
		
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
