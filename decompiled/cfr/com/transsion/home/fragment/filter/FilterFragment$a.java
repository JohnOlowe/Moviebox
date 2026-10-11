/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import android.os.Bundle;
import com.transsion.home.fragment.filter.FilterFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class FilterFragment$a {
    private FilterFragment$a() {
    }

    public /* synthetic */ FilterFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final FilterFragment a(int n8, String string2, String string3) {
        Bundle bundle = new Bundle();
        bundle.putInt("tab_id", n8);
        bundle.putString("tab_code", string2);
        bundle.putString("filter_json", string3);
        FilterFragment filterFragment = new FilterFragment();
        filterFragment.setArguments(bundle);
        return filterFragment;
    }
}

