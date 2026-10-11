package com.transsion.usercenter.setting;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.reactivex.rxjava3.disposables.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b0 extends b {

    /* renamed from: b  reason: collision with root package name */
    private final androidx.lifecycle.b0 f69483b = new androidx.lifecycle.b0();

    /* renamed from: c  reason: collision with root package name */
    private final androidx.lifecycle.b0 f69484c = new androidx.lifecycle.b0();

    /* renamed from: d  reason: collision with root package name */
    private final androidx.lifecycle.b0 f69485d = new androidx.lifecycle.b0();

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f69486e = LazyKt.b(new a0());

    /* renamed from: f  reason: collision with root package name */
    private c f69487f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b0(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public static final yw.c d() {
        return new yw.c();
    }

    private final void e() {
        c cVar;
        c cVar2 = this.f69487f;
        if (cVar2 != null && !cVar2.isDisposed() && (cVar = this.f69487f) != null) {
            cVar.dispose();
        }
    }

    public final LiveData f() {
        return this.f69483b;
    }

    public final LiveData g() {
        return this.f69484c;
    }

    public final LiveData h() {
        return this.f69485d;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        e();
    }
}
