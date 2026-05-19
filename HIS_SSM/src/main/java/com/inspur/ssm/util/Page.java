package com.inspur.ssm.util;

public class Page {
    private int pageNo = 1;
    private int pageSize = 10;
    private long totalCount;
    private String orderName;
    private String descAsc = "asc";
    private boolean sort = false;

    public int getPageNo() {
        return pageNo;
    }

    public void setPageNo(int pageNo) {
        this.pageNo = pageNo;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public long getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(long totalCount) {
        this.totalCount = totalCount;
    }

    public int getTotalPages() {
        if (totalCount <= 0) {
            return 0;
        }
        int pages = (int) (totalCount / pageSize);
        if (totalCount % pageSize != 0) {
            pages++;
        }
        return pages;
    }

    public int getStartIndex() {
        return (pageNo - 1) * pageSize;
    }

    public int getEndIndex() {
        return pageNo * pageSize;
    }

    public String getOrderName() {
        return orderName;
    }

    public void setOrderName(String orderName) {
        this.orderName = orderName;
    }

    public String getDescAsc() {
        return descAsc;
    }

    public void setDescAsc(String descAsc) {
        this.descAsc = descAsc;
    }

    public boolean isSort() {
        return sort;
    }

    public void setSort(boolean sort) {
        this.sort = sort;
    }
}