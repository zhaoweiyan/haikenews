package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.TitlSeminarBean;

/**
 * Created by Lenovo on 2017/11/24.
 * 首页新闻标题列表
 */

public class TitlSeminarResponse extends BaseResponse {

    /**
     * data : {"siteId":null,"status":1,"createTime":1511260394000,"lastModifyTime":1511406838000,"specialId":9,"specialName":"专题一","keywords":"","summary":"","logo":null,"auditStatus":null,"creator":null,"cmsSpecialContents":[{"siteId":1,"status":1,"createTime":1510936073000,"lastModifyTime":1510936075000,"specialContentId":1,"specialId":9,"columnTitle":"自定义栏目标题一","relatedCategoryId":"2","sort":0,"cmsContentList":[{"siteId":1,"status":1,"createTime":1510903068000,"lastModifyTime":1510903071000,"contentId":1,"content":"新闻内容------test-----","author":"hewei","title":"新闻标题---十九大成功","shortTitle":"新闻标题test","tagIds":null,"contentTypeId":{"siteId":null,"status":1,"createTime":1510741484000,"lastModifyTime":null,"contentTypeId":2,"contentTypeName":"图文"},"linkUrl":"http://www.baidu.com","keywordIds":"十九大","description":"胜利召开","editor":null,"releaseTime":1511248663000,"priority":1,"attachmentIds":null,"thumbIds":null,"longitude":null,"latitude":null,"top":1,"releaseTimeStr":"2017-11-21 15:17:43","rangeNowTimeStr":"1天前"}]},{"siteId":1,"status":1,"createTime":1510572090000,"lastModifyTime":1510572092000,"specialContentId":2,"specialId":9,"columnTitle":"自定义栏目标题二","relatedCategoryId":"6","sort":0,"cmsContentList":[{"siteId":1,"status":1,"createTime":1511266895000,"lastModifyTime":1511266899000,"contentId":2,"content":"国家队进球了","author":"kongkenan","title":"世界杯","shortTitle":"新闻标题test","tagIds":null,"contentTypeId":{"siteId":null,"status":1,"createTime":1510741484000,"lastModifyTime":null,"contentTypeId":2,"contentTypeName":"图文"},"linkUrl":"http://www.zhiboba.com","keywordIds":"世界杯","description":"开打啦","editor":null,"releaseTime":1511266889000,"priority":1,"attachmentIds":null,"thumbIds":null,"longitude":null,"latitude":null,"top":1,"releaseTimeStr":"2017-11-21 20:21:29","rangeNowTimeStr":"1天前"}]}]}
     */

    private TitlSeminarBean data;

    public TitlSeminarBean getData() {
        return data;
    }

    public void setData(TitlSeminarBean data) {
        this.data = data;
    }
}
