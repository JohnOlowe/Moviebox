/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment;

import android.view.View;
import com.transsion.search_pugc.fragment.SearchSubjectFragment;

public final class k
implements View.OnFocusChangeListener {
    public final /* synthetic */ SearchSubjectFragment a;

    public /* synthetic */ k(SearchSubjectFragment searchSubjectFragment) {
        this.a = searchSubjectFragment;
    }

    public final void onFocusChange(View view, boolean bl) {
        SearchSubjectFragment.k0(this.a, view, bl);
    }
}

