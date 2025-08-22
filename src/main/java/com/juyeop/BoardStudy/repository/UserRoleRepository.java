package com.juyeop.BoardStudy.repository;

import com.juyeop.BoardStudy.entity.UserRole;
import com.juyeop.BoardStudy.mapper.UserRoleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRoleRepository {
    @Autowired
    private UserRoleMapper userRoleMapper;

    public int addUserRole(UserRole userRole) {
        return userRoleMapper.addUserRole(userRole);
    }

    public Optional<UserRole> getUserRoleByUserIdAndRoleId(Integer userId, Integer userRoleId) {
        return userRoleMapper.getUserRoleByUserIdAndRoleId(userId, userRoleId);
    }

    public int updateRoleId(Integer userRoleId, Integer userId) {
        return userRoleMapper.updateRoleId(userRoleId, userId);
    }
}
