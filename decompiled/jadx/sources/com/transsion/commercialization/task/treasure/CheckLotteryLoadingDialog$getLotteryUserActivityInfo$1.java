package com.transsion.commercialization.task.treasure;

import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.a;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.bean.lottery.LotteryUserActivityInfoEntity;
import com.transsion.bean.lottery.LotteryUserActivityInfoUserLotteryBean;
import com.transsion.commercialization.R$string;
import com.transsion.commercialization.task.treasure.b;
import com.transsion.commercialization.task.wheel.TreasureWheelDialog;
import com.transsion.core.utils.ToastUtil;
import com.transsion.payment.lib.bean.HttpErrorBodyBean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import ok.c;
import retrofit2.HttpException;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.commercialization.task.treasure.CheckLotteryLoadingDialog$getLotteryUserActivityInfo$1", f = "CheckLotteryLoadingDialog.kt", l = {69}, m = "invokeSuspend")
/* compiled from: source */
final class CheckLotteryLoadingDialog$getLotteryUserActivityInfo$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ CheckLotteryLoadingDialog this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CheckLotteryLoadingDialog$getLotteryUserActivityInfo$1(CheckLotteryLoadingDialog checkLotteryLoadingDialog, Continuation<? super CheckLotteryLoadingDialog$getLotteryUserActivityInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = checkLotteryLoadingDialog;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckLotteryLoadingDialog$getLotteryUserActivityInfo$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        String str;
        CheckLotteryLoadingDialog checkLotteryLoadingDialog;
        int i11;
        LotteryUserActivityInfoUserLotteryBean userLottery;
        Integer todayRemain;
        Object f11 = IntrinsicsKt.f();
        int i12 = this.label;
        if (i12 == 0) {
            ResultKt.b(obj);
            CheckLotteryLoadingDialog checkLotteryLoadingDialog2 = this.this$0;
            Result.Companion companion = Result.Companion;
            b r02 = checkLotteryLoadingDialog2.u0();
            String q02 = checkLotteryLoadingDialog2.f53096d;
            String s02 = checkLotteryLoadingDialog2.f53097e;
            this.L$0 = checkLotteryLoadingDialog2;
            this.label = 1;
            Object a11 = b.a.a(r02, (String) null, q02, s02, this, 1, (Object) null);
            if (a11 == f11) {
                return f11;
            }
            checkLotteryLoadingDialog = checkLotteryLoadingDialog2;
            obj = a11;
        } else if (i12 == 1) {
            checkLotteryLoadingDialog = (CheckLotteryLoadingDialog) this.L$0;
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LotteryUserActivityInfoEntity lotteryUserActivityInfoEntity = (LotteryUserActivityInfoEntity) ((BaseDto) obj).getData();
        if (lotteryUserActivityInfoEntity == null || (userLottery = lotteryUserActivityInfoEntity.getUserLottery()) == null || (todayRemain = userLottery.getTodayRemain()) == null) {
            i11 = 0;
        } else {
            i11 = todayRemain.intValue();
        }
        if (i11 >= 1) {
            new TreasureWheelDialog().D0(lotteryUserActivityInfoEntity).k0(a.b(), "WheelViewDialog");
        } else {
            c cVar = c.f62876a;
            String classTag = checkLotteryLoadingDialog.getClassTag();
            cVar.b(classTag + " --> getLotteryUserActivityInfo() --> 当前没有抽奖次数了");
            if (Intrinsics.c(checkLotteryLoadingDialog.f53098f, Boxing.a(true))) {
                ToastUtils.r(R$string.daily_spin_limit_reached);
            }
        }
        checkLotteryLoadingDialog.dismissAllowingStateLoss();
        obj2 = Result.m1constructorimpl(Unit.f74408a);
        CheckLotteryLoadingDialog checkLotteryLoadingDialog3 = this.this$0;
        Throwable r11 = Result.m4exceptionOrNullimpl(obj2);
        if (r11 != null) {
            c cVar2 = c.f62876a;
            String classTag2 = checkLotteryLoadingDialog3.getClassTag();
            cVar2.b(classTag2 + " --> getLotteryUserActivityInfo() ---> getOrElse() --> it = " + r11);
            if (Intrinsics.c(checkLotteryLoadingDialog3.f53098f, Boxing.a(true)) && (r11 instanceof HttpException)) {
                HttpErrorBodyBean a12 = HttpErrorBodyBean.Companion.a((HttpException) r11);
                if (a12 == null || (str = a12.getMessage()) == null) {
                    str = "";
                }
                ToastUtil.f(str);
            }
            checkLotteryLoadingDialog3.dismissAllowingStateLoss();
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((CheckLotteryLoadingDialog$getLotteryUserActivityInfo$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
