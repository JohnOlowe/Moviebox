/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import android.app.Application;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.bean.CreateOrderReq;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public interface g {
    public void a(Boolean var1, b var2, Function0 var3);

    public void b(AppCompatActivity var1, CreateOrderReq var2, boolean var3, b var4, Function1 var5);

    public void init(Application var1);
}

