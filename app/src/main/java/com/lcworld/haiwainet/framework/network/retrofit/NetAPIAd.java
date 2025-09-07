package com.lcworld.haiwainet.framework.network.retrofit;

import com.lcworld.haiwainet.ali.AdvertOutBean;
import com.lcworld.haiwainet.framework.bean.PublishCommentBean;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.attention.bean.AttentionDeatilsResponse;
import com.lcworld.haiwainet.ui.attention.bean.AttentionResponse;
import com.lcworld.haiwainet.ui.attention.bean.DynamicdetailsResponse;
import com.lcworld.haiwainet.ui.attention.bean.MemberTopicsResponse;
import com.lcworld.haiwainet.ui.attention.bean.PersonageResponse;
import com.lcworld.haiwainet.ui.attention.response.NewsPostChildResponse;
import com.lcworld.haiwainet.ui.circle.bean.AttentionCircleBean;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.bean.AbordListResponse;
import com.lcworld.haiwainet.ui.home.bean.AdResponse;
import com.lcworld.haiwainet.ui.home.bean.AppointmentBean;
import com.lcworld.haiwainet.ui.home.bean.AtlasBean;
import com.lcworld.haiwainet.ui.home.bean.ChildChannelResponse;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.ContentListResponse;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeBean;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeFigureBean;
import com.lcworld.haiwainet.ui.home.bean.FlashBean;
import com.lcworld.haiwainet.ui.home.bean.LiveMessageBean;
import com.lcworld.haiwainet.ui.home.bean.NewsFlashBean;
import com.lcworld.haiwainet.ui.home.bean.OtherNewsResponse;
import com.lcworld.haiwainet.ui.home.bean.PushData;
import com.lcworld.haiwainet.ui.home.bean.ReplyCommentBean;
import com.lcworld.haiwainet.ui.home.bean.ScanLoginBean;
import com.lcworld.haiwainet.ui.home.bean.SecurityReminderBean;
import com.lcworld.haiwainet.ui.home.bean.SmallVideoDetailResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdVertBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.HWPaperDetailResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.TitleResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.DirectoryResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.HWDriectoryResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.HWLayoutResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutResponse;
import com.lcworld.haiwainet.ui.home.response.CommtentDatailsResponse;
import com.lcworld.haiwainet.ui.home.response.HotSelectedResponse;
import com.lcworld.haiwainet.ui.home.response.NewChannelResponse;
import com.lcworld.haiwainet.ui.home.response.NewsDetailsResponse;
import com.lcworld.haiwainet.ui.home.response.NewsPostResponse;
import com.lcworld.haiwainet.ui.home.response.NewsResponse;
import com.lcworld.haiwainet.ui.home.response.NewsTagResponse;
import com.lcworld.haiwainet.ui.home.response.SearchHaikeHaoResponse;
import com.lcworld.haiwainet.ui.home.response.SearchHotKeyResponse;
import com.lcworld.haiwainet.ui.home.response.SearchNewsResponse;
import com.lcworld.haiwainet.ui.home.response.SemiColumnBeanResponse;
import com.lcworld.haiwainet.ui.home.response.SpecialDetailResponse;
import com.lcworld.haiwainet.ui.home.response.TitlSeminarResponse;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.PhoneNumberExistResponse;
import com.lcworld.haiwainet.ui.login.bean.ProtocolBean;
import com.lcworld.haiwainet.ui.login.bean.TokenBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.login.bean.VerificationCodeResponse;
import com.lcworld.haiwainet.ui.main.bean.AppUpdateResponse;
import com.lcworld.haiwainet.ui.main.bean.AuthInfoResponse;
import com.lcworld.haiwainet.ui.main.bean.FilesResponse;
import com.lcworld.haiwainet.ui.main.bean.HuatiBean;
import com.lcworld.haiwainet.ui.main.bean.HuatiFreshResponse;
import com.lcworld.haiwainet.ui.main.bean.OSSResponse;
import com.lcworld.haiwainet.ui.main.bean.ProtocolBeanAbstract;
import com.lcworld.haiwainet.ui.main.bean.PublishResponseBean;
import com.lcworld.haiwainet.ui.main.bean.PutImagesResponse;
import com.lcworld.haiwainet.ui.main.bean.SearchHuatiResponse;
import com.lcworld.haiwainet.ui.main.bean.ShieldItemDataResponse;
import com.lcworld.haiwainet.ui.main.bean.ThemeColor;
import com.lcworld.haiwainet.ui.main.bean.VideoUploadBean;
import com.lcworld.haiwainet.ui.mine.bean.AbroadStudyResponse;
import com.lcworld.haiwainet.ui.mine.bean.AddressResponse;
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean;
import com.lcworld.haiwainet.ui.mine.bean.CoupleBackResponse;
import com.lcworld.haiwainet.ui.mine.bean.MessageAllCountBean;
import com.lcworld.haiwainet.ui.mine.bean.MessageDetailResponse;
import com.lcworld.haiwainet.ui.mine.bean.MyConcernsResponse;
import com.lcworld.haiwainet.ui.mine.bean.MyMsgResponse;
import com.lcworld.haiwainet.ui.mine.bean.MyPersonalResponse;
import com.lcworld.haiwainet.ui.mine.bean.MyTracksResponse;
import com.lcworld.haiwainet.ui.mine.bean.ProvincesBean;
import com.lcworld.haiwainet.ui.mine.bean.QuestionClassResponse;
import com.lcworld.haiwainet.ui.mine.bean.SchoolBean;
import com.lcworld.haiwainet.ui.mine.bean.ThirdBindingBean;
import com.lcworld.haiwainet.ui.mine.bean.ThirdBindingListBean;
import com.lcworld.haiwainet.ui.mine.bean.UserDetailsResponse;
import com.lcworld.haiwainet.ui.nearby.bean.EventContent;
import com.lcworld.haiwainet.ui.nearby.bean.IndexMapResponse;
import com.lcworld.haiwainet.ui.nearby.bean.PersonResponse;
import com.lcworld.haiwainet.ui.nearby.bean.PlaceResponse;
import com.lcworld.haiwainet.ui.nearby.bean.TopicsResponse;
import com.lcworld.haiwainet.ui.nearby.bean.TopicsResponseNew;
import com.lcworld.haiwainet.ui.nearby.bean.TrajectoryContent;
import com.lcworld.haiwainet.ui.video.bean.ColumnBean;
import com.lcworld.haiwainet.ui.video.bean.TopCircleCardBean;
import com.lcworld.haiwainet.ui.video.response.AttentionBean;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.List;
import java.util.Map;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.HTTP;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;
import retrofit2.http.Streaming;
import retrofit2.http.Url;
import rx.Observable;

/**
 * Created by hh on 2017/5/12.
 */

public interface NetAPIAd {

    /**
     * 单独广告
     */
//    @GET(ApiConfig.AD_NET)
//    Observable<BaseDataResponse<AdVertBean>> getAdVert(@QueryMap Map<String, Object> map);

    /**
     * 广告系统单独举报接口
     *
     * @param body
     * @return
     */
    @POST(ApiConfig.URL_REPORT_AD)
    Observable<BaseResponse> reportAd(@Body RequestBody body);
    /**
     * 广告系统单独不感兴趣接口
     *
     * @param body
     * @return
     */
    @POST(ApiConfig.URL_UNINTEREST_AD)
    Observable<BaseResponse> uninterestAd(@Body RequestBody body);
}
