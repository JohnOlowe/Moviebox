/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.helper;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.view.OrientationEventListener;
import com.blankj.utilcode.util.c;
import com.transsion.baselib.helper.ScreenRotationHelper$orientationListener$2$1;
import com.transsion.baselib.helper.g;
import com.transsion.baselib.helper.h;
import com.transsion.baselib.helper.i;
import com.transsion.baselib.helper.j;
import com.transsion.baselib.helper.k;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class ScreenRotationHelper {
    private final Context a;
    private final Function0 b;
    private final Function1 c;
    private boolean d;
    private final Lazy e;
    private final Lazy f;

    public ScreenRotationHelper(Context object, Function0 function0, Function1 function1) {
        Intrinsics.h(object, "context");
        Intrinsics.h(function0, "isCloseAutoRotationCallback");
        Intrinsics.h(function1, "rotationCallback");
        this.a = object;
        this.b = function0;
        this.c = function1;
        object = new h(this);
        this.e = object = LazyKt.b((Function0)object);
        object = new i(this);
        this.f = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ k a(ScreenRotationHelper screenRotationHelper) {
        return ScreenRotationHelper.i(screenRotationHelper);
    }

    public static /* synthetic */ Unit b(ScreenRotationHelper screenRotationHelper, boolean bl) {
        return ScreenRotationHelper.j(screenRotationHelper, bl);
    }

    public static /* synthetic */ g c(ScreenRotationHelper screenRotationHelper) {
        return ScreenRotationHelper.k(screenRotationHelper);
    }

    public static final /* synthetic */ void d(ScreenRotationHelper screenRotationHelper, boolean bl) {
        screenRotationHelper.e(bl);
    }

    private final void e(boolean bl) {
        Object object = (Boolean)this.b.invoke();
        boolean bl2 = (Boolean)object;
        if (!bl2 && (bl2 = this.d) && (bl2 = com.blankj.utilcode.util.c.l())) {
            object = this.c;
            Boolean bl3 = bl;
            object.invoke(bl3);
        }
    }

    private final k f() {
        return (k)this.f.getValue();
    }

    private final g g() {
        return (g)this.e.getValue();
    }

    private static final k i(ScreenRotationHelper screenRotationHelper) {
        Handler handler = new Handler();
        Object object = screenRotationHelper.a;
        WeakReference<Context> weakReference = new WeakReference<Context>((Context)object);
        object = new j(screenRotationHelper);
        k k8 = new k(handler, weakReference, (Function1)object);
        return k8;
    }

    private static final Unit j(ScreenRotationHelper screenRotationHelper, boolean bl) {
        screenRotationHelper.d = bl;
        return Unit.a;
    }

    private static final g k(ScreenRotationHelper screenRotationHelper) {
        Context context = screenRotationHelper.a;
        ScreenRotationHelper$orientationListener$2$1 screenRotationHelper$orientationListener$2$1 = new ScreenRotationHelper$orientationListener$2$1(screenRotationHelper);
        g g9 = new g(context, screenRotationHelper$orientationListener$2$1);
        return g9;
    }

    public final void h() {
        boolean bl;
        Object object = this.a.getContentResolver();
        Object object2 = Settings.System.getUriFor("accelerometer_rotation");
        boolean bl2 = true;
        k k8 = this.f();
        ((ContentResolver)object).registerContentObserver((Uri)object2, bl2, k8);
        object = this.f();
        object2 = this.a;
        this.d = bl = ((k)object).a((Context)object2);
        object = this.g();
        boolean bl3 = ((OrientationEventListener)object).canDetectOrientation();
        if (bl3) {
            ((OrientationEventListener)object).enable();
        }
    }

    public final void l() {
        Object object = Result.Companion;
        object = this.a;
        object = ((Context)object).getContentResolver();
        Object object2 = this.f();
        ((ContentResolver)object).unregisterContentObserver((ContentObserver)object2);
        object = this.g();
        ((OrientationEventListener)object).disable();
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            Object object3 = ResultKt.a(throwable);
            Result.constructor-impl(object3);
        }
    }
}

