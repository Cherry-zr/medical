package com.inspur.ssm.mapper;

import com.inspur.ssm.pojo.Doctors;
import java.util.List;
import java.util.Map;

public interface DoctorsMapper {
    int deleteByPrimaryKey(String docid);

    int insert(Doctors record);

    int insertSelective(Doctors record);

    Doctors selectByPrimaryKey(String docid);

    int updateByPrimaryKeySelective(Doctors record);

    int updateByPrimaryKey(Doctors record);

    List<Doctors> getDoctorList(Map<String, Object> params);

    Long getCounts(Map<String, Object> params);

    List<Doctors> getDoctorsByDept(String departid);
}