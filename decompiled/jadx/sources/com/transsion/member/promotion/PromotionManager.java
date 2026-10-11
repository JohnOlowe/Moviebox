package com.transsion.member.promotion;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.v;
import com.therouter.TheRouter;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.SkuPromotionCrossScenePolicy;
import com.transsion.memberapi.SkuPromotionItem;
import com.transsion.memberapi.SkuPromotionPlacementScene;
import com.transsion.mpush.core.config.PushMsgSource;
import ii.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class PromotionManager {

    /* renamed from: b  reason: collision with root package name */
    private static final a f55578b = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    public static final int f55579c = 8;

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f55580a = LazyKt.b(new n());

    /* compiled from: source */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final Unit B(Function1 function1, Function0 function0, FragmentActivity fragmentActivity, SkuPromotionItem skuPromotionItem) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(skuPromotionItem, "promotionItem");
        new MemberRetentionDialog().C0(skuPromotionItem).B0(new u(function1, skuPromotionItem)).A0(new v(function0)).k0(fragmentActivity, "MemberRetentionDialog");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit C(Function1 function1, SkuPromotionItem skuPromotionItem) {
        if (function1 != null) {
            function1.invoke(skuPromotionItem);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit D(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final SkuPromotionRepository E() {
        return new SkuPromotionRepository();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: com.transsion.memberapi.SkuPromotionPlacementScene} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: com.transsion.memberapi.SkuPromotionPlacementScene} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: com.transsion.memberapi.SkuPromotionPlacementScene} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: com.transsion.memberapi.SkuPromotionPlacementScene} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m(com.transsion.memberapi.SkuPromotionItem r9, java.lang.String r10, java.lang.String r11, kotlin.jvm.functions.Function2 r12) {
        /*
            r8 = this;
            com.transsion.memberapi.SkuPromotionContent r0 = r9.getPromotionContent()
            if (r0 == 0) goto L_0x0011
            java.lang.Integer r0 = r0.getCountdownHours()
            if (r0 == 0) goto L_0x0011
            int r0 = r0.intValue()
            goto L_0x0013
        L_0x0011:
            r0 = 12
        L_0x0013:
            com.transsion.member.promotion.m r1 = com.transsion.member.promotion.m.f55611a
            int r2 = r0 * 3600
            long r2 = (long) r2
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r4
            boolean r1 = r1.b(r2, r9)
            if (r1 != 0) goto L_0x010e
            java.lang.String r0 = "Member promotion "
            if (r12 == 0) goto L_0x00e9
            java.util.List r1 = r9.getPlacementScenes()
            if (r1 != 0) goto L_0x002f
            java.util.List r1 = kotlin.collections.CollectionsKt.l()
        L_0x002f:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r2 = r1.iterator()
        L_0x0035:
            boolean r3 = r2.hasNext()
            r6 = 0
            if (r3 == 0) goto L_0x004e
            java.lang.Object r3 = r2.next()
            r7 = r3
            com.transsion.memberapi.SkuPromotionPlacementScene r7 = (com.transsion.memberapi.SkuPromotionPlacementScene) r7
            java.lang.String r7 = r7.getType()
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r10)
            if (r7 == 0) goto L_0x0035
            goto L_0x004f
        L_0x004e:
            r3 = r6
        L_0x004f:
            com.transsion.memberapi.SkuPromotionPlacementScene r3 = (com.transsion.memberapi.SkuPromotionPlacementScene) r3
            if (r3 != 0) goto L_0x0074
            java.util.Iterator r1 = r1.iterator()
        L_0x0057:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0071
            java.lang.Object r2 = r1.next()
            r3 = r2
            com.transsion.memberapi.SkuPromotionPlacementScene r3 = (com.transsion.memberapi.SkuPromotionPlacementScene) r3
            java.lang.String r3 = r3.getType()
            java.lang.String r7 = "MARKETING_PLACEMENT_SCENE_TYPE_UNSPECIFIED"
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r7)
            if (r3 == 0) goto L_0x0057
            r6 = r2
        L_0x0071:
            r3 = r6
            com.transsion.memberapi.SkuPromotionPlacementScene r3 = (com.transsion.memberapi.SkuPromotionPlacementScene) r3
        L_0x0074:
            if (r3 == 0) goto L_0x00ce
            java.lang.String r1 = r3.getIntervalSeconds()
            r6 = 0
            if (r1 == 0) goto L_0x008d
            java.lang.Long r1 = kotlin.text.StringsKt.x(r1)
            if (r1 == 0) goto L_0x008d
            long r1 = r1.longValue()
            long r1 = r1 * r4
            long r6 = kotlin.ranges.RangesKt.g(r1, r6)
        L_0x008d:
            java.lang.Integer r1 = r3.getMaxCount()
            if (r1 == 0) goto L_0x0098
            int r1 = r1.intValue()
            goto L_0x009b
        L_0x0098:
            r1 = 2147483647(0x7fffffff, float:NaN)
        L_0x009b:
            java.lang.Long r2 = java.lang.Long.valueOf(r6)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r12 = r12.invoke(r2, r1)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L_0x00b0
            goto L_0x00e9
        L_0x00b0:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r0)
            r9.append(r11)
            java.lang.String r10 = " display conditions are not met: interval or daily limit."
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L_0x00ce:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r11 = "SKU promotion item does not support required placement: "
            r9.append(r11)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L_0x00e9:
            boolean r9 = r8.r(r9, r10)
            if (r9 == 0) goto L_0x00f0
            return
        L_0x00f0:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r0)
            r9.append(r11)
            java.lang.String r10 = " cross-scene display interval is not met."
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L_0x010e:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "Promotion "
            r9.append(r10)
            r9.append(r11)
            java.lang.String r10 = " display duration has elapsed ("
            r9.append(r10)
            r9.append(r0)
            java.lang.String r10 = " hours)."
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.promotion.PromotionManager.m(com.transsion.memberapi.SkuPromotionItem, java.lang.String, java.lang.String, kotlin.jvm.functions.Function2):void");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object n(java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.transsion.member.promotion.PromotionManager$getLowestPricePromotionItem$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.transsion.member.promotion.PromotionManager$getLowestPricePromotionItem$1 r0 = (com.transsion.member.promotion.PromotionManager$getLowestPricePromotionItem$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.member.promotion.PromotionManager$getLowestPricePromotionItem$1 r0 = new com.transsion.member.promotion.PromotionManager$getLowestPricePromotionItem$1
            r0.<init>(r12, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r13 = r0.L$0
            java.lang.String r13 = (java.lang.String) r13
            kotlin.ResultKt.b(r14)
            goto L_0x0047
        L_0x002d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0035:
            kotlin.ResultKt.b(r14)
            com.transsion.member.promotion.SkuPromotionRepository r14 = r12.q()
            r0.L$0 = r13
            r0.label = r3
            java.lang.Object r14 = r14.d(r0)
            if (r14 != r1) goto L_0x0047
            return r1
        L_0x0047:
            if (r14 == 0) goto L_0x014a
            com.transsion.memberapi.SkuPromotionDto r14 = (com.transsion.memberapi.SkuPromotionDto) r14
            java.util.List r14 = r14.getItems()
            if (r14 != 0) goto L_0x0055
            java.util.List r14 = kotlin.collections.CollectionsKt.l()
        L_0x0055:
            r0 = r14
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0142
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r14 = r14.iterator()
        L_0x0069:
            boolean r1 = r14.hasNext()
            r2 = 0
            if (r1 == 0) goto L_0x0087
            java.lang.Object r1 = r14.next()
            r3 = r1
            com.transsion.memberapi.SkuPromotionItem r3 = (com.transsion.memberapi.SkuPromotionItem) r3
            com.transsion.memberapi.SkuPromotionSku r3 = r3.getSku()
            if (r3 == 0) goto L_0x0081
            java.lang.Double r2 = r3.getDiscountPrice()
        L_0x0081:
            if (r2 == 0) goto L_0x0069
            r0.add(r1)
            goto L_0x0069
        L_0x0087:
            java.util.Iterator r14 = r0.iterator()
            boolean r0 = r14.hasNext()
            if (r0 != 0) goto L_0x0092
            goto L_0x00de
        L_0x0092:
            java.lang.Object r2 = r14.next()
            boolean r0 = r14.hasNext()
            if (r0 != 0) goto L_0x009d
            goto L_0x00de
        L_0x009d:
            r0 = r2
            com.transsion.memberapi.SkuPromotionItem r0 = (com.transsion.memberapi.SkuPromotionItem) r0
            com.transsion.memberapi.SkuPromotionSku r0 = r0.getSku()
            r3 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
            if (r0 == 0) goto L_0x00b6
            java.lang.Double r0 = r0.getDiscountPrice()
            if (r0 == 0) goto L_0x00b6
            double r0 = r0.doubleValue()
            goto L_0x00b7
        L_0x00b6:
            r0 = r3
        L_0x00b7:
            java.lang.Object r5 = r14.next()
            r6 = r5
            com.transsion.memberapi.SkuPromotionItem r6 = (com.transsion.memberapi.SkuPromotionItem) r6
            com.transsion.memberapi.SkuPromotionSku r6 = r6.getSku()
            if (r6 == 0) goto L_0x00cf
            java.lang.Double r6 = r6.getDiscountPrice()
            if (r6 == 0) goto L_0x00cf
            double r6 = r6.doubleValue()
            goto L_0x00d0
        L_0x00cf:
            r6 = r3
        L_0x00d0:
            int r8 = java.lang.Double.compare(r0, r6)
            if (r8 <= 0) goto L_0x00d8
            r2 = r5
            r0 = r6
        L_0x00d8:
            boolean r5 = r14.hasNext()
            if (r5 != 0) goto L_0x00b7
        L_0x00de:
            if (r2 == 0) goto L_0x013a
            r3 = r2
            com.transsion.memberapi.SkuPromotionItem r3 = (com.transsion.memberapi.SkuPromotionItem) r3
            java.util.List r14 = r3.getPlacementScenes()
            if (r14 != 0) goto L_0x00ed
            java.util.List r14 = kotlin.collections.CollectionsKt.l()
        L_0x00ed:
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r14 = r14.iterator()
        L_0x00f8:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto L_0x011f
            java.lang.Object r0 = r14.next()
            r1 = r0
            com.transsion.memberapi.SkuPromotionPlacementScene r1 = (com.transsion.memberapi.SkuPromotionPlacementScene) r1
            java.lang.String r2 = r1.getType()
            boolean r2 = kotlin.jvm.internal.Intrinsics.c(r2, r13)
            if (r2 != 0) goto L_0x011b
            java.lang.String r1 = r1.getType()
            java.lang.String r2 = "MARKETING_PLACEMENT_SCENE_TYPE_UNSPECIFIED"
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)
            if (r1 == 0) goto L_0x00f8
        L_0x011b:
            r7.add(r0)
            goto L_0x00f8
        L_0x011f:
            boolean r13 = r7.isEmpty()
            if (r13 != 0) goto L_0x0132
            r10 = 55
            r11 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            com.transsion.memberapi.SkuPromotionItem r13 = com.transsion.memberapi.SkuPromotionItem.copy$default(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r13
        L_0x0132:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "SKU promotion item does not support required placement"
            r13.<init>(r14)
            throw r13
        L_0x013a:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "SKU promotion item discountPrice is empty"
            r13.<init>(r14)
            throw r13
        L_0x0142:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "SKU promotion items are empty"
            r13.<init>(r14)
            throw r13
        L_0x014a:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "SKU promotion data is empty"
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.promotion.PromotionManager.n(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final SkuPromotionRepository q() {
        return (SkuPromotionRepository) this.f55580a.getValue();
    }

    private final boolean r(SkuPromotionItem skuPromotionItem, String str) {
        long j11;
        long j12;
        String offerPopupPushIntervalSeconds;
        Long x10;
        SkuPromotionCrossScenePolicy crossScenePolicy = skuPromotionItem.getCrossScenePolicy();
        if (crossScenePolicy == null || (offerPopupPushIntervalSeconds = crossScenePolicy.getOfferPopupPushIntervalSeconds()) == null || (x10 = StringsKt.x(offerPopupPushIntervalSeconds)) == null) {
            j11 = 0;
        } else {
            j11 = RangesKt.g(x10.longValue() * 1000, 0);
        }
        if (j11 == 0) {
            return true;
        }
        if (Intrinsics.c(str, SkuPromotionPlacementScene.MARKETING_PLACEMENT_SCENE_TYPE_OFFER_POPUP)) {
            j12 = j.f55608a.c();
        } else if (!Intrinsics.c(str, SkuPromotionPlacementScene.MARKETING_PLACEMENT_SCENE_TYPE_IN_APP_PUSH)) {
            return true;
        } else {
            j12 = g.f55595a.c();
        }
        if (j12 <= 0) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis < j12 || currentTimeMillis - j12 >= j11) {
            return true;
        }
        return false;
    }

    private final void s(Context context, String str, String str2, Function2 function2, Function2 function22, Function1 function1) {
        FragmentActivity fragmentActivity;
        Context context2 = context;
        Function1 function12 = function1;
        if (context2 instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context2;
        } else {
            fragmentActivity = null;
        }
        FragmentActivity fragmentActivity2 = fragmentActivity;
        if (fragmentActivity2 != null && !fragmentActivity2.isFinishing() && !fragmentActivity2.isDestroyed()) {
            t1 unused = k.d(v.a(fragmentActivity2), (CoroutineContext) null, (CoroutineStart) null, new PromotionManager$requestPromotion$1(this, str, str2, function2, function22, fragmentActivity2, function1, (Continuation<? super PromotionManager$requestPromotion$1>) null), 3, (Object) null);
        } else if (function12 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Promotion ");
            String str3 = str2;
            sb2.append(str2);
            sb2.append(" requires an active FragmentActivity");
            function12.invoke(new IllegalStateException(sb2.toString()));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit u(String str, Function0 function0, Function0 function02, Function0 function03, FragmentActivity fragmentActivity, SkuPromotionItem skuPromotionItem) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(skuPromotionItem, "promotionItem");
        if (b.f61994a.a(str)) {
            new MemberPromotionDialog().M0(skuPromotionItem).K0(new p(function0)).L0(new q(function02)).J0(new r(function03)).k0(fragmentActivity, "MemberPromotionDialog");
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit v(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit w(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit x(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit z(Function1 function1, FragmentActivity fragmentActivity, SkuPromotionItem skuPromotionItem) {
        Intrinsics.h(fragmentActivity, "<unused var>");
        Intrinsics.h(skuPromotionItem, "promotionItem");
        if (function1 != null) {
            function1.invoke(skuPromotionItem);
        }
        return Unit.f74408a;
    }

    public final void A(Context context, Function1 function1, Function0 function0, Function1 function12) {
        Intrinsics.h(context, "context");
        boolean z10 = false;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.f();
        }
        if (z10) {
            s(context, SkuPromotionPlacementScene.MARKETING_PLACEMENT_SCENE_TYPE_RETENTION_POPUP, "retention", (Function2) null, new s(function1, function0), function12);
        } else if (function12 != null) {
            function12.invoke(new IllegalStateException("当前国家不支持支付"));
        }
    }

    public final Object o(Continuation continuation) {
        return q().d(continuation);
    }

    public final void p() {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PromotionManager$getMemberSKUPromotion$1(this, (Continuation<? super PromotionManager$getMemberSKUPromotion$1>) null), 3, (Object) null);
    }

    public final void t(Context context, String str, Function0 function0, Function0 function02, Function0 function03, Function1 function1) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "sceneId");
        s(context, SkuPromotionPlacementScene.MARKETING_PLACEMENT_SCENE_TYPE_OFFER_POPUP, "dialog", new PromotionManager$showDialog$1(g.f55595a), new o(str, function0, function02, function03), function1);
    }

    public final void y(Context context, Function1 function1, Function1 function12) {
        Intrinsics.h(context, "context");
        s(context, SkuPromotionPlacementScene.MARKETING_PLACEMENT_SCENE_TYPE_IN_APP_PUSH, PushMsgSource.SOURCE_PUSH, new PromotionManager$showPush$1(j.f55608a), new t(function1), function12);
    }
}
