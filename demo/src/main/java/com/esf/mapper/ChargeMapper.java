package com.esf.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface ChargeMapper {

    /**
     * 查询收费详情视图
     * 对应数据库视图: view_charge_detail
     * 返回结果 Map 的 Key 对应视图的列名:
     * charge_id, house_name, user_name, amount, description, rent_date
     */
    @Select("SELECT * FROM view_charge_detail")
    List<Map<String, Object>> findAllCharges();
}