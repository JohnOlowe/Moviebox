/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import android.text.Editable;
import android.text.TextWatcher;
import com.transsion.search.fragment.group.SearchUploadWorkFragment;
import kotlin.text.StringsKt;

public final class SearchUploadWorkFragment$c
implements TextWatcher {
    final /* synthetic */ SearchUploadWorkFragment a;

    SearchUploadWorkFragment$c(SearchUploadWorkFragment searchUploadWorkFragment) {
        this.a = searchUploadWorkFragment;
    }

    public void afterTextChanged(Editable charSequence) {
        SearchUploadWorkFragment searchUploadWorkFragment;
        int n8;
        if (charSequence != null) {
            n8 = charSequence.length();
        } else {
            n8 = 0;
            searchUploadWorkFragment = null;
        }
        if (n8 == 0) {
            searchUploadWorkFragment = this.a;
            boolean bl = true;
            SearchUploadWorkFragment.o0(searchUploadWorkFragment, bl);
        }
        searchUploadWorkFragment = this.a;
        charSequence = ((Object)StringsKt.n1(String.valueOf(charSequence))).toString();
        SearchUploadWorkFragment.r0(searchUploadWorkFragment, (String)charSequence);
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
        SearchUploadWorkFragment.q0(this.a, true);
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

