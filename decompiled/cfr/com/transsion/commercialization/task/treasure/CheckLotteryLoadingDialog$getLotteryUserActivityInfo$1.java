/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.treasure;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.a;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.bean.lottery.LotteryUserActivityInfoEntity;
import com.transsion.bean.lottery.LotteryUserActivityInfoUserLotteryBean;
import com.transsion.commercialization.R$string;
import com.transsion.commercialization.task.treasure.CheckLotteryLoadingDialog;
import com.transsion.commercialization.task.treasure.b;
import com.transsion.commercialization.task.treasure.b$a;
import com.transsion.commercialization.task.wheel.TreasureWheelDialog;
import com.transsion.core.utils.ToastUtil;
import com.transsion.payment.lib.bean.HttpErrorBodyBean;
import com.transsion.payment.lib.bean.HttpErrorBodyBean$a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import ok.c;
import retrofit2.HttpException;

final class CheckLotteryLoadingDialog$getLotteryUserActivityInfo$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ CheckLotteryLoadingDialog this$0;

    CheckLotteryLoadingDialog$getLotteryUserActivityInfo$1(CheckLotteryLoadingDialog checkLotteryLoadingDialog, Continuation continuation) {
        this.this$0 = checkLotteryLoadingDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        CheckLotteryLoadingDialog checkLotteryLoadingDialog = this.this$0;
        object = new CheckLotteryLoadingDialog$getLotteryUserActivityInfo$1(checkLotteryLoadingDialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (CheckLotteryLoadingDialog$getLotteryUserActivityInfo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CheckLotteryLoadingDialog$getLotteryUserActivityInfo$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        StringBuilder stringBuilder;
        Object object2;
        Object object3;
        boolean bl;
        boolean bl2;
        Object object4;
        block16: {
            block15: {
                block17: {
                    object4 = IntrinsicsKt.f();
                    bl2 = this.label;
                    bl = true;
                    if (bl2) {
                        if (bl2 != bl) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        object4 = (CheckLotteryLoadingDialog)this.L$0;
                        try {
                            ResultKt.b(object);
                            break block15;
                        }
                        finally {
                            break block16;
                        }
                    }
                    ResultKt.b(object);
                    object = this.this$0;
                    try {
                        object3 = Result.Companion;
                        object2 = CheckLotteryLoadingDialog.r0((CheckLotteryLoadingDialog)object);
                        String string2 = CheckLotteryLoadingDialog.q0((CheckLotteryLoadingDialog)object);
                        String string3 = CheckLotteryLoadingDialog.s0((CheckLotteryLoadingDialog)object);
                        this.L$0 = object;
                        this.label = bl;
                        stringBuilder = null;
                        int n8 = 1;
                        object3 = b$a.a((b)object2, null, string2, string3, this, n8, null);
                        if (object3 != object4) break block17;
                        return object4;
                    }
                    catch (Throwable throwable2) {}
                }
                object4 = object;
                object = object3;
            }
            object = (BaseDto)object;
            object = ((BaseDto)object).getData();
            object = (LotteryUserActivityInfoEntity)object;
            if (object != null && (object3 = ((LotteryUserActivityInfoEntity)object).getUserLottery()) != null && (object3 = ((LotteryUserActivityInfoUserLotteryBean)object3).getTodayRemain()) != null) {
                bl2 = ((Integer)object3).intValue();
            } else {
                bl2 = false;
                object3 = null;
            }
            if (bl2 >= bl) {
                object3 = new TreasureWheelDialog();
                object = ((TreasureWheelDialog)object3).D0((LotteryUserActivityInfoEntity)object);
                object3 = a.b();
                object2 = "WheelViewDialog";
                ((BaseDialog)object).k0((Context)object3, (String)object2);
            } else {
                object = c.a;
                object3 = ((BaseDialog)object4).getClassTag();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append((String)object3);
                object3 = " --> getLotteryUserActivityInfo() --> \u5f53\u524d\u6ca1\u6709\u62bd\u5956\u6b21\u6570\u4e86";
                ((StringBuilder)object2).append((String)object3);
                object3 = ((StringBuilder)object2).toString();
                ((c)object).b((String)object3);
                object = CheckLotteryLoadingDialog.t0((CheckLotteryLoadingDialog)object4);
                object3 = Boxing.a(bl);
                int n9 = Intrinsics.c(object, object3);
                if (n9 != 0) {
                    n9 = R$string.daily_spin_limit_reached;
                    ToastUtils.r(n9);
                }
            }
            ((DialogFragment)object4).dismissAllowingStateLoss();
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
        object3 = c.a;
        object2 = ((BaseDialog)object4).getClassTag();
        stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> getLotteryUserActivityInfo() ---> getOrElse() --> it = ");
        stringBuilder.append(object);
        object2 = stringBuilder.toString();
        ((c)object3).b((String)object2);
        object3 = CheckLotteryLoadingDialog.t0((CheckLotteryLoadingDialog)object4);
        Boolean bl3 = Boxing.a(bl);
        bl2 = Intrinsics.c(object3, bl3);
        if (bl2 && (bl2 = object instanceof HttpException)) {
            object3 = HttpErrorBodyBean.Companion;
            object = (HttpException)object;
            if ((object = ((HttpErrorBodyBean$a)object3).a((HttpException)object)) == null || (object = ((HttpErrorBodyBean)object).getMessage()) == null) {
                object = "";
            }
            ToastUtil.f((String)object);
        }
        ((DialogFragment)object4).dismissAllowingStateLoss();
        return Unit.a;
    }
}

