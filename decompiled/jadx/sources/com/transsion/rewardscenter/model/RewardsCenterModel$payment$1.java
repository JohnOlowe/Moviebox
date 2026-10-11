package com.transsion.rewardscenter.model;

import androidx.lifecycle.u0;
import com.transsion.payment.lib.b;
import com.transsion.rewardscenter.utils.p;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;

/* compiled from: source */
public final class RewardsCenterModel$payment$1 implements b {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ RewardsCenterModel f59820a;

    RewardsCenterModel$payment$1(RewardsCenterModel rewardsCenterModel) {
        this.f59820a = rewardsCenterModel;
    }

    public void a(Integer num, String str, boolean z10, String str2) {
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, "RewardsCenter", "Payment failed " + str + ", " + num, false, 4, (Object) null);
        if (str == null) {
            str = "top-up failed, Please try again.";
        }
        p.a(false, str);
    }

    public void b(boolean z10) {
        a.C0299a.f(a.f27369a, "RewardsCenter", "onPendingTransition()", false, 4, (Object) null);
    }

    public void c(int i11, String str, String str2) {
        Intrinsics.h(str, "balance");
        RewardsCenterModel.h(this.f59820a, str2, false, 2, (Object) null);
        t1 unused = k.d(u0.a(this.f59820a), (CoroutineContext) null, (CoroutineStart) null, new RewardsCenterModel$payment$1$success$1(this.f59820a, (Continuation<? super RewardsCenterModel$payment$1$success$1>) null), 3, (Object) null);
    }
}
