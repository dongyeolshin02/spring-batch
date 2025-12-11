package com.example.core.dto;

import com.example.core.entity.BoardFileEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class BoardFileDTO {

    private int bfId;
    private String fileName;
    private String storedName;
    private String filePath;
    private Long fileSize;
    private LocalDateTime createDate;


    public static  BoardFileDTO of(BoardFileEntity entity) {
        return BoardFileDTO
              .builder()
              .bfId(entity.getBfId())
              .fileName(entity.getFileName())
              .storedName(entity.getStoredName())
              .filePath(entity.getFilePath())
              .fileSize(entity.getFileSize())
              .createDate(entity.getCreateDate())
              .build();
    }
}
