package com.esf.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;
import java.util.Map;

@Mapper
public interface StatsMapper {

    /**
     * 调用存储过程 Proc_CountRentedHouses
     * 对应 StatsController.java 中的 showStats 方法
     */
    @Select("CALL Proc_CountRentedHouses()")
    List<Map<String, Object>> getRentStats();
}