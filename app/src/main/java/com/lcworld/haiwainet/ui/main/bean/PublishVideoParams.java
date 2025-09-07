package com.lcworld.haiwainet.ui.main.bean;

import com.lcworld.haiwainet.ui.circle.bean.BaseCircleBean;

import java.io.Serializable;
import java.util.List;

public class PublishVideoParams implements Serializable {

   public String mVideoPath;

   public List<VideoInfoBean> materialList;
   public List<String> coverList;
   public String etPublisTitle;
   public String mMentionEditString;
   public String contentType;
   public String productCode;
   public String onePublish;
   public long releaseTime;
   public String contentCode;
   public Boolean isPublish;
   public List<TagUserVideo> atList;
   public List<TagTopicVideo> articleList;
   public List<BaseCircleBean> circle;
   public String auditStatus;
   public double longitude;
   public double latitude;

   @Override
   public String toString() {
      return "PublishVideoParams{" +
              "mVideoPath='" + mVideoPath + '\'' +
              ", materialList=" + materialList +
              ", coverList=" + coverList +
              ", etPublisTitle='" + etPublisTitle + '\'' +
              ", mMentionEditString='" + mMentionEditString + '\'' +
              ", contentType='" + contentType + '\'' +
              ", productCode='" + productCode + '\'' +
              ", onePublish='" + onePublish + '\'' +
              ", releaseTime=" + releaseTime +
              ", contentCode='" + contentCode + '\'' +
              ", isPublish=" + isPublish +
              ", atList=" + atList +
              ", articleList=" + articleList +
              ", circle=" + circle +
              ", auditStatus='" + auditStatus + '\'' +
              ", longitude=" + longitude +
              ", latitude=" + latitude +
              '}';
   }
}
