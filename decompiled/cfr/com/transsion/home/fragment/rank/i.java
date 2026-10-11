/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import androidx.compose.runtime.i1;
import com.transsion.home.bean.CategoryType;
import com.transsion.home.fragment.rank.RankAllFragment;
import com.transsion.home.fragment.rank.RankAllFragment$b;
import kotlin.jvm.functions.Function0;

public final class i
implements Function0 {
    public final /* synthetic */ CategoryType a;
    public final /* synthetic */ RankAllFragment b;
    public final /* synthetic */ int c;
    public final /* synthetic */ i1 d;

    public /* synthetic */ i(CategoryType categoryType, RankAllFragment rankAllFragment, int n8, i1 i12) {
        this.a = categoryType;
        this.b = rankAllFragment;
        this.c = n8;
        this.d = i12;
    }

    public final Object invoke() {
        CategoryType categoryType = this.a;
        RankAllFragment rankAllFragment = this.b;
        int n8 = this.c;
        i1 i12 = this.d;
        return RankAllFragment$b.a(categoryType, rankAllFragment, n8, i12);
    }
}

