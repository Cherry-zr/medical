package com.inspur.ssm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inspur.ssm.mapper.RegisterOrderMapper;
import com.inspur.ssm.pojo.RegisterOrder;
import com.inspur.ssm.service.RegisterService;
import java.util.List;
import java.util.Map;

@Service("registerService")
public class RegisterServiceImpl implements RegisterService {

    @Autowired
    private RegisterOrderMapper registerOrderMapper;

    @Override
    public Long getCounts(Map<String, Object> params) {
        return registerOrderMapper.getCounts(params);
    }

    @Override
    public List<RegisterOrder> getOrderList(Map<String, Object> params) {
        return registerOrderMapper.getOrderList(params);
    }

    @Override
    public RegisterOrder selectByPrimaryKey(String roid) {
        return registerOrderMapper.selectByPrimaryKey(roid);
    }

    @Override
    public int insert(RegisterOrder order) {
        return registerOrderMapper.insert(order);
    }

    @Override
    public int updateStatus(Map<String, Object> params) {
        return registerOrderMapper.updateStatus(params);
    }
}