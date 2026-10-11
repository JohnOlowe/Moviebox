package com.transsion.member.dialog;

import androidx.lifecycle.c0;
import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
final /* synthetic */ class i implements c0, FunctionAdapter {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ Function1 f55452a;

    i(Function1 function1) {
        Intrinsics.h(function1, "function");
        this.f55452a = function1;
    }

    public final Function a() {
        return this.f55452a;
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
        this.f55452a.invoke(obj);
    }
}
