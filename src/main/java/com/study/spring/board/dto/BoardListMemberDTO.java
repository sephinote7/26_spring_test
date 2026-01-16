package com.study.spring.board.dto;

import java.time.LocalDateTime;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BoardListMemberDTO {
	private Long id;
	private String title;
	private String content;
	private String name;
	private String email;
	private LocalDateTime createdAt;
	
}
