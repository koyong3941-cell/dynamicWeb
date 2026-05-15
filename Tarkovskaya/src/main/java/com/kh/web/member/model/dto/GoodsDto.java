package com.kh.web.member.model.dto;

public class GoodsDto {
	private int goodsNo;
	private String goodsTitle;
	private String goodsContent;
	private int goodsPrice;
	private int userNo;
	
	public GoodsDto() {}
	
	public GoodsDto(int goodsNo, String goodsTitle, String goodsContent, int goodsPrice, int userNo) {
		super();
		this.goodsNo = goodsNo;
		this.goodsTitle = goodsTitle;
		this.goodsContent = goodsContent;
		this.goodsPrice = goodsPrice;
		this.userNo = userNo;
	}

	public int getGoodsNo() {
		return goodsNo;
	}

	public void setGoodsNo(int goodsNo) {
		this.goodsNo = goodsNo;
	}

	public String getGoodsTitle() {
		return goodsTitle;
	}

	public void setGoodsTitle(String goodsTitle) {
		this.goodsTitle = goodsTitle;
	}

	public String getGoodsContent() {
		return goodsContent;
	}

	public void setGoodsContent(String goodsContent) {
		this.goodsContent = goodsContent;
	}

	public int getGoodsPrice() {
		return goodsPrice;
	}

	public void setGoodsPrice(int goodsPrice) {
		this.goodsPrice = goodsPrice;
	}

	public int getUserNo() {
		return userNo;
	}

	public void setUserNo(int userNo) {
		this.userNo = userNo;
	}

	@Override
	public String toString() {
		return "GoodsDto [goodsNo=" + goodsNo + ", goodsTitle=" + goodsTitle + ", goodsContent=" + goodsContent
				+ ", goodsPrice=" + goodsPrice + ", userNo=" + userNo + "]";
	}
	
	
}
