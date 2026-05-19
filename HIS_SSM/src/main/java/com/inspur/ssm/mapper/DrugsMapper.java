package com.inspur.ssm.mapper;

import com.inspur.ssm.pojo.Drugs;
import java.util.List;
import java.util.Map;

public interface DrugsMapper {
    int deleteByPrimaryKey(String drugsid);

    int insert(Drugs record);

    int insertSelective(Drugs record);

    Drugs selectByPrimaryKey(String drugsid);

    int updateByPrimaryKeySelective(Drugs record);

    int updateByPrimaryKey(Drugs record);

    List<Drugs> getDrugsList(Map<String, Object> params);

    Long getCounts(Map<String, Object> params);

    int updateStock(Map<String, Object> params);
}