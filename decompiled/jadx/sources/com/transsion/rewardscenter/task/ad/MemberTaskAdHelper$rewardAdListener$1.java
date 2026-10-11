package com.transsion.rewardscenter.task.ad;

import com.hisavana.common.bean.TAdErrorCode;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenter.utils.p;
import di.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class MemberTaskAdHelper$rewardAdListener$1 extends a {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ MemberTaskAdHelper f59909d;

    MemberTaskAdHelper$rewardAdListener$1(MemberTaskAdHelper memberTaskAdHelper) {
        this.f59909d = memberTaskAdHelper;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        String string = this.f59909d.f59896g.getString(R$string.common_failed);
        Intrinsics.g(string, "getString(...)");
        p.a(false, string);
        Function1 L = this.f59909d.f59903n;
        if (L != null) {
            L.invoke(Boolean.FALSE);
        }
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        n0 F = this.f59909d.f59897h;
        if (F != null) {
            t1 unused = k.d(F, (CoroutineContext) null, (CoroutineStart) null, new MemberTaskAdHelper$rewardAdListener$1$onBiddingLoad$1(this.f59909d, biddingIntermediateMaterialBean, (Continuation<? super MemberTaskAdHelper$rewardAdListener$1$onBiddingLoad$1>) null), 3, (Object) null);
        }
    }

    public void o(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.o(biddingIntermediateMaterialBean);
        if (biddingIntermediateMaterialBean != null) {
            MemberTaskAdHelper memberTaskAdHelper = this.f59909d;
            BaseStageTaskAdHelper.A(memberTaskAdHelper, new v.b((AdTaskState) null, 1, (DefaultConstructorMarker) null), (Function0) null, 2, (Object) null);
            Function1 L = memberTaskAdHelper.f59903n;
            if (L != null) {
                L.invoke(Boolean.TRUE);
            }
        }
    }
}
