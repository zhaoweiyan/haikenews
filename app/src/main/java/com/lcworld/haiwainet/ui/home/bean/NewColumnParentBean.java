package com.lcworld.haiwainet.ui.home.bean;

/**
 * Created by Administrator on 2018/1/18.
 */

public class NewColumnParentBean {
    /**
     * siteId : 1
     * status : 1
     * createTime : 1516192435000
     * lastModifyTime : 1516192438000
     * columnId : 22
     * specialType : 0
     * columnName : 固定频道
     * columnTypeId : null
     * columnDesc : 不可删除
     * sort : 9
     * parent : {"siteId":1,"status":1,"createTime":1512379765000,"lastModifyTime":1512379768000,"columnId":19,"specialType":0,"columnName":"根节点","columnTypeId":null,"columnDesc":"根节点","sort":1,"parent":null,"logo":"","isDefault":null,"isCustom":null,"recommNum":null,"id":19,"parentName":"parent","lft":null,"rgt":null,"treeId":19,"lftName":"lft","treeCondition":"bean.siteId=1","rgtName":"rgt","parentId":null}
     * logo : null
     * isDefault : 0
     * isCustom : 0
     * recommNum : null
     * id : 22
     * parentName : parent
     * treeId : 22
     * lftName : lft
     * treeCondition : bean.siteId=1
     * rgtName : rgt
     * parentId : 19
     */

    private int siteId;
    private int status;
    private long createTime;
    private long lastModifyTime;
    private long columnId;
    private int specialType;
    private String columnName;
    private Object columnTypeId;
    private String columnDesc;
    private int sort;
    private int isDefault;
    private int isCustom;
    private String parentName;
    private String treeId;
    private String lftName;
    private String treeCondition;
    private String rgtName;
    private long parentId;

    public int getSiteId() {
        return siteId;
    }

    public void setSiteId(int siteId) {
        this.siteId = siteId;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public long getLastModifyTime() {
        return lastModifyTime;
    }

    public void setLastModifyTime(long lastModifyTime) {
        this.lastModifyTime = lastModifyTime;
    }

    public long getColumnId() {
        return columnId;
    }

    public void setColumnId(long columnId) {
        this.columnId = columnId;
    }

    public int getSpecialType() {
        return specialType;
    }

    public void setSpecialType(int specialType) {
        this.specialType = specialType;
    }

    public String getColumnName() {
        return columnName;
    }

    public void setColumnName(String columnName) {
        this.columnName = columnName;
    }

    public Object getColumnTypeId() {
        return columnTypeId;
    }

    public void setColumnTypeId(Object columnTypeId) {
        this.columnTypeId = columnTypeId;
    }

    public String getColumnDesc() {
        return columnDesc;
    }

    public void setColumnDesc(String columnDesc) {
        this.columnDesc = columnDesc;
    }

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public int getIsDefault() {
        return isDefault;
    }

    public void setIsDefault(int isDefault) {
        this.isDefault = isDefault;
    }

    public int getIsCustom() {
        return isCustom;
    }

    public void setIsCustom(int isCustom) {
        this.isCustom = isCustom;
    }


    public String getParentName() {
        return parentName;
    }

    public void setParentName(String parentName) {
        this.parentName = parentName;
    }

    public String getTreeId() {
        return treeId;
    }

    public void setTreeId(String treeId) {
        this.treeId = treeId;
    }

    public String getLftName() {
        return lftName;
    }

    public void setLftName(String lftName) {
        this.lftName = lftName;
    }

    public String getTreeCondition() {
        return treeCondition;
    }

    public void setTreeCondition(String treeCondition) {
        this.treeCondition = treeCondition;
    }

    public String getRgtName() {
        return rgtName;
    }

    public void setRgtName(String rgtName) {
        this.rgtName = rgtName;
    }

    public long getParentId() {
        return parentId;
    }

    public void setParentId(long parentId) {
        this.parentId = parentId;
    }
}
