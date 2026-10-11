/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import androidx.lifecycle.b0;
import com.blankj.utilcode.util.o;
import com.google.gson.reflect.TypeToken;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.report.launch.b;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.bean.SkuData;
import com.transsion.payment.lib.c;
import com.transsion.payment.lib.strategy.PaynicornStrategy;
import com.transsion.payment.lib.strategy.PaynicornStrategy$fetchSkuList$1$type$1;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class PaynicornStrategy$fetchSkuList$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ PaynicornStrategy this$0;

    PaynicornStrategy$fetchSkuList$1(PaynicornStrategy paynicornStrategy, Continuation continuation) {
        this.this$0 = paynicornStrategy;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PaynicornStrategy paynicornStrategy = this.this$0;
        object = new PaynicornStrategy$fetchSkuList$1(paynicornStrategy, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PaynicornStrategy$fetchSkuList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PaynicornStrategy$fetchSkuList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object list2) {
        String string2;
        boolean bl;
        Object object = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                list2 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw list2;
            }
            ResultKt.b(list2);
        } else {
            ResultKt.b(list2);
            list2 = PaynicornStrategy.d(this.this$0);
            this.label = n9;
            list2 = ((PaymentService)((Object)list2)).d(this);
            if (list2 == object) {
                return object;
            }
        }
        list2 = (BaseDto)((Object)list2);
        if (list2 != null && (bl = Intrinsics.c(object = ((BaseDto)((Object)list2)).getCode(), string2 = "0"))) {
            object = PaynicornStrategy.e(this.this$0);
            list2 = (list2 = (SkuData)((BaseDto)((Object)list2)).getData()) != null ? ((SkuData)((Object)list2)).getSkuList() : null;
            ((b0)object).n(list2);
            return Unit.a;
        }
        list2 = b.a.b();
        object = c.a.a();
        string2 = "[\n{\n\"coin\": \"10\",\n\"formatPrice\": \"US$0.49\",\n\"priceCurrencyCode\": \"USD\",\n\"skuId\": \"reelshort_coin_20240313\"\n},\n{\n\"coin\": \"30\",\n\"formatPrice\": \"US$0.99\",\n\"priceCurrencyCode\": \"USD\",\n\"skuId\": \"reelshort_coin_20240222\"\n},\n{\n\"coin\": \"54\",\n\"formatPrice\": \"US$1.49\",\n\"priceCurrencyCode\": \"USD\",\n\"skuId\": \"reelshort_coin_54_20240303\"\n},\n{\n\"coin\": \"118\",\n\"formatPrice\": \"US$4.99\",\n\"priceCurrencyCode\": \"USD\",\n\"skuId\": \"reelshort_coin_118_20240303\"\n}\n]";
        list2 = ((MMKV)((Object)list2)).getString((String)object, string2);
        object = new PaynicornStrategy$fetchSkuList$1$type$1();
        object = ((TypeToken)object).getType();
        list2 = (ArrayList)o.e((String)((Object)list2), (Type)object);
        object = PaynicornStrategy.e(this.this$0);
        ((b0)object).n(list2);
        return Unit.a;
    }
}

