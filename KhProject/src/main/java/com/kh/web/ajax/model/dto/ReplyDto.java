package com.kh.web.ajax.model.dto;

import java.util.Date;

public class ReplyDto {
	private Long replyNo;
 	private Long refBno;
 	private Long replyWriter;
 	private String replyContent;
 	private Date CREATE_DATE;
 	private String status;
 	private String userName;
 	
 	public ReplyDto() {}
 	
 	public Long getReplyNo() {
		return replyNo;
	}

	public void setReplyNo(Long replyNo) {
		this.replyNo = replyNo;
	}

	public Long getRefBno() {
		return refBno;
	}

	public void setRefBno(Long refBno) {
		this.refBno = refBno;
	}

	public Long getReplyWriter() {
		return replyWriter;
	}

	public void setReplyWriter(Long replyWriter) {
		this.replyWriter = replyWriter;
	}

	public String getReplyContent() {
		return replyContent;
	}

	public void setReplyContent(String replyContent) {
		this.replyContent = replyContent;
	}

	public Date getCREATE_DATE() {
		return CREATE_DATE;
	}

	public void setCREATE_DATE(Date cREATE_DATE) {
		CREATE_DATE = cREATE_DATE;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	@Override
	public String toString() {
		return "ReplyDto [replyNo=" + replyNo + ", refBno=" + refBno + ", replyWriter=" + replyWriter
				+ ", replyContent=" + replyContent + ", CREATE_DATE=" + CREATE_DATE + ", status=" + status
				+ ", userName=" + userName + "]";
	}

	public ReplyDto(Long replyNo, Long refBno, Long replyWriter, String replyContent, Date cREATE_DATE, String status,
			String userName) {
		super();
		this.replyNo = replyNo;
		this.refBno = refBno;
		this.replyWriter = replyWriter;
		this.replyContent = replyContent;
		CREATE_DATE = cREATE_DATE;
		this.status = status;
		this.userName = userName;
	}
	
}
