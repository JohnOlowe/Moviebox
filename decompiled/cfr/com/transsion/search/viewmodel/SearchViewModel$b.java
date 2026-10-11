/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.viewmodel;

import android.text.TextUtils;
import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.widget.toast.core.h;
import com.transsion.search.bean.JoinGroupEntity;
import com.transsion.search.viewmodel.SearchViewModel;
import kotlin.jvm.internal.Intrinsics;
import sg.a;

public final class SearchViewModel$b
extends a {
    final /* synthetic */ SearchViewModel d;

    SearchViewModel$b(SearchViewModel searchViewModel) {
        this.d = searchViewModel;
    }

    public void a(String object, String string2) {
        if (string2 != null) {
            object = h.a;
            ((h)object).l(string2);
        }
        SearchViewModel.f(this.d).n("");
    }

    public void d(BaseDto baseDto) {
        Intrinsics.h(baseDto, "baseDto");
    }

    public void e(JoinGroupEntity joinGroupEntity) {
        boolean bl;
        Object object;
        String string2 = null;
        if (joinGroupEntity != null) {
            object = joinGroupEntity.getM();
        } else {
            bl = false;
            object = null;
        }
        bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            SearchViewModel.f(this.d).n("succeed");
            return;
        }
        object = SearchViewModel.f(this.d);
        if (joinGroupEntity != null) {
            string2 = joinGroupEntity.getM();
        }
        ((b0)object).n(string2);
    }
}

