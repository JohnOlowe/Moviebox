/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment;

import android.view.KeyEvent;
import android.widget.TextView;
import com.transsion.search.fragment.SearchSubjectFragment;

public final class SearchSubjectFragment$f
implements TextView.OnEditorActionListener {
    final /* synthetic */ SearchSubjectFragment a;

    SearchSubjectFragment$f(SearchSubjectFragment searchSubjectFragment) {
        this.a = searchSubjectFragment;
    }

    public boolean onEditorAction(TextView object, int n8, KeyEvent keyEvent) {
        int n9;
        if (n8 != 0 && n8 != (n9 = 3)) {
            return false;
        }
        SearchSubjectFragment searchSubjectFragment = this.a;
        object = object != null ? ((TextView)object).getText() : null;
        object = String.valueOf(object);
        SearchSubjectFragment.n0(searchSubjectFragment, (String)object);
        this.a.E0("input");
        return true;
    }
}

