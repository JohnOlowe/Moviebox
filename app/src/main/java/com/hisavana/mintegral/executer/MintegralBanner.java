package com.hisavana.mintegral.executer;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.cloud.sdk.commonutil.util.e;
import com.hisavana.common.base.BaseBanner;
import com.hisavana.common.bean.Network;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.utils.AdLogUtil;
import com.hisavana.mintegral.check.MBridgeSDKManager;
import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import java.lang.ref.WeakReference;

/* compiled from: source */
public class MintegralBanner extends BaseBanner {
    private MBBannerView d;
    private BannerAdListener e = new MintegralBanner$1(this);
    private BannerSize f;

    /* access modifiers changed from: protected */
    public void showBanner() {
    }

    public void pauseAd() {
        MBBannerView mBBannerView = this.d;
        if (mBBannerView != null) {
            mBBannerView.onPause();
        }
    }

    public void resumeAd() {
        MBBannerView mBBannerView = this.d;
        if (mBBannerView != null) {
            mBBannerView.onResume();
        }
    }

    public MintegralBanner(Context context, Network network, int i) {
        super(context, network);
        if (i == 0) {
            this.f = new BannerSize(4, 0, 0);
        } else if (i == 1) {
            this.f = new BannerSize(5, 320, 100);
        } else if (i == 2) {
            this.f = new BannerSize(2, 0, 0);
        } else if (i != 3) {
            this.f = new BannerSize(4, 0, 0);
        } else {
            this.f = new BannerSize(2, 0, 0);
        }
    }

    public void destroyAd() {
        super.destroyAd();
        AdLogUtil Log = AdLogUtil.Log();
        Log.d("mintegral_log", "destroy" + getLogString());
    }

    public int dpToPx(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* access modifiers changed from: protected */
    public View getBanner() {
        WeakReference weakReference;
        AdLogUtil Log = AdLogUtil.Log();
        Log.d("mintegral_log", "getBanner " + this.d);
        if (!(this.d != null || (weakReference = this.mContext) == null || weakReference.get() == null)) {
            MBBannerView mBBannerView = new MBBannerView(com.cloud.sdk.commonutil.util.e.a());
            this.d = mBBannerView;
            mBBannerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        return this.d;
    }

    /* access modifiers changed from: protected */
    public void onBannerDestroy() {
        AdLogUtil.Log().d("mintegral_log", "onBannerDestroy");
        MBBannerView mBBannerView = this.d;
        if (mBBannerView != null) {
            mBBannerView.release();
            this.d = null;
        }
        this.e = null;
    }

    /* access modifiers changed from: protected */
    public void onBannerLoad() {
        Network network;
        String str;
        AdLogUtil.Log().d("mintegral_log", "onBannerLoad");
        if (MBridgeSDKManager.getInstance().getCurrentState() == MBridgeSDKManager.MBridgeSDKInitializeState.SDK_STATE_INITIALIZE_SUCCESS) {
            if (!(this.d == null || (network = this.mNetwork) == null || TextUtils.isEmpty(network.getCodeSeatId()) || this.e == null)) {
                if (this.mNetwork.getBidInfo() != null) {
                    str = this.mNetwork.getBidInfo().getPayload();
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    this.d.init(this.f, "", this.mNetwork.getCodeSeatId());
                    this.d.setBannerAdListener(this.e);
                    this.d.loadFromBid(this.mNetwork.getBidInfo().getPayload());
                    return;
                }
            }
            adFailedToLoad(new TAdErrorCode(30003, "Mintegral Ads failed to load ad error with param is empty"));
            return;
        }
        adFailedToLoad(new TAdErrorCode(30001, "Mintegral Ads failed to load ad error with param empty"));
        AdLogUtil.Log().d("mintegral_log", "init onError ");
    }

    static /* synthetic */ void a(MintegralBanner b) { b.adClosed(); }
    static /* synthetic */ void b(MintegralBanner b, TAdErrorCode c) { b.adFailedToLoad(c); }
}
