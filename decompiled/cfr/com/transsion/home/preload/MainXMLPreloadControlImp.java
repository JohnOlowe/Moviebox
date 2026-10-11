/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.preload;

import android.app.Activity;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import com.transsion.home.preload.MainXMLPreloadControlImp$1;
import com.transsion.home.preload.b;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class MainXMLPreloadControlImp
implements b,
f {
    private View a;
    private View b;
    private View c;
    private View d;
    private View e;
    private View f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private final n0 n;
    private final u o;

    public MainXMLPreloadControlImp(Activity activity) {
        Intrinsics.h(activity, "activity");
        Object object = l2.b(null, 1, null);
        Object object2 = y0.a();
        object = object.plus((CoroutineContext)object2);
        this.n = object2 = o0.a((CoroutineContext)object);
        boolean bl = activity instanceof u;
        if (bl) {
            object = activity;
            object = (u)((Object)activity);
        } else {
            bl = false;
            object = null;
        }
        this.o = object;
        if (object != null && (object = object.getLifecycle()) != null) {
            ((Lifecycle)object).a(this);
        }
        MainXMLPreloadControlImp$1 mainXMLPreloadControlImp$1 = new MainXMLPreloadControlImp$1(this, activity, null);
        kotlinx.coroutines.i.d((n0)object2, null, null, mainXMLPreloadControlImp$1, 3, null);
    }

    public static final /* synthetic */ void g(MainXMLPreloadControlImp mainXMLPreloadControlImp, View view) {
        mainXMLPreloadControlImp.f = view;
    }

    public static final /* synthetic */ void h(MainXMLPreloadControlImp mainXMLPreloadControlImp, View view) {
        mainXMLPreloadControlImp.e = view;
    }

    public static final /* synthetic */ void i(MainXMLPreloadControlImp mainXMLPreloadControlImp, View view) {
        mainXMLPreloadControlImp.a = view;
    }

    public boolean a() {
        return this.m;
    }

    public boolean b() {
        return this.j;
    }

    public View c() {
        this.m = true;
        return this.f;
    }

    public View d() {
        this.j = true;
        return this.e;
    }

    public boolean e() {
        return this.g;
    }

    public View f() {
        this.g = true;
        return this.a;
    }

    public /* synthetic */ void onCreate(u u8) {
        androidx.lifecycle.e.a(this, u8);
    }

    public void onDestroy(u u8) {
        Intrinsics.h(u8, "owner");
        androidx.lifecycle.e.b(this, u8);
        u8.getLifecycle().d(this);
        this.reset();
    }

    public /* synthetic */ void onPause(u u8) {
        androidx.lifecycle.e.c(this, u8);
    }

    public /* synthetic */ void onResume(u u8) {
        androidx.lifecycle.e.d(this, u8);
    }

    public /* synthetic */ void onStart(u u8) {
        androidx.lifecycle.e.e(this, u8);
    }

    public /* synthetic */ void onStop(u u8) {
        androidx.lifecycle.e.f(this, u8);
    }

    public void reset() {
        o0.d(this.n, null, 1, null);
        this.a = null;
        this.d = null;
        this.e = null;
        this.b = null;
        this.c = null;
        this.f = null;
        this.g = false;
        this.k = false;
        this.l = false;
        this.h = false;
        this.i = false;
        this.j = false;
        this.m = false;
    }
}

