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

final class PsDbManager$onBiddingBuyOutClick$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ PsLinkAdPlan $psLinkAdPlan;
    int label;

    PsDbManager$onBiddingBuyOutClick$1(PsLinkAdPlan psLinkAdPlan, Continuation continuation) {
        this.$psLinkAdPlan = psLinkAdPlan;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PsLinkAdPlan psLinkAdPlan = this.$psLinkAdPlan;
        object = new PsDbManager$onBiddingBuyOutClick$1(psLinkAdPlan, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PsDbManager$onBiddingBuyOutClick$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PsDbManager$onBiddingBuyOutClick$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            Object object2;
            int n8;
            int n9;
            int n10;
            Object object3;
            block9: {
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
                boolean bl = TextUtils.equals((CharSequence)object2, string2 = ((PsLinkAdPlan)object).getShowDate());
                if (bl) {
                    n10 = ((PsLinkAdPlan)object).getClickedTimes() + n8;
                    ((PsLinkAdPlan)object).setClickedTimes(n10);
                } else {
                    ((PsLinkAdPlan)object).setClickedTimes(n8);
                    ((PsLinkAdPlan)object).setShowDate((String)object2);
                }
                a a9 = a.a;
                object2 = PsDbManager.a;
                string2 = PsDbManager.b((PsDbManager)object2);
                int n11 = ((PsLinkAdPlan)object).getId();
                Integer n12 = ((PsLinkAdPlan)object).getClickMax();
                int n13 = ((PsLinkAdPlan)object).getClickedTimes();
                String string3 = ((PsLinkAdPlan)object).getShowDate();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(" --> onBiddingBuyOutClick() --> id = ");
                stringBuilder.append(n11);
                stringBuilder.append(" --> clickMax = ");
                stringBuilder.append(n12);
                stringBuilder.append(" --> clickedTimes = ");
                stringBuilder.append(n13);
                stringBuilder.append(" --> showDate = ");
                stringBuilder.append(string3);
                stringBuilder.append(" ");
                string2 = stringBuilder.toString();
                n13 = 6;
                string3 = null;
                n11 = 0;
                n12 = null;
                a.k(a9, string2, 0, false, n13, null);
                this.label = n9;
                object = ((PsDbManager)object2).j((PsLinkAdPlan)object, this);
                if (object == object3) {
                    return object3;
                }
            }
        }
        return Unit.a;
    }
}

