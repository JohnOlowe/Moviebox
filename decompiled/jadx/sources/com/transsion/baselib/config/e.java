package com.transsion.baselib.config;

import com.google.android.gms.tasks.Task;
import com.google.firebase.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import yc.j;
import yc.n;

/* compiled from: source */
public final class e {

    /* renamed from: c  reason: collision with root package name */
    public static final a f1596c = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final Lazy f1597d = LazyKt.b(new b());

    /* renamed from: a  reason: collision with root package name */
    private com.google.firebase.remoteconfig.a f1598a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f1599b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a() {
            return (e) e.f1597d.getValue();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final Unit f(j.b bVar) {
        Intrinsics.h(bVar, "$this$remoteConfigSettings");
        bVar.e(3600);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void g(e eVar, Function2 function2, Task task) {
        Intrinsics.h(task, "task");
        boolean isSuccessful = task.isSuccessful();
        eVar.f1599b = isSuccessful;
        Boolean valueOf = Boolean.valueOf(isSuccessful);
        com.google.firebase.remoteconfig.a aVar = eVar.f1598a;
        if (aVar == null) {
            Intrinsics.z("remoteConfig");
            aVar = null;
        }
        function2.invoke(valueOf, aVar);
    }

    /* access modifiers changed from: private */
    public static final e h() {
        return new e();
    }

    public final void e(Function2 function2) {
        Intrinsics.h(function2, "callback");
        com.google.firebase.remoteconfig.a a11 = n.a(c.f39111a);
        this.f1598a = a11;
        com.google.firebase.remoteconfig.a aVar = null;
        if (a11 == null) {
            Intrinsics.z("remoteConfig");
            a11 = null;
        }
        a11.w(n.b(new c()));
        com.google.firebase.remoteconfig.a aVar2 = this.f1598a;
        if (aVar2 == null) {
            Intrinsics.z("remoteConfig");
        } else {
            aVar = aVar2;
        }
        aVar.h().addOnCompleteListener(new d(this, function2));
    }
}
