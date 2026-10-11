package com.transsion.baselib.helper;

import android.content.Context;
import android.os.Handler;
import android.provider.Settings;
import com.blankj.utilcode.util.c;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class ScreenRotationHelper {

    /* renamed from: a  reason: collision with root package name */
    private final Context f52508a;

    /* renamed from: b  reason: collision with root package name */
    private final Function0 f52509b;

    /* renamed from: c  reason: collision with root package name */
    private final Function1 f52510c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f52511d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f52512e = LazyKt.b(new h(this));

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f52513f = LazyKt.b(new i(this));

    public ScreenRotationHelper(Context context, Function0 function0, Function1 function1) {
        Intrinsics.h(context, "context");
        Intrinsics.h(function0, "isCloseAutoRotationCallback");
        Intrinsics.h(function1, "rotationCallback");
        this.f52508a = context;
        this.f52509b = function0;
        this.f52510c = function1;
    }

    /* access modifiers changed from: private */
    public final void e(boolean z10) {
        if (!((Boolean) this.f52509b.invoke()).booleanValue() && this.f52511d && c.l()) {
            this.f52510c.invoke(Boolean.valueOf(z10));
        }
    }

    private final k f() {
        return (k) this.f52513f.getValue();
    }

    private final g g() {
        return (g) this.f52512e.getValue();
    }

    /* access modifiers changed from: private */
    public static final k i(ScreenRotationHelper screenRotationHelper) {
        return new k(new Handler(), new WeakReference(screenRotationHelper.f52508a), new j(screenRotationHelper));
    }

    /* access modifiers changed from: private */
    public static final Unit j(ScreenRotationHelper screenRotationHelper, boolean z10) {
        screenRotationHelper.f52511d = z10;
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final g k(ScreenRotationHelper screenRotationHelper) {
        return new g(screenRotationHelper.f52508a, new ScreenRotationHelper$orientationListener$2$1(screenRotationHelper));
    }

    public final void h() {
        this.f52508a.getContentResolver().registerContentObserver(Settings.System.getUriFor("accelerometer_rotation"), true, f());
        this.f52511d = f().a(this.f52508a);
        g g11 = g();
        if (g11.canDetectOrientation()) {
            g11.enable();
        }
    }

    public final void l() {
        try {
            Result.Companion companion = Result.Companion;
            this.f52508a.getContentResolver().unregisterContentObserver(f());
            g().disable();
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }
}
