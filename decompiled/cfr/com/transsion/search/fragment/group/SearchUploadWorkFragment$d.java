/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import android.view.KeyEvent;
import android.widget.TextView;
import com.transsion.search.fragment.group.SearchUploadWorkFragment;
import kotlin.text.StringsKt;

public final class SearchUploadWorkFragment$d
implements TextView.OnEditorActionListener {
    final /* synthetic */ SearchUploadWorkFragment a;

    SearchUploadWorkFragment$d(SearchUploadWorkFragment searchUploadWorkFragment) {
        this.a = searchUploadWorkFragment;
    }

    public boolean onEditorAction(TextView object, int n8, KeyEvent keyEvent) {
        int n9;
        if (n8 != 0 && n8 != (n9 = 3)) {
            return false;
        }
        SearchUploadWorkFragment searchUploadWorkFragment = this.a;
        object = object != null ? ((TextView)object).getText() : null;
        object = ((Object)StringsKt.n1(String.valueOf(object))).toString();
        SearchUploadWorkFragment.r0(searchUploadWorkFragment, (String)object);
        SearchUploadWorkFragment.p0(this.a);
        return true;
    }
}

