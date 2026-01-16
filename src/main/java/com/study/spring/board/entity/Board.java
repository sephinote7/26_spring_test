package com.study.spring.board.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.study.spring.member.entity.Member;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="board")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Board {
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String title;
	private String name;
	private String content;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="member_id")
	private Member member;
	
	@OneToMany(mappedBy = "board", fetch= FetchType.EAGER)
	private List<Image> images = new ArrayList<>();
	
	private LocalDateTime createdAt;
	
	@PrePersist
	public void onCreate() {
		this.createdAt = LocalDateTime.now();
	}
	
	
	
	
	

}
