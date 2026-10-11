/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.fragment.tab.MovieFragment;
import kotlin.jvm.functions.Function1;

public final class i
implements Function1 {
    public final /* synthetic */ MovieFragment a;

    public /* synthetic */ i(MovieFragment movieFragment) {
        this.a = movieFragment;
    }

    public final Object invoke(Object object) {
        MovieFragment movieFragment = this.a;
        object = (BaseDto)object;
        return MovieFragment.A0(movieFragment, (BaseDto)object);
    }
}

