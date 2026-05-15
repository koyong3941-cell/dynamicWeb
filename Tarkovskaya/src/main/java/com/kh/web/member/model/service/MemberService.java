package com.kh.web.member.model.service;


import org.apache.ibatis.session.SqlSession;

import com.kh.web.common.Template;
import com.kh.web.member.model.dao.MemberDao;
import com.kh.web.member.model.dto.GoodsDto;
import com.kh.web.member.model.dto.TarMemberDto;

public class MemberService {
	MemberDao dao = new MemberDao();
	
	public int insertMember(TarMemberDto member) {
		SqlSession session = Template.getSqlSession();
		
		int result = dao.insertMember(session, member);
		
		if(result > 0) {
			System.out.println("success");
			session.commit();
		}
			System.out.println("fail");
			session.close();
		return result;
	}
	
	public TarMemberDto loginMember(TarMemberDto member) {
		SqlSession session = Template.getSqlSession();
		
		TarMemberDto loginMember = dao.loginMember(session, member);
		
		return loginMember;
	}
	
	public GoodsDto selectMemberGoods(Long userNo) {
		SqlSession session = Template.getSqlSession();
		
		GoodsDto memberGoods = dao.selectMemberGoods(session, userNo);
		
		return memberGoods;
	}

}
