package com.study.spring.board.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.study.spring.board.dto.BoardListImageDTO;
import com.study.spring.board.dto.BoardListMemberDTO;
import com.study.spring.board.dto.ImageDTO;
import com.study.spring.board.entity.Board;
import com.study.spring.board.entity.Image;
import com.study.spring.board.repository.BoardRepository;

@Service
public class BoardListService {
	
	@Autowired
	BoardRepository boardrepository;

	public List<BoardListMemberDTO> findWithMemberById() {
		return boardrepository.findWithMemberById();
	}

//	public List<BoardListImageDTO> findWithImage() {
//		List<Board> boards = boardrepository.findWithImage();
//		return boards.stream()
//				.map(b->BoardListImageDTO
//						.builder()
//						.title(b.getTitle())
//						.memberName(b.getMember().getName())
//						.memberEmail(b.getMember().getEmail())
//						.content(b.getContent())
//						.createdAt(b.getCreatedAt())
//						.images(null)
//						.build())
//				.toList();
		
		public List<BoardListImageDTO> findWithImage() {
			List<Board> boards = boardrepository.findWithImage();
			return boards.stream()
					.map(b->BoardListImageDTO
							.builder()
							.title(b.getTitle())
							.memberName(b.getMember().getName())
							.memberEmail(b.getMember().getEmail())
							.content(b.getContent())
							.createdAt(b.getCreatedAt())
							.images(b.getImages().stream()
									.map(img->new ImageDTO(
											img.getId(),
											img.getImageOrder(),
											img.getFileName()
											))
									.toList())
							.build())
					.toList();
	}

		public Page<BoardListImageDTO> findWithImagePage(Pageable pageable) {
			
			//entity
			Page<Board> page = boardrepository.findWithImagePage(pageable);
			
			//return entity -> dto -> json
			return page.map(
					p -> BoardListImageDTO.builder()
					.id(p.getId())
					.title(p.getTitle())
					.content(p.getContent())
					.memberName(p.getMember().getName())
					.memberEmail(p.getMember().getEmail())
					.createdAt(p.getCreatedAt())
					.images(p.getImages().stream()
							.map(
									img -> new ImageDTO(
											img.getId(),
											img.getImageOrder(),
											img.getFileName()
											)
							)
							.toList())
					.build()
					);
		}

		public BoardListImageDTO findWithImageById(Long id) {

			//entity
			Board b = boardrepository.findWithImageById(id);
			
			//entity -> dto
			return BoardListImageDTO.builder()
					.id(b.getId())
					.title(b.getTitle())
					.content(b.getContent())
					.memberName(b.getMember().getName())
					.memberEmail(b.getMember().getEmail())
					.createdAt(b.getCreatedAt())
					.imageCount(b.getImages().size())
					.images(b.getImages().stream()
//							.sorted(Comparator.comparing(image -> image.getImageOrder()))
							.sorted(Comparator.comparing(Image::getImageOrder).reversed())
							.map(
									img -> new ImageDTO(
											img.getId(),
											img.getImageOrder(),
											img.getFileName()
											)
									)
							.toList())
					.build();
		}


	

}
