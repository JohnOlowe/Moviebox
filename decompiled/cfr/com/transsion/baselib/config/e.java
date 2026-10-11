/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.config;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.a;
import com.transsion.baselib.config.b;
import com.transsion.baselib.config.c;
import com.transsion.baselib.config.d;
import com.transsion.baselib.config.e$a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import yc.j;
import yc.j$b;
import yc.n;

public final class e {
    public static final e$a c;
    private static final Lazy d;
    private a a;
    private boolean b;

    static {
        Object object = new e$a(null);
        c = object;
        object = new b();
        d = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ Unit a(j$b b9) {
        return e.f(b9);
    }

    public static /* synthetic */ void b(e e9, Function2 function2, Task task2) {
        e.g(e9, function2, task2);
    }

    public static /* synthetic */ e c() {
        return e.h();
    }

    public static final /* synthetic */ Lazy d() {
        return d;
    }

    private static final Unit f(j$b j$b) {
        Intrinsics.h(j$b, "$this$remoteConfigSettings");
        j$b.e(3600L);
        return Unit.a;
    }

    private static final void g(e object, Function2 function2, Task object2) {
        boolean bl;
        String string2 = "task";
        Intrinsics.h(object2, string2);
        ((e)object).b = bl = ((Task)object2).isSuccessful();
        object2 = bl;
        object = ((e)object).a;
        if (object == null) {
            Intrinsics.z("remoteConfig");
            object = null;
        }
        function2.invoke(object2, object);
    }

    private static final e h() {
        e e9 = new e();
        return e9;
    }

    public final void e(Function2 function2) {
        Intrinsics.h(function2, "callback");
        Object object = n.a(com.google.firebase.c.a);
        this.a = object;
        Object object2 = null;
        String string2 = "remoteConfig";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        Object object3 = new c();
        object3 = n.b((Function1)object3);
        ((a)object).w((j)object3);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        object = ((a)object2).h();
        object2 = new d(this, function2);
        ((Task)object).addOnCompleteListener((OnCompleteListener)object2);
    }
}

