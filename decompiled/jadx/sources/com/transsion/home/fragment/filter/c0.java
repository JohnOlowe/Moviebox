package com.transsion.home.fragment.filter;

import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
final /* synthetic */ class c0 implements androidx.lifecycle.c0, FunctionAdapter {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ Function1 f54142a;

    c0(Function1 function1) {
        Intrinsics.h(function1, "function");
        this.f54142a = function1;
    }

    public final Function a() {
        return this.f54142a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof androidx.lifecycle.c0) || !(obj instanceof FunctionAdapter)) {
            return false;
        }
        return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final /* synthetic */ void onChanged(Object obj) {
        this.f54142a.invoke(obj);
    }
}
