package mvp.cn.common;

/**
 * 可以通过点击其他位置进行主动刷新的mvpview
 */
public interface DoClickRefreshMvpView extends MvpView {
    void doClickRefresh();
}
