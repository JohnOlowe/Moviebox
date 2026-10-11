/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.lifecycle.b0;
import com.transsion.search_pugc.fragment.SearchSubjectFragment;
import jg.c;
import rq.i;

public final class SearchSubjectFragment$f
implements TextWatcher {
    final /* synthetic */ SearchSubjectFragment a;

    SearchSubjectFragment$f(SearchSubjectFragment searchSubjectFragment) {
        this.a = searchSubjectFragment;
    }

    public void afterTextChanged(Editable object) {
        Object object2 = SearchSubjectFragment.q0(this.a).i();
        Boolean bl = Boolean.FALSE;
        ((b0)object2).n(bl);
        object2 = this.a;
        boolean bl2 = SearchSubjectFragment.n0((SearchSubjectFragment)object2);
        if (bl2) {
            SearchSubjectFragment.r0(this.a, false);
            return;
        }
        object2 = this.a;
        object = String.valueOf(object);
        SearchSubjectFragment.s0((SearchSubjectFragment)object2, (String)object);
        object = this.a;
        object2 = SearchSubjectFragment.o0((SearchSubjectFragment)object);
        SearchSubjectFragment.v0((SearchSubjectFragment)object, (String)object2);
    }

    public void beforeTextChanged(CharSequence object, int n8, int n9, int n10) {
        object = (i)this.a.getMViewBinding();
        if (object != null && (object = ((i)object).j) != null) {
            c.k((View)object);
        }
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

