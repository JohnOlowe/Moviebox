/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import com.transsion.member.dialog.MemberBasicDialog;
import com.transsion.member.promotion.PromotionManager;
import com.transsion.memberapi.MemberPriceData;
import com.transsion.memberapi.SkuPromotionDto;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MemberBasicDialog$loadPromotionConcurrently$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MemberBasicDialog this$0;

    MemberBasicDialog$loadPromotionConcurrently$1(MemberBasicDialog memberBasicDialog, Continuation continuation) {
        this.this$0 = memberBasicDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberBasicDialog memberBasicDialog = this.this$0;
        MemberBasicDialog$loadPromotionConcurrently$1 memberBasicDialog$loadPromotionConcurrently$1 = new MemberBasicDialog$loadPromotionConcurrently$1(memberBasicDialog, continuation);
        memberBasicDialog$loadPromotionConcurrently$1.L$0 = object;
        return memberBasicDialog$loadPromotionConcurrently$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberBasicDialog$loadPromotionConcurrently$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberBasicDialog$loadPromotionConcurrently$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        boolean bl;
        boolean bl2;
        Object object3;
        block11: {
            object3 = IntrinsicsKt.f();
            bl2 = this.label;
            bl = true;
            if (bl2) {
                if (bl2 != bl) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                object3 = (MemberBasicDialog)this.L$0;
                ResultKt.b(object);
            } else {
                ResultKt.b(object);
                object = (n0)this.L$0;
                object = this.this$0;
                object2 = Result.Companion;
                object2 = MemberBasicDialog.u0((MemberBasicDialog)object);
                this.L$0 = object;
                this.label = bl;
                object2 = ((PromotionManager)object2).o(this);
                if (object2 == object3) {
                    return object3;
                }
                object3 = object;
                object = object2;
            }
            try {
                object = (SkuPromotionDto)object;
                MemberBasicDialog.v0((MemberBasicDialog)object3, (SkuPromotionDto)object);
                object = Unit.a;
                Result.constructor-impl(object);
                break block11;
            }
            catch (Throwable throwable) {}
            object3 = Result.Companion;
            object = ResultKt.a(throwable);
            Result.constructor-impl(object);
        }
        MemberBasicDialog.w0(this.this$0, bl);
        object = MemberBasicDialog.s0(this.this$0);
        if (object != null) {
            object3 = this.this$0;
            object2 = MemberBasicDialog.t0((MemberBasicDialog)object3);
            if (object2 != null) {
                object2 = ((SkuPromotionDto)object2).getItems();
            } else {
                bl2 = false;
                object2 = null;
            }
            MemberBasicDialog.r0((MemberBasicDialog)object3, (MemberPriceData)object, (List)object2);
        }
        return Unit.a;
    }
}

