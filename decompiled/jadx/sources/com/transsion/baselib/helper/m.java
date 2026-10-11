package com.transsion.baselib.helper;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class m {

    /* renamed from: b  reason: collision with root package name */
    public static final a f52535b = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final Lazy f52536c = LazyKt.b(new l());

    /* renamed from: a  reason: collision with root package name */
    private String f52537a = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final m a() {
            return (m) m.f52536c.getValue();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final m c() {
        return new m();
    }

    public final void d(String str) {
        Intrinsics.h(str, "userPrefer");
        this.f52537a = str;
    }
}
