package com.esf.mapper;

import com.esf.entity.Owner;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OwnerMapper {

    /**
     * 查询所有房东
     */
    @Select("SELECT * FROM owner")
    List<Owner> findAll();

    /**
     * 根据ID查询单个房东 (用于编辑时的回显)
     */
    @Select("SELECT * FROM owner WHERE owner_id = #{id}")
    Owner findById(Integer id);

    /**
     * 新增房东
     */
    @Insert("INSERT INTO owner (name, phone) VALUES (#{name}, #{phone})")
    // 这一行是可选的，如果你想让Java对象自动获取生成的ID
    @Options(useGeneratedKeys = true, keyProperty = "ownerId")
    void insert(Owner owner);

    /**
     * 更新房东信息
     */
    @Update("UPDATE owner SET name = #{name}, phone = #{phone} WHERE owner_id = #{ownerId}")
    void update(Owner owner);

    /**
     * 删除房东
     */
    @Delete("DELETE FROM owner WHERE owner_id = #{id}")
    void deleteById(Integer id);
}