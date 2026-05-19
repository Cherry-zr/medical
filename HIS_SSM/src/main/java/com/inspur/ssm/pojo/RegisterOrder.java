package com.inspur.ssm.pojo;

import java.util.Date;

public class RegisterOrder {
    private String roid;
    private String memberid;
    private String departid;
    private String docid;
    private Date rotime;
    private String status;
    private Date optime;

    public String getRoid() {
        return roid;
    }

    public void setRoid(String roid) {
        this.roid = roid;
    }

    public String getMemberid() {
        return memberid;
    }

    public void setMemberid(String memberid) {
        this.memberid = memberid;
    }

    public String getDepartid() {
        return departid;
    }

    public void setDepartid(String departid) {
        this.departid = departid;
    }

    public String getDocid() {
        return docid;
    }

    public void setDocid(String docid) {
        this.docid = docid;
    }

    public Date getRotime() {
        return rotime;
    }

    public void setRotime(Date rotime) {
        this.rotime = rotime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getOptime() {
        return optime;
    }

    public void setOptime(Date optime) {
        this.optime = optime;
    }
}