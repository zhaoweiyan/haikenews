/*
 * 官网地站:http://www.mob.com
 * 技术支持QQ: 4006852216
 * 官方微信:ShareSDK   （如果发布新版本的话，我们将会第一时间通过微信将版本更新内容推送给您。如果使用过程中有任何问题，也可以通过微信与我们取得联系，我们将会在24小时内给予回复）
 *
 * Copyright (c) 2013年 mob.com. All rights reserved.
 */

package com.lcworld.haiwainet.wxapi;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.receiver.WXCodeEvent;
import com.lcworld.haiwainet.ui.URLReceiveActivity;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.main.SplashActivity;
import com.lcworld.haiwainet.ui.utils.Utils;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.modelmsg.ShowMessageFromWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

import org.greenrobot.eventbus.EventBus;

import cn.sharesdk.wechat.utils.WXAppExtendObject;
import cn.sharesdk.wechat.utils.WechatHandlerActivity;

/**
 * 微信客户端回调activity示例
 */
public class WXEntryActivity extends WechatHandlerActivity implements IWXAPIEventHandler {

    private IWXAPI api;
    private String wxCode;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 通过WXAPIFactory工厂，获取IWXAPI的实例
        api = WXAPIFactory.createWXAPI(this, Constants.WECHAT_APP_ID, false);

        api.handleIntent(getIntent(), this);

    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        api.handleIntent(intent, this);
    }

    @Override
    public void onReq(BaseReq req) {
        //获取开放标签传递的extinfo数据逻辑
        if (req.getType() == ConstantsAPI.COMMAND_SHOWMESSAGE_FROM_WX && req instanceof ShowMessageFromWX.Req) {
            ShowMessageFromWX.Req showReq = (ShowMessageFromWX.Req) req;
            WXMediaMessage mediaMsg = showReq.message;
            String extInfo = mediaMsg.messageExt;
            /**
             * 微信浏览器呼起app
             * 当app被杀掉的情况下，微信浏览器是无法直接呼起app的，所以需要在这里加一道手续，在这里呼起app
             */
            LogUtils.d("extInfo=" + extInfo);

            Intent intent = new Intent(WXEntryActivity.this, URLReceiveActivity.class);

            if (StringUtil.isNotNull(extInfo)) {
                intent.setData(Uri.parse(extInfo));
            }

            startActivity(intent);
            finish();

        }
    }

    @Override
    public void onResp(BaseResp resp) {
        switch (resp.errCode) {
            case BaseResp.ErrCode.ERR_OK:
                if (resp.getType() == ConstantsAPI.COMMAND_SENDAUTH) {
                    if (resp instanceof SendAuth.Resp) {
                        String code = ((SendAuth.Resp) resp).code;
                        if (!Utils.getIsAccountSet()) {
                            RetrofitUtils.thirdpartlogin2(Constants.Login_Wechat, code, null).subscribe(new RxSubscriberCallBack<BaseDataResponse<LoginBean>>(null) {

                                @Override
                                public void onFailed(String message) {
                                    EventBus.getDefault().post(new MessageEvent(MessageEvent.LOGIN_WECHAT, message));
                                }

                                @Override
                                public void onSuccess(BaseDataResponse<LoginBean> mResponse) {
                                    EventBus.getDefault().post(new MessageEvent(MessageEvent.LOGIN_WECHAT, mResponse.getData()));
                                }
                            });
                        } else {
                            if (wxCode == null || !wxCode.equals(code)) {
                                EventBus.getDefault().post(new WXCodeEvent(code));
                                wxCode = code;
                            }
                        }
                    }
                }
                finish();
                break;
            case BaseResp.ErrCode.ERR_USER_CANCEL:
            case BaseResp.ErrCode.ERR_AUTH_DENIED:
                EventBus.getDefault().post(new WXCodeEvent(null));
                finish();
                break;
            default:
                EventBus.getDefault().post(new WXCodeEvent(null));
                finish();
                break;
        }
    }


}


