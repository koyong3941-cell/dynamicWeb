package com.kh.web.board.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.web.board.model.dto.ForumsDto;
import com.kh.web.board.model.service.ForumsService;
import com.kh.web.common.model.dto.PageInfo;


@WebServlet("/forums.bo")
public class ForumsController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public ForumsController() {
        super();

    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int listCount;
		int currentPage=1; 
		int pageLimit;
		int boardLimit;
		int maxPage;
		int startPage= 0;
		int endPage= 0;
		
		listCount = new ForumsService().selectForumsCount();
		
		System.out.println("컨트롤러 전체 게시글 수: " + listCount);
		
		String pageStr = request.getParameter("page");
		
		if (pageStr != null) { 
		    currentPage = Integer.parseInt(pageStr); 
		}
		pageLimit = 5;
		boardLimit = 5;
		
		startPage = (currentPage - 1) / pageLimit * pageLimit + 1;
		
		maxPage = (int)Math.ceil((double)listCount / boardLimit);
		
		endPage = startPage + pageLimit - 1;
		if(endPage > maxPage) {
			endPage = maxPage;
		}
		
		int offset = (currentPage - 1) * boardLimit;
		
		PageInfo pi = new PageInfo(listCount, currentPage, pageLimit, boardLimit, startPage, endPage, maxPage, offset);
			
		List<ForumsDto> forums = new ForumsService().selectForumsList(pi);
		
		request.setAttribute("pi", pi);
		request.setAttribute("forums", forums);
		
		System.out.println(forums);
		
		System.out.println("전체 게시글 수: " + listCount);

		request.getRequestDispatcher("WEB-INF/views/forums/forums.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
