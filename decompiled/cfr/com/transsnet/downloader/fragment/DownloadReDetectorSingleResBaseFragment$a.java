/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import androidx.lifecycle.c0;
import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

final class DownloadReDetectorSingleResBaseFragment$a
implements c0,
FunctionAdapter {
    private final /* synthetic */ Function1 a;

    DownloadReDetectorSingleResBaseFragment$a(Function1 function1) {
        Intrinsics.h(function1, "function");
        this.a = function1;
    }

    public final Function a() {
        return this.a;
    }

    public final boolean equals(Object object) {
        boolean bl = object instanceof c0;
        boolean bl2 = false;
        if (bl && (bl = object instanceof FunctionAdapter)) {
            Function function = this.a();
            object = ((FunctionAdapter)object).a();
            bl2 = Intrinsics.c(function, object);
        }
        return bl2;
    }

    public final int hashCode() {
        return this.a().hashCode();
    }

    public final /* synthetic */ void onChanged(Object object) {
        this.a.invoke(object);
    }
}

