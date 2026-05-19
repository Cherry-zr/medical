package com.inspur.ssm.service;

import com.inspur.ssm.pojo.Drugs;
import java.util.List;
import java.util.Map;

public interface DrugsService {
    Long getCounts(Map<String, Object> params);
    List<Drugs> getDrugsList(Map<String, Object> params);
    Drugs selectByPrimaryKey(String drugsid);
    int insert(Drugs drugs);
    int updateByPrimaryKey(Drugs drugs);
    int deleteByPrimaryKey(String drugsid);
    int updateStock(Map<String, Object> params);
}
