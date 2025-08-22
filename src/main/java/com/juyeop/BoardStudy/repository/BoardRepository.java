package com.juyeop.BoardStudy.repository;

import com.juyeop.BoardStudy.entity.Board;
import com.juyeop.BoardStudy.mapper.BoardMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BoardRepository {

    @Autowired
    private BoardMapper boardMapper;

    public int addBoard(Board board) {
        return boardMapper.addBoard(board);
    }

    public Optional<Board> getBoardByBoardId(Integer boardId) {
        return boardMapper.getBoardByBoardId(boardId);
    }

    public List<Board> getBoardList() {
        return boardMapper.getBoardList();
    }

    public int removeBoardByBoardId(Integer boardId) {
        return boardMapper.removeBoardByBoardId(boardId);
    }

    public int updateBoardByBoardId(Board board) {
        return boardMapper.updateBoardByBoardId(board);
    }
}
