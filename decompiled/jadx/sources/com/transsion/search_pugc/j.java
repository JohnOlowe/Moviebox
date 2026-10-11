package com.transsion.search_pugc;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class j {

    /* renamed from: b  reason: collision with root package name */
    public static final a f61122b = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final Lazy f61123c = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new i());

    /* renamed from: a  reason: collision with root package name */
    private ExecutorService f61124a = Executors.newFixedThreadPool(3);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a() {
            return (j) j.f61123c.getValue();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final j b() {
        return new j();
    }

    public final void d(Runnable runnable) {
        Intrinsics.h(runnable, "runnable");
        ExecutorService executorService = this.f61124a;
        if (executorService != null) {
            executorService.submit(runnable);
        }
    }
}
