/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import androidx.fragment.app.Fragment;
import com.transsion.moviedetail.fragment.StarringFragment;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

public final class l1
implements Function1 {
    public final /* synthetic */ Fragment a;
    public final /* synthetic */ StarringFragment b;

    public /* synthetic */ l1(Fragment fragment, StarringFragment starringFragment) {
        this.a = fragment;
        this.b = starringFragment;
    }

    public final Object invoke(Object object) {
        Fragment fragment = this.a;
        StarringFragment starringFragment = this.b;
        object = (Pair)object;
        return StarringFragment.a0(fragment, starringFragment, (Pair)object);
    }
}

