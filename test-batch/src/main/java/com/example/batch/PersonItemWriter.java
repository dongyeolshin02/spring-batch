package com.example.batch;

import com.example.core.entity.BoardEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class PersonItemWriter implements ItemWriter<BoardEntity> {
    
    @Override
    public void write(Chunk<? extends BoardEntity> chunk) throws Exception {
        log.info("========== Writing {} items ==========", chunk.size());
        
        for (BoardEntity entity : chunk) {
            log.info("ID: {}, Title: {}, Content: {}", 
                    entity.getBrdId(),
                    entity.getTitle());
        }
        
        log.info("==========================================");
    }
}