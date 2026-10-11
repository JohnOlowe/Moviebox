package com.transsion.commercialization.task;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.animation.RotateAnimation;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdNativeInfo;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.R$style;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.o;
import com.transsion.commercialization.R$layout;
import com.transsion.commercialization.pslink.f;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kk.h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import uh.b;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007*\u0001w\u0018\u0000 {2\u00020\u0001:\u0001|B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0019\u0010\u001c\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u0019\u0010\u001e\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u0019J\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\u0003J\u0019\u0010-\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u0003J\u0017\u00104\u001a\u00020\u00062\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR&\u0010F\u001a\u0012\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010C8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010PR\u001b\u0010W\u001a\u00020&8BX\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010(R\u0016\u0010Y\u001a\u00020N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010PR\u0016\u0010[\u001a\u00020N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010PR\u0016\u0010]\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010HR\u001b\u0010`\u001a\u00020&8BX\u0002¢\u0006\f\n\u0004\b^\u0010U\u001a\u0004\b_\u0010(R\u0014\u0010b\u001a\u00020N8\u0002XD¢\u0006\u0006\n\u0004\ba\u0010PR\u0014\u0010d\u001a\u00020N8\u0002XD¢\u0006\u0006\n\u0004\bc\u0010PR\u0016\u0010h\u001a\u00020e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010r\u001a\u00020N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bq\u0010PR\u0014\u0010v\u001a\u00020s8\u0002X\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010z\u001a\u00020w8\u0002X\u0004¢\u0006\u0006\n\u0004\bx\u0010y¨\u0006}"}, d2 = {"Lcom/transsion/commercialization/task/DownloadInterceptDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/view/View;", "view", "", "g1", "(Landroid/view/View;)V", "f1", "w1", "m1", "u1", "loadData", "G1", "W0", "B1", "Z0", "t1", "s1", "D1", "j1", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "maxEcpmObject", "F1", "(Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)V", "Y0", "i1", "E1", "X0", "q1", "r1", "n1", "l1", "o1", "p1", "v1", "h1", "", "d1", "()I", "a1", "C1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lcom/transsion/ad/bidding/icon/BiddingIconAdManager;", "c", "Lcom/transsion/ad/bidding/icon/BiddingIconAdManager;", "adManager", "", "Lcom/transsion/ad/bidding/icon/BiddingWrapperIconBean;", "d", "Ljava/util/List;", "iconList", "Lkk/d;", "e", "Lkk/d;", "bind", "Lkotlin/Function1;", "f", "Lkotlin/jvm/functions/Function1;", "mCallback", "g", "I", "finishTaskType", "Lcom/transsion/commercialization/task/n;", "h", "Lcom/transsion/commercialization/task/n;", "mDownloadAdapter", "", "i", "Z", "isLoading", "j", "mIsTask", "k", "Lkotlin/Lazy;", "b1", "iconFetchCount", "l", "isRewardedAdShow", "m", "shouldCheckIconAd", "n", "curShowErrorTimes", "o", "c1", "maxShowErrorTimes", "p", "isRewardedOff", "q", "isRewardInterstitialOff", "", "r", "Ljava/lang/String;", "interceptSceneId", "Lcom/transsion/ad/bidding/video/BiddingVideoManager;", "s", "Lcom/transsion/ad/bidding/video/BiddingVideoManager;", "rewardedAdManager", "Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;", "t", "Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;", "interstitialAdManager", "u", "isRewarded", "Ldi/a;", "v", "Ldi/a;", "listener", "com/transsion/commercialization/task/DownloadInterceptDialog$d", "w", "Lcom/transsion/commercialization/task/DownloadInterceptDialog$d;", "rewardInterceptListener", "x", "a", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DownloadInterceptDialog extends BaseDialog {

    /* renamed from: x  reason: collision with root package name */
    public static final a f53045x = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public BiddingIconAdManager f53046c = new BiddingIconAdManager();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final List f53047d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private kk.d f53048e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public Function1 f53049f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f53050g = 1;

    /* renamed from: h  reason: collision with root package name */
    private n f53051h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f53052i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f53053j;

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f53054k = LazyKt.b(new g(this));

    /* renamed from: l  reason: collision with root package name */
    private boolean f53055l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f53056m = true;

    /* renamed from: n  reason: collision with root package name */
    private int f53057n;

    /* renamed from: o  reason: collision with root package name */
    private final Lazy f53058o = LazyKt.b(new h(this));

    /* renamed from: p  reason: collision with root package name */
    private final boolean f53059p = true;

    /* renamed from: q  reason: collision with root package name */
    private final boolean f53060q = true;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public String f53061r = "";
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public BiddingVideoManager f53062s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public BiddingInterstitialManager f53063t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public boolean f53064u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public final di.a f53065v = new c(this);
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public final d f53066w = new d(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.l {
        b() {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            super.getItemOffsets(rect, view, recyclerView, yVar);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter == null) {
                return;
            }
            if (adapter.getItemCount() == 1) {
                rect.top = a0.a(8.0f);
            } else if (childAdapterPosition == 0) {
                rect.top = a0.a(8.0f);
                rect.bottom = a0.a(12.0f);
            } else if (childAdapterPosition == adapter.getItemCount() - 1) {
                rect.bottom = a0.a(4.0f);
            } else {
                rect.bottom = a0.a(12.0f);
            }
        }
    }

    /* compiled from: source */
    public static final class c extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ DownloadInterceptDialog f53067d;

        c(DownloadInterceptDialog downloadInterceptDialog) {
            this.f53067d = downloadInterceptDialog;
        }

        public void onClick(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
            Intrinsics.h(additionalInfo, "p1");
            super.onClick(tAdNativeInfo, additionalInfo);
            this.f53067d.m1();
        }

        public void r(RecommendInfo recommendInfo) {
            super.r(recommendInfo);
            this.f53067d.m1();
        }

        public void w(List list) {
            super.w(list);
            this.f53067d.f53047d.clear();
            if (list != null && (!list.isEmpty())) {
                this.f53067d.f53047d.addAll(list);
            }
            this.f53067d.B1();
        }
    }

    /* compiled from: source */
    public static final class d extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ DownloadInterceptDialog f53068d;

        d(DownloadInterceptDialog downloadInterceptDialog) {
            this.f53068d = downloadInterceptDialog;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            com.transsion.commercialization.pslink.a aVar = com.transsion.commercialization.pslink.a.f53021a;
            String classTag = this.f53068d.getClassTag();
            aVar.a(classTag + " --> rewardedListener --> onBiddingError() --> 广告加载失败");
            this.f53068d.o1();
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            com.transsion.commercialization.pslink.a aVar = com.transsion.commercialization.pslink.a.f53021a;
            String classTag = this.f53068d.getClassTag();
            aVar.a(classTag + " --> rewardedListener --> onLoad() --> 广告加载成功");
            this.f53068d.q1(biddingIntermediateMaterialBean);
        }

        public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            com.transsion.commercialization.pslink.a aVar = com.transsion.commercialization.pslink.a.f53021a;
            String classTag = this.f53068d.getClassTag();
            aVar.a(classTag + " --> rewardedListener --> onClosed() --> 广告关闭");
            this.f53068d.n1();
        }

        public void n(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            com.transsion.commercialization.pslink.a aVar = com.transsion.commercialization.pslink.a.f53021a;
            String classTag = this.f53068d.getClassTag();
            aVar.a(classTag + " --> rewardedListener --> onShow() --> 广告展示");
            this.f53068d.r1();
        }

        public void o(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            com.transsion.commercialization.pslink.a aVar = com.transsion.commercialization.pslink.a.f53021a;
            String classTag = this.f53068d.getClassTag();
            aVar.a(classTag + " --> rewardedListener --> onRewarded() --> 激励广告奖励");
            this.f53068d.l1();
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            com.transsion.commercialization.pslink.a aVar = com.transsion.commercialization.pslink.a.f53021a;
            String classTag = this.f53068d.getClassTag();
            aVar.a(classTag + " --> rewardedListener --> onShowError() --> 广告展示失败");
            this.f53068d.p1();
        }
    }

    /* compiled from: source */
    public static final class e implements zm.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadInterceptDialog f53069a;

        e(DownloadInterceptDialog downloadInterceptDialog) {
            this.f53069a = downloadInterceptDialog;
        }

        public void a() {
            com.transsion.commercialization.pslink.a aVar = com.transsion.commercialization.pslink.a.f53021a;
            String classTag = this.f53069a.getClassTag();
            aVar.a(classTag + " --> startMemberPage() --> onFailed() --> 开通会员失败");
        }

        public void onSuccess() {
            com.transsion.commercialization.pslink.a aVar = com.transsion.commercialization.pslink.a.f53021a;
            String classTag = this.f53069a.getClassTag();
            aVar.a(classTag + " --> startMemberPage() --> onSuccess() --> 开通会员成功，直接下载不需要做任务了");
            this.f53069a.f53050g = 2;
            this.f53069a.dismissAllowingStateLoss();
        }
    }

    public DownloadInterceptDialog() {
        super(R$layout.dialog_download_intercept_v2_layout);
    }

    /* access modifiers changed from: private */
    public static final void A1(DownloadInterceptDialog downloadInterceptDialog, View view) {
        downloadInterceptDialog.D1();
        f.f53022a.b();
    }

    /* access modifiers changed from: private */
    public final void B1() {
        String str;
        h hVar;
        ConstraintLayout constraintLayout;
        Context context;
        ConstraintLayout constraintLayout2;
        if (!isDetached() && getActivity() != null) {
            ArrayList arrayList = new ArrayList();
            if (!this.f53047d.isEmpty()) {
                arrayList.add(this.f53047d.get(0));
                this.f53047d.remove(0);
            }
            if (!arrayList.isEmpty()) {
                u1();
                n nVar = this.f53051h;
                if (nVar != null) {
                    nVar.n1(arrayList);
                }
            } else if (this.f53056m) {
                kk.d dVar = this.f53048e;
                if (!(dVar == null || (constraintLayout2 = dVar.f62311b) == null)) {
                    jg.c.g(constraintLayout2);
                }
                if (this.f53059p) {
                    Z0();
                }
            } else {
                b.a aVar = uh.b.f35468a;
                kk.d dVar2 = this.f53048e;
                if (dVar2 == null || (hVar = dVar2.f62319j) == null || (constraintLayout = hVar.f62368c) == null || (context = constraintLayout.getContext()) == null) {
                    str = null;
                } else {
                    str = context.getString(R$string.no_more_ad_tips);
                }
                aVar.e(str);
            }
            this.f53056m = false;
            this.f53052i = false;
            W0();
            com.transsion.commercialization.pslink.a aVar2 = com.transsion.commercialization.pslink.a.f53021a;
            String classTag = getClassTag();
            int size = arrayList.size();
            aVar2.b(classTag + " --> show() --> 组装数据 ..... --> excessiveList.size = " + size + " 一次数据加载结束 -- isLoading = false");
        }
    }

    /* access modifiers changed from: private */
    public final void C1() {
        if (!this.f53053j) {
            b.a.h(uh.b.f35468a, R$layout.download_toast_layout, "+1 download granted", 80, 0, a0.a(66.0f), 8, (Object) null);
        }
    }

    private final void D1() {
        String str = this.f53061r;
        if (Intrinsics.c(str, "DownloadInterceptRewarded")) {
            j1();
        } else if (Intrinsics.c(str, "DownloadInterceptInterstitial")) {
            i1();
        }
    }

    /* access modifiers changed from: private */
    public final void E1(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Context context = getContext();
        if (context != null) {
            this.f53061r = "DownloadInterceptInterstitial";
            t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadInterceptDialog$showInterstitialAd$1$1(this, context, biddingIntermediateMaterialBean, (Continuation<? super DownloadInterceptDialog$showInterstitialAd$1$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void F1(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Context context = getContext();
        if (context != null) {
            this.f53061r = "DownloadInterceptRewarded";
            t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadInterceptDialog$showRewardedAd$1$1(this, context, biddingIntermediateMaterialBean, (Continuation<? super DownloadInterceptDialog$showRewardedAd$1$1>) null), 3, (Object) null);
        }
    }

    private final void G1() {
        AppCompatImageView appCompatImageView;
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(1000);
        rotateAnimation.setRepeatCount(-1);
        kk.d dVar = this.f53048e;
        if (dVar != null && (appCompatImageView = dVar.f62316g) != null) {
            appCompatImageView.startAnimation(rotateAnimation);
        }
    }

    private final void W0() {
        AppCompatImageView appCompatImageView;
        kk.d dVar = this.f53048e;
        if (dVar != null && (appCompatImageView = dVar.f62316g) != null) {
            appCompatImageView.clearAnimation();
        }
    }

    /* access modifiers changed from: private */
    public final void X0() {
        BiddingInterstitialManager biddingInterstitialManager = this.f53063t;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
        this.f53063t = null;
    }

    /* access modifiers changed from: private */
    public final void Y0() {
        BiddingVideoManager biddingVideoManager = this.f53062s;
        if (biddingVideoManager != null) {
            biddingVideoManager.V();
        }
        this.f53062s = null;
    }

    private final void Z0() {
        this.f53050g = 3;
        dismissAllowingStateLoss();
    }

    private final int a1() {
        JsonElement jsonElement;
        JsonObject b11 = com.transsion.ad.scene.d.f51562a.b("DownloadInterceptRewarded");
        if (b11 == null || (jsonElement = b11.get("iconFetchCount")) == null) {
            return 10;
        }
        return jsonElement.getAsInt();
    }

    /* access modifiers changed from: private */
    public final int b1() {
        return ((Number) this.f53054k.getValue()).intValue();
    }

    private final int c1() {
        return ((Number) this.f53058o.getValue()).intValue();
    }

    private final int d1() {
        JsonElement jsonElement;
        JsonObject b11 = com.transsion.ad.scene.d.f51562a.b("DownloadInterceptRewarded");
        if (b11 == null || (jsonElement = b11.get("maxShowErrorTimes")) == null) {
            return 3;
        }
        return jsonElement.getAsInt();
    }

    /* access modifiers changed from: private */
    public static final int e1(DownloadInterceptDialog downloadInterceptDialog) {
        return downloadInterceptDialog.a1();
    }

    private final void f1() {
        RecyclerView recyclerView;
        kk.d dVar = this.f53048e;
        if (dVar != null && (recyclerView = dVar.f62320k) != null) {
            n nVar = new n(this.f53046c);
            this.f53051h = nVar;
            recyclerView.setAdapter(nVar);
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
            recyclerView.addItemDecoration(new b());
        }
    }

    private final void g1(View view) {
        boolean z10;
        h hVar;
        ConstraintLayout constraintLayout;
        LinearLayoutCompat linearLayoutCompat;
        ConstraintLayout constraintLayout2;
        Window window;
        Window window2;
        Dialog dialog = getDialog();
        if (!(dialog == null || (window2 = dialog.getWindow()) == null)) {
            window2.setLayout(-1, -2);
        }
        Dialog dialog2 = getDialog();
        if (!(dialog2 == null || (window = dialog2.getWindow()) == null)) {
            window.setGravity(17);
        }
        Dialog dialog3 = getDialog();
        int i11 = 0;
        if (dialog3 != null) {
            dialog3.setCancelable(false);
        }
        this.f53048e = kk.d.a(view);
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.B();
        } else {
            z10 = false;
        }
        if (!z10 || this.f53053j) {
            kk.d dVar = this.f53048e;
            if (!(dVar == null || (constraintLayout2 = dVar.f62312c) == null)) {
                constraintLayout2.setVisibility(8);
            }
            kk.d dVar2 = this.f53048e;
            if (!(dVar2 == null || (linearLayoutCompat = dVar2.f62318i) == null)) {
                linearLayoutCompat.setVisibility(8);
            }
        }
        kk.d dVar3 = this.f53048e;
        if (dVar3 != null && (hVar = dVar3.f62319j) != null && (constraintLayout = hVar.f62368c) != null) {
            if (this.f53059p) {
                i11 = 8;
            }
            constraintLayout.setVisibility(i11);
        }
    }

    /* access modifiers changed from: private */
    public final void h1() {
        h hVar;
        ConstraintLayout constraintLayout;
        Context context;
        ConstraintLayout constraintLayout2;
        h hVar2;
        ConstraintLayout constraintLayout3;
        Context context2;
        X0();
        kk.d dVar = this.f53048e;
        String str = null;
        if (dVar == null || (constraintLayout2 = dVar.f62311b) == null || jg.c.i(constraintLayout2)) {
            b.a aVar = uh.b.f35468a;
            kk.d dVar2 = this.f53048e;
            if (!(dVar2 == null || (hVar = dVar2.f62319j) == null || (constraintLayout = hVar.f62368c) == null || (context = constraintLayout.getContext()) == null)) {
                str = context.getString(R$string.common_failed);
            }
            aVar.e(str);
            return;
        }
        Z0();
        b.a aVar2 = uh.b.f35468a;
        kk.d dVar3 = this.f53048e;
        if (!(dVar3 == null || (hVar2 = dVar3.f62319j) == null || (constraintLayout3 = hVar2.f62368c) == null || (context2 = constraintLayout3.getContext()) == null)) {
            str = context2.getString(com.transsion.commercialization.R$string.reward_intercept_skip);
        }
        aVar2.e(str);
    }

    private final void i1() {
        Context context;
        if (!this.f53060q && (context = getContext()) != null) {
            this.f53061r = "DownloadInterceptInterstitial";
            t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadInterceptDialog$loadInterstitialAd$1$1(this, context, (Continuation<? super DownloadInterceptDialog$loadInterstitialAd$1$1>) null), 3, (Object) null);
        }
    }

    private final void j1() {
        Context context;
        if (!this.f53059p && (context = getContext()) != null) {
            this.f53061r = "DownloadInterceptRewarded";
            t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadInterceptDialog$loadRewardedAd$1$1(this, context, (Continuation<? super DownloadInterceptDialog$loadRewardedAd$1$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final int k1(DownloadInterceptDialog downloadInterceptDialog) {
        return downloadInterceptDialog.d1();
    }

    /* access modifiers changed from: private */
    public final void l1() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadInterceptDialog$onAdRewarded$1(this, (Continuation<? super DownloadInterceptDialog$onAdRewarded$1>) null), 3, (Object) null);
    }

    private final void loadData() {
        this.f53052i = true;
        G1();
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadInterceptDialog$loadData$1(this, (Continuation<? super DownloadInterceptDialog$loadData$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void m1() {
        this.f53050g = 2;
        dismissAllowingStateLoss();
        C1();
    }

    /* access modifiers changed from: private */
    public final void n1() {
        this.f53055l = false;
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadInterceptDialog$onRewardAdClose$1(this, (Continuation<? super DownloadInterceptDialog$onRewardAdClose$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void o1() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadInterceptDialog$onRewardLoadError$1(this, (Continuation<? super DownloadInterceptDialog$onRewardLoadError$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void p1() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadInterceptDialog$onRewardShowError$1(this, (Continuation<? super DownloadInterceptDialog$onRewardShowError$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void q1(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadInterceptDialog$onRewardedLoad$1(this, biddingIntermediateMaterialBean, (Continuation<? super DownloadInterceptDialog$onRewardedLoad$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void r1() {
        this.f53055l = true;
        this.f53057n = 0;
    }

    private final void s1() {
        if (!this.f53060q) {
            this.f53061r = "DownloadInterceptInterstitial";
            BiddingInterstitialManager.Companion.b(BiddingInterstitialManager.f51323w, "DownloadInterceptInterstitial", (Map) null, 2, (Object) null);
        }
    }

    private final void t1() {
        if (!this.f53059p) {
            this.f53061r = "DownloadInterceptRewarded";
            BiddingVideoManager.Companion.b(BiddingVideoManager.f51407w, "DownloadInterceptRewarded", (Map) null, 2, (Object) null);
        }
    }

    private final void u1() {
        List<Object> data;
        TAdNativeInfo nativeInfo;
        n nVar = this.f53051h;
        if (nVar != null && (data = nVar.getData()) != null) {
            Iterator it = data.iterator();
            while (it.hasNext()) {
                BiddingWrapperIconBean biddingWrapperIconBean = (BiddingWrapperIconBean) it.next();
                if (biddingWrapperIconBean.getType() == 2 && (nativeInfo = biddingWrapperIconBean.getNativeInfo()) != null) {
                    nativeInfo.release();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void v1() {
        String str;
        kk.d dVar;
        ConstraintLayout constraintLayout;
        h hVar;
        ConstraintLayout constraintLayout2;
        Context context;
        b.a aVar = uh.b.f35468a;
        kk.d dVar2 = this.f53048e;
        if (dVar2 == null || (hVar = dVar2.f62319j) == null || (constraintLayout2 = hVar.f62368c) == null || (context = constraintLayout2.getContext()) == null) {
            str = null;
        } else {
            str = context.getString(R$string.common_failed);
        }
        aVar.e(str);
        if (this.f53060q) {
            int i11 = this.f53057n + 1;
            this.f53057n = i11;
            if (i11 >= c1() && (dVar = this.f53048e) != null && (constraintLayout = dVar.f62311b) != null && !jg.c.i(constraintLayout)) {
                Z0();
                return;
            }
            return;
        }
        Y0();
        s1();
    }

    private final void w1() {
        TextView textView;
        h hVar;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        AppCompatImageView appCompatImageView;
        kk.d dVar = this.f53048e;
        if (!(dVar == null || (appCompatImageView = dVar.f62313d) == null)) {
            appCompatImageView.setOnClickListener(new i(this));
        }
        kk.d dVar2 = this.f53048e;
        if (!(dVar2 == null || (constraintLayout2 = dVar2.f62312c) == null)) {
            constraintLayout2.setOnClickListener(new j(this));
        }
        o oVar = o.f52727a;
        kk.d dVar3 = this.f53048e;
        AppCompatImageView appCompatImageView2 = null;
        if (dVar3 != null) {
            textView = dVar3.f62325p;
        } else {
            textView = null;
        }
        if (dVar3 != null) {
            appCompatImageView2 = dVar3.f62316g;
        }
        oVar.a(new View[]{textView, appCompatImageView2}, new k(this));
        kk.d dVar4 = this.f53048e;
        if (dVar4 != null && (hVar = dVar4.f62319j) != null && (constraintLayout = hVar.f62368c) != null) {
            constraintLayout.setOnClickListener(new l(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void x1(DownloadInterceptDialog downloadInterceptDialog, View view) {
        downloadInterceptDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void y1(DownloadInterceptDialog downloadInterceptDialog, View view) {
        f.f53022a.a();
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            IMemberApi.a.c(iMemberApi, downloadInterceptDialog.getActivity(), MemberSource.SOURCE_DOWNLOAD_DIALOG, new e(downloadInterceptDialog), false, (String) null, 24, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void z1(DownloadInterceptDialog downloadInterceptDialog, View view) {
        if (!downloadInterceptDialog.f53052i) {
            f.f53022a.c();
            if (!downloadInterceptDialog.f53047d.isEmpty()) {
                downloadInterceptDialog.B1();
            } else {
                downloadInterceptDialog.loadData();
            }
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.center_DialogStyle);
        com.transsion.commercialization.pslink.a aVar = com.transsion.commercialization.pslink.a.f53021a;
        String classTag = getClassTag();
        aVar.a(classTag + " --> onCreate() --> 下载应用弹窗");
    }

    public void onDestroy() {
        super.onDestroy();
        u1();
        this.f53046c.I();
        com.transsion.commercialization.pslink.a aVar = com.transsion.commercialization.pslink.a.f53021a;
        String classTag = getClassTag();
        boolean z10 = this.f53055l;
        aVar.a(classTag + " --> onDestroy() -> " + z10);
        if (!this.f53055l) {
            Y0();
            X0();
        }
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Function1 function1;
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        com.transsion.commercialization.pslink.a aVar = com.transsion.commercialization.pslink.a.f53021a;
        String classTag = getClassTag();
        boolean z10 = this.f53055l;
        aVar.a(classTag + " --> onDismiss() --> " + z10);
        if (!this.f53055l && (function1 = this.f53049f) != null) {
            Unit unit = (Unit) function1.invoke(Integer.valueOf(this.f53050g));
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        t1();
        f.f53022a.g();
        g1(view);
        f1();
        w1();
        loadData();
    }
}
