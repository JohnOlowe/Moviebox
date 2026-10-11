/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import androidx.appcompat.app.AppCompatActivity;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.bean.CreateOrderReq;
import com.transsion.payment.lib.strategy.GoogleStrategy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class d
implements Function0 {
    public final /* synthetic */ GoogleStrategy a;
    public final /* synthetic */ AppCompatActivity b;
    public final /* synthetic */ CreateOrderReq c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ b e;
    public final /* synthetic */ Function1 f;

    public /* synthetic */ d(GoogleStrategy googleStrategy, AppCompatActivity appCompatActivity, CreateOrderReq createOrderReq, boolean bl, b b9, Function1 function1) {
        this.a = googleStrategy;
        this.b = appCompatActivity;
        this.c = createOrderReq;
        this.d = bl;
        this.e = b9;
        this.f = function1;
    }

    public final Object invoke() {
        GoogleStrategy googleStrategy = this.a;
        AppCompatActivity appCompatActivity = this.b;
        CreateOrderReq createOrderReq = this.c;
        boolean bl = this.d;
        b b9 = this.e;
        Function1 function1 = this.f;
        return GoogleStrategy.h(googleStrategy, appCompatActivity, createOrderReq, bl, b9, function1);
    }
}

