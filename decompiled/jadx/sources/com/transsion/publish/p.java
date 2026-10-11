package com.transsion.publish;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class p {

    /* renamed from: b  reason: collision with root package name */
    public static final a f59346b = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final Lazy f59347c = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new o());

    /* renamed from: a  reason: collision with root package name */
    private ExecutorService f59348a = Executors.newFixedThreadPool(3);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p a() {
            return (p) p.f59347c.getValue();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final p b() {
        return new p();
    }

    public final void d(Runnable runnable) {
        Intrinsics.h(runnable, "runnable");
        ExecutorService executorService = this.f59348a;
        if (executorService != null) {
            executorService.submit(runnable);
        }
    }
}
