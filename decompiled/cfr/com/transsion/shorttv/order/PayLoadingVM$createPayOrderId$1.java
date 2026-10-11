/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv.order.PayLoadingVM;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import com.transsion.shorttv.order.bean.HttpErrorBodyBean;
import com.transsion.shorttv.order.bean.HttpErrorBodyBean$a;
import com.transsion.shorttv.order.g;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import retrofit2.HttpException;

final class PayLoadingVM$createPayOrderId$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ CreatePaynicornOrderReqBean $orderReq;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PayLoadingVM this$0;

    PayLoadingVM$createPayOrderId$1(CreatePaynicornOrderReqBean createPaynicornOrderReqBean, PayLoadingVM payLoadingVM, Continuation continuation) {
        this.$orderReq = createPaynicornOrderReqBean;
        this.this$0 = payLoadingVM;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        CreatePaynicornOrderReqBean createPaynicornOrderReqBean = this.$orderReq;
        PayLoadingVM payLoadingVM = this.this$0;
        PayLoadingVM$createPayOrderId$1 payLoadingVM$createPayOrderId$1 = new PayLoadingVM$createPayOrderId$1(createPaynicornOrderReqBean, payLoadingVM, continuation);
        payLoadingVM$createPayOrderId$1.L$0 = object;
        return payLoadingVM$createPayOrderId$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PayLoadingVM$createPayOrderId$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PayLoadingVM$createPayOrderId$1)object).invokeSuspend(object2);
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
        int n8;
        Object object4;
        block12: {
            block11: {
                block13: {
                    object4 = IntrinsicsKt.f();
                    n8 = this.label;
                    int n9 = 1;
                    if (n8 != 0) {
                        if (n8 != n9) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        object4 = (PayLoadingVM)this.L$0;
                        try {
                            ResultKt.b(object);
                            break block11;
                        }
                        finally {
                            break block12;
                        }
                    }
                    ResultKt.b(object);
                    object = (n0)this.L$0;
                    object = this.$orderReq;
                    object3 = this.this$0;
                    try {
                        object2 = Result.Companion;
                        object2 = g.a;
                        this.L$0 = object3;
                        this.label = n9;
                        object = ((g)object2).b((CreatePaynicornOrderReqBean)object, this);
                        if (object != object4) break block13;
                        return object4;
                    }
                    catch (Throwable throwable2) {}
                }
                object4 = object3;
            }
            object = (BaseDto)object;
            object4 = PayLoadingVM.b((PayLoadingVM)object4);
            object = ((BaseDto)object).getData();
            ((b0)object4).n(object);
            object = Unit.a;
            return Result.constructor-impl(object);
        }
        object4 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object4 = this.this$0;
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return Unit.a;
        }
        n8 = object instanceof HttpException;
        if (n8 != 0) {
            object3 = HttpErrorBodyBean.Companion;
            object = (HttpException)object;
            object = ((HttpErrorBodyBean$a)object3).a((HttpException)object);
        } else {
            object = ((Throwable)object).getMessage();
            String string2 = "";
            if (object == null) {
                object = string2;
            }
            object2 = "-1";
            object = object3 = new HttpErrorBodyBean((String)object, (String)object2, string2);
        }
        object4 = PayLoadingVM.f((PayLoadingVM)object4);
        ((b0)object4).n(object);
        return Unit.a;
    }
}

