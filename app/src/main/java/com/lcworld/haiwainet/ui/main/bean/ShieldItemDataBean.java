package com.lcworld.haiwainet.ui.main.bean;

public class ShieldItemDataBean {
    private int id;
    private String productCode;
    private int uninterestedItemCode;
    private String uninterestedItemName;
    private String uninterestedItemDesc;
    private long createTime;
    private long lastUpdateTime;
    private int displaySort;
    private int display;
    private int status;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public int getUninterestedItemCode() {
        return uninterestedItemCode;
    }

    public void setUninterestedItemCode(int uninterestedItemCode) {
        this.uninterestedItemCode = uninterestedItemCode;
    }

    public String getUninterestedItemName() {
        return uninterestedItemName;
    }

    public void setUninterestedItemName(String uninterestedItemName) {
        this.uninterestedItemName = uninterestedItemName;
    }

    public String getUninterestedItemDesc() {
        return uninterestedItemDesc;
    }

    public void setUninterestedItemDesc(String uninterestedItemDesc) {
        this.uninterestedItemDesc = uninterestedItemDesc;
    }

    public long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public long getLastUpdateTime() {
        return lastUpdateTime;
    }

    public void setLastUpdateTime(long lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    public int getDisplaySort() {
        return displaySort;
    }

    public void setDisplaySort(int displaySort) {
        this.displaySort = displaySort;
    }

    public int getDisplay() {
        return display;
    }

    public void setDisplay(int display) {
        this.display = display;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
