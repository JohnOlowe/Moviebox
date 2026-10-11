/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment;

import android.view.KeyEvent;
import android.widget.TextView;
import com.transsion.search_pugc.fragment.SearchSubjectFragment;

public final class SearchSubjectFragment$g
implements TextView.OnEditorActionListener {
    final /* synthetic */ SearchSubjectFragment a;

    SearchSubjectFragment$g(SearchSubjectFragment searchSubjectFragment) {
        this.a = searchSubjectFragment;
    }

    public boolean onEditorAction(TextView object, int n8, KeyEvent keyEvent) {
        int n9;
        if (n8 != 0 && n8 != (n9 = 3)) {
            return false;
        }
        Object object2 = this.a;
        object = object != null ? ((TextView)object).getText() : null;
        object = String.valueOf(object);
        SearchSubjectFragment.s0((SearchSubjectFragment)object2, (String)object);
        object = this.a;
        object2 = "input";
        ((SearchSubjectFragment)object).L0((String)object2);
        object = SearchSubjectFragment.o0(this.a);
        SearchSubjectFragment.p0(this.a).E((String)object2, (String)object);
        return true;
    }
}

