package com.example.core.entity;

import com.example.core.common.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name ="board")
public class BoardEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int brdId;

    private String title;

    private String contents;

    private String writer;

    private int readCount;

    private int  likeCount;

    @OneToMany(mappedBy="board", cascade = CascadeType.ALL, orphanRemoval= true)
    private Set<BoardFileEntity> fileList = new HashSet<>();


    public void addFiles(BoardFileEntity entity) {
        if(fileList == null) this.fileList = new HashSet<>(); 
        entity.setBoard(this);
        fileList.add(entity);
    }

}
