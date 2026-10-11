/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.hot;

import android.content.Context;
import com.transsion.search.bean.HotRankItem;
import com.transsion.search.bean.HotSubjectEntity;
import com.transsion.search.fragment.hot.SearchHotFragment;
import j00.a;
import j00.c;
import j00.d;
import kotlin.jvm.internal.Intrinsics;

public final class SearchHotFragment$d
extends a {
    final /* synthetic */ SearchHotFragment b;

    SearchHotFragment$d(SearchHotFragment searchHotFragment) {
        this.b = searchHotFragment;
    }

    public int a() {
        int n8;
        Object object = SearchHotFragment.access$getMHotSubjectEntity$p(this.b);
        if (object != null && (object = ((HotSubjectEntity)object).getHot()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        return n8;
    }

    public c b(Context context) {
        Intrinsics.h(context, "context");
        return SearchHotFragment.access$getIndicatorView(this.b, context);
    }

    public d c(Context context, int n8) {
        Intrinsics.h(context, "context");
        Object object = SearchHotFragment.access$getMHotSubjectEntity$p(this.b);
        if (object == null || (object = ((HotSubjectEntity)object).getHot()) == null || (object = (HotRankItem)object.get(n8)) == null || (object = ((HotRankItem)object).getName()) == null) {
            object = "";
        }
        return SearchHotFragment.access$getIndicatorText(this.b, context, n8, (String)object);
    }
}

