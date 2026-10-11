/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import com.transsion.search.fragment.SearchSubjectFragment;
import jg.c;
import rq.i;

public final class SearchSubjectFragment$e
implements TextWatcher {
    final /* synthetic */ SearchSubjectFragment a;

    SearchSubjectFragment$e(SearchSubjectFragment searchSubjectFragment) {
        this.a = searchSubjectFragment;
    }

    public void afterTextChanged(Editable object) {
        Object object2 = this.a;
        boolean bl = SearchSubjectFragment.k0((SearchSubjectFragment)object2);
        if (bl) {
            SearchSubjectFragment.m0(this.a, false);
            return;
        }
        object2 = this.a;
        object = String.valueOf(object);
        SearchSubjectFragment.n0((SearchSubjectFragment)object2, (String)object);
        object = this.a;
        object2 = SearchSubjectFragment.l0((SearchSubjectFragment)object);
        SearchSubjectFragment.q0((SearchSubjectFragment)object, (String)object2);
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

