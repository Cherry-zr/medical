package com.inspur.ssm.mapper;

import com.inspur.ssm.pojo.PaymentDetails;
import java.util.List;
import java.util.Map;

public interface PaymentDetailsMapper {
    PaymentDetails selectByPrimaryKey(String id);

    List<PaymentDetails> getPaymentList(Map<String, Object> params);

    Long getCounts(Map<String, Object> params);
}
