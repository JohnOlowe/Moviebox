/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.ForYouFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ ForYouFragment a;

    public /* synthetic */ b(ForYouFragment forYouFragment) {
        this.a = forYouFragment;
    }

    public final Object invoke(Object object) {
        ForYouFragment forYouFragment = this.a;
        object = (List)object;
        return ForYouFragment.p0(forYouFragment, (List)object);
    }
}

