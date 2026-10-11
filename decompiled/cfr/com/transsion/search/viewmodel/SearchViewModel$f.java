/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.widget.toast.core.h;
import com.transsion.search.viewmodel.SearchViewModel;
import kotlin.jvm.internal.Intrinsics;
import sg.a;

public final class SearchViewModel$f
extends a {
    final /* synthetic */ SearchViewModel d;

    SearchViewModel$f(SearchViewModel searchViewModel) {
        this.d = searchViewModel;
    }

    public void a(String object, String string2) {
        if (string2 != null) {
            object = h.a;
            ((h)object).l(string2);
        }
        SearchViewModel.e(this.d).n(null);
    }

    public void d(BaseDto object) {
        Intrinsics.h(object, "baseDto");
        b0 b02 = SearchViewModel.e(this.d);
        object = ((BaseDto)object).getData();
        b02.n(object);
    }
}

