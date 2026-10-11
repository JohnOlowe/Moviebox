/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.wheel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.transsion.bean.lottery.LotteryDrawResultEntity$LotteryResultBean;
import com.transsion.commercialization.task.wheel.LuckyWheelView;
import com.transsion.commercialization.task.wheel.LuckyWheelView$IndicatorState;
import kotlin.jvm.internal.Intrinsics;

public final class LuckyWheelView$a
extends AnimatorListenerAdapter {
    final /* synthetic */ LuckyWheelView a;
    final /* synthetic */ LotteryDrawResultEntity$LotteryResultBean b;

    LuckyWheelView$a(LuckyWheelView luckyWheelView, LotteryDrawResultEntity$LotteryResultBean lotteryDrawResultEntity$LotteryResultBean) {
        this.a = luckyWheelView;
        this.b = lotteryDrawResultEntity$LotteryResultBean;
    }

    public void onAnimationEnd(Animator object) {
        Intrinsics.h(object, "animation");
        object = this.a;
        Object object2 = LuckyWheelView$IndicatorState.IDLE;
        LuckyWheelView.access$setIndicatorState$p((LuckyWheelView)object, object2);
        object = this.a;
        object2 = null;
        LuckyWheelView.access$setCurrentAngularSpeed$p((LuckyWheelView)object, 0.0f);
        object = LuckyWheelView.access$getStateListener$p(this.a);
        if (object != null) {
            object2 = this.b;
            object.c((LotteryDrawResultEntity$LotteryResultBean)object2);
        }
    }
}

