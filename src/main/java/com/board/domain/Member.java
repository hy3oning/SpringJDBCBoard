package com.board.domain;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class Member {

	private int no;
	@NotBlank(message = "id는 필수입니다.")
	private String id;
	@NotBlank(message = "password는 필수입니다.")
	private String password;
	@NotBlank(message = "이름은 필수입니다.")
	private String name;
	@NotBlank(message = "생년월일은 필수입니다.")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date birth;
	@Pattern(regexp = "01[0-9]-\\d{3,4}-\\d{4}$")
	private String phone;
	@Email(message = "이메일 형식이 올바르지 않습니다.")
	private String email;
	private String address;
	private String searchType;
	private String keyword;
}
