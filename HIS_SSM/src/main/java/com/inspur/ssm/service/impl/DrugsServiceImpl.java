package com.inspur.ssm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inspur.ssm.mapper.DrugsMapper;
import com.inspur.ssm.pojo.Drugs;
import com.inspur.ssm.service.DrugsService;
import java.util.List;
import java.util.Map;

@Service("drugsService")
public class DrugsServiceImpl implements DrugsService {

    @Autowired
    private DrugsMapper drugsMapper;

    @Override
    public Long getCounts(Map<String, Object> params) {
        return drugsMapper.getCounts(params);
    }

    @Override
    public List<Drugs> getDrugsList(Map<String, Object> params) {
        return drugsMapper.getDrugsList(params);
    }

    @Override
    public Drugs selectByPrimaryKey(String drugsid) {
        return drugsMapper.selectByPrimaryKey(drugsid);
    }

    @Override
    public int insert(Drugs drugs) {
        return drugsMapper.insert(drugs);
    }

    @Override
    public int updateByPrimaryKey(Drugs drugs) {
        return drugsMapper.updateByPrimaryKey(drugs);
    }

    @Override
    public int deleteByPrimaryKey(String drugsid) {
        return drugsMapper.deleteByPrimaryKey(drugsid);
    }

    @Override
    public int updateStock(Map<String, Object> params) {
        return drugsMapper.updateStock(params);
    }
}
