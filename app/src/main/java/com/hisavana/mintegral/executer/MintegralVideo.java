package com.hisavana.mintegral.executer;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.cloud.sdk.commonutil.util.e;
import com.hisavana.common.base.BaseVideo;
import com.hisavana.common.bean.AdMuteStatus;
import com.hisavana.common.bean.Network;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.utils.AdLogUtil;
import com.mbridge.msdk.out.MBBidRewardVideoHandler;
import com.mbridge.msdk.out.RewardVideoListener;

/* compiled from: source */
public class MintegralVideo extends BaseVideo {
    private boolean d = false;
    private MBBidRewardVideoHandler e;
    private RewardVideoListener f;

    /* access modifiers changed from: protected */
    public void initVideo() {
    }

    public boolean isLoaded() {
        return this.d;
    }

    /* access modifiers changed from: protected */
    public void onVideoShow(Activity activity) {
        MBBidRewardVideoHandler mBBidRewardVideoHandler = this.e;
        if (mBBidRewardVideoHandler == null || !mBBidRewardVideoHandler.isBidReady()) {
            onAdShowError(TAdErrorCode.ERROR_SHOW_EXCEPTION);
            AdLogUtil.Log().d("mintegral_log", "Mintergral Ads failed to show");
            return;
        }
        this.e.showFromBid();
    }

    /* access modifiers changed from: protected */
    public void onVideoStartLoad() {
        String str;
        int i;
        Network network = this.mNetwork;
        if (!(network == null || TextUtils.isEmpty(network.getCodeSeatId()) || this.f == null)) {
            if (this.mNetwork.getBidInfo() != null) {
                str = this.mNetwork.getBidInfo().getPayload();
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                MBBidRewardVideoHandler mBBidRewardVideoHandler = new MBBidRewardVideoHandler(com.cloud.sdk.commonutil.util.e.a(), "", this.mNetwork.getCodeSeatId());
                this.e = mBBidRewardVideoHandler;
                mBBidRewardVideoHandler.setRewardVideoListener(this.f);
                this.e.loadFromBid(this.mNetwork.getBidInfo().getPayload());
                MBBidRewardVideoHandler mBBidRewardVideoHandler2 = this.e;
                if (AdMuteStatus.MUTE_ALL) {
                    i = 1;
                } else {
                    i = 2;
                }
                mBBidRewardVideoHandler2.playVideoMute(i);
                this.d = true;
                return;
            }
        }
        adFailedToLoad(new TAdErrorCode(30003, "Mintegral Ads failed to load ad error with params empty"));
    }

    public MintegralVideo(Context context, Network network) {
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

    static /* synthetic */ void a(MintegralVideo x) { x.onReward(); }
    static /* synthetic */ void b(MintegralVideo x, TAdErrorCode c) { x.adFailedToLoad(c); }
    static /* synthetic */ void c(MintegralVideo x) { x.adClosed(); }
    static /* synthetic */ void d(MintegralVideo x, TAdErrorCode c) { x.onAdShowError(c); }
}
