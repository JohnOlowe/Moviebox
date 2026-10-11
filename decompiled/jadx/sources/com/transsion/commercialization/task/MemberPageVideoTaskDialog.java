package com.transsion.commercialization.task;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\"\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J4\u0010\u0016\u001a\u00020\u00002%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\b\u0018\u00010\u0010¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/transsion/commercialization/task/MemberPageVideoTaskDialog;", "Lcom/transsion/baseui/dialog/BaseMemberLoadingDialog;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "onDestroy", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "isOnRewarded", "callback", "t0", "(Lkotlin/jvm/functions/Function1;)Lcom/transsion/commercialization/task/MemberPageVideoTaskDialog;", "c", "Lkotlin/jvm/functions/Function1;", "mCallback", "d", "Z", "mIsOnRewarded", "Lcom/transsion/ad/bidding/video/BiddingVideoManager;", "e", "Lcom/transsion/ad/bidding/video/BiddingVideoManager;", "videoManager", "com/transsion/commercialization/task/MemberPageVideoTaskDialog$a", "f", "Lcom/transsion/commercialization/task/MemberPageVideoTaskDialog$a;", "videoListener", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MemberPageVideoTaskDialog extends BaseMemberLoadingDialog {

    /* renamed from: c  reason: collision with root package name */
    private Function1 f53070c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public boolean f53071d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public BiddingVideoManager f53072e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final a f53073f = new a(this);

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ MemberPageVideoTaskDialog f53074d;

        a(MemberPageVideoTaskDialog memberPageVideoTaskDialog) {
            this.f53074d = memberPageVideoTaskDialog;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            this.f53074d.dismissAllowingStateLoss();
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            BiddingVideoManager q02;
            super.j(biddingIntermediateMaterialBean);
            FragmentActivity activity = this.f53074d.getActivity();
            if (activity != null && (q02 = this.f53074d.f53072e) != null) {
                AbsAdBidding.R0(q02, activity, biddingIntermediateMaterialBean, false, 4, (Object) null);
            }
        }

        public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.m(biddingIntermediateMaterialBean);
            this.f53074d.dismissAllowingStateLoss();
        }

        public void o(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.o(biddingIntermediateMaterialBean);
            this.f53074d.f53071d = true;
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.p(biddingIntermediateMaterialBean);
            this.f53074d.dismissAllowingStateLoss();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingVideoManager biddingVideoManager = this.f53072e;
        if (biddingVideoManager != null) {
            biddingVideoManager.V();
        }
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        Function1 function1 = this.f53070c;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(this.f53071d));
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new MemberPageVideoTaskDialog$onViewCreated$1(this, (Continuation<? super MemberPageVideoTaskDialog$onViewCreated$1>) null), 3, (Object) null);
    }

    public final MemberPageVideoTaskDialog t0(Function1 function1) {
        this.f53070c = function1;
        return this;
    }
}
