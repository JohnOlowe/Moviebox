/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import ak.o;
import androidx.fragment.app.FragmentActivity;
import com.transsion.member.promotion.PromotionManager;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PromotionManager$requestPromotion$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ FragmentActivity $activity;
    final /* synthetic */ Function2 $canShow;
    final /* synthetic */ String $displayType;
    final /* synthetic */ Function1 $onLoadFailed;
    final /* synthetic */ Function2 $onPromotionReady;
    final /* synthetic */ String $placementSceneType;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PromotionManager this$0;

    PromotionManager$requestPromotion$1(PromotionManager promotionManager, String string2, String string3, Function2 function2, Function2 function22, FragmentActivity fragmentActivity, Function1 function1, Continuation continuation) {
        this.this$0 = promotionManager;
        this.$placementSceneType = string2;
        this.$displayType = string3;
        this.$canShow = function2;
        this.$onPromotionReady = function22;
        this.$activity = fragmentActivity;
        this.$onLoadFailed = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PromotionManager promotionManager = this.this$0;
        String string2 = this.$placementSceneType;
        String string3 = this.$displayType;
        Function2 function2 = this.$canShow;
        Function2 function22 = this.$onPromotionReady;
        FragmentActivity fragmentActivity = this.$activity;
        Function1 function1 = this.$onLoadFailed;
        PromotionManager$requestPromotion$1 promotionManager$requestPromotion$1 = new PromotionManager$requestPromotion$1(promotionManager, string2, string3, function2, function22, fragmentActivity, function1, continuation);
        promotionManager$requestPromotion$1.L$0 = object;
        return promotionManager$requestPromotion$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PromotionManager$requestPromotion$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PromotionManager$requestPromotion$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        block15: {
            block14: {
                object5 = IntrinsicsKt.f();
                int n8 = this.label;
                int n9 = 1;
                if (n8 != 0) {
                    if (n8 != n9) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object5 = (n0)this.L$0;
                    try {
                        ResultKt.b(object);
                        break block14;
                    }
                    finally {
                        break block15;
                    }
                }
                ResultKt.b(object);
                object = (n0)this.L$0;
                object4 = this.this$0;
                object3 = this.$placementSceneType;
                try {
                    object2 = Result.Companion;
                    this.L$0 = object;
                    this.label = n9;
                    object = PromotionManager.k((PromotionManager)object4, (String)object3, this);
                    if (object != object5) break block14;
                    return object5;
                }
                catch (Throwable throwable2) {}
            }
            object = (SkuPromotionItem)object;
            return Result.constructor-impl(object);
        }
        object5 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object5 = this.this$0;
        object4 = this.$placementSceneType;
        String string2 = this.$displayType;
        object3 = this.$canShow;
        object2 = this.$onPromotionReady;
        FragmentActivity fragmentActivity = this.$activity;
        Function1 function1 = this.$onLoadFailed;
        boolean bl = Result.isSuccess-impl(object);
        if (bl) {
            Object object6;
            block16: {
                object6 = object;
                object6 = (SkuPromotionItem)object;
                try {
                    o o8 = o.a;
                    boolean bl2 = o8.i();
                    if (bl2) {
                        object5 = new StringBuilder();
                        object4 = "Promotion ";
                        ((StringBuilder)object5).append((String)object4);
                        ((StringBuilder)object5).append(string2);
                        object4 = " is unavailable in kids mode.";
                        ((StringBuilder)object5).append((String)object4);
                        object5 = ((StringBuilder)object5).toString();
                        object5 = object5.toString();
                        object4 = new IllegalStateException((String)object5);
                        throw object4;
                    }
                    PromotionManager.j((PromotionManager)object5, (SkuPromotionItem)object6, (String)object4, string2, (Function2)object3);
                    object5 = Unit.a;
                    object5 = Result.constructor-impl(object5);
                    break block16;
                }
                catch (Throwable throwable3) {}
                object4 = Result.Companion;
                object5 = Result.constructor-impl(ResultKt.a(throwable3));
            }
            object4 = Result.exceptionOrNull-impl(object5);
            if (object4 == null) {
                object5 = (Unit)object5;
                object2.invoke(fragmentActivity, object6);
            } else if (function1 != null) {
                function1.invoke(object4);
            }
        }
        object5 = this.$onLoadFailed;
        if ((object = Result.exceptionOrNull-impl(object)) == null) return Unit.a;
        if (object5 == null) return Unit.a;
        object5.invoke(object);
        return Unit.a;
    }
}

