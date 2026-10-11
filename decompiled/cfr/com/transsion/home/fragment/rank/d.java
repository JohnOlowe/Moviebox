/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import androidx.compose.runtime.i;
import com.transsion.home.fragment.rank.RankAllFragment;
import java.util.List;
import kotlin.jvm.functions.Function2;

public final class d
implements Function2 {
    public final /* synthetic */ RankAllFragment a;
    public final /* synthetic */ List b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ d(RankAllFragment rankAllFragment, List list2, String string2, int n8) {
        this.a = rankAllFragment;
        this.b = list2;
        this.c = string2;
        this.d = n8;
    }

    public final Object invoke(Object object, Object object2) {
        RankAllFragment rankAllFragment = this.a;
        List list2 = this.b;
        String string2 = this.c;
        int n8 = this.d;
        Object object3 = object;
        object3 = (i)object;
        int n9 = (Integer)object2;
        return RankAllFragment.a0(rankAllFragment, list2, string2, n8, (i)object3, n9);
    }
}

