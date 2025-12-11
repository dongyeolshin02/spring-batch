package com.example.core.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name ="board_files")
public class BoardFileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bfId;
    
    private String fileName;
    private String storedName;
    private String filePath;
    private Long fileSize;
    @Column(updatable = false)
    private LocalDateTime createDate;

    //게시글 매핑
    @ManyToOne
    @JoinColumn(name = "brd_id")
    private BoardEntity board;

}
