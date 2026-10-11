package com.transsion.payment.lib;

import android.app.Application;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.Utils;
import com.transsion.payment.lib.bean.CreateOrderReq;
import com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog;
import com.transsion.payment.lib.strategy.GoogleStrategy;
import com.transsion.payment.lib.strategy.PaynicornStrategy;
import com.transsion.payment.lib.strategy.g;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import yg.b;

/* compiled from: source */
public final class f {

    /* renamed from: b  reason: collision with root package name */
    public static final a f56683b = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final Lazy f56684c = LazyKt.b(new e());

    /* renamed from: a  reason: collision with root package name */
    private g f56685a;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a() {
            return (f) f.f56684c.getValue();
        }

        private a() {
        }
    }

    public f() {
        g gVar;
        b.a aVar = b.f27678a;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        String e11 = aVar.e(a11);
        if (TextUtils.equals(e11, "gp")) {
            gVar = new GoogleStrategy();
        } else {
            gVar = new PaynicornStrategy();
        }
        this.f56685a = gVar;
        d dVar = d.f56668a;
        String simpleName = gVar.getClass().getSimpleName();
        dVar.a("PaymentManager() --> init{} --> channel = " + e11 + " -- payStrategy = " + simpleName);
    }

    private final String c() {
        String simpleName = f.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public static final f d() {
        return new f();
    }

    public static /* synthetic */ void f(f fVar, AppCompatActivity appCompatActivity, String str, Double d11, String str2, boolean z10, Map map, b bVar, Function1 function1, int i11, Object obj) {
        Double d12;
        String str3;
        boolean z11;
        Map map2;
        Function1 function12;
        int i12 = i11;
        if ((i12 & 4) != 0) {
            d12 = null;
        } else {
            d12 = d11;
        }
        if ((i12 & 8) != 0) {
            str3 = null;
        } else {
            str3 = str2;
        }
        if ((i12 & 16) != 0) {
            z11 = false;
        } else {
            z11 = z10;
        }
        if ((i12 & 32) != 0) {
            map2 = null;
        } else {
            map2 = map;
        }
        if ((i12 & 128) != 0) {
            function12 = null;
        } else {
            function12 = function1;
        }
        fVar.e(appCompatActivity, str, d12, str3, z11, map2, bVar, function12);
    }

    public final void e(AppCompatActivity appCompatActivity, String str, Double d11, String str2, boolean z10, Map map, b bVar, Function1 function1) {
        Intrinsics.h(appCompatActivity, "activity");
        Intrinsics.h(str, "productId");
        Intrinsics.h(bVar, "payCallback");
        CreateOrderReq createOrderReq = new CreateOrderReq(str, str2, z10, map, d11);
        b.a aVar = b.f27678a;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        String e11 = aVar.e(a11);
        d dVar = d.f56668a;
        String c11 = c();
        dVar.a(c11 + " --> requestPay() --> channel = " + e11 + " --> orderReq = " + createOrderReq);
        if (TextUtils.equals(e11, "gp")) {
            g gVar = this.f56685a;
            if (gVar != null) {
                gVar.b(appCompatActivity, createOrderReq, z10, bVar, function1);
                return;
            }
            return;
        }
        PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog = new PaynicornDuringThePaymentDialog();
        paynicornDuringThePaymentDialog.S0(bVar);
        paynicornDuringThePaymentDialog.U0(createOrderReq);
        paynicornDuringThePaymentDialog.T0(function1);
        paynicornDuringThePaymentDialog.k0(appCompatActivity, "PaynicornDuringThePaymentDialog");
    }

    public final void g() {
        Application a11 = Utils.a();
        g gVar = this.f56685a;
        if (gVar != null) {
            Intrinsics.e(a11);
            gVar.init(a11);
        }
    }
}
