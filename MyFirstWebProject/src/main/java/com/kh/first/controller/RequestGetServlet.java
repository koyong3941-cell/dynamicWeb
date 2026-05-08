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
@WebServlet("/first.do") // servlet이란 == http 요청을 처리하는 Java 클래스
public class RequestGetServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public RequestGetServlet() {
        super();
    }
    

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("출력 메시지 테스트");
		/*
		 * 톰캣 실행 -> web.xml
		 * init() => service() => doGet() / doPost() => destroy() *톰캣의 생명 주기 생성 > 서비스 호출 > 로직 doGet > 파기
		 * 서블릿 컨테이너(톰캣)가 서블릿 생명주기를 관리 / 싱글톤 패턴(객체 단일 호출*필드변수 생각하면 편함) > 멀티 스레드 생성(다건 인스턴스 호출)도 톰캣이 알아서 해줌
		 * 
		 * Dynamic WebProject를 진행하는 동안 서블릿을 컨트롤러로 사용함
		 * 
		 * 1. 데이터 가공(dto?)
		 * 2. 요청처리(서비스 호출)
		 * 3. 결과값 반환(응답화면 지정)
		 * view에서 get방식으로 요청 시 doGet() 호출됨
		 * 
		 * 매개변수 2개 HttpServletRequest, HttpServletResponse
		 * HttpServletRequest: 요청 시 전달한 타입이 담김
		 * => 요청 전송 방식, 요청 url, 요청한 사용자의 정보, 사용자가 input요소에 입력한 값 등
		 * HttpServletResponse: 요청을 다하고 응답할때 
		 * 
		 * 요청 처리 스텝
		 * 1. 요청을 처리하기 위해 요청 시 전달된 값(사용자가 입력한 값)을 뽑는다.
		 * => input 요소의 name 속성 값=input요소의 value 속성 값
		 * => request의 parameter라는 속성에 담겨있음 => 여기서 뽑아내야함
		 * 
		 * 2. 뽑아낸 값을 가공해서 요청처리 (서비스 > dao > db)
		 * 
		 * 3. 처리에 따라 성공/실패 응답
		 * 
		 * request의 parameter에서 전달된 데이터 값을 뽑아내는 방법
		 * 
		 * - get메서드 호출 request.getParameter("name	속성값"): String 
		 * => 반환타입이 String / 다른 자료형으로 사용해야 할 경우 parsing을 해주어야 함
		 * 
		 * -request.getParameterValues("name속성값") : String[]
		 * => 하나의 key값으로 여러 개의 value들을 받아야할 경우 > 체크박스
		 * 
		 *  가장 먼저 해야할 일	-> 값 뽑기
		 * 
		 */
		String name = request.getParameter("name");
		String gender = request.getParameter("gender");
		// get 문제점 "셀 수 없다", null 들어갈 수 있음	
		int age = Integer.parseInt(request.getParameter("age"));
		double height = Double.parseDouble(request.getParameter("height"));
		String city = request.getParameter("city");
		
		String[] foods = request.getParameterValues("food");
		
		System.out.println(name);
		System.out.println(gender);
		System.out.println(age);
		//"" : NumberFormatException 발생
		System.out.println(city);
		System.out.println(height);
		System.out.println(Arrays.toString(foods));
		
		/* 상태코드 
		 * 200 : 통신이 잘 이루어졌다.
		 * 404 에러: 파일 또는 요청을 받아주는 서블릿 매핑 값을 찾지 못했을때 발생 => 경로 잘못 적거나 오타 발생
		 * 500 에러: 서버가 터졌을때, 자바 소스코드 상의 오류(예외발생)
		 */
		// 2단계 가공.
		// ex Person person = new person(name, gender, age, city)
		
		// 3단계 요청 처리(서비스단 호출)
		// Controller에서 Service 객체를 생성한 후 Service 단의 메소드를 호출하면서 Person 객체의 주소값을 전달한 뒤
		// Service에서는 DAO단을 호출하여 SQL문을 수행한 뒤 정수 형태의 값을 반환
		// 컨트롤러는 서비스 결과 값을 반환 받음
		// int result = new PersonServiec().savePerson(person);
		// 4단계. 결과값 반환 or 응답화면 지정
		// 순수 서블릿만 사용해서 응답 데이터 넘기기
		// 사용자에게 html+css+javascript 응답
		
		/*
		 * 요청 처리 성공
		 * XXX님은
		 * xxx살이며
		 * xxx에 삽니다
		 * 키는 xxxcm이고
		 * 성별은 x입니다. > case1. 선택하지 않음 case2:남성 case3:여성
		 * 좋아하는 음식 case 1. 없습니다.
		 * 			  case 2. 치킨, 피자 머시기~
		 */
		// 1) 응답 데이터의 형식을 지정해줘야함 > 문서형태 HTML / 인코딩 방식 UTF-8
		response.setContentType("text/html; charset=UTF-8");
		
		// 2) 출력 스트림
		// InputStream / OutputStream
		// Reader / Writer
		
		PrintWriter pw = response.getWriter();
		
		// 3) Stream을 이용해 HTML 데이터 출력
		
		pw.println("<html>");	
			pw.println("<head>");
			pw.println("<title>순수 서블릿 응답</title>");
			pw.println("<style>");
				pw.println("#name{color:orange}");
				pw.println("#age{color:orange}");
				pw.println("#city{color:orange}");
				pw.println("#height{color:blue}");
				pw.println("#gender{color:red}");
			pw.println("</style>");
			pw.println("</head>");
			pw.println("<body>");
				pw.println("<h1>요청 처리에 성공하였습니다.</h1>");
				pw.printf("<span id = 'name'>%s</span>님은 <br>", name);
				pw.printf("<span id = 'age'>%d</span>살이며 <br>", age);
				pw.printf("<span id = 'city'>%s</span>에 삽니다. <br>", city);
				pw.printf("키는 <span id = 'height'>%.1f</span>님은 <br>", height);
				pw.printf("성별은");
				if(gender == null || "아파치 헬리콥터".equals(gender)) {
					pw.println("선택을 하지 않았습니다.");
				} else if(gender.equals("남자")) {
					pw.println("<span id = 'gender'>남자</span>입니다.");
				} else {
					pw.println("<span id = 'gender'>여성</span>입니다.");
				}
				pw.print("좋아하는 음식은");
				if(foods == null) {
					pw.println("없습니다.");
				} else {
					pw.println("<ul>");
						for(int i = 0; i <foods.length ; i++) {
							pw.printf("<li>%s</li>", foods[i]);
						}
					pw.println("</ul>");
				}
				pw.println("<script>");
					pw.println("alert('test');");
				pw.println("</script>");
				
		pw.println("</body>");
		pw.println("</html>");
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
