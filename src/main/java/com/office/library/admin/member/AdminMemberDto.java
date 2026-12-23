package com.office.library.admin.member;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminMemberDto {

	private int 	a_m_no;
	private int 	a_m_approval;
	private String 	a_m_id;
	private String 	a_m_pw;
	private String 	a_m_name;
	private String 	a_m_gender;
	private String 	a_m_part;
	private String 	a_m_position;
	private String 	a_m_mail;
	private String 	a_m_phone;
	private String 	a_m_reg_date;
	private String 	a_m_mod_date;
	
	public AdminMemberDto() {
		
	}
	
	public AdminMemberDto(String a_m_id, String a_m_pw, String a_m_name, String a_m_gender, String a_m_part,
			String a_m_position, String a_m_mail, String a_m_phone) {
		this.a_m_id = a_m_id;
		this.a_m_pw = a_m_pw;
		this.a_m_name = a_m_name;
		this.a_m_gender = a_m_gender;
		this.a_m_part = a_m_part;
		this.a_m_position = a_m_position;
		this.a_m_mail = a_m_mail;
		this.a_m_phone = a_m_phone;
	}
	
	public AdminMemberDto(String a_m_id, String a_m_pw) {
		this.a_m_id = a_m_id;
		this.a_m_pw = a_m_pw;
	}

}
