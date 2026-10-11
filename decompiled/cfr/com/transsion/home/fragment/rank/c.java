/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import androidx.compose.foundation.lazy.u;
import androidx.compose.runtime.i1;
import com.transsion.home.fragment.rank.RankAllFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ List a;
    public final /* synthetic */ RankAllFragment b;
    public final /* synthetic */ i1 c;

    public /* synthetic */ c(List list2, RankAllFragment rankAllFragment, i1 i12) {
        this.a = list2;
        this.b = rankAllFragment;
        this.c = i12;
    }

    public final Object invoke(Object object) {
        List list2 = this.a;
        RankAllFragment rankAllFragment = this.b;
        i1 i12 = this.c;
        object = (u)object;
        return RankAllFragment.h0(list2, rankAllFragment, i12, (u)object);
    }
}

