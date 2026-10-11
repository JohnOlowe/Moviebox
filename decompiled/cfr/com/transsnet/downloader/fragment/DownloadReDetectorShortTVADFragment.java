/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.app.Application;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.baseui.util.c;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVADFragment$a;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVADFragment$interstitialListener$1;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVADFragment$loadInterstitialAd$1;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVADFragment$loadVideoAd$1;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVADFragment$videoListener$1;
import com.transsnet.downloader.fragment.s3;
import com.transsnet.downloader.fragment.t3;
import com.transsnet.downloader.fragment.u3;
import com.transsnet.downloader.util.d0;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import di.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import py.e0;
import ry.f;

public class DownloadReDetectorShortTVADFragment
extends DownloadReDetectorBaseFragment {
    public static final DownloadReDetectorShortTVADFragment$a q;
    private final Lazy l;
    private BiddingVideoManager m;
    private BiddingInterstitialManager n;
    private final DownloadReDetectorShortTVADFragment$videoListener$1 o;
    private final DownloadReDetectorShortTVADFragment$interstitialListener$1 p;

    static {
        DownloadReDetectorShortTVADFragment$a downloadReDetectorShortTVADFragment$a;
        q = downloadReDetectorShortTVADFragment$a = new DownloadReDetectorShortTVADFragment$a(null);
    }

    public DownloadReDetectorShortTVADFragment() {
        Object object = new s3();
        this.l = object = LazyKt.b((Function0)object);
        this.o = object = new DownloadReDetectorShortTVADFragment$videoListener$1(this);
        this.p = object = new DownloadReDetectorShortTVADFragment$interstitialListener$1(this);
    }

    public static /* synthetic */ f H0() {
        return DownloadReDetectorShortTVADFragment.T0();
    }

    public static /* synthetic */ void I0(DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment, View view) {
        DownloadReDetectorShortTVADFragment.Q0(downloadReDetectorShortTVADFragment, view);
    }

    public static /* synthetic */ void J0(DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment, View view) {
        DownloadReDetectorShortTVADFragment.P0(downloadReDetectorShortTVADFragment, view);
    }

    public static final /* synthetic */ BiddingInterstitialManager K0(DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment) {
        return downloadReDetectorShortTVADFragment.n;
    }

    public static final /* synthetic */ BiddingVideoManager L0(DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment) {
        return downloadReDetectorShortTVADFragment.m;
    }

    public static final /* synthetic */ void M0(DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment) {
        downloadReDetectorShortTVADFragment.R0();
    }

    private final f N0() {
        return (f)this.l.getValue();
    }

    private static final void P0(DownloadReDetectorShortTVADFragment object, View object2) {
        if ((object = ((DownloadReDetectorBaseFragment)object).s0()) != null && (object = ((DownloadResourcesDetectorViewModel)object).p()) != null) {
            int n8 = 5;
            object2 = n8;
            ((b0)object).q(object2);
        }
    }

    private static final void Q0(DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment, View object) {
        Object object2 = c.a;
        int n8 = ((View)object).getId();
        long l8 = 1000L;
        if ((n8 = (int)(((c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = downloadReDetectorShortTVADFragment.s0();
        if (object != null && (object = ((DownloadResourcesDetectorViewModel)object).H()) != null) {
            Object object3 = object = ((LiveData)object).f();
            object3 = (String)object;
            if (object3 != null) {
                object2 = downloadReDetectorShortTVADFragment.N0();
                int n9 = 8;
                String string2 = "dialog_minitv_download_unlock";
                String string3 = "1";
                f.b((f)object2, (String)object3, string2, string3, null, n9, null);
            }
        }
        downloadReDetectorShortTVADFragment.S0();
    }

    private final void R0() {
        BiddingInterstitialManager biddingInterstitialManager = this.n;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
        this.n = biddingInterstitialManager = new BiddingInterstitialManager();
        Object object = "ShortTvInterstitialScene";
        biddingInterstitialManager.O0((String)object);
        biddingInterstitialManager = this.n;
        if (biddingInterstitialManager != null) {
            object = this.p;
            biddingInterstitialManager.N0((a)object);
        }
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        DownloadReDetectorShortTVADFragment$loadInterstitialAd$1 downloadReDetectorShortTVADFragment$loadInterstitialAd$1 = new DownloadReDetectorShortTVADFragment$loadInterstitialAd$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, downloadReDetectorShortTVADFragment$loadInterstitialAd$1, 3, null);
    }

    private final void S0() {
        BiddingVideoManager biddingVideoManager = this.m;
        if (biddingVideoManager != null) {
            biddingVideoManager.V();
        }
        this.m = biddingVideoManager = new BiddingVideoManager();
        Object object = "ShortTvVideoScene";
        biddingVideoManager.O0((String)object);
        biddingVideoManager = this.m;
        if (biddingVideoManager != null) {
            object = this.o;
            biddingVideoManager.N0((a)object);
        }
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        DownloadReDetectorShortTVADFragment$loadVideoAd$1 downloadReDetectorShortTVADFragment$loadVideoAd$1 = new DownloadReDetectorShortTVADFragment$loadVideoAd$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, downloadReDetectorShortTVADFragment$loadVideoAd$1, 3, null);
    }

    private static final f T0() {
        f f9 = new f();
        return f9;
    }

    private final void U0() {
        Object object;
        int n8;
        int n9;
        Object object2 = this.s0();
        if (object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).D()) != null) {
            object2 = (String)((LiveData)object2).f();
        } else {
            n9 = 0;
            object2 = null;
        }
        if (object2 == null || (n8 = object2.length()) == 0) {
            n9 = d0.a.e();
            object2 = String.valueOf(n9);
        }
        if ((object = (e0)this.getMViewBinding()) != null && (object = ((e0)object).d) != null) {
            Application application = Utils.a();
            int n10 = R$string.download_short_tv_watch_ad_ep;
            int n11 = 1;
            Object[] objectArray = new Object[n11];
            objectArray[0] = object2;
            object2 = application.getString(n10, objectArray);
            ((TextView)object).setText((CharSequence)object2);
        }
    }

    public e0 O0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = e0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        View.OnClickListener onClickListener;
        this.U0();
        Object object = (e0)this.getMViewBinding();
        if (object != null && (object = ((e0)object).c) != null) {
            onClickListener = new t3(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (e0)this.getMViewBinding()) != null && (object = ((e0)object).e) != null) {
            onClickListener = new u3(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    public void initViewModel() {
    }

    public void onDestroy() {
        super.onDestroy();
        AbsAdBidding absAdBidding = this.m;
        if (absAdBidding != null) {
            absAdBidding.V();
        }
        if ((absAdBidding = this.n) != null) {
            absAdBidding.V();
        }
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        if (!bl) {
            this.U0();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
    }

    public void retryLoadData() {
    }
}

