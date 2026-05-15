	package com.kh.web.member.model.dto;
	
	import java.sql.Date;
	
	public class TarMemberDto {
		private Long userNo;
	    private String userId;
	    private String userPwd;
		private Date enroll_date;
	    private Date ModifyDate;
	    private char status;
	    private String superVisor;

		public TarMemberDto() {}
	    
		 public TarMemberDto(String userId, String userPwd) {
				super();
				this.userId = userId;
				this.userPwd = userPwd;
			}
	    
	    public TarMemberDto(Long userNo, String userId, String userPwd, Date enroll_date, Date modifyDate, char status,
	    		String superVisor) {
			super();
			this.userNo = userNo;
			this.userId = userId;
			this.userPwd = userPwd;
			this.enroll_date = enroll_date;
			ModifyDate = modifyDate;
			this.status = status;
			this.superVisor = superVisor;
		}
	    
		@Override
		public String toString() {
			return "TarMemberDto [userNo=" + userNo + ", userId=" + userId + ", userPwd=" + userPwd + ", enroll_date="
					+ enroll_date + ", ModifyDate=" + ModifyDate + ", status=" + status + ", superVisor=" + superVisor
					+ "]";
		}
		
		public Long getUserNo() {
			return userNo;
		}
		public void setUserNo(Long userNo) {
			this.userNo = userNo;
		}
		public String getUserId() {
			return userId;
		}
		public void setUserId(String userId) {
			this.userId = userId;
		}
		public String getUserPwd() {
			return userPwd;
		}
		public void setUserPwd(String userPwd) {
			this.userPwd = userPwd;
		}
		public Date getEnroll_date() {
			return enroll_date;
		}
		public void setEnroll_date(Date enroll_date) {
			this.enroll_date = enroll_date;
		}
		public Date getModifyDate() {
			return ModifyDate;
		}
		public void setModifyDate(Date modifyDate) {
			ModifyDate = modifyDate;
		}
		public char getStatus() {
			return status;
		}
		public void setStatus(char status) {
			this.status = status;
		}
		public String getSuperVisor() {
			return superVisor;
		}
		public void setSuperVisor(String superVisor) {
			this.superVisor = superVisor;
		}
	    
	  
		
	
	    
	    
	}
