package com.transsion.shorttv_pugc.ui.fragment.download;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.utils.b;
import com.transsion.shorttv_pugc.utils.h;
import com.transsion.shorttv_pugc.viewmodel.ShortTvDownloadViewModel;
import ht.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ms.y;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J!\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/transsion/shorttv_pugc/ui/fragment/download/ShortTVDownloadReWatchADFragment;", "Lcom/transsion/shorttv_pugc/ui/fragment/download/ShortTvDownloadReBaseFragment;", "Lms/y;", "<init>", "()V", "", "r0", "p0", "onDestroy", "initViewData", "Landroid/view/LayoutInflater;", "inflater", "m0", "(Landroid/view/LayoutInflater;)Lms/y;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewModel", "initListener", "retryLoadData", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "hidden", "onHiddenChanged", "(Z)V", "Lcom/transsion/shorttv_pugc/utils/b;", "m", "Lkotlin/Lazy;", "l0", "()Lcom/transsion/shorttv_pugc/utils/b;", "shortTVReporter", "Lcom/transsion/ad/bidding/video/BiddingVideoManager;", "n", "Lcom/transsion/ad/bidding/video/BiddingVideoManager;", "videoManager", "Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;", "o", "Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;", "interstitialManager", "p", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class ShortTVDownloadReWatchADFragment extends ShortTvDownloadReBaseFragment<y> {

    /* renamed from: p  reason: collision with root package name */
    public static final a f66434p = new a((DefaultConstructorMarker) null);

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f66435m = LazyKt.b(new u());

    /* renamed from: n  reason: collision with root package name */
    private BiddingVideoManager f66436n;

    /* renamed from: o  reason: collision with root package name */
    private BiddingInterstitialManager f66437o;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ShortTVDownloadReWatchADFragment a() {
            return new ShortTVDownloadReWatchADFragment();
        }

        private a() {
        }
    }

    private final b l0() {
        return (b) this.f66435m.getValue();
    }

    /* access modifiers changed from: private */
    public static final void n0(ShortTVDownloadReWatchADFragment shortTVDownloadReWatchADFragment, View view) {
        b0 e11;
        ShortTvDownloadViewModel h02 = shortTVDownloadReWatchADFragment.h0();
        if (h02 != null && (e11 = h02.e()) != null) {
            e11.q("download_short_tv");
        }
    }

    /* access modifiers changed from: private */
    public static final void o0(ShortTVDownloadReWatchADFragment shortTVDownloadReWatchADFragment, View view) {
        b0 n11;
        String str;
        if (!c.f73788a.a(view.getId(), 1000)) {
            ShortTvDownloadViewModel h02 = shortTVDownloadReWatchADFragment.h0();
            if (!(h02 == null || (n11 = h02.n()) == null || (str = (String) n11.f()) == null)) {
                b.b(shortTVDownloadReWatchADFragment.l0(), str, "dialog_minitv_download_unlock", "1", (String) null, 8, (Object) null);
            }
            shortTVDownloadReWatchADFragment.p0();
        }
    }

    /* access modifiers changed from: private */
    public static final b q0() {
        return new b();
    }

    private final void r0() {
        String str;
        AppCompatTextView appCompatTextView;
        b0 h11;
        ShortTvDownloadViewModel h02 = h0();
        if (h02 == null || (h11 = h02.h()) == null) {
            str = null;
        } else {
            str = (String) h11.f();
        }
        if (str == null || str.length() == 0) {
            str = String.valueOf(h.f66653a.h());
        }
        y yVar = (y) getMViewBinding();
        if (yVar != null && (appCompatTextView = yVar.f75959d) != null) {
            appCompatTextView.setText(Utils.a().getString(R$string.short_tv_download_watch_ad_ep, new Object[]{str}));
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        AppCompatTextView appCompatTextView;
        AppCompatImageView appCompatImageView;
        r0();
        y yVar = (y) getMViewBinding();
        if (!(yVar == null || (appCompatImageView = yVar.f75958c) == null)) {
            appCompatImageView.setOnClickListener(new v(this));
        }
        y yVar2 = (y) getMViewBinding();
        if (yVar2 != null && (appCompatTextView = yVar2.f75960e) != null) {
            appCompatTextView.setOnClickListener(new w(this));
        }
    }

    /* renamed from: m0 */
    public y getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        y c11 = y.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingVideoManager biddingVideoManager = this.f66436n;
        if (biddingVideoManager != null) {
            biddingVideoManager.V();
        }
        BiddingInterstitialManager biddingInterstitialManager = this.f66437o;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (!z10) {
            r0();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
    }

    private final void p0() {
    }

    public void initListener() {
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }
}
