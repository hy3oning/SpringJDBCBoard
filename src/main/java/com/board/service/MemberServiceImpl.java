package com.board.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.board.dao.MemberDAO;
import com.board.domain.Member;

@Service
public class MemberServiceImpl implements MemberService {
	@Autowired
	private MemberDAO memberDAO;

	@Override
	@Transactional
	public int insertMember(Member member) throws Exception {
		int count = memberDAO.insertMember(member);
		return count;
	}

	@Override
	public Member selectByNo(Member m) throws Exception {
		Member member = memberDAO.selectByNo(m);
		return member;
	}

	@Override
	@Transactional
	public int updateMember(Member member) throws Exception {
		int count = memberDAO.updateMember(member);
		return count;
	}

	@Override
	@Transactional
	public int deleteMember(Member member) throws Exception {
		int count = memberDAO.deleteMember(member);
		return count;
	}

	@Override

	public List<Member> memberList() throws Exception {
		List<Member> memberList = memberDAO.memberList();
		return memberList;
	}

	@Override
	public List<Member> memberSearch(Member member) throws Exception {
		List<Member> memberList = memberDAO.memberSearch(member);
		return memberList;
	}

	@Override
	@Transactional
	public Member memberLogin(Member member) throws Exception {
		Member m = memberDAO.memberLogin(member);
		return m;
	}

}
