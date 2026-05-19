package com.inspur.ssm.pojo;

import java.util.Date;

public class PaymentDetails {
    private String id;
    private String memberid;
    private Double rechargeamount;
    private Double balance;
    private String rechargemethod;
    private String userid;
    private Date createdate;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMemberid() {
        return memberid;
    }

    public void setMemberid(String memberid) {
        this.memberid = memberid;
    }

    public Double getRechargeamount() {
        return rechargeamount;
    }

    public void setRechargeamount(Double rechargeamount) {
        this.rechargeamount = rechargeamount;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public String getRechargemethod() {
        return rechargemethod;
    }

    public void setRechargemethod(String rechargemethod) {
        this.rechargemethod = rechargemethod;
    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public Date getCreatedate() {
        return createdate;
    }

    public void setCreatedate(Date createdate) {
        this.createdate = createdate;
    }
}