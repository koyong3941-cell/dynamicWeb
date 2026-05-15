package com.kh.web.board.model.service;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import com.kh.web.ajax.model.dto.ReplyDto;
import com.kh.web.board.model.dao.BoardDao;
import com.kh.web.board.model.dto.AttachmentDto;
import com.kh.web.board.model.dto.BoardDto;
import com.kh.web.board.model.dto.BoardResponse;
import com.kh.web.board.model.dto.ImageResponse;
import com.kh.web.common.Template;
import com.kh.web.common.model.dto.PageInfo;

public class BoardService {
	private BoardDao bd = new BoardDao();
	
	public int selectBoardCount() {
		SqlSession session = Template.getSqlSession();
		int listCount = bd.selectBoardCount(session);
		
		session.close();
		
		return listCount;
	}
	
	public List<BoardDto> selectBoardList(PageInfo pi) {
		SqlSession session = Template.getSqlSession();
		List<BoardDto> boards = bd.selectBoardList(session, pi);
		return boards;
	}
	
	public int insertBoard(BoardDto board, AttachmentDto at) {
		SqlSession session = Template.getSqlSession();
		
		// insert 2회
		int result = bd.insertBoard(session, board);
		// AttachMent 테이블에 한 번 > 첨부파일 존재 시
		int atResult = 1;
		
		String newTitle = board.getBoardTitle().replace("<","&lt;");
		board.setBoardTitle(newTitle);	
		
		if(at != null) {
			at.setRefBno(board.getBoardNo());
			atResult = bd.insertAttachMent(session, at);
		} //트랜잭션 처리
		
		if(result * atResult > 0) {
			session.commit();
		} else {
			session.rollback();
		} session.close();
		
		return (result*atResult);
	}
	
	public BoardResponse selectBoard(Long boardNo) {
		SqlSession session = Template.getSqlSession();
		BoardResponse br = null;
		
		int result = bd.increaseCount(session, boardNo);
		// 총 DB에 세 번 가야함
		//1. UPDATE해야함 게시글 클릭 시 조회 수 Count 튜플의 값을 1 올려줘야 함 > 그 후 Commit
		//2. SELECT BOARD > 실패 시 리턴	
		//3. SELECT ATTACHMENT
		if(result > 0) {
			session.commit();
			BoardDto board = bd.selectBoard(session, boardNo);
			AttachmentDto attachment = bd.selectAttachment(session, boardNo);
			br = new BoardResponse();
			br.setBoard(board);
			br.setAttachment(attachment);
			
		} session.close();
	
		
		return br;
	}
	
	public int deleteBoard(BoardDto board) {
		SqlSession session = Template.getSqlSession();
		// 삭제 요청을 보낸 사용자가 board의 작성자랑 다른가 > userNo가 board의 userNo과 동일해야함
		// 1. board한 행 STATUS를 Y로 UPDATE해야겠구나

		
		BoardDto boardResult = bd.selectBoard(session, board.getBoardNo());
		
		if(boardResult.getUserNo().longValue() != board.getUserNo()) {
			return 0;
		}
		int result = bd.deleteBoard(session, board);
		AttachmentDto at = bd.selectAttachment(session, board.getBoardNo());

		if(at != null) {
			result *= bd.deleteAttachment(session, board.getBoardNo());
		}
		if (result > 0) {
			session.commit();
		} else {
			session.rollback();
		}	session.close();
		return result;
	}	
	
	public int updateBoard(BoardDto board, AttachmentDto at) {
		SqlSession session = Template.getSqlSession();
		
		// db 조회 3회
		//1. 보드 업데이트 2. 보드 at 업데이트 3. at 인서트
		int result = bd.updateBoard(session, board);
		
		
		// at 있을 때 없을 때의 케이스에 대해 분기 처리가 필요하다
		
		if(at != null) {
			if(at.getFileNo() != null) {
				result *= bd.updateAttachment(session, at);
			} else {
				result *= bd.insertAttachMent(session, at);
			}
		}
		
		if(result > 0) {
			session.commit();
		} else {
			session.rollback();
		} session.close();
		return result;
	}
	
	public int insertImage(BoardDto board, List<AttachmentDto> files) {
		SqlSession session = Template.getSqlSession();
		int result = bd.insertImage(session, board);
		//1.보드 전달
		try {
		
		//2.어태치먼트 전달
		if(result > 0) {
			for(AttachmentDto file : files){
				file.setRefBno(board.getBoardNo());
				result = bd.insertAttachMent(session, file);
				
				if(result == 0) {
					new RuntimeException();
				}
			}
			session.commit();
		}
			} catch (Exception e) {
		        // 중간에 에러 나면 롤백
		        session.rollback();
		        result = 0;
		        e.printStackTrace(); // 에러 로그 확인용
		    } finally {
		        session.close();
		    }

		    return result;
		}
	
	public List<BoardDto> selectImageList(){
		SqlSession session = Template.getSqlSession();
		
		List<BoardDto> list = bd.selectImageList(session);
		
		session.close();
		
		return list;
	}
	
	public ImageResponse selectImageDetail(Long boardNo){
		// web image 보드 테이블(no.. title 등) 가지고 가야함,
		SqlSession session = Template.getSqlSession();
		
		ImageResponse ir = bd.selectImageDetail(session, boardNo);
		
		session.close();
		
		return ir;
		
	}
	
	public int insertReply(ReplyDto reply) {
		SqlSession session = Template.getSqlSession();
		int result = bd.insertReply(session, reply);
		if(result >0) {
			session.commit();
		} else {
			session.rollback();
		} return result;
	}
	
	public List<ReplyDto> selectReply(Long boardNo) {
		SqlSession session = Template.getSqlSession();
		List<ReplyDto> reply = bd.selectReply(session, boardNo);
		
		session.close();
		
		return reply;
	}
	
	
}
