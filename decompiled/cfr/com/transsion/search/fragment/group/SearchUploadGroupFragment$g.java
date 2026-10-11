/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import com.transsion.search.fragment.group.SearchUploadGroupFragment;
import jg.c;
import rq.d;

public final class SearchUploadGroupFragment$g
implements TextWatcher {
    final /* synthetic */ SearchUploadGroupFragment a;

    SearchUploadGroupFragment$g(SearchUploadGroupFragment searchUploadGroupFragment) {
        this.a = searchUploadGroupFragment;
    }

    public void afterTextChanged(Editable charSequence) {
        Object object;
        int n8;
        Object object2 = null;
        if (charSequence != null) {
            n8 = charSequence.length();
        } else {
            n8 = 0;
            object = null;
        }
        if (n8 > 0) {
            object = (d)this.a.getMViewBinding();
            if (object != null && (object = ((d)object).d) != null) {
                ((View)object).setVisibility(0);
            }
        } else {
            object2 = (d)this.a.getMViewBinding();
            if (object2 != null && (object2 = ((d)object2).d) != null) {
                n8 = 8;
                ((View)object2).setVisibility(n8);
            }
            object2 = this.a;
            n8 = 1;
            SearchUploadGroupFragment.access$resetContent((SearchUploadGroupFragment)object2, n8 != 0);
        }
        object2 = this.a;
        charSequence = String.valueOf(charSequence);
        SearchUploadGroupFragment.access$setMKeyword$p((SearchUploadGroupFragment)object2, (String)charSequence);
    }

    public void beforeTextChanged(CharSequence object, int n8, int n9, int n10) {
        object = (d)this.a.getMViewBinding();
        if (object != null && (object = ((d)object).j) != null) {
            c.k((View)object);
        }
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

