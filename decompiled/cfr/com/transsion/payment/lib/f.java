/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.Utils;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.bean.CreateOrderReq;
import com.transsion.payment.lib.d;
import com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog;
import com.transsion.payment.lib.e;
import com.transsion.payment.lib.f$a;
import com.transsion.payment.lib.strategy.GoogleStrategy;
import com.transsion.payment.lib.strategy.PaynicornStrategy;
import com.transsion.payment.lib.strategy.g;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import yg.b$a;

public final class f {
    public static final f$a b;
    private static final Lazy c;
    private g a;

    static {
        Object object = new f$a(null);
        b = object;
        object = new e();
        c = LazyKt.b((Function0)object);
    }

    public f() {
        Object object = yg.b.a;
        Object object2 = Utils.a();
        Object object3 = "getApp(...)";
        Intrinsics.g(object2, (String)object3);
        object = ((b$a)object).e((Context)object2);
        object2 = "gp";
        boolean bl = TextUtils.equals((CharSequence)object, (CharSequence)object2);
        object2 = bl ? new GoogleStrategy() : new PaynicornStrategy();
        this.a = object2;
        object3 = d.a;
        object2 = object2.getClass().getSimpleName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PaymentManager() --> init{} --> channel = ");
        stringBuilder.append((String)object);
        stringBuilder.append(" -- payStrategy = ");
        stringBuilder.append((String)object2);
        object = stringBuilder.toString();
        ((d)object3).a((String)object);
    }

    public static /* synthetic */ f a() {
        return f.d();
    }

    public static final /* synthetic */ Lazy b() {
        return c;
    }

    private final String c() {
        String string2 = f.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private static final f d() {
        f f9 = new f();
        return f9;
    }

    public static /* synthetic */ void f(f f9, AppCompatActivity appCompatActivity, String string2, Double d9, String string3, boolean bl, Map map2, b b9, Function1 function1, int n8, Object object) {
        boolean bl2;
        int n9 = n8;
        int n10 = n8 & 4;
        Double d10 = n10 != 0 ? null : d9;
        n10 = n9 & 8;
        String string4 = n10 != 0 ? null : string3;
        n10 = n9 & 0x10;
        if (n10 != 0) {
            n10 = 0;
            bl2 = false;
        } else {
            bl2 = bl;
        }
        n10 = n9 & 0x20;
        Map map3 = n10 != 0 ? null : map2;
        Function1 function12 = (n9 &= 0x80) != 0 ? null : function1;
        f9.e(appCompatActivity, string2, d10, string4, bl2, map3, b9, function12);
    }

    public final void e(AppCompatActivity appCompatActivity, String object, Double object2, String string2, boolean bl, Map object3, b b9, Function1 function1) {
        CreateOrderReq createOrderReq;
        Intrinsics.h(appCompatActivity, "activity");
        Intrinsics.h(object, "productId");
        Intrinsics.h(b9, "payCallback");
        Object object4 = createOrderReq;
        createOrderReq = new CreateOrderReq((String)object, string2, bl, (Map)object3, (Double)object2);
        object = yg.b.a;
        object2 = Utils.a();
        Intrinsics.g(object2, "getApp(...)");
        object = ((b$a)object).e((Context)object2);
        object2 = d.a;
        string2 = this.c();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(" --> requestPay() --> channel = ");
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append(" --> orderReq = ");
        ((StringBuilder)object3).append(createOrderReq);
        string2 = ((StringBuilder)object3).toString();
        ((d)object2).a(string2);
        object2 = "gp";
        boolean bl2 = TextUtils.equals((CharSequence)object, (CharSequence)object2);
        if (bl2) {
            object4 = this.a;
            if (object4 != null) {
                object4.b(appCompatActivity, createOrderReq, bl, b9, function1);
            }
        } else {
            object = new PaynicornDuringThePaymentDialog();
            ((PaynicornDuringThePaymentDialog)object).S0(b9);
            ((PaynicornDuringThePaymentDialog)object).U0(createOrderReq);
            ((PaynicornDuringThePaymentDialog)object).T0(function1);
            object2 = "PaynicornDuringThePaymentDialog";
            ((BaseDialog)object).k0(appCompatActivity, (String)object2);
        }
    }

    public final void g() {
        Application application = Utils.a();
        g g9 = this.a;
        if (g9 != null) {
            Intrinsics.e(application);
            g9.init(application);
        }
    }
}

