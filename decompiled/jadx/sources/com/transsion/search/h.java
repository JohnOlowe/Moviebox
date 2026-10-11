package com.transsion.search;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class h {

    /* renamed from: b  reason: collision with root package name */
    public static final a f33525b = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final Lazy f33526c = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new g());

    /* renamed from: a  reason: collision with root package name */
    private ExecutorService f33527a = Executors.newFixedThreadPool(3);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final h a() {
            return (h) h.f33526c.getValue();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final h b() {
        return new h();
    }

    public final void d(Runnable runnable) {
        Intrinsics.h(runnable, "runnable");
        ExecutorService executorService = this.f33527a;
        if (executorService != null) {
            executorService.submit(runnable);
        }
    }
}
