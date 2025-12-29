package com.esf.mapper;

import com.esf.entity.House;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface HouseMapper {

    // 1. 查询视图 (保持不变，用于列表页展示)
    @Select("SELECT * FROM view_house_status")
    List<Map<String, Object>> findAllHouses();

    // 2. 根据ID查询实体 (新增：用于编辑时的回显)
    // 注意：这里查的是 house 原表，不是视图
    @Select("SELECT * FROM house WHERE house_id = #{id}")
    House findById(Integer id);

    // 3. 插入房源 (新增)
    @Insert("INSERT INTO house (name, owner_id, type_id, address, status) " +
            "VALUES (#{name}, #{ownerId}, #{typeId}, #{address}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "houseId")
    void insert(House house);

    // 4. 更新房源 (新增)
    @Update("UPDATE house SET name = #{name}, owner_id = #{ownerId}, " +
            "type_id = #{typeId}, address = #{address}, status = #{status} " +
            "WHERE house_id = #{houseId}")
    void update(House house);

    // 5. 删除房源 (新增)
    @Delete("DELETE FROM house WHERE house_id = #{id}")
    void deleteById(Integer id);
    /**
     * 【新增】模糊搜索房源
     * 支持搜索：房屋名称、房东姓名、地址、状态
     */
    @Select("SELECT * FROM view_house_status WHERE " +
            "house_name LIKE CONCAT('%', #{keyword}, '%') " +
            "OR owner_name LIKE CONCAT('%', #{keyword}, '%') " +
            "OR status LIKE CONCAT('%', #{keyword}, '%')")
    List<Map<String, Object>> findHousesByKeyword(String keyword);
}