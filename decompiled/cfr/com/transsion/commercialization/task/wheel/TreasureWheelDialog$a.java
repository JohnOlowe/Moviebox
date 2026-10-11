/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.wheel;

import android.content.ComponentCallbacks;
import android.content.Context;
import com.blankj.utilcode.util.a;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.bean.lottery.LotteryDrawResultEntity$LotteryResultBean;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceItemsBean;
import com.transsion.commercialization.task.wheel.TreasureWheelDialog;
import com.transsion.commercialization.task.wheel.TreasureWheelStateDialog;
import com.transsion.commercialization.task.wheel.e;
import com.transsion.commercialization.task.wheel.e$a;
import kotlin.jvm.internal.Intrinsics;

public final class TreasureWheelDialog$a
implements e {
    final /* synthetic */ TreasureWheelDialog a;

    TreasureWheelDialog$a(TreasureWheelDialog treasureWheelDialog) {
        this.a = treasureWheelDialog;
    }

    public void a() {
        e$a.c(this);
    }

    public void b(LotteryUserActivityInfoPriceItemsBean lotteryUserActivityInfoPriceItemsBean) {
        e$a.e(this, lotteryUserActivityInfoPriceItemsBean);
    }

    public void c(LotteryDrawResultEntity$LotteryResultBean object) {
        ComponentCallbacks componentCallbacks = new TreasureWheelStateDialog();
        object = componentCallbacks.u0((LotteryDrawResultEntity$LotteryResultBean)object);
        componentCallbacks = com.blankj.utilcode.util.a.b();
        ((BaseDialog)object).k0((Context)((Object)componentCallbacks), "TreasureWheelStateDialog");
        this.a.dismissAllowingStateLoss();
    }

    public void d() {
        e$a.d(this);
        TreasureWheelDialog.u0(this.a);
        TreasureWheelDialog.q0(this.a, "spin_now");
    }

    public void e() {
        e$a.b(this);
    }

    public void f(String string2) {
        Intrinsics.h(string2, "msg");
        e$a.a(this, string2);
    }
}

