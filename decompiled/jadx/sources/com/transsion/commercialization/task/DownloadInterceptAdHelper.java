package com.transsion.commercialization.task;

import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.monopoly.manager.AdSceneAssetsManager;
import com.transsion.commercialization.R$string;
import com.transsion.commercialization.pslink.a;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.OpType;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ok.b;

/* compiled from: source */
public final class DownloadInterceptAdHelper {

    /* renamed from: a  reason: collision with root package name */
    private final b f53037a;

    /* renamed from: b  reason: collision with root package name */
    private final MemberCheckResult f53038b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final String f53039c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f53040d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public BiddingNativeManager f53041e;

    /* renamed from: f  reason: collision with root package name */
    private OpType f53042f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public AdInterceptDialog f53043g;

    public DownloadInterceptAdHelper(b bVar, MemberCheckResult memberCheckResult, String str, boolean z10) {
        this.f53037a = bVar;
        this.f53038b = memberCheckResult;
        this.f53039c = str;
        this.f53040d = z10;
        this.f53042f = OpType.OP_AD;
    }

    private final void i() {
        b bVar = this.f53037a;
        if (bVar != null) {
            bVar.a(false);
        }
        BiddingNativeManager biddingNativeManager = this.f53041e;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.f53043g = null;
    }

    private final String j(MemberCheckResult memberCheckResult) {
        String str;
        String str2 = null;
        if (memberCheckResult != null) {
            str = memberCheckResult.getMemberPrice();
        } else {
            str = null;
        }
        if (memberCheckResult != null) {
            str2 = memberCheckResult.getCurrency();
        }
        return str + " " + str2 + " ";
    }

    private final void k() {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new DownloadInterceptAdHelper$loadNativeAd$1(this, (Continuation<? super DownloadInterceptAdHelper$loadNativeAd$1>) null), 3, (Object) null);
    }

    private final void l() {
        a aVar = a.f53021a;
        String classTag = AdSceneAssetsManager.f51516b.getClassTag();
        aVar.b(classTag + " --> showAdInterceptDialog() --> 广告任务 未完成 --> 结束流程");
        uh.b.f35468a.e(Utils.a().getString(R$string.co_cancel_tips));
        b bVar = this.f53037a;
        if (bVar != null) {
            bVar.onFail();
        }
        i();
    }

    /* access modifiers changed from: private */
    public final void m() {
        a aVar = a.f53021a;
        String classTag = AdSceneAssetsManager.f51516b.getClassTag();
        aVar.a(classTag + " --> showAdInterceptDialog() --> 广告任务完成 --> 继续执行下载任务 --> 结束流程");
        b bVar = this.f53037a;
        if (bVar != null) {
            bVar.onSuccess();
        }
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.n(this.f53042f, new f(this));
        }
        i();
    }

    /* access modifiers changed from: private */
    public static final Unit n(DownloadInterceptAdHelper downloadInterceptAdHelper, Object obj) {
        a aVar = a.f53021a;
        String classTag = AdSceneAssetsManager.f51516b.getClassTag();
        OpType opType = downloadInterceptAdHelper.f53042f;
        aVar.a(classTag + " --> checkMember() --> uploadOperationStat --> " + opType + " --> success");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit p(DownloadInterceptAdHelper downloadInterceptAdHelper, int i11) {
        if (i11 == 1) {
            downloadInterceptAdHelper.l();
        } else if (i11 == 2) {
            downloadInterceptAdHelper.m();
        }
        return Unit.f74408a;
    }

    public final void h() {
        k();
    }

    public final void o(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        String str;
        MemberCheckResult memberCheckResult = this.f53038b;
        if (memberCheckResult != null) {
            str = memberCheckResult.getInterceptType();
        } else {
            str = null;
        }
        OpType opType = OpType.OP_INSTALL;
        if (!Intrinsics.c(str, opType.getValue())) {
            opType = OpType.OP_AD;
            Intrinsics.c(str, opType.getValue());
        }
        this.f53042f = opType;
        b bVar = this.f53037a;
        if (bVar != null) {
            bVar.a(true);
        }
        AdInterceptDialog adInterceptDialog = new AdInterceptDialog();
        this.f53043g = adInterceptDialog;
        adInterceptDialog.N0(j(this.f53038b));
        adInterceptDialog.I0(this.f53039c);
        adInterceptDialog.H0(this.f53040d);
        adInterceptDialog.F0(this.f53041e, biddingIntermediateMaterialBean);
        adInterceptDialog.G0(new e(this));
        adInterceptDialog.k0(com.blankj.utilcode.util.a.b(), "AdInterceptDialog");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DownloadInterceptAdHelper(b bVar, MemberCheckResult memberCheckResult, String str, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i11 & 2) != 0 ? null : memberCheckResult, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? false : z10);
    }
}
