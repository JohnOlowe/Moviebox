/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.viewmodel;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import com.transsion.usercenter.setting.viewmodel.LocaleLanguageViewModel$getList$1;
import com.transsion.usercenter.setting.viewmodel.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class LocaleLanguageViewModel
extends b {
    private final Lazy b;

    public LocaleLanguageViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new a();
        this.b = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ b0 c() {
        return LocaleLanguageViewModel.f();
    }

    private static final b0 f() {
        b0 b02 = new b0();
        return b02;
    }

    public final void d() {
        n0 n02 = o0.a(y0.b());
        LocaleLanguageViewModel$getList$1 localeLanguageViewModel$getList$1 = new LocaleLanguageViewModel$getList$1(this, null);
        i.d(n02, null, null, localeLanguageViewModel$getList$1, 3, null);
    }

    public final b0 e() {
        return (b0)this.b.getValue();
    }
}

