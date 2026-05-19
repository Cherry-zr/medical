package com.inspur.ssm.pojo;

import java.util.Date;

public class Drugs {
    private String drugsid;
    private String name;
    private Double price;
    private Double purchaseprice;
    private Integer num;
    private Date introducedate;
    private Date productdate;
    private Date qualityperiod;
    private String supplyunit;
    private String productunit;

    public String getDrugsid() {
        return drugsid;
    }

    public void setDrugsid(String drugsid) {
        this.drugsid = drugsid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getPurchaseprice() {
        return purchaseprice;
    }

    public void setPurchaseprice(Double purchaseprice) {
        this.purchaseprice = purchaseprice;
    }

    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
    }

    public Date getIntroducedate() {
        return introducedate;
    }

    public void setIntroducedate(Date introducedate) {
        this.introducedate = introducedate;
    }

    public Date getProductdate() {
        return productdate;
    }

    public void setProductdate(Date productdate) {
        this.productdate = productdate;
    }

    public Date getQualityperiod() {
        return qualityperiod;
    }

    public void setQualityperiod(Date qualityperiod) {
        this.qualityperiod = qualityperiod;
    }

    public String getSupplyunit() {
        return supplyunit;
    }

    public void setSupplyunit(String supplyunit) {
        this.supplyunit = supplyunit;
    }

    public String getProductunit() {
        return productunit;
    }

    public void setProductunit(String productunit) {
        this.productunit = productunit;
    }
}