/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.os.Handler;
import android.os.SystemClock;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.AbsAdBidding$innerLoadAd$2$2$1;
import com.transsion.ad.bidding.base.k;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum;
import com.transsion.ad.scene.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import oi.b;
import oi.b$a;

final class AbsAdBidding$innerLoadAd$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $fetchCount;
    final /* synthetic */ boolean $onlyHi;
    long J$0;
    int label;
    final /* synthetic */ AbsAdBidding this$0;

    AbsAdBidding$innerLoadAd$2(AbsAdBidding absAdBidding, boolean bl, int n8, Continuation continuation) {
        this.this$0 = absAdBidding;
        this.$onlyHi = bl;
        this.$fetchCount = n8;
        super(2, continuation);
    }

    public static /* synthetic */ void a(AbsAdBidding absAdBidding) {
        AbsAdBidding$innerLoadAd$2.d(absAdBidding);
    }

    private static final void d(AbsAdBidding absAdBidding) {
        n0 n02 = AbsAdBidding.L(absAdBidding);
        AbsAdBidding$innerLoadAd$2$2$1 absAdBidding$innerLoadAd$2$2$1 = new AbsAdBidding$innerLoadAd$2$2$1(absAdBidding, null);
        i.d(n02, null, null, absAdBidding$innerLoadAd$2$2$1, 3, null);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AbsAdBidding absAdBidding = this.this$0;
        boolean bl = this.$onlyHi;
        int n8 = this.$fetchCount;
        object = new AbsAdBidding$innerLoadAd$2(absAdBidding, bl, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AbsAdBidding$innerLoadAd$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AbsAdBidding$innerLoadAd$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Object invokeSuspend(Object object) {
        block14: {
            boolean bl;
            int n8;
            long l8;
            int n9;
            int n10;
            int n11;
            Object object2;
            block15: {
                block12: {
                    block13: {
                        object2 = IntrinsicsKt.f();
                        n11 = this.label;
                        n10 = 1;
                        n9 = 2;
                        if (n11 == 0) break block12;
                        if (n11 == n10) break block13;
                        if (n11 != n9) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        break block14;
                    }
                    l8 = this.J$0;
                    ResultKt.b(object);
                    break block15;
                }
                ResultKt.b(object);
                long l9 = SystemClock.elapsedRealtime();
                object = this.this$0;
                this.J$0 = l9;
                this.label = n10;
                object = ((AbsAdBidding)object).b0(this);
                if (object == object2) {
                    return object2;
                }
                l8 = l9;
            }
            object = (List)object;
            Object object3 = this.this$0;
            long l10 = SystemClock.elapsedRealtime() - l8;
            n11 = object.size();
            Object object4 = new StringBuilder();
            ((StringBuilder)object4).append("innerLoadAd() --> \u83b7\u53d6\u8ba1\u5212\u8017\u65f6 = ");
            ((StringBuilder)object4).append(l10);
            Object object5 = " --> availablePlanList = ";
            ((StringBuilder)object4).append((String)object5);
            ((StringBuilder)object4).append(n11);
            Object object6 = ((StringBuilder)object4).toString();
            int n12 = 4;
            int n13 = 0;
            int n14 = 3;
            boolean bl2 = false;
            CharSequence charSequence = null;
            String string2 = null;
            b$a.c((b)object3, n14, (String)object6, null, false, n12, null);
            n11 = object.isEmpty() ? 1 : 0;
            n10 = 1101;
            if (n11 != 0) {
                object = this.this$0;
                object2 = new TAdErrorCode(n10, "there are currently no plans available");
                ((AbsAdBidding)object).i((TAdErrorCode)object2);
                return Unit.a;
            }
            Object object7 = this.this$0;
            n11 = AbsAdBidding.P((AbsAdBidding)object7, (List)object) ? 1 : 0;
            object3 = this.this$0;
            n14 = this.$onlyHi ? 1 : 0;
            if (n14 != 0) {
                object = (Iterable)object;
                object5 = new ArrayList();
                object = object.iterator();
                while ((n8 = object.hasNext()) != 0) {
                    object6 = object.next();
                    charSequence = object6;
                    charSequence = ((AdPlans)object6).getAdSource();
                    bl2 = Intrinsics.c(charSequence, string2 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_HI.getValue());
                    if (!bl2) continue;
                    object5.add(object6);
                }
                object = CollectionsKt.U0((Collection)object5);
            }
            object = TypeIntrinsics.c(object);
            AbsAdBidding.Q((AbsAdBidding)object3, (List)object);
            object5 = this.this$0;
            object = ((AbsAdBidding)object5).getSceneId();
            object3 = this.this$0.g0();
            object6 = AbsAdBidding.J(this.this$0);
            if (object6 != null) {
                n8 = object6.size();
                object6 = Boxing.d(n8);
            } else {
                n8 = 0;
                object6 = null;
            }
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("innerLoadAd() --> \u5f00\u59cb\u52a0\u8f7d\u5e7f\u544a --> sceneId = ");
            ((StringBuilder)charSequence).append((String)object);
            ((StringBuilder)charSequence).append(" --> ctxMap = ");
            ((StringBuilder)charSequence).append(object3);
            ((StringBuilder)charSequence).append(" --> \u53ef\u7528\u5e7f\u544a\u8ba1\u5212 availablePlanList?.size = ");
            ((StringBuilder)charSequence).append(object6);
            ((StringBuilder)charSequence).append(" --> hasHiAdPlan = ");
            ((StringBuilder)charSequence).append(n11 != 0);
            charSequence = ((StringBuilder)charSequence).toString();
            n13 = 4;
            n8 = 3;
            string2 = null;
            n12 = 0;
            b$a.c((b)object5, n8, (String)charSequence, null, false, n13, null);
            object = this.this$0;
            int n15 = this.$fetchCount;
            AbsAdBidding.R((AbsAdBidding)object, n15);
            object = AbsAdBidding.N(this.this$0);
            n15 = 0;
            object3 = null;
            ((AtomicBoolean)object).set(false);
            if (n11 != 0) {
                object4 = c.a;
                object = this.this$0.getSceneId();
                n10 = c.b((c)object4, (String)object, false, n9, null) ? 1 : 0;
                if (n10 == 0) {
                    object4 = this.this$0;
                    ((AbsAdBidding)object4).x0((String)object);
                }
            } else {
                bl = this.$onlyHi;
                if (bl) {
                    object = this.this$0;
                    object2 = new TAdErrorCode(n10, "onlyHi == true \uff0c\u4f46\u662f\u6ca1\u6709Hi\u5e7f\u544a\u8ba1\u5212\uff0c\u4e0d\u5c55\u793a\u5e7f\u544a");
                    ((AbsAdBidding)object).i((TAdErrorCode)object2);
                    return Unit.a;
                }
            }
            if (n11 != 0) {
                object = AbsAdBidding.O(this.this$0);
                object2 = this.this$0;
                object7 = new k((AbsAdBidding)object2);
                object2 = this.this$0;
                long l11 = AbsAdBidding.M((AbsAdBidding)object2);
                bl = ((Handler)object).postDelayed((Runnable)object7, l11);
                return Boxing.a(bl);
            }
            object = this.this$0;
            this.label = n9;
            object7 = "\u4ec5\u6709\u5305\u65ad\uff0c\u76f4\u63a5\u5f00\u59cb\u7ade\u4ef7";
            if ((object = AbsAdBidding.I((AbsAdBidding)object, (String)object7, this)) != object2) return Unit.a;
            return object2;
        }
        ResultKt.b(object);
        return Unit.a;
    }
}

