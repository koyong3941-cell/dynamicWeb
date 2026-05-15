package com.kh.web.board.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.web.board.model.dto.BoardDto;
import com.kh.web.board.model.service.BoardService;
import com.kh.web.common.model.dto.PageInfo;

@WebServlet("/boards.do")
public class BoardListController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public BoardListController() {
        super();
    }
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 현재 게시판의 총 게시글 개수 int listCount;
		int listCount;
		int currentPage=1; 
		int pageLimit;
		int boardLimit;
		int maxPage;
		int startPage= 0;
		int endPage= 0;
		// , 현재 사용자가 요청한 페이지 int currentPage; 
		// , 페이지 하단에 버튼 몇개 보여줄지 int pageLimit; >5개 
		// , 한 페이지에 보여줄 게시글의 최대 개수 int boardLimit > 3개
		// , 마지막 페이지 int pageMax;
		// , int startPage;
		// , int endPage;
			
		listCount= new BoardService().selectBoardCount();
		String pageStr = request.getParameter("page");
		
		if (pageStr != null) { // 값이 있을 때만!
		    currentPage = Integer.parseInt(pageStr); // 숫자로 변환
		}
		
		pageLimit = 5;
		boardLimit = 3;
		
		startPage = (currentPage - 1) / pageLimit * pageLimit + 1;
		
		maxPage = (int)Math.ceil((double)listCount / boardLimit);
		
		endPage = startPage + pageLimit - 1;
		if(endPage > maxPage) {
			endPage = maxPage;
		}
		
		int offset = (currentPage - 1) * boardLimit;
		
		PageInfo pi = new PageInfo(listCount, currentPage, pageLimit, boardLimit, startPage, endPage, maxPage, offset);
			
		List<BoardDto> boards = new BoardService().selectBoardList(pi);
		
		request.setAttribute("pi", pi);
		request.setAttribute("boards", boards);
		
		System.out.println(boards);
		
		request.getRequestDispatcher("WEB-INF/views/board/board.jsp").forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
