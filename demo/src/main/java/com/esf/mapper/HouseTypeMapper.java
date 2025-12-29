package com.esf.mapper;

import com.esf.entity.HouseType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface HouseTypeMapper {

    /**
     * 查询所有户型 (用于下拉框)
     */
    @Select("SELECT * FROM house_type")
    List<HouseType> findAll();
}