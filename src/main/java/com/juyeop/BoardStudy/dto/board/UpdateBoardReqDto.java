package com.juyeop.BoardStudy.dto.board;

import com.juyeop.BoardStudy.entity.Board;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UpdateBoardReqDto {
    private Integer boardId;
    private String title;
    private String content;
}
