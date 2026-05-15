package com.kh.web.board.model.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import com.kh.web.board.model.dto.ForumsDto;
import com.kh.web.common.Template;
import com.kh.web.common.model.dto.PageInfo;

public class ForumsDao {
	public int selectForumsCount(SqlSession session) {
		return session.selectOne("forums-mapper.selectForumsCount");
	}
	
	public List<ForumsDto> selectForumsList(SqlSession session, PageInfo pi){
		return session.selectList("forums-mapper.selectForumsList", pi);
	}
	public int insertForums(SqlSession session, ForumsDto forums) {
		return session.insert("forums-mapper.insertForums", forums);
	}
	
	public int updateCount(SqlSession session, Long boardNo) {
		return session.update("forums-mapper.updateCount", boardNo);
	}
	
	public ForumsDto selectDetailList(SqlSession session, Long boardNo){
		return session.selectOne("forums-mapper.selectDetailList", boardNo);
	}
}
