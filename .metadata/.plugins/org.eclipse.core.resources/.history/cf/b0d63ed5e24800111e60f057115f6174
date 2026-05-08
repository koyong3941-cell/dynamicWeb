package com.kh.first.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class RequestGetServlet
 */
@WebServlet("/dododo.do") // servlet이란 == http 요청을 처리하는 Java 클래스
public class RequestGetServlet2 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public RequestGetServlet2() {
        super();
    }
    

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String cinemaName = request.getParameter("cinemaName");
		String genre = request.getParameter("genre");
		String age = request.getParameter("age");
		int ticketPrice = Integer.parseInt(request.getParameter("ticketPrice"));
		String[] cinemaFood = request.getParameterValues("cinemaFood");
		
		System.out.println(cinemaName);
		System.out.println(genre);
		System.out.println(age);
		System.out.println(ticketPrice);
		System.out.println(Arrays.toString(cinemaFood));

		response.setContentType("text/html; charset=UTF-8");
	
		PrintWriter pw = response.getWriter();

		pw.println("<html>");	
			pw.println("<head>");
			pw.println("<title>순수 서블릿 응답</title>");
			pw.println("<style>");
				pw.println("#cinemaName{color:orange}");
				pw.println("#genre{color:orange}");
				pw.println("#age{color:purple}");
				pw.println("#ticketPrice{color:blue}");
				pw.println("#cinemaFood{color:red}");
			pw.println("</style>");
			pw.println("</head>");
			pw.println("<body>");
				pw.println("<h1>요청 처리에 성공하였습니다.</h1>");
				pw.printf("영화제목: <span id = 'cinemaName'>%s</span> <br>", cinemaName);
				pw.printf("장르: <span id = 'genre'>%s</span> <br>", genre);
				pw.printf("관람 연령: <span id = 'age'>%s</span> <br>", age);
				pw.printf("매표 가격은 <span id = 'ticketPrice'>%,d</span>입니다. <br>", ticketPrice);
				pw.print("주문하신 음식은");
				if(cinemaFood == null) {
					pw.println("없습니다.");
				} else {
					pw.println("<ul>");
						for(int i = 0; i <cinemaFood.length ; i++) {
							pw.printf("<li>%s</li>", cinemaFood[i]);
						}
					pw.println("</ul>");
				}
				pw.println("<script>");
					pw.println("alert('test');");
				pw.println("</script>");
				pw.println("<a href ='http://localhost:8088/first/'>돌아가기</a>");
		pw.println("</body>");
		pw.println("</html>");
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
