package com.study.spring.board.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import com.study.spring.board.dto.BoardListDTO;
import com.study.spring.board.dto.BoardListImageDTO;
import com.study.spring.board.dto.BoardListMemberDTO;
import com.study.spring.board.entity.Board;
import com.study.spring.board.repository.BoardRepository;
import com.study.spring.board.service.BoardListService;
import com.study.spring.board.service.BoardService;

@RestController
public class BoardController {

    private final BoardService boardService;
	
//	@Autowired
//	BoardService boardService;
//	
//
//	@GetMapping("/api")
//	public String root() {
//		return "test";
//	}
//	
//	
//	// 전체리스트
//	@GetMapping("/api/board")
//	public List<Board> getBoardList(){
//		return boardService.getBoardList();
//	} 
//	
//	
//	// 페이징처리  reaquestparam page=0, size=10
//	@GetMapping("/api/boardpage")
//	public Page<Board> getBoardPageList(
//			@RequestParam(name ="page",defaultValue = "0") int page,
//			@RequestParam(name = "size",defaultValue = "10") int size
//			) {
//		
//		
//		return boardService.getBoardPageList(page,size);
//	}
// 
//	
//	
//	
//	@GetMapping("/api/boarddto")
//	public List<BoardListDTO> getBoardListDto(){
//		return boardService.getBoardDto();
//	}
//	
//	@GetMapping("/api/board/{id}")
//	public Board getBoardView(
//			@PathVariable("id") Long id
//			) {
//		return boardService.getBoard(id);
//	}
//	
//	
//	//글작성
//	@PostMapping("/api/board")
//	public Board boardWrite(
//			@RequestBody Board request
//			) {
//		return boardService.boardWrite(request);
//	}

	@Autowired
	BoardRepository boardRepository;
	
	@Autowired
	BoardListService boardListService;

    BoardController(BoardService boardService) {
        this.boardService = boardService;
    }
	
	//get, pagenation
	
	@GetMapping("/api/board")
	public List<BoardListMemberDTO> boardList() {
		return boardListService.findWithMemberById();
	}
	
	@GetMapping("/api/boardi")
	public List<BoardListImageDTO> boardListImage() {
		return boardListService.findWithImage();
	}
	
	// ~api/boardp?page=0&size=0
	@GetMapping("/api/boardp")
	public Page<BoardListImageDTO> boardListImagePage(
			@RequestParam(name="page",defaultValue = "0") int page,
			@RequestParam(name="size",defaultValue = "10") int size
			) {
		
//		Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC,"id"));
		Pageable pageable = PageRequest.of(page, size);
		return boardListService.findWithImagePage(pageable);
	} 
	
	@GetMapping("/api/board/{id}")
	public BoardListImageDTO boardListView(
			@PathVariable("id") Long id
			) {
		return boardListService.findWithImageById(id);
	}
	
	//post
	//update
	//delete
	
	
	
}
