package com.kh.web.board.model.dto;

public class AttachmentDto {
	private Long fileNo;
	private Long refBno;
	private String originalName;
	private String changeName;
	private String filePath;
	private String boardType;
	private int fileLevel;
	private String createDate;
	
	public Long getFileNo() {
		return fileNo;
	}

	public void setFileNo(Long fileNo) {
		this.fileNo = fileNo;
	}

	public Long getRefBno() {
		return refBno;
	}

	public void setRefBno(Long refBno) {
		this.refBno = refBno;
	}

	public String getOriginalName() {
		return originalName;
	}

	public void setOriginalName(String originalName) {
		this.originalName = originalName;
	}

	public String getChangeName() {
		return changeName;
	}

	public void setChangeName(String changeName) {
		this.changeName = changeName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getBoardType() {
		return boardType;
	}

	public void setBoardType(String boardType) {
		this.boardType = boardType;
	}

	public int getFileLevel() {
		return fileLevel;
	}

	public void setFileLevel(int fileLevel) {
		this.fileLevel = fileLevel;
	}

	public String getCreateDate() {
		return createDate;
	}

	public void setCreateDate(String createDate) {
		this.createDate = createDate;
	}

	public AttachmentDto(Long fileNo, Long refBno, String originalName, String changeName, String filePath,
			String boardType, int fileLevel, String createDate) {
		super();
		this.fileNo = fileNo;
		this.refBno = refBno;
		this.originalName = originalName;
		this.changeName = changeName;
		this.filePath = filePath;
		this.boardType = boardType;
		this.fileLevel = fileLevel;
		this.createDate = createDate;
	}

	@Override
	public String toString() {
		return "AttachmentDto [fileNo=" + fileNo + ", refBno=" + refBno + ", originalName=" + originalName
				+ ", changeName=" + changeName + ", filePath=" + filePath + ", boardType=" + boardType + ", fileLevel="
				+ fileLevel + ", createDate=" + createDate + "]";
	}

	

	public AttachmentDto() {}
	
	
}
