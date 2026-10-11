package com.transsion.usercenter.setting.viewmodel;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class LocaleLanguageViewModel extends b {

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f69589b = LazyKt.b(new a());

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LocaleLanguageViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public static final b0 f() {
        return new b0();
    }

    public final void d() {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new LocaleLanguageViewModel$getList$1(this, (Continuation<? super LocaleLanguageViewModel$getList$1>) null), 3, (Object) null);
    }

    public final b0 e() {
        return (b0) this.f69589b.getValue();
    }
}
