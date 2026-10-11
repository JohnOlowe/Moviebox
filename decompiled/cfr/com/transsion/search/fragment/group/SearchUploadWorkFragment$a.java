/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import android.os.Bundle;
import com.transsion.search.fragment.group.SearchUploadWorkFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SearchUploadWorkFragment$a {
    private SearchUploadWorkFragment$a() {
    }

    public /* synthetic */ SearchUploadWorkFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SearchUploadWorkFragment a(int n8) {
        SearchUploadWorkFragment searchUploadWorkFragment = new SearchUploadWorkFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", n8);
        searchUploadWorkFragment.setArguments(bundle);
        return searchUploadWorkFragment;
    }
}

