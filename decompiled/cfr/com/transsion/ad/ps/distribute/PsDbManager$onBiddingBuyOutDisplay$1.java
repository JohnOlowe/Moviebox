/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.distribute;

import android.text.TextUtils;
import com.transsion.ad.db.pslink.PsLinkAdPlan;
import com.transsion.ad.ps.distribute.PsDbManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import oi.a;
import ti.p;

final class PsDbManager$onBiddingBuyOutDisplay$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ PsLinkAdPlan $psLinkAdPlan;
    int label;

    PsDbManager$onBiddingBuyOutDisplay$1(PsLinkAdPlan psLinkAdPlan, Continuation continuation) {
        this.$psLinkAdPlan = psLinkAdPlan;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PsLinkAdPlan psLinkAdPlan = this.$psLinkAdPlan;
        object = new PsDbManager$onBiddingBuyOutDisplay$1(psLinkAdPlan, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PsDbManager$onBiddingBuyOutDisplay$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PsDbManager$onBiddingBuyOutDisplay$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            Object object2;
            int n8;
            int n9;
            Object object3;
            block9: {
                int n10;
                block5: {
                    block6: {
                        block7: {
                            object3 = IntrinsicsKt.f();
                            n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block5;
                            if (n10 == n8) break block6;
                            if (n10 != n9) break block7;
                            ResultKt.b(object);
                            break block8;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object = PsDbManager.a;
                object2 = this.$psLinkAdPlan;
                n10 = ((PsLinkAdPlan)object2).getId();
                this.label = n8;
                object = ((PsDbManager)object).g(n10, this);
                if (object == object3) {
                    return object3;
                }
            }
            object = (PsLinkAdPlan)object;
            if (object != null) {
                String string2;
                object2 = p.a.c();
                int n11 = TextUtils.equals((CharSequence)object2, string2 = ((PsLinkAdPlan)object).getShowDate());
                if (n11 != 0) {
                    n11 = ((PsLinkAdPlan)object).getShowedTimes() + n8;
                    ((PsLinkAdPlan)object).setShowedTimes(n11);
                } else {
                    ((PsLinkAdPlan)object).setShowedTimes(n8);
                    ((PsLinkAdPlan)object).setShowDate((String)object2);
                }
                a a9 = a.a;
                PsDbManager psDbManager = PsDbManager.a;
                string2 = PsDbManager.b(psDbManager);
                int n12 = ((PsLinkAdPlan)object).getId();
                Integer n13 = ((PsLinkAdPlan)object).getShowMax();
                String string3 = ((PsLinkAdPlan)object).getShowHours();
                int n14 = ((PsLinkAdPlan)object).getShowedTimes();
                String string4 = ((PsLinkAdPlan)object).getShowDate();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(" --> onBiddingBuyOutDisplay() --> id = ");
                stringBuilder.append(n12);
                stringBuilder.append(" --> showMax = ");
                stringBuilder.append(n13);
                stringBuilder.append(" --> showHours = ");
                stringBuilder.append(string3);
                stringBuilder.append(" --> showedTimes = ");
                stringBuilder.append(n14);
                stringBuilder.append(" --> showDate = ");
                stringBuilder.append(string4);
                string2 = " --> currentDate = ";
                stringBuilder.append(string2);
                stringBuilder.append((String)object2);
                String string5 = stringBuilder.toString();
                n14 = 6;
                string4 = null;
                n13 = null;
                string3 = null;
                a.k(a9, string5, 0, false, n14, null);
                this.label = n9;
                object = psDbManager.j((PsLinkAdPlan)object, this);
                if (object == object3) {
                    return object3;
                }
            }
        }
        return Unit.a;
    }
}

