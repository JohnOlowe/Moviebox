/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.monopoly.manager.AdSceneAssetsManager;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.commercialization.R$string;
import com.transsion.commercialization.pslink.a;
import com.transsion.commercialization.task.AdInterceptDialog;
import com.transsion.commercialization.task.DownloadInterceptAdHelper$loadNativeAd$1;
import com.transsion.commercialization.task.e;
import com.transsion.commercialization.task.f;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.OpType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import uh.b;
import uh.b$a;

public final class DownloadInterceptAdHelper {
    private final ok.b a;
    private final MemberCheckResult b;
    private final String c;
    private final boolean d;
    private BiddingNativeManager e;
    private OpType f;
    private AdInterceptDialog g;

    public DownloadInterceptAdHelper(ok.b object, MemberCheckResult memberCheckResult, String string2, boolean bl) {
        this.a = object;
        this.b = memberCheckResult;
        this.c = string2;
        this.d = bl;
        object = OpType.OP_AD;
        this.f = object;
    }

    public /* synthetic */ DownloadInterceptAdHelper(ok.b b9, MemberCheckResult memberCheckResult, String string2, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            memberCheckResult = null;
        }
        if ((n9 = n8 & 4) != 0) {
            string2 = null;
        }
        if ((n8 &= 8) != 0) {
            bl = false;
        }
        this(b9, memberCheckResult, string2, bl);
    }

    public static /* synthetic */ Unit a(DownloadInterceptAdHelper downloadInterceptAdHelper, int n8) {
        return DownloadInterceptAdHelper.p(downloadInterceptAdHelper, n8);
    }

    public static /* synthetic */ Unit b(DownloadInterceptAdHelper downloadInterceptAdHelper, Object object) {
        return DownloadInterceptAdHelper.n(downloadInterceptAdHelper, object);
    }

    public static final /* synthetic */ AdInterceptDialog c(DownloadInterceptAdHelper downloadInterceptAdHelper) {
        return downloadInterceptAdHelper.g;
    }

    public static final /* synthetic */ String d(DownloadInterceptAdHelper downloadInterceptAdHelper) {
        return downloadInterceptAdHelper.c;
    }

    public static final /* synthetic */ BiddingNativeManager e(DownloadInterceptAdHelper downloadInterceptAdHelper) {
        return downloadInterceptAdHelper.e;
    }

    public static final /* synthetic */ void f(DownloadInterceptAdHelper downloadInterceptAdHelper) {
        downloadInterceptAdHelper.m();
    }

    public static final /* synthetic */ void g(DownloadInterceptAdHelper downloadInterceptAdHelper, BiddingNativeManager biddingNativeManager) {
        downloadInterceptAdHelper.e = biddingNativeManager;
    }

    private final void i() {
        Object object = this.a;
        if (object != null) {
            object.a(false);
        }
        if ((object = this.e) != null) {
            ((BiddingNativeManager)object).V();
        }
        this.g = null;
    }

    private final String j(MemberCheckResult object) {
        String string2 = null;
        String string3 = object != null ? ((MemberCheckResult)object).getMemberPrice() : null;
        if (object != null) {
            string2 = ((MemberCheckResult)object).getCurrency();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append(string3);
        string3 = " ";
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(string3);
        return ((StringBuilder)object).toString();
    }

    private final void k() {
        n0 n02 = o0.a(y0.b());
        DownloadInterceptAdHelper$loadNativeAd$1 downloadInterceptAdHelper$loadNativeAd$1 = new DownloadInterceptAdHelper$loadNativeAd$1(this, null);
        i.d(n02, null, null, downloadInterceptAdHelper$loadNativeAd$1, 3, null);
    }

    private final void l() {
        Object object = com.transsion.commercialization.pslink.a.a;
        Object object2 = AdSceneAssetsManager.b.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> showAdInterceptDialog() --> \u5e7f\u544a\u4efb\u52a1 \u672a\u5b8c\u6210 --> \u7ed3\u675f\u6d41\u7a0b");
        object2 = stringBuilder.toString();
        ((a)object).b((String)object2);
        object = uh.b.a;
        object2 = Utils.a();
        int n8 = R$string.co_cancel_tips;
        object2 = ((Context)object2).getString(n8);
        ((b$a)object).e((CharSequence)object2);
        object = this.a;
        if (object != null) {
            object.onFail();
        }
        this.i();
    }

    private final void m() {
        Object object = com.transsion.commercialization.pslink.a.a;
        Class<IMemberApi> clazz = AdSceneAssetsManager.b.getClassTag();
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)((Object)clazz));
        ((StringBuilder)object2).append(" --> showAdInterceptDialog() --> \u5e7f\u544a\u4efb\u52a1\u5b8c\u6210 --> \u7ee7\u7eed\u6267\u884c\u4e0b\u8f7d\u4efb\u52a1 --> \u7ed3\u675f\u6d41\u7a0b");
        clazz = ((StringBuilder)object2).toString();
        ((a)object).a((String)((Object)clazz));
        object = this.a;
        if (object != null) {
            object.onSuccess();
        }
        object = new Object[]{};
        clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null) {
            clazz = this.f;
            object2 = new f(this);
            object.n((OpType)((Object)clazz), (Function1)object2);
        }
        this.i();
    }

    private static final Unit n(DownloadInterceptAdHelper object, Object object2) {
        object2 = com.transsion.commercialization.pslink.a.a;
        String string2 = AdSceneAssetsManager.b.getClassTag();
        object = object.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> checkMember() --> uploadOperationStat --> ");
        stringBuilder.append(object);
        stringBuilder.append(" --> success");
        object = stringBuilder.toString();
        ((a)object2).a((String)object);
        return Unit.a;
    }

    private static final Unit p(DownloadInterceptAdHelper downloadInterceptAdHelper, int n8) {
        int n9 = 1;
        if (n8 != n9) {
            n9 = 2;
            if (n8 == n9) {
                downloadInterceptAdHelper.m();
            }
        } else {
            downloadInterceptAdHelper.l();
        }
        return Unit.a;
    }

    public final void h() {
        this.k();
    }

    public final void o(BiddingIntermediateMaterialBean object) {
        boolean bl;
        Object object2;
        String string2;
        Object object3 = this.b;
        object3 = object3 != null ? ((MemberCheckResult)object3).getInterceptType() : null;
        boolean bl2 = Intrinsics.c(object3, string2 = (object2 = OpType.OP_INSTALL).getValue());
        if (!bl2) {
            object2 = OpType.OP_AD;
            string2 = object2.getValue();
            Intrinsics.c(object3, string2);
        }
        this.f = object2;
        object3 = this.a;
        if (object3 != null) {
            bl = true;
            object3.a(bl);
        }
        this.g = object3 = new AdInterceptDialog();
        object2 = this.b;
        object2 = this.j((MemberCheckResult)object2);
        ((AdInterceptDialog)object3).N0((String)object2);
        object2 = this.c;
        ((AdInterceptDialog)object3).I0((String)object2);
        bl = this.d;
        ((AdInterceptDialog)object3).H0(bl);
        object2 = this.e;
        ((AdInterceptDialog)object3).F0((BiddingNativeManager)object2, (BiddingIntermediateMaterialBean)object);
        object = new e(this);
        ((AdInterceptDialog)object3).G0((Function1)object);
        object = com.blankj.utilcode.util.a.b();
        ((BaseDialog)object3).k0((Context)object, "AdInterceptDialog");
    }
}

