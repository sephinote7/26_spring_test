package com.study.spring.testboard;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.study.spring.board.entity.Board;
import com.study.spring.board.entity.Image;
import com.study.spring.board.repository.BoardRepository;
import com.study.spring.member.entity.Member;
import com.study.spring.member.repository.ImageRepository;
import com.study.spring.member.repository.MemberRepository;

import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;

@SpringBootTest
@Slf4j
public class TestBoard {

	@Autowired
	MemberRepository memberRepository;
	
	@Autowired
	BoardRepository boardRepository;
	
	@Autowired
	ImageRepository imageRepository;
	
//	@Test
//	public void insertBoard() {
//		Member member = memberRepository.findById(1L)
//				.orElseThrow(()->new IllegalArgumentException("member is not exist"));
//		
////		Board board = new Board();
////		board.setTitle("Halo");
////		board.setContent("Hello");
////		board.setName("heee");
////		board.setMember(member);
//		
//		Board board = Board.builder()
//				.title("Halo")
//				.content("cat")
//				.name("Dog")
//				.member(member)
//				.build();
//		
//		Board saveBoard = boardRepository.save(board);
//		log.info("글작성 + " + saveBoard);
//		log.info("ID + " + member);
//	}
	
//	@Test
//	public void insertImage() {
//		Board board = boardRepository.findById(4L)
//				.orElseThrow(()->new IllegalArgumentException("data not exist"));
//	
//		Image img1 = Image.builder()
//				.originalFileName("master_cat1.png")
//				.fileName("master_cat2_.png")
//				.board(board)
//				.build();
//		
//		Image saveImage = imageRepository.save(img1);
//		
//		log.info("글 보기"+ board);
//		log.info("저장"+ saveImage);
//		
//		log.info("저장된 이미지 id={} ",saveImage.getId());
//		log.info("저장된 파일명 id={} ",saveImage.getOriginalFileName());
//	}
	
	@Test
	public void getImageList() {
		Board board = boardRepository.findById(4L)
				.orElseThrow(()->new IllegalArgumentException("data not exist"));
		
		System.out.println("=========== 게시물 정보 ===========");
		System.out.println("id : " + board.getId());
		System.out.println("title : " + board.getTitle());
		System.out.println("=========== 이미지 ===========");
		
		board.getImages().forEach((img)->{			
			System.out.println("이미지 id : " + img.getId());
			System.out.println("파일명 : " + img.getOriginalFileName());
			System.out.println("이미지 순서 : " + img.getImageOrder());
			System.out.println("==========================");
		});
		
	}
	
}
