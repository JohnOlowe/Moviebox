/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.hot;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.search.a;
import com.transsion.search.fragment.hot.SearchHotFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import rq.c;
import uq.n;

public final class SearchHotFragment$g
implements a {
    final /* synthetic */ SearchHotFragment a;

    SearchHotFragment$g(SearchHotFragment searchHotFragment) {
        this.a = searchHotFragment;
    }

    public static /* synthetic */ void b(List list2, SearchHotFragment searchHotFragment) {
        SearchHotFragment$g.c(list2, searchHotFragment);
    }

    private static final void c(List collection, SearchHotFragment object) {
        ArrayList arrayList = new ArrayList();
        collection = collection;
        arrayList.addAll(collection);
        CollectionsKt.Y(arrayList);
        SearchHotFragment.access$setMHistoryList$p((SearchHotFragment)object, arrayList);
        SearchHotFragment.access$showHistoryList((SearchHotFragment)object);
        object = (c)((BaseFragment)object).getMViewBinding();
        if (object != null && (object = ((c)object).f) != null) {
            int n8 = collection.isEmpty();
            if (n8 == 0) {
                n8 = 0;
                collection = null;
            } else {
                n8 = 8;
            }
            ((View)object).setVisibility(n8);
        }
    }

    public void a(List list2) {
        Intrinsics.h(list2, "list");
        FragmentActivity fragmentActivity = this.a.getActivity();
        if (fragmentActivity != null) {
            SearchHotFragment searchHotFragment = this.a;
            n n8 = new n(list2, searchHotFragment);
            fragmentActivity.runOnUiThread(n8);
        }
    }
}

