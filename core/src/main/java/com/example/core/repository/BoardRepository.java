package com.example.core.repository;

import com.example.core.entity.BoardEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface BoardRepository extends JpaRepository<BoardEntity, Integer>,
                                            JpaSpecificationExecutor<BoardEntity> {


    //EntityGraph 는  기본적으로 JPARepository 가 제공하는 함수를  overrride 만 가능 
    @EntityGraph(attributePaths = {"fileList"})
    Page<BoardEntity> findAll(Pageable pageable);
}
