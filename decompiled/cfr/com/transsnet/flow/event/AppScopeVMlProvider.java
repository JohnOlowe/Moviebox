/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event;

import android.app.Application;
import androidx.lifecycle.t0;
import androidx.lifecycle.v0;
import androidx.lifecycle.v0$a;
import androidx.lifecycle.v0$a$b;
import androidx.lifecycle.v0$c;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import com.transsnet.flow.event.a;
import com.transsnet.flow.event.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class AppScopeVMlProvider
implements y0 {
    public static final AppScopeVMlProvider INSTANCE;
    private static final x0 eventViewModelStore;
    private static final Lazy mApplicationProvider$delegate;

    static {
        Object object = new AppScopeVMlProvider();
        INSTANCE = object;
        eventViewModelStore = object = new x0();
        object = new a();
        mApplicationProvider$delegate = LazyKt.b((Function0)object);
    }

    private AppScopeVMlProvider() {
    }

    public static /* synthetic */ v0 a() {
        return AppScopeVMlProvider.mApplicationProvider_delegate$lambda$0();
    }

    private final v0 getMApplicationProvider() {
        return (v0)mApplicationProvider$delegate.getValue();
    }

    private static final v0 mApplicationProvider_delegate$lambda$0() {
        AppScopeVMlProvider appScopeVMlProvider = INSTANCE;
        Object object = v0$a.e;
        Application application = b.a.a();
        object = ((v0$a$b)object).a(application);
        v0 v02 = new v0(appScopeVMlProvider, (v0$c)object);
        return v02;
    }

    public final t0 getApplicationScopeViewModel(Class clazz) {
        Intrinsics.h(clazz, "modelClass");
        return this.getMApplicationProvider().a(clazz);
    }

    public x0 getViewModelStore() {
        return eventViewModelStore;
    }
}

