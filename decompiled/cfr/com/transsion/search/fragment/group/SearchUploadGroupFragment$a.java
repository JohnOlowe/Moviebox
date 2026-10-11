/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import android.os.Bundle;
import com.transsion.search.fragment.group.SearchUploadGroupFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SearchUploadGroupFragment$a {
    private SearchUploadGroupFragment$a() {
    }

    public /* synthetic */ SearchUploadGroupFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SearchUploadGroupFragment a(int n8) {
        SearchUploadGroupFragment searchUploadGroupFragment = new SearchUploadGroupFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", n8);
        searchUploadGroupFragment.setArguments(bundle);
        return searchUploadGroupFragment;
    }
}

