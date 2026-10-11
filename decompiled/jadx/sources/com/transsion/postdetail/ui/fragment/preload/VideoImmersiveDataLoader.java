package com.transsion.postdetail.ui.fragment.preload;

import androidx.lifecycle.b0;
import com.transsion.postdetail.viewmodel.ImmVideoRequestEntity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import qm.b;
import zg.c;

/* compiled from: source */
public final class VideoImmersiveDataLoader extends b {

    /* renamed from: f  reason: collision with root package name */
    private ImmVideoRequestEntity f58678f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f58679g;

    public VideoImmersiveDataLoader() {
        this((ImmVideoRequestEntity) null, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public final xo.b n() {
        return (xo.b) this.f58679g.getValue();
    }

    /* access modifiers changed from: private */
    public static final xo.b o() {
        return (xo.b) c.f2522e.a().h(xo.b.class);
    }

    public void h(b0 b0Var) {
        j(k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new VideoImmersiveDataLoader$loadDataFromService$1(this, (Continuation<? super VideoImmersiveDataLoader$loadDataFromService$1>) null), 3, (Object) null));
    }

    public final ImmVideoRequestEntity m() {
        return this.f58678f;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VideoImmersiveDataLoader(ImmVideoRequestEntity immVideoRequestEntity, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : immVideoRequestEntity);
    }

    public VideoImmersiveDataLoader(ImmVideoRequestEntity immVideoRequestEntity) {
        this.f58678f = immVideoRequestEntity;
        this.f58679g = LazyKt.b(new c());
    }
}
