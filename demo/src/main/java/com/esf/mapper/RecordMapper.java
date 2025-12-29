package com.esf.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface RecordMapper {

    /**
     * 【新增】查询所有租赁记录
     * 对应数据库视图: view_rent_detail
     * 返回结果 Map 的 Key 对应视图列名:
     * record_id, house_name, user_name, user_phone, rent_date, plan_return_date, actual_return_date
     */
    @Select("SELECT * FROM view_rent_detail")
    List<Map<String, Object>> findAllRecords();

    /**
     * 插入租赁记录
     * 注意：SQL中 `return` 是关键字，必须用反引号包裹
     */
    @Insert("INSERT INTO record (house_id, user_id, rent, `return`) " +
            "VALUES (#{houseId}, #{userId}, #{rentDate}, #{returnDate})")
    void insertRentRecord(@Param("houseId") Integer houseId,
                          @Param("userId") Integer userId,
                          @Param("rentDate") LocalDate rentDate,
                          @Param("returnDate") LocalDate returnDate);

    /**
     * 插入收费记录
     */
    @Insert("INSERT INTO charge (record_id, amount, description) " +
            "VALUES (#{recordId}, #{amount}, #{description})")
    void insertCharge(@Param("recordId") Integer recordId,
                      @Param("amount") Double amount,
                      @Param("description") String description);
    /**
     * 【新增】办理退房
     * 更新实际归还日期
     */
    @org.apache.ibatis.annotations.Update("UPDATE record SET actual_return = #{date} WHERE record_id = #{id}")
    void updateReturnDate(@org.apache.ibatis.annotations.Param("id") Integer id,
                          @org.apache.ibatis.annotations.Param("date") java.time.LocalDate date);
}