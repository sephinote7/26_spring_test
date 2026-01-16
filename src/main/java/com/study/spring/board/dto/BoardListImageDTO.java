package com.study.spring.board.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BoardListImageDTO {
	private Long id;
	private String title;
	private String memberName;
	private String memberEmail;
	private String content;
	private LocalDateTime createdAt;
	
	private List<ImageDTO> images;
	private int imageCount;
}
