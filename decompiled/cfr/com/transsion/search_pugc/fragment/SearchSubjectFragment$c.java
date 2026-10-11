/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment;

import android.view.View;
import com.blankj.utilcode.util.KeyboardUtils;
import com.transsion.search_pugc.bean.SearchSuggestItem;
import com.transsion.search_pugc.fragment.SearchSubjectFragment;
import com.transsion.search_pugc.fragment.suggest.SearchSuggestFragment$b;
import kotlin.jvm.internal.Intrinsics;
import rq.i;

public final class SearchSubjectFragment$c
implements SearchSuggestFragment$b {
    final /* synthetic */ SearchSubjectFragment a;

    SearchSubjectFragment$c(SearchSubjectFragment searchSubjectFragment) {
        this.a = searchSubjectFragment;
    }

    public void a(SearchSuggestItem object, int n8, String string2, String string3) {
        Intrinsics.h(string2, "keyWord");
        Intrinsics.h(string3, "mOps");
        Object object2 = (i)this.a.getMViewBinding();
        if (object2 != null && (object2 = ((i)object2).b) != null) {
            KeyboardUtils.e((View)object2);
        }
        SearchSubjectFragment.s0(this.a, string2);
        object2 = this.a;
        boolean bl = true;
        SearchSubjectFragment.t0((SearchSubjectFragment)object2, bl);
        object2 = this.a;
        if (object == null || (object = ((SearchSuggestItem)object).getWord()) == null) {
            object = "";
        }
        SearchSubjectFragment.u0((SearchSubjectFragment)object2, (String)object);
        object = this.a;
        object2 = "suggest";
        ((SearchSubjectFragment)object).L0((String)object2);
        object = SearchSubjectFragment.o0(this.a);
        SearchSubjectFragment.p0(this.a).E((String)object2, (String)object);
    }
}

