/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.os.Bundle;
import com.transsion.home.fragment.tab.TrendingUGCFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lg.a;

public final class TrendingUGCFragment$a {
    private TrendingUGCFragment$a() {
    }

    public /* synthetic */ TrendingUGCFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final TrendingUGCFragment a(int n8, String string2) {
        Bundle bundle = new Bundle();
        bundle.putInt("tab_id", n8);
        bundle.putString("tab_code", string2);
        a.a.c("TrendingUGCFragment", "create trending fragment", true);
        TrendingUGCFragment trendingUGCFragment = new TrendingUGCFragment();
        trendingUGCFragment.setArguments(bundle);
        return trendingUGCFragment;
    }
}

