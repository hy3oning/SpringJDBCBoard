package com.board.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.board.domain.Member;

@Repository
public class MemberDAO {
	@Autowired
	private JdbcTemplate jdbcTemplate;

	public int insertMember(Member member) {
		String query = "INSERT INTO MEMBER(NO,ID,PASSWORD,NAME,BIRTH,PHONE,EMAIL,ADDRESS)VALUES (MEMBER_SEQ.NEXTVAL,?,?,?,?,?,?,?)";
		int count = jdbcTemplate.update(query, member.getId(), member.getPassword(), member.getName(),
				member.getBirth(), member.getPhone(), member.getEmail(), member.getAddress());
		return count;
	}

	public List<Member> memberList() {
		String query = "SELECT * FROM MEMBER";
		List<Member> memberList = jdbcTemplate.query(query, new RowMapper<Member>() {
			@Override
			public Member mapRow(ResultSet rs, int rowNum) throws SQLException {
				Member member = new Member();
				member.setNo(rs.getInt("NO"));
				member.setId(rs.getString("ID"));
				member.setPassword(rs.getString("PASSWORD"));
				member.setName(rs.getString("NAME"));
				member.setBirth(rs.getDate("BIRTH"));
				member.setPhone(rs.getNString("PHONE"));
				member.setEmail(rs.getString("EMAIL"));
				member.setAddress(rs.getString("ADDRESS"));
				return member;
			}
		});
		return memberList;
	}

	public Member selectByNo(Member member) {
		String query = "SELECT * FROM MEMBER WHERE NO = ?";
		List<Member> memberList = jdbcTemplate.query(query, new RowMapper<Member>() {
			@Override
			public Member mapRow(ResultSet rs, int rowNum) throws SQLException {
				Member member = new Member();
				member.setNo(rs.getInt("NO"));
				member.setId(rs.getString("ID"));
				member.setPassword(rs.getString("PASSWORD"));
				member.setName(rs.getString("NAME"));
				member.setBirth(rs.getDate("BIRTH"));
				member.setPhone(rs.getNString("PHONE"));
				member.setEmail(rs.getString("EMAIL"));
				member.setAddress(rs.getString("ADDRESS"));
				return member;
			}
		}, member.getNo());
		return memberList.isEmpty() ? null : memberList.get(0);
	}

	public int updateMember(Member member) {
		String query = "UPDATE MEMBER SET ID = ?, PASSWORD = ?, PHONE = ?, EMAIL = ?, ADDRESS = ? WHERE NO = ?";
		int count = jdbcTemplate.update(query, member.getId(), member.getPassword(), member.getPhone(),
				member.getEmail(), member.getAddress(), member.getNo());
		return count;
	}

	public int deleteMember(Member member) {
		String query = "DELETE FROM MEMBER WHERE NO = ?";
		int count = jdbcTemplate.update(query, member.getNo());
		return count;
	}

}
