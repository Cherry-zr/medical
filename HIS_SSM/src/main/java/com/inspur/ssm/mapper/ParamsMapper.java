package com.inspur.ssm.mapper;

import com.inspur.ssm.pojo.Params;
import java.util.List;
import java.util.Map;

public interface ParamsMapper {
    int deleteByPrimaryKey(String id);

    int insert(Params record);

    int insertSelective(Params record);

    Params selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(Params record);

    int updateByPrimaryKey(Params record);

    List<Params> getParamsByCode(Map<String, Object> params);

    String getParamName(Map<String, Object> params);
}