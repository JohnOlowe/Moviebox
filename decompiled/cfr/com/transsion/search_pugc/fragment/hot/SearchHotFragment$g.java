/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.hot;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.search_pugc.a;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment;
import dr.q;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import rq.n;

public final class SearchHotFragment$g
implements a {
    final /* synthetic */ SearchHotFragment a;

    SearchHotFragment$g(SearchHotFragment searchHotFragment) {
        this.a = searchHotFragment;
    }

    public static /* synthetic */ void b(SearchHotFragment searchHotFragment, List list2) {
        SearchHotFragment$g.c(searchHotFragment, list2);
    }

    private static final void c(SearchHotFragment object, List collection) {
        List list2 = collection;
        list2 = CollectionsKt.U0(CollectionsKt.D0(collection));
        SearchHotFragment.access$setMHistoryList$p((SearchHotFragment)object, list2);
        SearchHotFragment.access$showHistoryList((SearchHotFragment)object);
        object = (n)((BaseFragment)object).getMViewBinding();
        if (object != null && (object = ((n)object).i) != null) {
            int n8 = (collection = (Collection)collection).isEmpty();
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
            q q8 = new q(searchHotFragment, list2);
            fragmentActivity.runOnUiThread(q8);
        }
    }
}

