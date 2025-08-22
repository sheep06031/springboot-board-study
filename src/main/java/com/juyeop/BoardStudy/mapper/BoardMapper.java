package com.juyeop.BoardStudy.mapper;

import com.juyeop.BoardStudy.entity.Board;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper
public interface BoardMapper {
    int addBoard(Board board);
    Optional<Board> getBoardByBoardId(Integer boardId);
    List<Board> getBoardList();
    int removeBoardByBoardId(Integer boardId);
    int updateBoardByBoardId(Board board);
}
