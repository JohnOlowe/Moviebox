/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.search.viewmodel.SearchViewModel;
import kotlin.jvm.internal.Intrinsics;
import lz.f;

final class SearchViewModel$d
implements f {
    final /* synthetic */ SearchViewModel a;
    final /* synthetic */ String b;

    SearchViewModel$d(SearchViewModel searchViewModel, String string2) {
        this.a = searchViewModel;
        this.b = string2;
    }

    public final void a(Throwable object) {
        Intrinsics.h(object, "it");
        object = this.a.t();
        String string2 = this.b;
        ((b0)object).n(string2);
    }
}

