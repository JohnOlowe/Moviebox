/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.therouter.TheRouter;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.promotion.MemberPromotionDialog;
import com.transsion.member.promotion.MemberRetentionDialog;
import com.transsion.member.promotion.PromotionManager$a;
import com.transsion.member.promotion.PromotionManager$getLowestPricePromotionItem$1;
import com.transsion.member.promotion.PromotionManager$getMemberSKUPromotion$1;
import com.transsion.member.promotion.PromotionManager$requestPromotion$1;
import com.transsion.member.promotion.PromotionManager$showDialog$1;
import com.transsion.member.promotion.PromotionManager$showPush$1;
import com.transsion.member.promotion.SkuPromotionRepository;
import com.transsion.member.promotion.g;
import com.transsion.member.promotion.j;
import com.transsion.member.promotion.m;
import com.transsion.member.promotion.n;
import com.transsion.member.promotion.o;
import com.transsion.member.promotion.p;
import com.transsion.member.promotion.q;
import com.transsion.member.promotion.r;
import com.transsion.member.promotion.s;
import com.transsion.member.promotion.t;
import com.transsion.member.promotion.u;
import com.transsion.member.promotion.v;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.SkuPromotionContent;
import com.transsion.memberapi.SkuPromotionCrossScenePolicy;
import com.transsion.memberapi.SkuPromotionDto;
import com.transsion.memberapi.SkuPromotionItem;
import com.transsion.memberapi.SkuPromotionPlacementScene;
import ii.b;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class PromotionManager {
    private static final PromotionManager$a b;
    public static final int c;
    private final Lazy a;

    static {
        PromotionManager$a promotionManager$a;
        b = promotionManager$a = new PromotionManager$a(null);
        c = 8;
    }

    public PromotionManager() {
        Object object = new n();
        this.a = object = LazyKt.b((Function0)object);
    }

    private static final Unit B(Function1 object, Function0 function0, FragmentActivity fragmentActivity, SkuPromotionItem object2) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(object2, "promotionItem");
        MemberRetentionDialog memberRetentionDialog = new MemberRetentionDialog();
        memberRetentionDialog = memberRetentionDialog.C0((SkuPromotionItem)object2);
        u u8 = new u((Function1)object, (SkuPromotionItem)object2);
        object = memberRetentionDialog.B0(u8);
        object2 = new v(function0);
        ((MemberRetentionDialog)object).A0((Function0)object2).k0(fragmentActivity, "MemberRetentionDialog");
        return Unit.a;
    }

    private static final Unit C(Function1 function1, SkuPromotionItem skuPromotionItem) {
        if (function1 != null) {
            function1.invoke(skuPromotionItem);
        }
        return Unit.a;
    }

    private static final Unit D(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.a;
    }

    private static final SkuPromotionRepository E() {
        SkuPromotionRepository skuPromotionRepository = new SkuPromotionRepository();
        return skuPromotionRepository;
    }

    public static /* synthetic */ Unit a(Function1 function1, Function0 function0, FragmentActivity fragmentActivity, SkuPromotionItem skuPromotionItem) {
        return PromotionManager.B(function1, function0, fragmentActivity, skuPromotionItem);
    }

    public static /* synthetic */ Unit b(Function1 function1, FragmentActivity fragmentActivity, SkuPromotionItem skuPromotionItem) {
        return PromotionManager.z(function1, fragmentActivity, skuPromotionItem);
    }

    public static /* synthetic */ Unit c(Function0 function0) {
        return PromotionManager.x(function0);
    }

    public static /* synthetic */ Unit d(Function0 function0) {
        return PromotionManager.D(function0);
    }

    public static /* synthetic */ Unit e(Function0 function0) {
        return PromotionManager.v(function0);
    }

    public static /* synthetic */ Unit f(String string2, Function0 function0, Function0 function02, Function0 function03, FragmentActivity fragmentActivity, SkuPromotionItem skuPromotionItem) {
        return PromotionManager.u(string2, function0, function02, function03, fragmentActivity, skuPromotionItem);
    }

    public static /* synthetic */ Unit g(Function0 function0) {
        return PromotionManager.w(function0);
    }

    public static /* synthetic */ Unit h(Function1 function1, SkuPromotionItem skuPromotionItem) {
        return PromotionManager.C(function1, skuPromotionItem);
    }

    public static /* synthetic */ SkuPromotionRepository i() {
        return PromotionManager.E();
    }

    public static final /* synthetic */ void j(PromotionManager promotionManager, SkuPromotionItem skuPromotionItem, String string2, String string3, Function2 function2) {
        promotionManager.m(skuPromotionItem, string2, string3, function2);
    }

    public static final /* synthetic */ Object k(PromotionManager promotionManager, String string2, Continuation continuation) {
        return promotionManager.n(string2, continuation);
    }

    public static final /* synthetic */ SkuPromotionRepository l(PromotionManager promotionManager) {
        return promotionManager.q();
    }

    /*
     * WARNING - void declaration
     */
    private final void m(SkuPromotionItem object, String object2, String string2, Function2 object3) {
        int n8;
        block12: {
            boolean bl;
            Object object4;
            block13: {
                Object object5;
                boolean bl2;
                Object object6;
                Object object7;
                Object object8;
                long l8;
                int n10;
                Object object9;
                block14: {
                    block11: {
                        boolean bl3;
                        object4 = ((SkuPromotionItem)object).getPromotionContent();
                        n8 = object4 != null && (object4 = ((SkuPromotionContent)object4).getCountdownHours()) != null ? (Integer)object4 : 12;
                        object9 = m.a;
                        n10 = n8 * 3600;
                        long l9 = n10;
                        l8 = 1000L;
                        boolean n9 = ((m)object9).b(l9 *= l8, (SkuPromotionItem)object);
                        if (n9) break block12;
                        object4 = "Member promotion ";
                        if (object3 == null) break block13;
                        object9 = ((SkuPromotionItem)object).getPlacementScenes();
                        if (object9 == null) {
                            object9 = CollectionsKt.l();
                        }
                        object9 = (Iterable)object9;
                        object8 = object9.iterator();
                        do {
                            bl2 = object8.hasNext();
                            object5 = null;
                            if (!bl2) break block11;
                            object6 = object8.next();
                            object7 = object6;
                        } while (!(bl3 = Intrinsics.c(object7 = ((SkuPromotionPlacementScene)object6).getType(), object2)));
                        break block14;
                    }
                    bl2 = false;
                    object6 = null;
                }
                object6 = (SkuPromotionPlacementScene)object6;
                if (object6 == null) {
                    object9 = object9.iterator();
                    while ((n10 = (int)(object9.hasNext() ? 1 : 0)) != 0) {
                        object6 = object8 = object9.next();
                        object6 = ((SkuPromotionPlacementScene)object8).getType();
                        bl2 = Intrinsics.c(object6, object7 = "MARKETING_PLACEMENT_SCENE_TYPE_UNSPECIFIED");
                        if (!bl2) continue;
                        object5 = object8;
                        break;
                    }
                    object6 = object5;
                    object6 = (SkuPromotionPlacementScene)object5;
                }
                if (object6 != null) {
                    void var13_14;
                    object9 = ((SkuPromotionPlacementScene)object6).getIntervalSeconds();
                    long l9 = 0L;
                    if (object9 != null && (object9 = StringsKt.x((String)object9)) != null) {
                        long l10 = (Long)object9 * l8;
                        l9 = RangesKt.g(l10, l9);
                    }
                    if ((object9 = ((SkuPromotionPlacementScene)object6).getMaxCount()) != null) {
                        int n9 = (Integer)object9;
                    } else {
                        int n11 = -1 >>> 1;
                    }
                    object8 = l9;
                    object9 = (int)var13_14;
                    object3 = (Boolean)object3.invoke(object8, object9);
                    boolean bl4 = (Boolean)object3;
                    if (!bl4) {
                        object = new StringBuilder();
                        ((StringBuilder)object).append((String)object4);
                        ((StringBuilder)object).append(string2);
                        ((StringBuilder)object).append(" display conditions are not met: interval or daily limit.");
                        object = ((StringBuilder)object).toString();
                        object = object.toString();
                        object2 = new IllegalStateException((String)object);
                        throw object2;
                    }
                } else {
                    object = new StringBuilder();
                    ((StringBuilder)object).append("SKU promotion item does not support required placement: ");
                    ((StringBuilder)object).append((String)object2);
                    object = ((StringBuilder)object).toString();
                    object = object.toString();
                    object2 = new IllegalStateException((String)object);
                    throw object2;
                }
            }
            if (bl = this.r((SkuPromotionItem)object, (String)object2)) {
                return;
            }
            object = new StringBuilder();
            ((StringBuilder)object).append((String)object4);
            ((StringBuilder)object).append(string2);
            ((StringBuilder)object).append(" cross-scene display interval is not met.");
            object = ((StringBuilder)object).toString();
            object = object.toString();
            object2 = new IllegalStateException((String)object);
            throw object2;
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("Promotion ");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(" display duration has elapsed (");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(" hours).");
        object = ((StringBuilder)object).toString();
        object = object.toString();
        object2 = new IllegalStateException((String)object);
        throw object2;
    }

    /*
     * Unable to fully structure code
     */
    private final Object n(String var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof PromotionManager$getLowestPricePromotionItem$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (PromotionManager$getLowestPricePromotionItem$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new PromotionManager$getLowestPricePromotionItem$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 1;
        if (var6_6 == 0) ** GOTO lbl23
        if (var6_6 == var7_7) {
            var1_1 = (String)var4_4.L$0;
            ResultKt.b(var2_2);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl23:
            // 1 sources

            ResultKt.b(var2_2);
            var2_2 = this.q();
            var4_4.L$0 = var1_1;
            var4_4.label = var7_7;
            var2_2 = var2_2.d((Continuation)var4_4);
            if (var2_2 == var8_8) {
                return var8_8;
            }
        }
        if (var2_2 != null) {
            if ((var2_2 = ((SkuPromotionDto)var2_2).getItems()) == null) {
                var2_2 = CollectionsKt.l();
            }
            var4_4 = var2_2;
            var4_4 = (Collection)var2_2;
            var3_3 = var4_4.isEmpty();
            if (!var3_3) {
                var2_2 = (Iterable)var2_2;
                var4_4 = new ArrayList();
                var2_2 = var2_2.iterator();
                while (true) {
                    var5_5 = (int)var2_2.hasNext();
                    var6_6 = 0;
                    var9_9 = null;
                    if (var5_5 == 0) break;
                    var10_10 = var8_8 = var2_2.next();
                    var10_10 = ((SkuPromotionItem)var8_8).getSku();
                    if (var10_10 != null) {
                        var9_9 = var10_10.getDiscountPrice();
                    }
                    if (var9_9 == null) continue;
                    var4_4.add(var8_8);
                }
                var2_2 = var4_4.iterator();
                var3_3 = var2_2.hasNext();
                if (var3_3) {
                    var9_9 = var2_2.next();
                    var3_3 = var2_2.hasNext();
                    if (var3_3) {
                        var4_4 = var9_9;
                        var4_4 = ((SkuPromotionItem)var9_9).getSku();
                        var11_11 = 1.7976931348623157E308;
                        var13_12 = var4_4 != null && (var4_4 = var4_4.getDiscountPrice()) != null ? var4_4.doubleValue() : var11_11;
                        do {
                            var15_13 = var2_2.next();
                            var16_14 = var15_13;
                            var16_14 = ((SkuPromotionItem)var15_13).getSku();
                            var17_15 = var16_14 != null && (var16_14 = var16_14.getDiscountPrice()) != null ? var16_14.doubleValue() : var11_11;
                            var19_16 = Double.compare(var13_12, var17_15);
                            if (var19_16 <= 0) continue;
                            var9_9 = var15_13;
                            var13_12 = var17_15;
                        } while (var20_17 = var2_2.hasNext());
                    }
                }
                if (var9_9 != null) {
                    var10_10 = var9_9;
                    var10_10 = (SkuPromotionItem)var9_9;
                    var2_2 = var10_10.getPlacementScenes();
                    if (var2_2 == null) {
                        var2_2 = CollectionsKt.l();
                    }
                    var2_2 = (Iterable)var2_2;
                    var21_18 = new ArrayList<Object>();
                    var2_2 = var2_2.iterator();
                    while (var3_3 = var2_2.hasNext()) {
                        var8_8 = var4_4 = var2_2.next();
                        var8_8 = (SkuPromotionPlacementScene)var4_4;
                        var9_9 = var8_8.getType();
                        var6_6 = (int)Intrinsics.c(var9_9, var1_1);
                        if (var6_6 == 0 && (var5_5 = (int)Intrinsics.c(var8_8 = var8_8.getType(), var9_9 = "MARKETING_PLACEMENT_SCENE_TYPE_UNSPECIFIED")) == 0) continue;
                        var21_18.add(var4_4);
                    }
                    var22_19 = var21_18.isEmpty();
                    if (!var22_19) {
                        return SkuPromotionItem.copy$default((SkuPromotionItem)var10_10, null, null, null, var21_18, null, null, 55, null);
                    }
                    var1_1 = new IllegalStateException("SKU promotion item does not support required placement");
                    throw var1_1;
                }
                var1_1 = new IllegalStateException("SKU promotion item discountPrice is empty");
                throw var1_1;
            }
            var1_1 = new IllegalStateException("SKU promotion items are empty");
            throw var1_1;
        }
        var1_1 = new IllegalStateException("SKU promotion data is empty");
        throw var1_1;
    }

    private final SkuPromotionRepository q() {
        return (SkuPromotionRepository)this.a.getValue();
    }

    private final boolean r(SkuPromotionItem object, String string2) {
        boolean bl;
        block10: {
            long l8;
            long l9;
            long l10;
            long l11;
            long l12;
            block9: {
                block8: {
                    object = ((SkuPromotionItem)object).getCrossScenePolicy();
                    l12 = 0L;
                    if (object != null && (object = ((SkuPromotionCrossScenePolicy)object).getOfferPopupPushIntervalSeconds()) != null && (object = StringsKt.x((String)object)) != null) {
                        l11 = (Long)object;
                        long l13 = 1000L;
                        l11 = RangesKt.g(l11 * l13, l12);
                    } else {
                        l11 = l12;
                    }
                    l10 = l11 == l12 ? 0 : (l11 < l12 ? -1 : 1);
                    bl = true;
                    if (l10 == false) {
                        return bl;
                    }
                    object = "MARKETING_PLACEMENT_SCENE_TYPE_OFFER_POPUP";
                    l10 = (long)Intrinsics.c(string2, object);
                    if (l10 == false) break block8;
                    object = j.a;
                    l9 = ((j)object).c();
                    break block9;
                }
                object = "MARKETING_PLACEMENT_SCENE_TYPE_IN_APP_PUSH";
                l10 = (long)Intrinsics.c(string2, object);
                if (l10 == false) break block10;
                object = g.a;
                l9 = ((g)object).c();
            }
            long l14 = l9 == l12 ? 0 : (l9 < l12 ? -1 : 1);
            if (l14 <= 0) {
                return bl;
            }
            l12 = System.currentTimeMillis();
            long l15 = l12 - l9;
            long l16 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
            if (l16 >= 0 && (l10 = (l8 = (l12 -= l9) - l11) == 0L ? 0 : (l8 < 0L ? -1 : 1)) < 0) {
                bl = false;
            }
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void s(Context object, String string2, String string3, Function2 function2, Function2 function22, Function1 function1) {
        boolean bl;
        Object object2 = object;
        Function1 function12 = function1;
        boolean bl2 = object instanceof FragmentActivity;
        if (bl2) {
            object2 = (FragmentActivity)object;
        } else {
            bl = false;
            object2 = null;
        }
        Object object3 = object2;
        if (object2 != null && !(bl = ((Activity)object2).isFinishing()) && !(bl = ((Activity)object2).isDestroyed())) {
            PromotionManager$requestPromotion$1 promotionManager$requestPromotion$1;
            LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a((androidx.lifecycle.u)object2);
            object2 = promotionManager$requestPromotion$1;
            PromotionManager promotionManager = this;
            String string4 = string2;
            function12 = function1;
            promotionManager$requestPromotion$1 = new PromotionManager$requestPromotion$1(this, string2, string3, function2, function22, (FragmentActivity)object3, function1, null);
            object = lifecycleCoroutineScope;
            function2 = promotionManager$requestPromotion$1;
            int n8 = 3;
            i.d(lifecycleCoroutineScope, null, null, promotionManager$requestPromotion$1, n8, null);
            return;
        }
        if (function12 != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Promotion ");
            String string5 = string3;
            stringBuilder.append(string3);
            string5 = " requires an active FragmentActivity";
            stringBuilder.append(string5);
            String string6 = stringBuilder.toString();
            object2 = new IllegalStateException(string6);
            function12.invoke(object2);
        }
    }

    private static final Unit u(String object, Function0 object2, Function0 function0, Function0 function02, FragmentActivity fragmentActivity, SkuPromotionItem object3) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(object3, "promotionItem");
        b b9 = ii.b.a;
        boolean bl = b9.a((String)object);
        if (bl) {
            object = new MemberPromotionDialog();
            object = ((MemberPromotionDialog)object).M0((SkuPromotionItem)object3);
            object3 = new p((Function0)object2);
            object = ((MemberPromotionDialog)object).K0((Function0)object3);
            object2 = new q(function0);
            object = ((MemberPromotionDialog)object).L0((Function0)object2);
            object2 = new r(function02);
            object = ((MemberPromotionDialog)object).J0((Function0)object2);
            object2 = "MemberPromotionDialog";
            ((BaseDialog)object).k0(fragmentActivity, (String)object2);
        }
        return Unit.a;
    }

    private static final Unit v(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.a;
    }

    private static final Unit w(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.a;
    }

    private static final Unit x(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.a;
    }

    private static final Unit z(Function1 function1, FragmentActivity object, SkuPromotionItem skuPromotionItem) {
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        object = "promotionItem";
        Intrinsics.h(skuPromotionItem, (String)object);
        if (function1 != null) {
            function1.invoke(skuPromotionItem);
        }
        return Unit.a;
    }

    public final void A(Context object, Function1 object2, Function0 function0, Function1 function1) {
        Intrinsics.h(object, "context");
        boolean bl = false;
        Object object3 = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        object3 = (IMemberApi)TheRouter.d(clazz, (Object[])object3);
        if (object3 != null) {
            bl = object3.f();
        }
        if (!bl) {
            if (function1 != null) {
                object2 = "\u5f53\u524d\u56fd\u5bb6\u4e0d\u652f\u6301\u652f\u4ed8";
                object = new IllegalStateException((String)object2);
                function1.invoke(object);
            }
            return;
        }
        s s8 = new s((Function1)object2, function0);
        object3 = object;
        this.s((Context)object, "MARKETING_PLACEMENT_SCENE_TYPE_RETENTION_POPUP", "retention", null, s8, function1);
    }

    public final Object o(Continuation continuation) {
        return this.q().d(continuation);
    }

    public final void p() {
        n0 n02 = o0.a(y0.b());
        PromotionManager$getMemberSKUPromotion$1 promotionManager$getMemberSKUPromotion$1 = new PromotionManager$getMemberSKUPromotion$1(this, null);
        i.d(n02, null, null, promotionManager$getMemberSKUPromotion$1, 3, null);
    }

    public final void t(Context context, String string2, Function0 function0, Function0 function02, Function0 function03, Function1 function1) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "sceneId");
        g g9 = g.a;
        PromotionManager$showDialog$1 promotionManager$showDialog$1 = new PromotionManager$showDialog$1(g9);
        o o8 = new o(string2, function0, function02, function03);
        this.s(context, "MARKETING_PLACEMENT_SCENE_TYPE_OFFER_POPUP", "dialog", promotionManager$showDialog$1, o8, function1);
    }

    public final void y(Context context, Function1 function1, Function1 function12) {
        Intrinsics.h(context, "context");
        j j8 = j.a;
        PromotionManager$showPush$1 promotionManager$showPush$1 = new PromotionManager$showPush$1(j8);
        t t8 = new t(function1);
        this.s(context, "MARKETING_PLACEMENT_SCENE_TYPE_IN_APP_PUSH", "push", promotionManager$showPush$1, t8, function12);
    }
}

