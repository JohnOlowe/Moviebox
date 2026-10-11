/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import androidx.appcompat.app.AppCompatActivity;
import com.transsion.transfer.wifi.connect.adapter.BaseWifiConnectAdapter$connect$1;
import com.transsion.transfer.wifi.connect.b;
import com.transsion.transfer.wifi.util.g;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lv.a;

public abstract class BaseWifiConnectAdapter {
    private n0 a;
    private b b;
    private a c;
    private AppCompatActivity d;

    public static /* synthetic */ void b(BaseWifiConnectAdapter object, AppCompatActivity appCompatActivity, a a9, n0 n02, b b9, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                appCompatActivity = null;
            }
            ((BaseWifiConnectAdapter)object).a(appCompatActivity, a9, n02, b9);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: connect");
        throw object;
    }

    public final void a(AppCompatActivity appCompatActivity, a a9, n0 n02, b b9) {
        this.d = appCompatActivity;
        this.c = a9;
        this.a = n02;
        this.b = b9;
        if (n02 != null) {
            appCompatActivity = null;
            BaseWifiConnectAdapter$connect$1 baseWifiConnectAdapter$connect$1 = new BaseWifiConnectAdapter$connect$1(this, null);
            int n8 = 3;
            i.d(n02, null, null, baseWifiConnectAdapter$connect$1, n8, null);
        }
    }

    public abstract void c();

    public abstract void d();

    public final String e() {
        String string2 = this.getClass().getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final AppCompatActivity f() {
        return this.d;
    }

    public final n0 g() {
        return this.a;
    }

    public final b h() {
        return this.b;
    }

    public final a i() {
        return this.c;
    }

    public final void j(String string2) {
        Intrinsics.h(string2, "msg");
        g g9 = g.a;
        String string3 = this.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(" --> ");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        g.b(g9, string2, false, 2, null);
    }

    public final void k() {
        this.c();
        this.a = null;
        this.d = null;
        this.b = null;
        this.c = null;
    }
}

