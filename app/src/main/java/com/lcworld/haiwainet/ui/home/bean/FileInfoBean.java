package com.lcworld.haiwainet.ui.home.bean;

import java.io.Serializable;

/**
 * 作者 Wang
 * 日期 2017/11/25.
 * 描述 新闻图片实体类
 */

public class FileInfoBean implements Serializable{

    /**
     * siteId : 1
     * status : 1
     * createTime : 1511418127000
     * lastModifyTime : 1511418131000
     * fileId : 1
     * fileName : aa
     * fileDesc : bb
     * fileSize : 1
     * fileRelativePath : dd
     * fileSaveName : dd
     * fileExtensionName : null
     * fileType : null
     * id : null
     */

    private int siteId;
    private int status;
    private long createTime;
    private long lastModifyTime;
    private int fileId;
    private String fileName;
    private String fileDesc;
    private int fileSize;
    private String fileRelativePath;
    private String fileSaveName;
    private Object fileExtensionName;
    private Object fileType;
    private Object id;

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

    public int getFileId() {
        return fileId;
    }

    public void setFileId(int fileId) {
        this.fileId = fileId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileDesc() {
        return fileDesc;
    }

    public void setFileDesc(String fileDesc) {
        this.fileDesc = fileDesc;
    }

    public int getFileSize() {
        return fileSize;
    }

    public void setFileSize(int fileSize) {
        this.fileSize = fileSize;
    }

    public String getFileRelativePath() {
        return fileRelativePath;
    }

    public void setFileRelativePath(String fileRelativePath) {
        this.fileRelativePath = fileRelativePath;
    }

    public String getFileSaveName() {
        return fileSaveName;
    }

    public void setFileSaveName(String fileSaveName) {
        this.fileSaveName = fileSaveName;
    }

    public Object getFileExtensionName() {
        return fileExtensionName;
    }

    public void setFileExtensionName(Object fileExtensionName) {
        this.fileExtensionName = fileExtensionName;
    }

    public Object getFileType() {
        return fileType;
    }

    public void setFileType(Object fileType) {
        this.fileType = fileType;
    }

    public Object getId() {
        return id;
    }

    public void setId(Object id) {
        this.id = id;
    }

}
