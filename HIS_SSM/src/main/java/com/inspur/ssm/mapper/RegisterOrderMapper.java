package com.inspur.ssm.mapper;

import com.inspur.ssm.pojo.RegisterOrder;
import java.util.List;
import java.util.Map;

public interface RegisterOrderMapper {
    int deleteByPrimaryKey(String roid);

    int insert(RegisterOrder record);

    int insertSelective(RegisterOrder record);

    RegisterOrder selectByPrimaryKey(String roid);

    int updateByPrimaryKeySelective(RegisterOrder record);

    int updateByPrimaryKey(RegisterOrder record);

    List<RegisterOrder> getOrderList(Map<String, Object> params);

    Long getCounts(Map<String, Object> params);

    int updateStatus(Map<String, Object> params);
}