package com.lcworld.haiwainet.framework.network;

import java.io.Serializable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 读报模块返回数据鸡肋
 */

public class NewspapersBaseResponse implements Serializable {

    private ResultBean result;

    public ResultBean getResult() {
        return result;
    }

    public void setResult(ResultBean result) {
        this.result = result;
    }

}
