package com.board.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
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

	// 회원정보를 db에 추가하는 메서드
	public int insertMember(Member member) {
		String query = "INSERT INTO MEMBER(NO,ID,PASSWORD,NAME,BIRTH,PHONE,EMAIL,ADDRESS)VALUES (MEMBER_SEQ.NEXTVAL,?,?,?,?,?,?,?)";
		int count = jdbcTemplate.update(query, member.getId(), member.getPassword(), member.getName(),
				member.getBirth(), member.getPhone(), member.getEmail(), member.getAddress());
		return count;
	}

	// 모든 회원정보를 가져오는 메서드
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

	// 회원정보를 찾아서 보여주는 메서드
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

	// 회원정보를 db에 수정하는 메서드
	public int updateMember(Member member) {
		String query = "UPDATE MEMBER SET ID = ?, PASSWORD = ?, PHONE = ?, EMAIL = ?, ADDRESS = ? WHERE NO = ?";
		int count = jdbcTemplate.update(query, member.getId(), member.getPassword(), member.getPhone(),
				member.getEmail(), member.getAddress(), member.getNo());
		return count;
	}

	// 회원정보를 db에서 삭제하는 메서드
	public int deleteMember(Member member) {
		String query = "DELETE FROM MEMBER WHERE NO = ?";
		int count = jdbcTemplate.update(query, member.getNo());
		return count;
	}

	// 회원정보를 검색하는 메서드
	public List<Member> memberSearch(Member member) {
		String searchItem = member.getSearchType();
		List<String> searchList = Arrays.asList("id", "name", "phone");
		if (!searchList.contains(member.getSearchType())) {
			searchItem = "id";
		}
		String query = "SELECT * FROM MEMBER WHERE " + searchItem + " LIKE '%" + member.getKeyword() + "%'";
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

	public Member memberLogin(Member member) {
		String query = "SELECT * FROM MEMBER WHERE ID = ? AND PASSWORD = ?";
		List<Member> memberList = jdbcTemplate.query(query, new RowMapper<>() {
			@Override
			public Member mapRow(ResultSet rs, int rowNum) throws SQLException {
				Member m = new Member();
				m.setNo(rs.getInt("NO"));
				m.setId(rs.getString("ID").trim());
				m.setPassword(rs.getString("PASSWORD").trim());
				m.setName(rs.getString("NAME"));
				m.setBirth(rs.getDate("BIRTH"));
				m.setPhone(rs.getString("PHONE"));
				m.setEmail(rs.getString("EMAIL"));
				m.setAddress(rs.getString("ADDRESS"));
				return m;
			}
		}, member.getId(), member.getPassword());
		return memberList.isEmpty() ? null : memberList.get(0);
	}

}
