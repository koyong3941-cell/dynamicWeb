package com.kh.web.member.model.dao;

import org.apache.ibatis.session.SqlSession;

import com.kh.web.member.model.dto.GoodsDto;
import com.kh.web.member.model.dto.TarMemberDto;

public class MemberDao {
	
	public int insertMember(SqlSession session, TarMemberDto member) {
		return session.insert("tarmember-mapper.insertMember", member);	
	}
	
	public TarMemberDto loginMember(SqlSession session, TarMemberDto member) {
		return session.selectOne("tarmember-mapper.loginMember", member);
	}
	
	public GoodsDto selectMemberGoods(SqlSession session, Long userNo) {
		return session.selectOne("tarmember-mapper.selectMemberGoods", userNo);
	}
}
