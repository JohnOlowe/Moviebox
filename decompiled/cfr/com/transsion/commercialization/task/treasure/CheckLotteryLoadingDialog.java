/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.treasure;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.commercialization.task.treasure.CheckLotteryLoadingDialog$getLotteryUserActivityInfo$1;
import com.transsion.commercialization.task.treasure.a;
import com.transsion.commercialization.task.treasure.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import zg.c;

public final class CheckLotteryLoadingDialog
extends BaseMemberLoadingDialog {
    private final Lazy c;
    private String d;
    private String e;
    private Boolean f;

    public CheckLotteryLoadingDialog() {
        Object object = new a();
        this.c = object = LazyKt.b((Function0)object);
        this.f = object = Boolean.FALSE;
    }

    public static /* synthetic */ b p0() {
        return CheckLotteryLoadingDialog.w0();
    }

    public static final /* synthetic */ String q0(CheckLotteryLoadingDialog checkLotteryLoadingDialog) {
        return checkLotteryLoadingDialog.d;
    }

    public static final /* synthetic */ b r0(CheckLotteryLoadingDialog checkLotteryLoadingDialog) {
        return checkLotteryLoadingDialog.u0();
    }

    public static final /* synthetic */ String s0(CheckLotteryLoadingDialog checkLotteryLoadingDialog) {
        return checkLotteryLoadingDialog.e;
    }

    public static final /* synthetic */ Boolean t0(CheckLotteryLoadingDialog checkLotteryLoadingDialog) {
        return checkLotteryLoadingDialog.f;
    }

    private final b u0() {
        return (b)this.c.getValue();
    }

    private final void v0() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        CheckLotteryLoadingDialog$getLotteryUserActivityInfo$1 checkLotteryLoadingDialog$getLotteryUserActivityInfo$1 = new CheckLotteryLoadingDialog$getLotteryUserActivityInfo$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, checkLotteryLoadingDialog$getLotteryUserActivityInfo$1, 3, null);
    }

    private static final b w0() {
        return (b)zg.c.e.a().h(b.class);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.v0();
    }

    public final CheckLotteryLoadingDialog x0(String object, String string2, boolean bl) {
        this.d = object;
        this.e = string2;
        this.f = object = Boolean.valueOf(bl);
        return this;
    }
}

