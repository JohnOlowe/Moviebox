/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.google.android.material.bottomsheet.c;
import com.tn.lib.dialog.BaseDialog;
import com.tn.lib.widget.toast.core.h;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.R$style;
import com.transsion.postdetail.shorttv.ShortTvPlayListViewModel;
import com.transsion.postdetail.shorttv.ShortTvWatchAdDialog$interstitialListener$1;
import com.transsion.postdetail.shorttv.ShortTvWatchAdDialog$loadInterstitialAd$1;
import com.transsion.postdetail.shorttv.ShortTvWatchAdDialog$loadVideoAd$1;
import com.transsion.postdetail.shorttv.ShortTvWatchAdDialog$special$$inlined$activityViewModels$default$1;
import com.transsion.postdetail.shorttv.ShortTvWatchAdDialog$special$$inlined$activityViewModels$default$2;
import com.transsion.postdetail.shorttv.ShortTvWatchAdDialog$videoListener$1;
import com.transsion.postdetail.shorttv.k;
import com.transsion.postdetail.shorttv.l;
import com.transsion.postdetail.shorttv.m;
import com.transsnet.downloader.util.d0;
import di.a;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.i;
import oh.g;

public final class ShortTvWatchAdDialog
extends BaseDialog {
    private final Lazy a;
    private BiddingVideoManager b;
    private BiddingInterstitialManager c;
    private final ShortTvWatchAdDialog$videoListener$1 d;
    private final ShortTvWatchAdDialog$interstitialListener$1 e;

    public ShortTvWatchAdDialog() {
        int n8 = R$layout.dialog_short_tv_unlock_tips;
        super(n8);
        Object object = Reflection.b(ShortTvPlayListViewModel.class);
        ShortTvWatchAdDialog$special$$inlined$activityViewModels$default$1 shortTvWatchAdDialog$special$$inlined$activityViewModels$default$1 = new ShortTvWatchAdDialog$special$$inlined$activityViewModels$default$1(this);
        ShortTvWatchAdDialog$special$$inlined$activityViewModels$default$2 shortTvWatchAdDialog$special$$inlined$activityViewModels$default$2 = new ShortTvWatchAdDialog$special$$inlined$activityViewModels$default$2(this);
        this.a = object = FragmentViewModelLazyKt.a(this, (KClass)object, shortTvWatchAdDialog$special$$inlined$activityViewModels$default$1, shortTvWatchAdDialog$special$$inlined$activityViewModels$default$2);
        this.d = object = new ShortTvWatchAdDialog$videoListener$1(this);
        this.e = object = new ShortTvWatchAdDialog$interstitialListener$1(this);
    }

    public static /* synthetic */ void Z(ShortTvWatchAdDialog shortTvWatchAdDialog, View view) {
        ShortTvWatchAdDialog.i0(shortTvWatchAdDialog, view);
    }

    public static /* synthetic */ void a0(ShortTvWatchAdDialog shortTvWatchAdDialog, View view) {
        ShortTvWatchAdDialog.j0(shortTvWatchAdDialog, view);
    }

    public static final /* synthetic */ BiddingInterstitialManager b0(ShortTvWatchAdDialog shortTvWatchAdDialog) {
        return shortTvWatchAdDialog.c;
    }

    public static final /* synthetic */ ShortTvPlayListViewModel c0(ShortTvWatchAdDialog shortTvWatchAdDialog) {
        return shortTvWatchAdDialog.f0();
    }

    public static final /* synthetic */ BiddingVideoManager d0(ShortTvWatchAdDialog shortTvWatchAdDialog) {
        return shortTvWatchAdDialog.b;
    }

    public static final /* synthetic */ void e0(ShortTvWatchAdDialog shortTvWatchAdDialog) {
        shortTvWatchAdDialog.g0();
    }

    private final ShortTvPlayListViewModel f0() {
        return (ShortTvPlayListViewModel)this.a.getValue();
    }

    private final void g0() {
        BiddingInterstitialManager biddingInterstitialManager = this.c;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
        this.c = biddingInterstitialManager = new BiddingInterstitialManager();
        Object object = "ShortTvInterstitialScene";
        biddingInterstitialManager.O0((String)object);
        biddingInterstitialManager = this.c;
        if (biddingInterstitialManager != null) {
            object = this.e;
            biddingInterstitialManager.N0((a)object);
        }
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        ShortTvWatchAdDialog$loadInterstitialAd$1 shortTvWatchAdDialog$loadInterstitialAd$1 = new ShortTvWatchAdDialog$loadInterstitialAd$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, shortTvWatchAdDialog$loadInterstitialAd$1, 3, null);
    }

    private final void h0() {
        BiddingVideoManager biddingVideoManager = this.b;
        if (biddingVideoManager != null) {
            biddingVideoManager.V();
        }
        this.b = biddingVideoManager = new BiddingVideoManager();
        Object object = "ShortTvVideoScene";
        biddingVideoManager.O0((String)object);
        biddingVideoManager = this.b;
        if (biddingVideoManager != null) {
            object = this.d;
            biddingVideoManager.N0((a)object);
        }
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        ShortTvWatchAdDialog$loadVideoAd$1 shortTvWatchAdDialog$loadVideoAd$1 = new ShortTvWatchAdDialog$loadVideoAd$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, shortTvWatchAdDialog$loadVideoAd$1, 3, null);
    }

    private static final void i0(ShortTvWatchAdDialog shortTvWatchAdDialog, View view) {
        shortTvWatchAdDialog.dismissAllowingStateLoss();
        shortTvWatchAdDialog.f0().j();
    }

    private static final void j0(ShortTvWatchAdDialog object, View object2) {
        Object object3 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object2).getId();
        long l8 = 1000L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object3).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object2 = g.a;
        object3 = ((Fragment)object).requireContext();
        String string2 = "requireContext(...)";
        Intrinsics.g(object3, string2);
        n8 = ((g)object2).a((Context)object3) ? 1 : 0;
        if (n8 == 0) {
            object = h.a;
            n8 = R$string.player_no_network_tip2;
            ((h)object).k(n8);
            return;
        }
        object2 = (Subject)((ShortTvWatchAdDialog)object).f0().h().f();
        if (object2 == null) {
            return;
        }
        object3 = k.a;
        string2 = ((Subject)object2).getSubjectId();
        String string3 = ((Subject)object2).getOps();
        k.b((k)object3, string2, string3, "dialog_minitv_unlock", "1", null, 16, null);
        super.h0();
    }

    public void onCancel(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onCancel(dialogInterface);
        this.f0().j();
    }

    public Dialog onCreateDialog(Bundle object) {
        Context context = this.requireContext();
        int n8 = R$style.BottomDialogTheme;
        object = new c(context, n8);
        ((c)object).setCanceledOnTouchOutside(false);
        return object;
    }

    public void onDismiss(DialogInterface object) {
        String string2 = "dialog";
        Intrinsics.h(object, string2);
        super.onDismiss((DialogInterface)object);
        object = this.b;
        if (object != null) {
            ((AbsAdBidding)object).V();
        }
        if ((object = this.c) != null) {
            ((AbsAdBidding)object).V();
        }
    }

    public void onResume() {
        int n8;
        super.onResume();
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null && (object = ((Window)object).findViewById(n8 = com.google.android.material.R$id.design_bottom_sheet)) != null) {
            n8 = 17170445;
            ((View)object).setBackgroundResource(n8);
        }
    }

    public void onViewCreated(View view, Bundle object) {
        Object object2;
        int n8;
        String string2;
        int n9;
        int n10 = 1;
        Intrinsics.h(view, "view");
        super.onViewCreated(view, (Bundle)object);
        int n11 = R$id.iv_close;
        object = view.findViewById(n11);
        Object object3 = new l(this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        n11 = R$id.tv_episode;
        object = (TextView)view.findViewById(n11);
        object3 = (Subject)this.f0().h().f();
        if (object3 != null) {
            n9 = ((Subject)object3).getTotalEpisode();
        } else {
            n9 = 0;
            string2 = null;
        }
        d0 d02 = d0.a;
        int n12 = d02.e();
        if (object3 == null || (object3 = ((Subject)object3).getSubjectId()) == null) {
            object3 = "";
        }
        if ((n12 += (n8 = d02.c((String)object3))) >= n9) {
            n8 = R$string.short_tv_watch_ad_tips;
            n9 = R$string.short_tv_all;
            string2 = this.getString(n9);
            object2 = new Object[n10];
            object2[0] = string2;
            object2 = this.getString(n8, object2);
        } else {
            n8 = R$string.short_tv_watch_ad_tips;
            n9 = d02.e();
            string2 = String.valueOf(n9);
            object2 = new Object[n10];
            object2[0] = string2;
            object2 = this.getString(n8, object2);
        }
        ((TextView)object).setText((CharSequence)object2);
        n11 = R$id.tv_unlock;
        view = view.findViewById(n11);
        object = new m(this);
        view.setOnClickListener((View.OnClickListener)object);
    }
}

