package com.inspur.ssm.pojo;

public class Prescribe {
    private String prescribeid;
    private String daid;
    private String roid;
    private String drugsid;
    private Integer num;
    private String descs;
    private String status;

    public String getPrescribeid() {
        return prescribeid;
    }

    public void setPrescribeid(String prescribeid) {
        this.prescribeid = prescribeid;
    }

    public String getDaid() {
        return daid;
    }

    public void setDaid(String daid) {
        this.daid = daid;
    }

    public String getRoid() {
        return roid;
    }

    public void setRoid(String roid) {
        this.roid = roid;
    }

    public String getDrugsid() {
        return drugsid;
    }

    public void setDrugsid(String drugsid) {
        this.drugsid = drugsid;
    }

    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
    }

    public String getDescs() {
        return descs;
    }

    public void setDescs(String descs) {
        this.descs = descs;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}