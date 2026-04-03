package com.warehouse.server.mapper;

import com.warehouse.server.entity.SysUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface SysUserMapper extends JpaRepository<SysUser, Long> {
    Optional<SysUser> findByUsername(String username);
}
