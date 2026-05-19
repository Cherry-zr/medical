package com.inspur.ssm.pojo;

import java.util.Date;

public class CostSettleDetails {
    private String id;
    private String memberid;
    private String roid;
    private Double settleamount;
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

    public String getRoid() {
        return roid;
    }

    public void setRoid(String roid) {
        this.roid = roid;
    }

    public Double getSettleamount() {
        return settleamount;
    }

    public void setSettleamount(Double settleamount) {
        this.settleamount = settleamount;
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