/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.bean.RefreshBaseDto;
import com.transsion.home.fragment.tab.MovieFragment;
import kotlin.jvm.functions.Function1;

public final class m
implements Function1 {
    public final /* synthetic */ MovieFragment a;

    public /* synthetic */ m(MovieFragment movieFragment) {
        this.a = movieFragment;
    }

    public final Object invoke(Object object) {
        MovieFragment movieFragment = this.a;
        object = (RefreshBaseDto)object;
        return MovieFragment.v0(movieFragment, (RefreshBaseDto)object);
    }
}

