package com.hisavana.mintegral.executer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.hisavana.common.base.BaseNative;
import com.hisavana.common.bean.AdNativeInfo;
import com.hisavana.common.bean.Network;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.utils.AdLogUtil;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBBidNativeHandler;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.out.OnMBMediaViewListenerPlus;
import java.util.List;

/* compiled from: source */
public class MintegralNative extends BaseNative {
    private MBBidNativeHandler d;
    private NativeListener.NativeAdListener e = new MintegralNative$1(this);
    private OnMBMediaViewListenerPlus f = new MintegralNative$2(this);
    /* access modifiers changed from: private */
    public AdNativeInfo g;

    /* access modifiers changed from: protected */
    public void initNative() {
    }

    /* access modifiers changed from: protected */
    public void onNativeAdStartLoad() {
    }

    public void unregisterView(@NonNull AdNativeInfo adNativeInfo) {
    }

    public OnMBMediaViewListenerPlus getOnMBMediaViewListenerPlus() {
        return this.f;
    }

    public MintegralNative(Context context, Network network, int i) {
        super(context, network, i);
    }

    public void destroyAd() {
        super.destroyAd();
        MBBidNativeHandler mBBidNativeHandler = this.d;
        if (mBBidNativeHandler != null) {
            mBBidNativeHandler.bidRelease();
        }
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        AdLogUtil Log = AdLogUtil.Log();
        Log.d("mintegral_log", "destroy" + getLogString());
    }

    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, AdNativeInfo adNativeInfo) {
        logTrigerShow(adNativeInfo);
        this.g = adNativeInfo;
        if (this.d == null || adNativeInfo == null || adNativeInfo.getNativeAdWrapper() == null || adNativeInfo.getNativeAdWrapper().getNativeAd() == null || !(adNativeInfo.getNativeAdWrapper().getNativeAd() instanceof Campaign)) {
            onAdShowError(adNativeInfo, TAdErrorCode.ERROR_SHOW_EXCEPTION);
            AdLogUtil.Log().e("mintegral_log", "registerViewForInteraction error");
            return;
        }
        this.d.registerView(viewGroup, list, (Campaign) adNativeInfo.getNativeAdWrapper().getNativeAd());
        setNativeCloseListener(viewGroup, adNativeInfo);
    }

    static /* synthetic */ int a(MintegralNative x) { return x.mAdt; }
    static /* synthetic */ int b(MintegralNative x, com.hisavana.common.bean.TAdNativeInfo i) { return x.filter(i); }
    static /* synthetic */ void c(MintegralNative x, TAdErrorCode c) { x.adFailedToLoad(c); }
    static /* synthetic */ List d(MintegralNative x) { return x.mNatives; }
    static /* synthetic */ void e(MintegralNative x, TAdErrorCode c) { x.adFailedToLoad(c); }
    static /* synthetic */ List f(MintegralNative x) { return x.mNatives; }
    static /* synthetic */ List g(MintegralNative x) { return x.mNatives; }
    static /* synthetic */ AdNativeInfo h(MintegralNative x) { return x.g; }
}
