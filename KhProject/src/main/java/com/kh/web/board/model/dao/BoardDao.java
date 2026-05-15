	package com.kh.web.board.model.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import com.kh.web.ajax.model.dto.ReplyDto;
import com.kh.web.board.model.dto.AttachmentDto;
import com.kh.web.board.model.dto.BoardDto;
import com.kh.web.board.model.dto.ImageResponse;
import com.kh.web.common.Template;
import com.kh.web.common.model.dto.PageInfo;

public class BoardDao {
	
	public int selectBoardCount(SqlSession session) {
		return session.selectOne("board-mapper.selectBoardCount");

	}
	
	public List<BoardDto> selectBoardList(SqlSession session, PageInfo pi){
		return session.selectList("board-mapper.selectBoardList", pi);
	}
	
	public int insertBoard(SqlSession session, BoardDto board) {
		return session.insert("board-mapper.insertBoard", board);

	}
	
	public int insertAttachMent(SqlSession session, AttachmentDto at) {
		return session.insert("board-mapper.insertAttachMent", at);
	}
	
	public int increaseCount(SqlSession session, Long BoardNo) {
		return session.update("board-mapper.increaseCount", BoardNo);
	}
	
	public BoardDto selectBoard(SqlSession session, Long BoardNo) {
		return session.selectOne("board-mapper.selectBoard", BoardNo);
	}
	
	public AttachmentDto selectAttachment(SqlSession session, Long BoardNo) {
		return session.selectOne("board-mapper.selectAttachment", BoardNo);
	}
	
	public int deleteBoard(SqlSession session, BoardDto board) {
		return session.update("board-mapper.deleteBoard", board);
	}
	
	public int deleteAttachment(SqlSession session, Long BoardNo) {
		return session.delete("board-mapper.deleteAttachment", BoardNo);
	}
	
	public int updateBoard(SqlSession session, BoardDto board) {
		return session.update("board-mapper.updateBoard", board);
	}
	
	public int updateAttachment(SqlSession session, AttachmentDto at) {
		return session.update("board-mapper.updateAttachment", at);
	}
	
	public int insertImage(SqlSession session, BoardDto board) {
		return session.insert("board-mapper.insertImage", board);
	}
	
	public List<BoardDto> selectImageList(SqlSession session){
		return session.selectList("board-mapper.selectImageList");
	}
	
	public ImageResponse selectImageDetail(SqlSession session, Long boardNo) {
		return session.selectOne("board-mapper.selectImageDetail", boardNo);
	}
	
	public int insertReply(SqlSession session, ReplyDto reply) {
		return session.insert("board-mapper.insertReply", reply);
	}
	
	public List<ReplyDto> selectReply(SqlSession session, Long boardNo) {
		return session.selectList("board-mapper.selectReply", boardNo);
	
	}
	
}
