package com.transsion.ad.monopoly.intercept;

import android.app.Application;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.model.AdPlans;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import li.b;
import ti.p;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.monopoly.intercept.NonAdShowedTimesManager$saveShowedTimes$3", f = "NonAdShowedTimesManager.kt", l = {112, 116, 121}, m = "invokeSuspend")
/* compiled from: source */
final class NonAdShowedTimesManager$saveShowedTimes$3 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ AdPlans $mAdPlans;
    final /* synthetic */ MbAdDbPlans $nonAdPlans;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NonAdShowedTimesManager$saveShowedTimes$3(MbAdDbPlans mbAdDbPlans, AdPlans adPlans, Continuation<? super NonAdShowedTimesManager$saveShowedTimes$3> continuation) {
        super(2, continuation);
        this.$nonAdPlans = mbAdDbPlans;
        this.$mAdPlans = adPlans;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NonAdShowedTimesManager$saveShowedTimes$3(this.$nonAdPlans, this.$mAdPlans, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        int i11;
        Object f11 = IntrinsicsKt.f();
        int i12 = this.label;
        if (i12 == 0) {
            ResultKt.b(obj);
            MbAdDbPlans mbAdDbPlans = this.$nonAdPlans;
            ShowedTimesMemoryBean showedTimesMemoryBean = (ShowedTimesMemoryBean) NonAdShowedTimesManager.f51493b.get(this.$nonAdPlans.getId());
            if (showedTimesMemoryBean != null) {
                i11 = showedTimesMemoryBean.getShowedTimes();
            } else {
                i11 = 0;
            }
            mbAdDbPlans.setShowedTimes(Boxing.d(i11));
            this.$nonAdPlans.setShowDate(p.f63667a.c());
            MbAdDatabase.n nVar = MbAdDatabase.f51428p;
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            b z02 = nVar.b(a11).z0();
            String id2 = this.$mAdPlans.getId();
            this.label = 1;
            obj = z02.h(id2, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i12 == 1) {
            ResultKt.b(obj);
        } else if (i12 == 2 || i12 == 3) {
            ResultKt.b(obj);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        MbAdDbPlans mbAdDbPlans2 = (MbAdDbPlans) obj;
        if (mbAdDbPlans2 != null) {
            str = mbAdDbPlans2.getAdPlanUpdateTime();
        } else {
            str = null;
        }
        if (TextUtils.equals(str, this.$nonAdPlans.getAdPlanUpdateTime())) {
            MbAdDatabase.n nVar2 = MbAdDatabase.f51428p;
            Application a12 = Utils.a();
            Intrinsics.g(a12, "getApp(...)");
            b z03 = nVar2.b(a12).z0();
            MbAdDbPlans mbAdDbPlans3 = this.$nonAdPlans;
            this.label = 2;
            if (z03.i(mbAdDbPlans3, this) == f11) {
                return f11;
            }
        } else {
            if (mbAdDbPlans2 != null) {
                mbAdDbPlans2.setShowedTimes(this.$nonAdPlans.getShowedTimes());
            }
            if (mbAdDbPlans2 != null) {
                mbAdDbPlans2.setShowDate(this.$nonAdPlans.getShowDate());
            }
            if (mbAdDbPlans2 != null) {
                MbAdDatabase.n nVar3 = MbAdDatabase.f51428p;
                Application a13 = Utils.a();
                Intrinsics.g(a13, "getApp(...)");
                b z04 = nVar3.b(a13).z0();
                this.label = 3;
                if (z04.i(mbAdDbPlans2, this) == f11) {
                    return f11;
                }
            }
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((NonAdShowedTimesManager$saveShowedTimes$3) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
