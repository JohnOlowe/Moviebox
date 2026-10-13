package com.hisavana.mintegral.executer;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.cloud.sdk.commonutil.util.e;
import com.hisavana.common.base.BaseInterstitial;
import com.hisavana.common.bean.AdMuteStatus;
import com.hisavana.common.bean.Network;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.utils.AdLogUtil;
import com.mbridge.msdk.newinterstitial.out.MBBidNewInterstitialHandler;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;

/* compiled from: source */
public class MintegralInterstitial extends BaseInterstitial {
    private boolean d = false;
    private MBBidNewInterstitialHandler e;
    private NewInterstitialListener f;

    /* access modifiers changed from: protected */
    public void initInterstitial() {
    }

    public boolean isLoaded() {
        return this.d;
    }

    /* access modifiers changed from: protected */
    public void onInterstitialShow(Activity activity) {
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler = this.e;
        if (mBBidNewInterstitialHandler == null || !mBBidNewInterstitialHandler.isBidReady()) {
            onAdShowError(TAdErrorCode.ERROR_SHOW_EXCEPTION);
            AdLogUtil.Log().e("mintegral_log", "Mintegral Ads failed to show");
            return;
        }
        this.e.showFromBid();
    }

    /* access modifiers changed from: protected */
    public void onInterstitialStartLoad() {
        String str;
        Network network = this.mNetwork;
        if (!(network == null || TextUtils.isEmpty(network.getCodeSeatId()) || this.f == null)) {
            if (this.mNetwork.getBidInfo() != null) {
                str = this.mNetwork.getBidInfo().getPayload();
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                MBBidNewInterstitialHandler mBBidNewInterstitialHandler = new MBBidNewInterstitialHandler(com.cloud.sdk.commonutil.util.e.a(), "", this.mNetwork.getCodeSeatId());
                this.e = mBBidNewInterstitialHandler;
                mBBidNewInterstitialHandler.setInterstitialVideoListener(this.f);
                int i = 1;
                this.d = true;
                this.e.loadFromBid(this.mNetwork.getBidInfo().getPayload());
                MBBidNewInterstitialHandler mBBidNewInterstitialHandler2 = this.e;
                if (!AdMuteStatus.MUTE_ALL) {
                    i = 2;
                }
                mBBidNewInterstitialHandler2.playVideoMute(i);
                return;
            }
        }
        adFailedToLoad(new TAdErrorCode(30003, "Mintegral Ads failed to load ad error with param empty "));
    }

    public MintegralInterstitial(Context context, Network network) {
        super(context, network);
    }

    public void destroyAd() {
        super.destroyAd();
        this.e = null;
        this.f = null;
        this.d = false;
        AdLogUtil Log = AdLogUtil.Log();
        Log.d("mintegral_log", "destroy" + getLogString());
    }

    static /* synthetic */ void a(MintegralInterstitial x) { x.adClosed(); }
    static /* synthetic */ void b(MintegralInterstitial x, TAdErrorCode c) { x.adFailedToLoad(c); }
    static /* synthetic */ void c(MintegralInterstitial x, TAdErrorCode c) { x.onAdShowError(c); }
}
