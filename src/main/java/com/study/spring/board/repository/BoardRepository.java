package com.study.spring.board.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.study.spring.board.dto.BoardListDTO;
import com.study.spring.board.dto.BoardListMemberDTO;
import com.study.spring.board.entity.Board;

@Repository
public interface BoardRepository extends JpaRepository<Board, Long> {

	@Query("""
			select b
			from Board b
			order by
			b.id desc
			""")
	List<Board> findAllOrderByIdDesc();
	
	@Query("""
			select new com.study.spring.board.dto.BoardListDTO(
			 b.id,
			 b.title,
			 b.name,
			 b.createdAt
			)
			from Board b
			order by b.id desc
			""")
	List<BoardListDTO> findAllListDTO();
	
	
	
	@Query("select b from Board b where b.id = :id")
	Optional<Board> findBoard(@Param("id") Long id);
	
	
	
	@Query("select b from Board b order by b.id desc")
	Page<Board> findAllWithPage(Pageable pageable);

	@Query("""
			select new com.study.spring.board.dto.BoardListMemberDTO(
			b.id,
			b.title,
			b.content,
			m.name,
			m.email,
			b.createdAt
			)
			from Board b
			join b.member m
			order by b.id desc
			""")
	List<BoardListMemberDTO> findWithMemberById();

//	@Query("""
//			select distinct b
//			from Board b
//			left join fetch b.images i
//			join fetch b.member m
//			order by b.id desc
//			""")
//	List<Board> findWithImage();
	
	@EntityGraph(attributePaths = "images")
	@Query("select b from Board b order by b.id desc")
	List<Board> findWithImage();

	@Query("""
			select distinct b
			from Board b
			left join fetch b.images
			join fetch b.member
			order by b.id desc
			""")
	Page<Board> findWithImagePage(Pageable pageable);

	@Query("""
			select b
			from Board b
			left join fetch b.images
			where b.id = :id
			""")
	Board findWithImageById(@Param("id") Long id);
	
	
}
