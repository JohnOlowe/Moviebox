package com.transsnet.downloader.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.baseui.util.c;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.util.d0;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import py.e0;
import ry.f;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0007*\u0002-1\b\u0017\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J!\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadReDetectorShortTVADFragment;", "Lcom/transsnet/downloader/fragment/DownloadReDetectorBaseFragment;", "Lpy/e0;", "<init>", "()V", "", "U0", "S0", "R0", "onDestroy", "initViewData", "Landroid/view/LayoutInflater;", "inflater", "O0", "(Landroid/view/LayoutInflater;)Lpy/e0;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewModel", "initListener", "retryLoadData", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "hidden", "onHiddenChanged", "(Z)V", "Lry/f;", "l", "Lkotlin/Lazy;", "N0", "()Lry/f;", "shortTVReporter", "Lcom/transsion/ad/bidding/video/BiddingVideoManager;", "m", "Lcom/transsion/ad/bidding/video/BiddingVideoManager;", "videoManager", "Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;", "n", "Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;", "interstitialManager", "com/transsnet/downloader/fragment/DownloadReDetectorShortTVADFragment$videoListener$1", "o", "Lcom/transsnet/downloader/fragment/DownloadReDetectorShortTVADFragment$videoListener$1;", "videoListener", "com/transsnet/downloader/fragment/DownloadReDetectorShortTVADFragment$interstitialListener$1", "p", "Lcom/transsnet/downloader/fragment/DownloadReDetectorShortTVADFragment$interstitialListener$1;", "interstitialListener", "q", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public class DownloadReDetectorShortTVADFragment extends DownloadReDetectorBaseFragment<e0> {

    /* renamed from: q  reason: collision with root package name */
    public static final a f71048q = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f71049l = LazyKt.b(new s3());
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public BiddingVideoManager f71050m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public BiddingInterstitialManager f71051n;

    /* renamed from: o  reason: collision with root package name */
    private final DownloadReDetectorShortTVADFragment$videoListener$1 f71052o = new DownloadReDetectorShortTVADFragment$videoListener$1(this);

    /* renamed from: p  reason: collision with root package name */
    private final DownloadReDetectorShortTVADFragment$interstitialListener$1 f71053p = new DownloadReDetectorShortTVADFragment$interstitialListener$1(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadReDetectorShortTVADFragment a() {
            return new DownloadReDetectorShortTVADFragment();
        }

        private a() {
        }
    }

    private final f N0() {
        return (f) this.f71049l.getValue();
    }

    /* access modifiers changed from: private */
    public static final void P0(DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment, View view) {
        b0 p11;
        DownloadResourcesDetectorViewModel s02 = downloadReDetectorShortTVADFragment.s0();
        if (s02 != null && (p11 = s02.p()) != null) {
            p11.q(5);
        }
    }

    /* access modifiers changed from: private */
    public static final void Q0(DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment, View view) {
        b0 H;
        String str;
        if (!c.f52699a.a(view.getId(), 1000)) {
            DownloadResourcesDetectorViewModel s02 = downloadReDetectorShortTVADFragment.s0();
            if (!(s02 == null || (H = s02.H()) == null || (str = (String) H.f()) == null)) {
                f.b(downloadReDetectorShortTVADFragment.N0(), str, "dialog_minitv_download_unlock", "1", (String) null, 8, (Object) null);
            }
            downloadReDetectorShortTVADFragment.S0();
        }
    }

    /* access modifiers changed from: private */
    public final void R0() {
        BiddingInterstitialManager biddingInterstitialManager = this.f71051n;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
        BiddingInterstitialManager biddingInterstitialManager2 = new BiddingInterstitialManager();
        this.f71051n = biddingInterstitialManager2;
        biddingInterstitialManager2.O0("ShortTvInterstitialScene");
        BiddingInterstitialManager biddingInterstitialManager3 = this.f71051n;
        if (biddingInterstitialManager3 != null) {
            biddingInterstitialManager3.N0(this.f71053p);
        }
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadReDetectorShortTVADFragment$loadInterstitialAd$1(this, (Continuation<? super DownloadReDetectorShortTVADFragment$loadInterstitialAd$1>) null), 3, (Object) null);
    }

    private final void S0() {
        BiddingVideoManager biddingVideoManager = this.f71050m;
        if (biddingVideoManager != null) {
            biddingVideoManager.V();
        }
        BiddingVideoManager biddingVideoManager2 = new BiddingVideoManager();
        this.f71050m = biddingVideoManager2;
        biddingVideoManager2.O0("ShortTvVideoScene");
        BiddingVideoManager biddingVideoManager3 = this.f71050m;
        if (biddingVideoManager3 != null) {
            biddingVideoManager3.N0(this.f71052o);
        }
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadReDetectorShortTVADFragment$loadVideoAd$1(this, (Continuation<? super DownloadReDetectorShortTVADFragment$loadVideoAd$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final f T0() {
        return new f();
    }

    private final void U0() {
        String str;
        AppCompatTextView appCompatTextView;
        b0 D;
        DownloadResourcesDetectorViewModel s02 = s0();
        if (s02 == null || (D = s02.D()) == null) {
            str = null;
        } else {
            str = (String) D.f();
        }
        if (str == null || str.length() == 0) {
            str = String.valueOf(d0.f71898a.e());
        }
        e0 e0Var = (e0) getMViewBinding();
        if (e0Var != null && (appCompatTextView = e0Var.f76389d) != null) {
            appCompatTextView.setText(Utils.a().getString(R$string.download_short_tv_watch_ad_ep, new Object[]{str}));
        }
    }

    /* renamed from: O0 */
    public e0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        e0 c11 = e0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        AppCompatTextView appCompatTextView;
        AppCompatImageView appCompatImageView;
        U0();
        e0 e0Var = (e0) getMViewBinding();
        if (!(e0Var == null || (appCompatImageView = e0Var.f76388c) == null)) {
            appCompatImageView.setOnClickListener(new t3(this));
        }
        e0 e0Var2 = (e0) getMViewBinding();
        if (e0Var2 != null && (appCompatTextView = e0Var2.f76390e) != null) {
            appCompatTextView.setOnClickListener(new u3(this));
        }
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingVideoManager biddingVideoManager = this.f71050m;
        if (biddingVideoManager != null) {
            biddingVideoManager.V();
        }
        BiddingInterstitialManager biddingInterstitialManager = this.f71051n;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (!z10) {
            U0();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
    }

    public void initListener() {
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }
}
