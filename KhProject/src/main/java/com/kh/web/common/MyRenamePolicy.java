package com.kh.web.common;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.oreilly.servlet.multipart.FileRenamePolicy;
//FileRenamePolicy라는 인터페이스 구현
// 이름 바꾸기 정책을 만들어주기
public class MyRenamePolicy implements FileRenamePolicy {

	@Override
	public File rename(File origin) {
		
		
		
		String originalName = origin.getName();
		
		
		// 우리 입맛대로 바꾸기 => 최대한 안 겹치게
		// KH_년월일시분초_랜덤값+원본파일확장자 -O-
		// a.jpg > KH_2020000_000.jpg
		// 1. 원본파일 확장자
		String ext = originalName.substring(originalName.lastIndexOf("."));
		// 2. 년월일시
		String currentTime = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
		// 3. 난수 생성
		int randomNum = (int)(Math.random() * 900)+100;
		
		String changeName = "KH_"+ currentTime + "_" + randomNum + ext;
		return new File(origin.getParent(), changeName);
	}

}
