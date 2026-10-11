/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment;

import android.widget.EditText;
import com.transsion.search_pugc.fragment.SearchSubjectFragment;

public final class g
implements Runnable {
    public final /* synthetic */ SearchSubjectFragment a;
    public final /* synthetic */ EditText b;

    public /* synthetic */ g(SearchSubjectFragment searchSubjectFragment, EditText editText) {
        this.a = searchSubjectFragment;
        this.b = editText;
    }

    public final void run() {
        SearchSubjectFragment searchSubjectFragment = this.a;
        EditText editText = this.b;
        SearchSubjectFragment.f0(searchSubjectFragment, editText);
    }
}

