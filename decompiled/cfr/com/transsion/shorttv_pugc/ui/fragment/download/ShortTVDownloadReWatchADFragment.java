/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment.download;

import android.app.Application;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReWatchADFragment$a;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTvDownloadReBaseFragment;
import com.transsion.shorttv_pugc.ui.fragment.download.u;
import com.transsion.shorttv_pugc.ui.fragment.download.v;
import com.transsion.shorttv_pugc.ui.fragment.download.w;
import com.transsion.shorttv_pugc.utils.b;
import com.transsion.shorttv_pugc.utils.h;
import com.transsion.shorttv_pugc.viewmodel.ShortTvDownloadViewModel;
import ht.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.y;

public class ShortTVDownloadReWatchADFragment
extends ShortTvDownloadReBaseFragment {
    public static final ShortTVDownloadReWatchADFragment$a p;
    private final Lazy m;
    private BiddingVideoManager n;
    private BiddingInterstitialManager o;

    static {
        ShortTVDownloadReWatchADFragment$a shortTVDownloadReWatchADFragment$a;
        p = shortTVDownloadReWatchADFragment$a = new ShortTVDownloadReWatchADFragment$a(null);
    }

    public ShortTVDownloadReWatchADFragment() {
        Object object = new u();
        this.m = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ b i0() {
        return ShortTVDownloadReWatchADFragment.q0();
    }

    public static /* synthetic */ void j0(ShortTVDownloadReWatchADFragment shortTVDownloadReWatchADFragment, View view) {
        ShortTVDownloadReWatchADFragment.o0(shortTVDownloadReWatchADFragment, view);
    }

    public static /* synthetic */ void k0(ShortTVDownloadReWatchADFragment shortTVDownloadReWatchADFragment, View view) {
        ShortTVDownloadReWatchADFragment.n0(shortTVDownloadReWatchADFragment, view);
    }

    private final b l0() {
        return (b)this.m.getValue();
    }

    private static final void n0(ShortTVDownloadReWatchADFragment object, View object2) {
        if ((object = ((ShortTvDownloadReBaseFragment)object).h0()) != null && (object = ((ShortTvDownloadViewModel)object).e()) != null) {
            object2 = "download_short_tv";
            ((b0)object).q(object2);
        }
    }

    private static final void o0(ShortTVDownloadReWatchADFragment shortTVDownloadReWatchADFragment, View object) {
        Object object2 = c.a;
        int n8 = ((View)object).getId();
        long l8 = 1000L;
        if ((n8 = (int)(((c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = shortTVDownloadReWatchADFragment.h0();
        if (object != null && (object = ((ShortTvDownloadViewModel)object).n()) != null) {
            Object object3 = object = ((LiveData)object).f();
            object3 = (String)object;
            if (object3 != null) {
                object2 = shortTVDownloadReWatchADFragment.l0();
                int n9 = 8;
                String string2 = "dialog_minitv_download_unlock";
                String string3 = "1";
                b.b((b)object2, (String)object3, string2, string3, null, n9, null);
            }
        }
        shortTVDownloadReWatchADFragment.p0();
    }

    private final void p0() {
    }

    private static final b q0() {
        b b9 = new b();
        return b9;
    }

    private final void r0() {
        Object object;
        int n8;
        int n9;
        Object object2 = this.h0();
        if (object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).h()) != null) {
            object2 = (String)((LiveData)object2).f();
        } else {
            n9 = 0;
            object2 = null;
        }
        if (object2 == null || (n8 = object2.length()) == 0) {
            n9 = com.transsion.shorttv_pugc.utils.h.a.h();
            object2 = String.valueOf(n9);
        }
        if ((object = (y)this.getMViewBinding()) != null && (object = ((y)object).d) != null) {
            Application application = Utils.a();
            int n10 = R$string.short_tv_download_watch_ad_ep;
            int n11 = 1;
            Object[] objectArray = new Object[n11];
            objectArray[0] = object2;
            object2 = application.getString(n10, objectArray);
            ((TextView)object).setText((CharSequence)object2);
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        View.OnClickListener onClickListener;
        this.r0();
        Object object = (y)this.getMViewBinding();
        if (object != null && (object = ((y)object).c) != null) {
            onClickListener = new v(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (y)this.getMViewBinding()) != null && (object = ((y)object).e) != null) {
            onClickListener = new w(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    public void initViewModel() {
    }

    public y m0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = y.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void onDestroy() {
        super.onDestroy();
        AbsAdBidding absAdBidding = this.n;
        if (absAdBidding != null) {
            absAdBidding.V();
        }
        if ((absAdBidding = this.o) != null) {
            absAdBidding.V();
        }
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        if (!bl) {
            this.r0();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
    }

    public void retryLoadData() {
    }
}

