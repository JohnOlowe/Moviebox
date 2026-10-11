/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv.order.PayLoadingVM;
import com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import retrofit2.HttpException;

final class PayLoadingVM$checkPayOrderId$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isDebug;
    final /* synthetic */ String $projectName;
    final /* synthetic */ String $tradingOrderId;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    final /* synthetic */ PayLoadingVM this$0;

    PayLoadingVM$checkPayOrderId$1(String string2, String string3, boolean bl, PayLoadingVM payLoadingVM, Continuation continuation) {
        this.$tradingOrderId = string2;
        this.$projectName = string3;
        this.$isDebug = bl;
        this.this$0 = payLoadingVM;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$tradingOrderId;
        String string3 = this.$projectName;
        boolean bl = this.$isDebug;
        PayLoadingVM payLoadingVM = this.this$0;
        PayLoadingVM$checkPayOrderId$1 payLoadingVM$checkPayOrderId$1 = new PayLoadingVM$checkPayOrderId$1(string2, string3, bl, payLoadingVM, continuation);
        payLoadingVM$checkPayOrderId$1.L$0 = object;
        return payLoadingVM$checkPayOrderId$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PayLoadingVM$checkPayOrderId$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PayLoadingVM$checkPayOrderId$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        String string2;
        int n8;
        Object object3;
        block20: {
            Throwable throwable2;
            block17: {
                block19: {
                    Object object4;
                    String string3;
                    Object object5;
                    boolean bl;
                    Object object6;
                    Object object7;
                    block18: {
                        int n9;
                        int n10;
                        block16: {
                            block15: {
                                object3 = IntrinsicsKt.f();
                                n8 = this.label;
                                n10 = 1;
                                string2 = "";
                                if (n8 != 0) {
                                    if (n8 != n10) {
                                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw object;
                                    }
                                    n9 = this.Z$0;
                                    object2 = (PayLoadingVM)this.L$2;
                                    object7 = (String)this.L$1;
                                    object6 = (String)this.L$0;
                                    ResultKt.b(object);
                                    bl = n9;
                                    object5 = object7;
                                    string3 = object6;
                                } else {
                                    ResultKt.b(object);
                                    object = (n0)this.L$0;
                                    object6 = this.$tradingOrderId;
                                    object7 = this.$projectName;
                                    boolean bl2 = this.$isDebug;
                                    object2 = this.this$0;
                                    object4 = Result.Companion;
                                    object4 = g.a;
                                    this.L$0 = object6;
                                    this.L$1 = object7;
                                    this.L$2 = object2;
                                    this.Z$0 = bl2;
                                    this.label = n10;
                                    object4 = ((g)object4).c((String)object6, (String)object7, bl2, this);
                                    if (object4 == object3) {
                                        return object3;
                                    }
                                    bl = bl2;
                                    object5 = object7;
                                    string3 = object6;
                                    object = object4;
                                }
                                object7 = object2;
                                try {
                                    object = (BaseDto)object;
                                    object3 = ((BaseDto)object).getData();
                                    object3 = (GetPaynicornOrderStatusRespEntity)object3;
                                    if (object3 == null || (object3 = ((GetPaynicornOrderStatusRespEntity)object3).getOrderStatus()) == null) break block15;
                                    object3 = StringsKt.v((String)object3);
                                    break block16;
                                }
                                catch (Throwable throwable2) {}
                                break block17;
                            }
                            n9 = false;
                            object3 = null;
                        }
                        if (object3 != null && (n8 = ((Integer)object3).intValue()) == 0 || object3 != null && (n8 = ((Integer)object3).intValue()) == n10 || object3 != null && (n8 = ((Integer)object3).intValue()) == (n10 = 4)) break block18;
                        if (object3 != null && (n8 = ((Integer)object3).intValue()) == (n10 = 2)) {
                            object3 = PayLoadingVM.d((PayLoadingVM)object7);
                            object = ((BaseDto)object).getData();
                            ((b0)object3).n(object);
                            break block19;
                        } else if (object3 != null && (n8 = ((Integer)object3).intValue()) == (n10 = 3) || object3 != null && (n9 = ((Integer)object3).intValue()) == (n8 = 5)) {
                            object3 = PayLoadingVM.f((PayLoadingVM)object7);
                            object2 = ((BaseDto)object).getData();
                            object4 = (object2 = (GetPaynicornOrderStatusRespEntity)object2) != null && (object2 = ((GetPaynicornOrderStatusRespEntity)object2).getOrderStatus()) != null ? object2 : string2;
                            object = ((BaseDto)object).getData();
                            object = (GetPaynicornOrderStatusRespEntity)object;
                            object6 = object != null && (object = ((GetPaynicornOrderStatusRespEntity)object).getDescription()) != null ? object : string2;
                            int n11 = 4;
                            bl = false;
                            string3 = null;
                            object7 = object;
                            object = new HttpErrorBodyBean((String)object6, (String)object4, null, n11, null);
                            ((b0)object3).n(object);
                        }
                        break block19;
                    }
                    object3 = ((BaseDto)object).getData();
                    object6 = (object3 = (GetPaynicornOrderStatusRespEntity)object3) != null && (object3 = ((GetPaynicornOrderStatusRespEntity)object3).getOrderStatus()) != null ? object3 : string2;
                    object = ((BaseDto)object).getData();
                    object = (GetPaynicornOrderStatusRespEntity)object;
                    object4 = object != null && (object = ((GetPaynicornOrderStatusRespEntity)object).getDescription()) != null ? object : string2;
                    PayLoadingVM.g((PayLoadingVM)object7, (String)object6, (String)object4, string3, (String)object5, bl);
                }
                object = Unit.a;
                object = Result.constructor-impl(object);
                break block20;
            }
            object3 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object3 = this.this$0;
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return Unit.a;
        }
        n8 = object instanceof HttpException;
        if (n8 != 0) {
            object2 = HttpErrorBodyBean.Companion;
            object = (HttpException)object;
            object = ((HttpErrorBodyBean$a)object2).a((HttpException)object);
        } else {
            if ((object = ((Throwable)object).getMessage()) == null) {
                object = string2;
            }
            String string4 = "-1";
            object = object2 = new HttpErrorBodyBean((String)object, string4, string2);
        }
        object3 = PayLoadingVM.f((PayLoadingVM)object3);
        ((b0)object3).n(object);
        return Unit.a;
    }
}

