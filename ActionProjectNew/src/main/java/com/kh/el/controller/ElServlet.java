package com.kh.el.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.el.model.dto.Person;

@WebServlet("/el.do")
public class ElServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public ElServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 만약 서블릿에서 응답할 데이터가 있다면
		// JSP로 포워딩 할 때 request.setAttribute(네임, 밸류);
		// request > Servlet 객체 / Scope 객체
		// Applicaation / *중요 session / *중요 request / page
		
		/* 1. Applicaation Scope: ServletContext
		 * 한 어플리케이션	당 딱 한 개 존재하는 객체
		 * 이 영역에 데이터를 담으면 애플리케이션 전역에서 사용 가능.
		 * 
		 * 2. Session Scope : HttpSession
		 * 하나의 브라우저 당 한 개 존재하는 객체
		 * JSP/Servlet 단에서 사용 가능 브라우저가 닫히기 전까지 사용가능
		 * 
		 * 3. request scope : HttpServletRequest
		 * 요청 시 응답 시 매번 생성되는 객체
		 * 이 영역에서 데이터를 담으면 해당 request를 포워딩 받는 응답 JSP에서만 사용 가능(1회성)
		 * 
		 * 4. page scope : PageContext
		 * JSP 페이지에서만 사용가능 
		 * 
		 * 4총사 -> 속성 추가시 setAttribute 얻을 시 getAttribute 삭제 시 removeAttribute
		 */
		// 컨트롤러가 뷰에게 리턴해주는 값은 DTO(VO) 한 개, List<DTO>, int, String > 여기서 크게 벗어나지 않음
		
		request.setAttribute("classroom", "501강의장");
		
		request.setAttribute("student", new Person("홍길동", 15, "한양"));	
		
		//session scope
		HttpSession session = request.getSession();
		session.setAttribute("academy", "아카데미");
		session.setAttribute("lecture", new Person("고길동", 50, "마포"));
		
		// 동일한 Key
		request.setAttribute("key", "request Scope");
		session.setAttribute("key", "session Scope");
		
		
		// 숫자
		request.setAttribute("small", 3);
		request.setAttribute("big", 10);
		// 문자열
		request.setAttribute("strOne", 10);
		request.setAttribute("strtwo", new String("howdy"));
		// 객체
		request.setAttribute("obj", new Person("콩쥐", 20, "콩쥐네"));

		// 응답 뷰 > 포워딩
		request.getRequestDispatcher("/WEB-INF/views/01_el.jsp").forward(request, response);
		
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
