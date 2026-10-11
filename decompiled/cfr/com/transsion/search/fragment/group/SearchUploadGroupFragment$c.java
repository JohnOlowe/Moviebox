/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import android.view.KeyEvent;
import android.widget.TextView;
import com.transsion.search.fragment.group.SearchUploadGroupFragment;

public final class SearchUploadGroupFragment$c
implements TextView.OnEditorActionListener {
    final /* synthetic */ SearchUploadGroupFragment a;

    SearchUploadGroupFragment$c(SearchUploadGroupFragment searchUploadGroupFragment) {
        this.a = searchUploadGroupFragment;
    }

    public boolean onEditorAction(TextView object, int n8, KeyEvent keyEvent) {
        int n9;
        if (n8 != 0 && n8 != (n9 = 3)) {
            return false;
        }
        SearchUploadGroupFragment searchUploadGroupFragment = this.a;
        object = object != null ? ((TextView)object).getText() : null;
        object = String.valueOf(object);
        SearchUploadGroupFragment.access$setMKeyword$p(searchUploadGroupFragment, (String)object);
        SearchUploadGroupFragment.access$searchJob(this.a);
        return true;
    }
}

