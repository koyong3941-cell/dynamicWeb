package com.kh.web.member.model.dao;

import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.web.member.model.dto.MemberDto;
import com.kh.web.member.model.dto.UpdatePwdDto;

public class MemberDao {
	public int insertMember(SqlSession sqlSession, MemberDto member) {
		return sqlSession.insert("member-mapper.insertMember", member);	
		}
	
	public MemberDto login(SqlSession sqlSession, MemberDto member) {
		return sqlSession.selectOne("member-mapper.login", member);	
		}
	
	public int updateMember(SqlSession sqlSession, Map<String, String> map) {
		return sqlSession.update("member-mapper.updateMember", map);	
		}
	
	public MemberDto selectMember(SqlSession sqlSession, Long userNo) {
		return sqlSession.selectOne("member-mapper.selectMember", userNo);	
		}
	
	public int updatePassword(SqlSession sqlSession, UpdatePwdDto upd) {
		return sqlSession.update("member-mapper.updatePassword", upd);	
		}
	
	public int deleteMember(SqlSession sqlSession, MemberDto member) {
		return sqlSession.update("member-mapper.deleteMember", member);
	}
}
