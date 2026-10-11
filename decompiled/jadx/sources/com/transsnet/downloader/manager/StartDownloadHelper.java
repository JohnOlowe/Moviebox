package com.transsnet.downloader.manager;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import qy.a;
import zg.c;

/* compiled from: source */
public final class StartDownloadHelper {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f71486a = "StartDownloadHelper";

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f71487b = LazyKt.b(new x());

    /* access modifiers changed from: private */
    public final a d() {
        return (a) this.f71487b.getValue();
    }

    /* access modifiers changed from: private */
    public static final a e() {
        return (a) c.f2522e.a().h(a.class);
    }

    public final void f(List list) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new StartDownloadHelper$startDownloadResource$1(list, this, (Continuation<? super StartDownloadHelper$startDownloadResource$1>) null), 3, (Object) null);
    }
}
