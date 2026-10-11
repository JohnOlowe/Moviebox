package com.transsion.publish;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class n {

    /* renamed from: b  reason: collision with root package name */
    public static final a f59343b = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final Lazy f59344c = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new m());

    /* renamed from: a  reason: collision with root package name */
    private List f59345a = new ArrayList();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final n a() {
            return (n) n.f59344c.getValue();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final n b() {
        return new n();
    }

    public final void d() {
        List list = this.f59345a;
        if (list != null) {
            list.clear();
        }
    }

    public final List e() {
        return this.f59345a;
    }

    public final void f(List list) {
        Intrinsics.h(list, "list");
        this.f59345a = list;
    }
}
