package com.transsion.moviedetail.fragment;

import androidx.lifecycle.c0;
import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
final /* synthetic */ class o2 implements c0, FunctionAdapter {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ Function1 f56116a;

    o2(Function1 function1) {
        Intrinsics.h(function1, "function");
        this.f56116a = function1;
    }

    public final Function a() {
        return this.f56116a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
            return false;
        }
        return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final /* synthetic */ void onChanged(Object obj) {
        this.f56116a.invoke(obj);
    }
}
