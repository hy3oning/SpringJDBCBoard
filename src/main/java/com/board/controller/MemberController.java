package com.board.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.board.domain.Member;
import com.board.service.MemberService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/member")
public class MemberController {
	@Autowired
	private MemberService memberService;

	// 회원가입을 위한 폼을 불러오는 메서드
	@GetMapping("/insertForm")
	public String memberInsertForm(Model model) {
		return "member/insertForm";
	}

	// 회원 정보를 확인하고 Service 요청하는 메서드
	@PostMapping("/insert")
	public String memberInsert(Member member, Model model) {
		log.info("insert Member =" + member.toString());
		try {
			int count = memberService.insertMember(member);
			if (count > 0) {
				return "member/success";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "member/failed";
	}

	// 회원 목록을 요청하는 메서드
	@GetMapping("/memberList")
	public String memberList(Model model) {
		try {
			List<Member> memberList = memberService.memberList();
			model.addAttribute("memberList", memberList);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return "member/memberList";
	}

}
