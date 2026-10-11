package com.transsion.postdetail.shorttv;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.v;
import com.google.android.material.R$id;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.dialog.BaseDialog;
import com.tn.lib.widget.toast.core.h;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.baseui.util.c;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.R$style;
import com.transsnet.downloader.util.d0;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import oh.g;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0005*\u0002$(\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J!\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0010R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/transsion/postdetail/shorttv/ShortTvWatchAdDialog;", "Lcom/tn/lib/dialog/BaseDialog;", "<init>", "()V", "", "h0", "g0", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "onResume", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onDismiss", "Lcom/transsion/postdetail/shorttv/ShortTvPlayListViewModel;", "a", "Lkotlin/Lazy;", "f0", "()Lcom/transsion/postdetail/shorttv/ShortTvPlayListViewModel;", "shortTvPlayListViewModel", "Lcom/transsion/ad/bidding/video/BiddingVideoManager;", "b", "Lcom/transsion/ad/bidding/video/BiddingVideoManager;", "videoManager", "Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;", "c", "Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;", "interstitialManager", "com/transsion/postdetail/shorttv/ShortTvWatchAdDialog$videoListener$1", "d", "Lcom/transsion/postdetail/shorttv/ShortTvWatchAdDialog$videoListener$1;", "videoListener", "com/transsion/postdetail/shorttv/ShortTvWatchAdDialog$interstitialListener$1", "e", "Lcom/transsion/postdetail/shorttv/ShortTvWatchAdDialog$interstitialListener$1;", "interstitialListener", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTvWatchAdDialog extends BaseDialog {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f58079a = FragmentViewModelLazyKt.a(this, Reflection.b(ShortTvPlayListViewModel.class), new ShortTvWatchAdDialog$special$$inlined$activityViewModels$default$1(this), new ShortTvWatchAdDialog$special$$inlined$activityViewModels$default$2(this));
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public BiddingVideoManager f58080b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public BiddingInterstitialManager f58081c;

    /* renamed from: d  reason: collision with root package name */
    private final ShortTvWatchAdDialog$videoListener$1 f58082d = new ShortTvWatchAdDialog$videoListener$1(this);

    /* renamed from: e  reason: collision with root package name */
    private final ShortTvWatchAdDialog$interstitialListener$1 f58083e = new ShortTvWatchAdDialog$interstitialListener$1(this);

    public ShortTvWatchAdDialog() {
        super(R$layout.dialog_short_tv_unlock_tips);
    }

    /* access modifiers changed from: private */
    public final ShortTvPlayListViewModel f0() {
        return (ShortTvPlayListViewModel) this.f58079a.getValue();
    }

    /* access modifiers changed from: private */
    public final void g0() {
        BiddingInterstitialManager biddingInterstitialManager = this.f58081c;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
        BiddingInterstitialManager biddingInterstitialManager2 = new BiddingInterstitialManager();
        this.f58081c = biddingInterstitialManager2;
        biddingInterstitialManager2.O0("ShortTvInterstitialScene");
        BiddingInterstitialManager biddingInterstitialManager3 = this.f58081c;
        if (biddingInterstitialManager3 != null) {
            biddingInterstitialManager3.N0(this.f58083e);
        }
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvWatchAdDialog$loadInterstitialAd$1(this, (Continuation<? super ShortTvWatchAdDialog$loadInterstitialAd$1>) null), 3, (Object) null);
    }

    private final void h0() {
        BiddingVideoManager biddingVideoManager = this.f58080b;
        if (biddingVideoManager != null) {
            biddingVideoManager.V();
        }
        BiddingVideoManager biddingVideoManager2 = new BiddingVideoManager();
        this.f58080b = biddingVideoManager2;
        biddingVideoManager2.O0("ShortTvVideoScene");
        BiddingVideoManager biddingVideoManager3 = this.f58080b;
        if (biddingVideoManager3 != null) {
            biddingVideoManager3.N0(this.f58082d);
        }
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvWatchAdDialog$loadVideoAd$1(this, (Continuation<? super ShortTvWatchAdDialog$loadVideoAd$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void i0(ShortTvWatchAdDialog shortTvWatchAdDialog, View view) {
        shortTvWatchAdDialog.dismissAllowingStateLoss();
        shortTvWatchAdDialog.f0().j();
    }

    /* access modifiers changed from: private */
    public static final void j0(ShortTvWatchAdDialog shortTvWatchAdDialog, View view) {
        if (!c.f52699a.a(view.getId(), 1000)) {
            g gVar = g.f34728a;
            Context requireContext = shortTvWatchAdDialog.requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            if (!gVar.a(requireContext)) {
                h.f33286a.k(R$string.player_no_network_tip2);
                return;
            }
            Subject subject = (Subject) shortTvWatchAdDialog.f0().h().f();
            if (subject != null) {
                k.b(k.f58113a, subject.getSubjectId(), subject.getOps(), "dialog_minitv_unlock", "1", (String) null, 16, (Object) null);
                shortTvWatchAdDialog.h0();
            }
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onCancel(dialogInterface);
        f0().j();
    }

    public Dialog onCreateDialog(Bundle bundle) {
        com.google.android.material.bottomsheet.c cVar = new com.google.android.material.bottomsheet.c(requireContext(), R$style.BottomDialogTheme);
        cVar.setCanceledOnTouchOutside(false);
        return cVar;
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        BiddingVideoManager biddingVideoManager = this.f58080b;
        if (biddingVideoManager != null) {
            biddingVideoManager.V();
        }
        BiddingInterstitialManager biddingInterstitialManager = this.f58081c;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
    }

    public void onResume() {
        Window window;
        View findViewById;
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (findViewById = window.findViewById(R$id.design_bottom_sheet)) != null) {
            findViewById.setBackgroundResource(17170445);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        int i11;
        String str;
        String str2;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        view.findViewById(com.transsion.postdetail.R$id.iv_close).setOnClickListener(new l(this));
        TextView textView = (TextView) view.findViewById(com.transsion.postdetail.R$id.tv_episode);
        Subject subject = (Subject) f0().h().f();
        if (subject != null) {
            i11 = subject.getTotalEpisode();
        } else {
            i11 = 0;
        }
        d0 d0Var = d0.f71898a;
        int e11 = d0Var.e();
        if (subject == null || (str = subject.getSubjectId()) == null) {
            str = "";
        }
        if (e11 + d0Var.c(str) >= i11) {
            str2 = getString(R$string.short_tv_watch_ad_tips, getString(R$string.short_tv_all));
        } else {
            str2 = getString(R$string.short_tv_watch_ad_tips, String.valueOf(d0Var.e()));
        }
        textView.setText(str2);
        view.findViewById(com.transsion.postdetail.R$id.tv_unlock).setOnClickListener(new m(this));
    }
}
