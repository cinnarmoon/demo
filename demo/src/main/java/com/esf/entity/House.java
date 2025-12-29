package com.esf.entity;

public class House {
    private Integer houseId;
    private String name;      // 对应数据库 name 字段
    private Integer ownerId;
    private Integer typeId;
    private String address;
    private String status;    // 对应数据库 ENUM('未租', '已租')

    // Getters and Setters
    public Integer getHouseId() { return houseId; }
    public void setHouseId(Integer houseId) { this.houseId = houseId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getOwnerId() { return ownerId; }
    public void setOwnerId(Integer ownerId) { this.ownerId = ownerId; }

    public Integer getTypeId() { return typeId; }
    public void setTypeId(Integer typeId) { this.typeId = typeId; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}