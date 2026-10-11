/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.fragment.tab.MovieFragment;
import java.util.Map;
import kotlin.jvm.functions.Function1;

public final class n
implements Function1 {
    public final /* synthetic */ MovieFragment a;

    public /* synthetic */ n(MovieFragment movieFragment) {
        this.a = movieFragment;
    }

    public final Object invoke(Object object) {
        MovieFragment movieFragment = this.a;
        object = (Map)object;
        return MovieFragment.s0(movieFragment, (Map)object);
    }
}

