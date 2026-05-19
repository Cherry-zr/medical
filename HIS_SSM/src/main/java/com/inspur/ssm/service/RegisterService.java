package com.inspur.ssm.service;

import com.inspur.ssm.pojo.RegisterOrder;
import java.util.List;
import java.util.Map;

public interface RegisterService {
    Long getCounts(Map<String, Object> params);
    List<RegisterOrder> getOrderList(Map<String, Object> params);
    RegisterOrder selectByPrimaryKey(String roid);
    int insert(RegisterOrder order);
    int updateStatus(Map<String, Object> params);
}