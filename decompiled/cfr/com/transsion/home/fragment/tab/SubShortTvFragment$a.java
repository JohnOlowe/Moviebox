/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.home.fragment.tab.SubShortTvFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SubShortTvFragment$a {
    private SubShortTvFragment$a() {
    }

    public /* synthetic */ SubShortTvFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SubShortTvFragment a(int n8) {
        SubShortTvFragment subShortTvFragment = new SubShortTvFragment();
        Object object = n8;
        object = TuplesKt.a("tab_id", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        subShortTvFragment.setArguments((Bundle)object);
        return subShortTvFragment;
    }
}

