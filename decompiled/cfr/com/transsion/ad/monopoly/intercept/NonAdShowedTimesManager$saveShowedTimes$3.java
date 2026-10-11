/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$n;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.intercept.NonAdShowedTimesManager;
import com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean;
import com.transsion.ad.monopoly.model.AdPlans;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import ti.p;

final class NonAdShowedTimesManager$saveShowedTimes$3
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AdPlans $mAdPlans;
    final /* synthetic */ MbAdDbPlans $nonAdPlans;
    int label;

    NonAdShowedTimesManager$saveShowedTimes$3(MbAdDbPlans mbAdDbPlans, AdPlans adPlans2, Continuation continuation) {
        this.$nonAdPlans = mbAdDbPlans;
        this.$mAdPlans = adPlans2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MbAdDbPlans mbAdDbPlans = this.$nonAdPlans;
        AdPlans adPlans2 = this.$mAdPlans;
        object = new NonAdShowedTimesManager$saveShowedTimes$3(mbAdDbPlans, adPlans2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (NonAdShowedTimesManager$saveShowedTimes$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((NonAdShowedTimesManager$saveShowedTimes$3)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 3;
        int n10 = 2;
        int n11 = 1;
        String string2 = "getApp(...)";
        if (n8 != 0) {
            if (n8 != n11) {
                if (n8 != n10 && n8 != n9) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                return Unit.a;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = this.$nonAdPlans;
            object2 = NonAdShowedTimesManager.a();
            String string3 = this.$nonAdPlans.getId();
            object2 = (ShowedTimesMemoryBean)((ConcurrentHashMap)object2).get(string3);
            if (object2 != null) {
                n8 = ((ShowedTimesMemoryBean)object2).getShowedTimes();
            } else {
                n8 = 0;
                object2 = null;
            }
            object2 = Boxing.d(n8);
            ((MbAdDbPlans)object).setShowedTimes((Integer)object2);
            object = this.$nonAdPlans;
            object2 = p.a.c();
            ((MbAdDbPlans)object).setShowDate((String)object2);
            object = MbAdDatabase.p;
            object2 = Utils.a();
            Intrinsics.g(object2, string2);
            object = ((MbAdDatabase$n)object).b((Context)object2).z0();
            object2 = this.$mAdPlans.getId();
            this.label = n11;
            object = object.h((String)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        object = (MbAdDbPlans)object;
        if (object != null) {
            object2 = ((MbAdDbPlans)object).getAdPlanUpdateTime();
        } else {
            n8 = 0;
            object2 = null;
        }
        String string4 = this.$nonAdPlans.getAdPlanUpdateTime();
        n8 = TextUtils.equals((CharSequence)object2, string4) ? 1 : 0;
        if (n8 != 0) {
            object = MbAdDatabase.p;
            object2 = Utils.a();
            Intrinsics.g(object2, string2);
            object = ((MbAdDatabase$n)object).b((Context)object2).z0();
            object2 = this.$nonAdPlans;
            this.label = n10;
            object = object.i((MbAdDbPlans)object2, this);
            if (object != object3) return Unit.a;
            return object3;
        }
        if (object != null) {
            object2 = this.$nonAdPlans.getShowedTimes();
            ((MbAdDbPlans)object).setShowedTimes((Integer)object2);
        }
        if (object != null) {
            object2 = this.$nonAdPlans.getShowDate();
            ((MbAdDbPlans)object).setShowDate((String)object2);
        }
        if (object == null) return Unit.a;
        object2 = MbAdDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, string2);
        object2 = ((MbAdDatabase$n)object2).b(application).z0();
        this.label = n9;
        object = object2.i((MbAdDbPlans)object, this);
        if (object != object3) return Unit.a;
        return object3;
    }
}

