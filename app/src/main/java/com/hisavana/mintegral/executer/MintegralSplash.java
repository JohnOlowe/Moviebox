package com.hisavana.mintegral.executer;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.cloud.sdk.commonutil.util.e;
import com.cloud.sdk.commonutil.util.h;
import com.hisavana.common.base.BaseSplash;
import com.hisavana.common.base.WrapTadView;
import com.hisavana.common.bean.Network;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.utils.AdLogUtil;
import com.mbridge.msdk.out.MBSplashHandler;
import com.mbridge.msdk.out.MBSplashLoadListener;
import com.mbridge.msdk.out.MBSplashShowListener;

/* compiled from: source */
public class MintegralSplash extends BaseSplash {
    private MBSplashHandler d;
    private MBSplashLoadListener e = new MintegralSplash$1(this);
    private MBSplashShowListener f = new MintegralSplash$2(this);
    private String g;

    public void onSplashShow() {
    }

    /* access modifiers changed from: protected */
    public void onSplashStartLoad() {
    }

    public void addLogoLayout(View view) {
        int i;
        float f2;
        if (view != null && this.d != null) {
            int f3 = h.f();
            if (f3 > 0) {
                Float f4 = this.mLogoLayoutHeightRatio;
                if (f4 != null) {
                    f2 = f4.floatValue();
                } else {
                    f2 = getLogoHeightDefaultRatio();
                }
                AdLogUtil Log = AdLogUtil.Log();
                Log.i("mintegral_log", "mediation sdk mintegral addLogoLayout heightRatio = " + f2);
                i = (int) (((float) f3) * f2);
            } else {
                i = 0;
            }
            if (i != 0) {
                this.d.setLogoView(view, h.g(), i);
            }
        }
    }

    public void pauseAd() {
        MBSplashHandler mBSplashHandler = this.d;
        if (mBSplashHandler != null) {
            mBSplashHandler.onPause();
        }
    }

    public void resumeAd() {
        MBSplashHandler mBSplashHandler = this.d;
        if (mBSplashHandler != null) {
            mBSplashHandler.onResume();
        }
    }

    public MintegralSplash(Context context, Network network) {
        super(context, network);
    }

    public void destroyAd() {
        super.destroyAd();
        MBSplashHandler mBSplashHandler = this.d;
        if (mBSplashHandler != null) {
            mBSplashHandler.onDestroy();
        }
        AdLogUtil Log = AdLogUtil.Log();
        Log.d("mintegral_log", "destroy" + getLogString());
    }

    /* access modifiers changed from: protected */
    public View getSplash() {
        AdLogUtil.Log().d("mintegral_log", "onSplashLoad");
        if (com.cloud.sdk.commonutil.util.e.a() != null) {
            return new View(com.cloud.sdk.commonutil.util.e.a().getApplicationContext());
        }
        return null;
    }

    public void show(WrapTadView wrapTadView, String str, String str2) {
        logTrigerShow(str, str2);
        if (this.d == null || wrapTadView == null || TextUtils.isEmpty(this.g) || !this.d.isReady(this.g)) {
            onAdShowError(new TAdErrorCode(50001, "Mintegral Ads failed to load ad with error message: mbSplashHandler is null"));
            AdLogUtil.Log().d("mintegral_log", "onAdShowError");
            return;
        }
        addLogoLayout(getLogoLayout());
        this.d.show(wrapTadView, this.g);
        AdLogUtil.Log().d("mintegral_log", "show");
    }

    static /* synthetic */ void a(MintegralSplash x) { x.onSkipClick(); }
    static /* synthetic */ void b(MintegralSplash x, TAdErrorCode c) { x.adFailedToLoad(c); }
    static /* synthetic */ void c(MintegralSplash x) { x.onTimeReach(); }
    static /* synthetic */ void d(MintegralSplash x, TAdErrorCode c) { x.onAdShowError(c); }
    static /* synthetic */ void e(MintegralSplash x) { x.adClosed(); }
}
