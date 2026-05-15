package com.kh.web.board.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.web.board.model.dto.ImageResponse;
import com.kh.web.board.model.service.BoardService;

/**
 * Servlet implementation class ImageDetailController
 */
@WebServlet("/detail.im")
public class ImageDetailController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ImageDetailController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Long num = Long.parseLong(request.getParameter("boardNo"));
		HttpSession session = request.getSession();
		ImageResponse ir = new BoardService().selectImageDetail(num);	
		
		if(ir!=null) {
			session.setAttribute("alertMsg","조회글을 봐라");
			request.setAttribute("board", ir);
			request.getRequestDispatcher("/WEB-INF/views/image_board/detail.jsp").forward(request, response);	
		}
			session.setAttribute("message", ir);
			response.sendRedirect(request.getContextPath() + "/fail.do");
	}
		
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
