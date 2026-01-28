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
				model.addAttribute("message", "%s 님 가입 축하합니다.".formatted(member.getName()));
				return "member/success";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		model.addAttribute("message", "회원가입에 실패하였습니다.");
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

	// 회원정보 수정하는 폼
	@GetMapping("/memberUpdate")
	public String memberUpdateForm(Member m, Model model) {
		log.info("MemberUpdate member = " + m.toString());

		try {
			Member member = memberService.selectByNo(m);
			if (member == null) {
				model.addAttribute("message", "%s 님의 정보가 없습니다.".formatted(m.getName()));
				return "member/failed";
			}
			model.addAttribute("member", member);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "member/memberUpdate";
	}

	// 수정된 정보를 보여주는 폼
	@PostMapping("/update")
	public String memberUpdate(Member m, Model model) {
		try {
			int count = memberService.updateMember(m);
			if (count > 0) {
				model.addAttribute("message", "%s 님정보가 수정되었습니다.".formatted(m.getName()));

				return "member/success";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "board/failed";
	}

	// 회원 삭제하는 기능의 폼
	@GetMapping("/delete")
	public String memberDelete(Member member, Model model) {

		try {
			int count = memberService.deleteMember(member);
			if (count > 0) {
				model.addAttribute("message", "%s 님정보가 삭제되었습니다.".formatted(member.getName()));
				return "member/success";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "board/failed";
	}

	// 회원 정보 검색하는 폼
	@GetMapping("/search")
	public String memberSearch(Member member, Model model) {
		log.info("memberSearch member=" + member.toString());

		try {
			List<Member> memberList = memberService.memberSearch(member);
			model.addAttribute("memberList", memberList);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return "member/memberList";
	}

	@GetMapping("/login")
	public String memberLogin(Member member, Model model) {
		return "member/login";
	}

	@PostMapping("/loginOn")
	public String memberLoginOn(Member member, Model model) {
		try {
			Member m = memberService.memberLogin(member);
			if (m == null) {
				model.addAttribute("error", "아이디 또는 비밀번호가 올바르지 않습니다.");
			}
			log.info("login success member = {}", m);
			model.addAttribute("message", "%s 님 환영합니다.".formatted(m.getName()));
			return "member/success";
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "member/login";
	}

}
