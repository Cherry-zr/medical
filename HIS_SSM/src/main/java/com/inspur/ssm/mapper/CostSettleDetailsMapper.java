package com.inspur.ssm.mapper;

import com.inspur.ssm.pojo.CostSettleDetails;
import java.util.List;
import java.util.Map;

public interface CostSettleDetailsMapper {
    int deleteByPrimaryKey(String id);

    int insert(CostSettleDetails record);

    int insertSelective(CostSettleDetails record);

    CostSettleDetails selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(CostSettleDetails record);

    int updateByPrimaryKey(CostSettleDetails record);

    List<CostSettleDetails> getSettleList(Map<String, Object> params);

    Long getCounts(Map<String, Object> params);
}