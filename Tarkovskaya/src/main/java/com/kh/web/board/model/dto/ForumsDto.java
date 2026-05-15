package com.kh.web.board.model.dto;

import java.sql.Date;

public class ForumsDto {
	private Long boardNo;
	private Long userNo;
	private	String boardTitle;
	private	String boardContent;
	private	Date createDate;
	private	Date modifyDate;
	private int count;
	private char status;
	private String userId;
	
	public ForumsDto(Long boardNo) {
		super();
		this.boardNo = boardNo;
	}

	public ForumsDto() {}
	
	@Override
	public String toString() {
		return "ForumsDto [boardNo=" + boardNo + ", userNo=" + userNo + ", boardTitle=" + boardTitle + ", boardContent="
				+ boardContent + ", createDate=" + createDate + ", modifyDate=" + modifyDate + ", count=" + count
				+ ", status=" + status + ", userId=" + userId + "]";
	}

	public Long getBoardNo() {
		return boardNo;
	}

	public void setBoardNo(Long boardNo) {
		this.boardNo = boardNo;
	}

	public Long getUserNo() {
		return userNo;
	}

	public void setUserNo(Long userNo) {
		this.userNo = userNo;
	}

	public String getBoardTitle() {
		return boardTitle;
	}

	public void setBoardTitle(String boardTitle) {
		this.boardTitle = boardTitle;
	}

	public String getBoardContent() {
		return boardContent;
	}

	public void setBoardContent(String boardContent) {
		this.boardContent = boardContent;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public Date getModifyDate() {
		return modifyDate;
	}

	public void setModifyDate(Date modifyDate) {
		this.modifyDate = modifyDate;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public char getStatus() {
		return status;
	}

	public void setStatus(char status) {
		this.status = status;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public ForumsDto(Long boardNo, Long userNo, String boardTitle, String boardContent, Date createDate,
			Date modifyDate, int count, char status, String userId) {
		super();
		this.boardNo = boardNo;
		this.userNo = userNo;
		this.boardTitle = boardTitle;
		this.boardContent = boardContent;
		this.createDate = createDate;
		this.modifyDate = modifyDate;
		this.count = count;
		this.status = status;
		this.userId = userId;
	}
	
	
	
	
}
