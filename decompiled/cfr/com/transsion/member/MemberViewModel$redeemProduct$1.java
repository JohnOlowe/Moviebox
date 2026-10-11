/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.member.MemberViewModel;
import com.transsion.member.bean.RedeemResult;
import com.transsion.memberapi.SkuItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class MemberViewModel$redeemProduct$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ SkuItem $skuItem;
    int label;
    final /* synthetic */ MemberViewModel this$0;

    MemberViewModel$redeemProduct$1(MemberViewModel memberViewModel, SkuItem skuItem, Continuation continuation) {
        this.this$0 = memberViewModel;
        this.$skuItem = skuItem;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberViewModel memberViewModel = this.this$0;
        SkuItem skuItem = this.$skuItem;
        object = new MemberViewModel$redeemProduct$1(memberViewModel, skuItem, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberViewModel$redeemProduct$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberViewModel$redeemProduct$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        boolean bl;
        void var8_14;
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = this.this$0;
            object2 = this.$skuItem;
            this.label = n9;
            object = MemberViewModel.q((MemberViewModel)object, (SkuItem)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        object = (BaseDto)object;
        boolean bl2 = false;
        object3 = null;
        if (object != null) {
            object2 = ((BaseDto)object).getCode();
        } else {
            n8 = 0;
            object2 = null;
        }
        Object object4 = "0";
        n8 = Intrinsics.c(object2, object4) ? 1 : 0;
        if (n8 != 0 && (object2 = ((BaseDto)object).getData()) != null) {
            object = ((BaseDto)object).getData();
            Intrinsics.e(object);
            object = (RedeemResult)object;
            object3 = ((RedeemResult)object).getOrderId();
            object2 = MemberViewModel.j(this.this$0);
            object4 = this.$skuItem.getSkuId();
            object2 = object2.get(object4);
            bl2 = Intrinsics.c(object3, object2);
            object2 = "}";
            if (bl2) {
                object4 = a.a;
                object3 = ((RedeemResult)object).getOrderId();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("RedeemProductSucceed: ");
                stringBuilder.append((String)object3);
                stringBuilder.append((String)object2);
                String string2 = stringBuilder.toString();
                int n10 = 4;
                Object var11_23 = null;
                String string3 = "MemberViewModel";
                boolean bl3 = false;
                Object var13_29 = null;
                a$a.f((a$a)object4, string3, string2, false, n10, null);
                object3 = MemberViewModel.j(this.this$0);
                object2 = this.$skuItem.getSkuId();
                object3.remove(object2);
            } else {
                object4 = a.a;
                object3 = ((RedeemResult)object).getOrderId();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("RedeemProductSucceed but orderId not match: ");
                stringBuilder.append((String)object3);
                stringBuilder.append((String)object2);
                String string4 = stringBuilder.toString();
                int n11 = 4;
                Object var11_24 = null;
                String string5 = "MemberViewModel";
                boolean bl4 = false;
                Object var13_30 = null;
                a$a.f((a$a)object4, string5, string4, false, n11, null);
            }
            object3 = MemberViewModel.k(this.this$0);
            ((b0)object3).q(object);
            return Unit.a;
        }
        a$a a$a = a.a;
        if (object != null) {
            object2 = ((BaseDto)object).getReason();
        } else {
            n8 = 0;
            object2 = null;
        }
        if (object != null) {
            object4 = ((BaseDto)object).getCode();
        } else {
            n9 = 0;
            object4 = null;
        }
        if (object != null) {
            String string6 = ((BaseDto)object).getMsg();
        } else {
            Object var8_13 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string7 = "RedeemProduct fail: ";
        stringBuilder.append(string7);
        stringBuilder.append((String)object2);
        object2 = " ";
        stringBuilder.append((String)object2);
        stringBuilder.append((String)object4);
        stringBuilder.append((String)object2);
        stringBuilder.append((String)var8_14);
        String string8 = stringBuilder.toString();
        int n12 = 4;
        boolean bl5 = false;
        object4 = "MemberViewModel";
        stringBuilder = null;
        object2 = a$a;
        a$a.l(a$a, (String)object4, string8, false, n12, null);
        if (object != null) {
            object = ((BaseDto)object).getReason();
        } else {
            bl = false;
            object = null;
        }
        object2 = "EXCHANGE_FAIL";
        bl = Intrinsics.c(object, object2);
        if (bl) {
            object = MemberViewModel.j(this.this$0);
            object2 = this.$skuItem.getSkuId();
            object.remove(object2);
            object = this.$skuItem.getSkuId();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("Should remove the orderId for ");
            ((StringBuilder)object2).append((String)object);
            String string9 = ((StringBuilder)object2).toString();
            n12 = 4;
            bl5 = false;
            object4 = "MemberViewModel";
            stringBuilder = null;
            object2 = a$a;
            a$a.f(a$a, (String)object4, string9, false, n12, null);
        }
        object = MemberViewModel.k(this.this$0);
        ((b0)object).q(null);
        return Unit.a;
    }
}

