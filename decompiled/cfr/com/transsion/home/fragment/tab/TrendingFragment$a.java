/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.os.Bundle;
import com.transsion.home.fragment.tab.TrendingFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lg.a;

public final class TrendingFragment$a {
    private TrendingFragment$a() {
    }

    public /* synthetic */ TrendingFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final TrendingFragment a(int n8, String string2) {
        Bundle bundle = new Bundle();
        bundle.putInt("tab_id", n8);
        bundle.putString("tab_code", string2);
        a.a.c("TrendingFragment", "create trending fragment", true);
        TrendingFragment trendingFragment = new TrendingFragment();
        trendingFragment.setArguments(bundle);
        return trendingFragment;
    }
}

