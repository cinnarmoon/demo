package com.esf.mapper;

import com.esf.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    /**
     * 查询所有租客
     * 注意：表名 user 建议加反引号 ` ` 防止与 SQL 关键字冲突
     */
    @Select("SELECT * FROM `user`")
    List<User> findAll();

    /**
     * 根据ID查询 (用于回显)
     */
    @Select("SELECT * FROM `user` WHERE user_id = #{id}")
    User findById(Integer id);

    /**
     * 新增租客
     */
    @Insert("INSERT INTO `user` (name, phone) VALUES (#{name}, #{phone})")
    @Options(useGeneratedKeys = true, keyProperty = "userId")
    void insert(User user);

    /**
     * 更新租客
     */
    @Update("UPDATE `user` SET name = #{name}, phone = #{phone} WHERE user_id = #{userId}")
    void update(User user);

    /**
     * 删除租客
     */
    @Delete("DELETE FROM `user` WHERE user_id = #{id}")
    void deleteById(Integer id);
}