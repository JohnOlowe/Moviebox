package com.transsion.ad.strategy;

import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class k implements f {

    /* renamed from: a  reason: collision with root package name */
    public static final k f51594a = new k();

    private k() {
    }

    public /* synthetic */ void onCreate(u uVar) {
        e.a(this, uVar);
    }

    public /* synthetic */ void onDestroy(u uVar) {
        e.b(this, uVar);
    }

    public /* synthetic */ void onPause(u uVar) {
        e.c(this, uVar);
    }

    public /* synthetic */ void onResume(u uVar) {
        e.d(this, uVar);
    }

    public void onStart(u uVar) {
        Intrinsics.h(uVar, "owner");
        e.e(this, uVar);
        a.f51584a.a();
    }

    public void onStop(u uVar) {
        Intrinsics.h(uVar, "owner");
        e.f(this, uVar);
        a.f51584a.b();
    }
}
