/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.home.fragment.tab.TvChannelTabFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class TvChannelTabFragment$a {
    private TvChannelTabFragment$a() {
    }

    public /* synthetic */ TvChannelTabFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final TvChannelTabFragment a(int n8, String object) {
        TvChannelTabFragment tvChannelTabFragment = new TvChannelTabFragment();
        Object object2 = n8;
        object2 = TuplesKt.a("tab_id", object2);
        object = TuplesKt.a("tab_code", object);
        Pair[] pairArray = new Pair[]{object2, object};
        object2 = d.b(pairArray);
        tvChannelTabFragment.setArguments((Bundle)object2);
        return tvChannelTabFragment;
    }
}

