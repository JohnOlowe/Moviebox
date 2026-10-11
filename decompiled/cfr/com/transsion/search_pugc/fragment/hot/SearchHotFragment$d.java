/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.hot;

import android.content.Context;
import com.transsion.search_pugc.bean.HotRank;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment;
import j00.a;
import j00.c;
import j00.d;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class SearchHotFragment$d
extends a {
    final /* synthetic */ SearchHotFragment b;

    SearchHotFragment$d(SearchHotFragment searchHotFragment) {
        this.b = searchHotFragment;
    }

    public int a() {
        return SearchHotFragment.access$getRankList$p(this.b).size();
    }

    public c b(Context context) {
        Intrinsics.h(context, "context");
        return SearchHotFragment.access$getIndicatorView(this.b, context);
    }

    public d c(Context context, int n8) {
        Intrinsics.h(context, "context");
        Object object = (HotRank)CollectionsKt.l0(SearchHotFragment.access$getRankList$p(this.b), n8);
        if (object == null || (object = ((HotRank)object).getName()) == null) {
            object = "";
        }
        return SearchHotFragment.access$getIndicatorText(this.b, context, n8, (String)object);
    }
}

