package com.transsion.ad.monopoly.plan;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.db.MbAdDatabase;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import mi.l;

/* compiled from: source */
public final class AdPlanMaterialManager {

    /* renamed from: a  reason: collision with root package name */
    public static final AdPlanMaterialManager f51522a = new AdPlanMaterialManager();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f51523b = LazyKt.b(new a());

    private AdPlanMaterialManager() {
    }

    /* access modifiers changed from: private */
    public final l c() {
        return (l) f51523b.getValue();
    }

    /* access modifiers changed from: private */
    public static final l e() {
        MbAdDatabase.n nVar = MbAdDatabase.f51428p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return nVar.b(a11).A0();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(com.transsion.ad.db.plan.MbAdDbPlans r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.transsion.ad.monopoly.plan.AdPlanMaterialManager$hasPsOffer$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsion.ad.monopoly.plan.AdPlanMaterialManager$hasPsOffer$1 r0 = (com.transsion.ad.monopoly.plan.AdPlanMaterialManager$hasPsOffer$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.plan.AdPlanMaterialManager$hasPsOffer$1 r0 = new com.transsion.ad.monopoly.plan.AdPlanMaterialManager$hasPsOffer$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r7 = r0.L$0
            kotlin.jvm.internal.Ref$BooleanRef r7 = (kotlin.jvm.internal.Ref.BooleanRef) r7
            kotlin.ResultKt.b(r8)
            goto L_0x0053
        L_0x002d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0035:
            kotlin.ResultKt.b(r8)
            kotlin.jvm.internal.Ref$BooleanRef r8 = new kotlin.jvm.internal.Ref$BooleanRef
            r8.<init>()
            kotlinx.coroutines.i0 r2 = kotlinx.coroutines.y0.b()
            com.transsion.ad.monopoly.plan.AdPlanMaterialManager$hasPsOffer$2 r4 = new com.transsion.ad.monopoly.plan.AdPlanMaterialManager$hasPsOffer$2
            r5 = 0
            r4.<init>(r7, r8, r5)
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.i.g(r2, r4, r0)
            if (r7 != r1) goto L_0x0052
            return r1
        L_0x0052:
            r7 = r8
        L_0x0053:
            boolean r7 = r7.element
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.a(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.plan.AdPlanMaterialManager.d(com.transsion.ad.db.plan.MbAdDbPlans, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
