package com.esf.entity;

import java.time.LocalDate;

public class Record {
    private Integer recordId;
    private Integer houseId;
    private Integer userId;

    private LocalDate rent;       // 对应数据库 rent
    private LocalDate returnDate; // 对应数据库 return (关键字需特殊处理)
    private LocalDate actualReturn; // 对应数据库 actual_return

    // Getters and Setters
    public Integer getRecordId() { return recordId; }
    public void setRecordId(Integer recordId) { this.recordId = recordId; }

    public Integer getHouseId() { return houseId; }
    public void setHouseId(Integer houseId) { this.houseId = houseId; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public LocalDate getRent() { return rent; }
    public void setRent(LocalDate rent) { this.rent = rent; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public LocalDate getActualReturn() { return actualReturn; }
    public void setActualReturn(LocalDate actualReturn) { this.actualReturn = actualReturn; }
}