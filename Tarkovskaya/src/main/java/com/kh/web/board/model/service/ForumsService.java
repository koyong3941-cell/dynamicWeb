package com.kh.web.board.model.service;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import com.kh.web.board.model.dao.ForumsDao;
import com.kh.web.board.model.dto.ForumsDto;
import com.kh.web.common.Template;
import com.kh.web.common.model.dto.PageInfo;

public class ForumsService {
	
	public int selectForumsCount() {
		SqlSession session = Template.getSqlSession();
		
		int listCount = new ForumsDao().selectForumsCount(session);

		session.close();
		
		return listCount;
	}
	
	public List<ForumsDto> selectForumsList(PageInfo pi) {
		SqlSession session = Template.getSqlSession();
				
		List<ForumsDto> forums = new ForumsDao().selectForumsList(session, pi);
		session.close();
		return forums;
	}
	
	public int insertForums(ForumsDto forums) {
		SqlSession session = Template.getSqlSession();
		int result = new ForumsDao().insertForums(session, forums);
		
		if(result > 0) {
			session.commit();
			System.out.println("저장 성공");
		} else {
			session.rollback();
			System.out.println("롤백");
		}	
		return result;
	}
	
	public ForumsDto selectDetailList(Long boardNo) {
		ForumsDto forums = null;
		// 총 DB에 세 번 가야함
				//1. UPDATE해야함 게시글 클릭 시 조회 수 Count 튜플의 값을 1 올려줘야 함 > 그 후 Commit
				//2. SELECT BOARD > 실패 시 리턴	
				//3. ★주말 혹은 프로젝트 기타기능 완성 완료 시점 후 파일 업로드 기능 추가 구현하기
		SqlSession session = Template.getSqlSession();
		

		int result = new ForumsDao().updateCount(session, boardNo);
		
		if(result > 0) {
			session.commit();
			forums = new ForumsDao().selectDetailList(session, boardNo);
		} else {
			session.rollback();
		}
		session.close();
		return forums;
	}
}
