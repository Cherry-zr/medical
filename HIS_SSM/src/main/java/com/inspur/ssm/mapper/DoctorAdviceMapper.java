package com.inspur.ssm.mapper;

import com.inspur.ssm.pojo.DoctorAdvice;
import java.util.List;
import java.util.Map;

public interface DoctorAdviceMapper {
    int deleteByPrimaryKey(String daid);

    int insert(DoctorAdvice record);

    int insertSelective(DoctorAdvice record);

    DoctorAdvice selectByPrimaryKey(String daid);

    int updateByPrimaryKeySelective(DoctorAdvice record);

    int updateByPrimaryKey(DoctorAdvice record);

    List<DoctorAdvice> getAdviceList(Map<String, Object> params);

    Long getCounts(Map<String, Object> params);

    DoctorAdvice getByRoid(String roid);
}