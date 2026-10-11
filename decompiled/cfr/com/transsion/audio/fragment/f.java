/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import com.transsion.audio.fragment.RecentListFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class f
implements Function1 {
    public final /* synthetic */ RecentListFragment a;

    public /* synthetic */ f(RecentListFragment recentListFragment) {
        this.a = recentListFragment;
    }

    public final Object invoke(Object object) {
        RecentListFragment recentListFragment = this.a;
        object = (List)object;
        return RecentListFragment.b0(recentListFragment, (List)object);
    }
}

