/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.search.a;
import com.transsion.search.fragment.group.SearchUploadGroupFragment;
import com.transsion.search.fragment.group.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import rq.d;

public final class SearchUploadGroupFragment$f
implements a {
    final /* synthetic */ SearchUploadGroupFragment a;

    SearchUploadGroupFragment$f(SearchUploadGroupFragment searchUploadGroupFragment) {
        this.a = searchUploadGroupFragment;
    }

    public static /* synthetic */ void b(List list2, SearchUploadGroupFragment searchUploadGroupFragment) {
        SearchUploadGroupFragment$f.c(list2, searchUploadGroupFragment);
    }

    private static final void c(List object, SearchUploadGroupFragment searchUploadGroupFragment) {
        boolean bl = (object = (Collection)object).isEmpty();
        if (!bl) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(object);
            CollectionsKt.Y(arrayList);
            SearchUploadGroupFragment.access$setMHistoryList$p(searchUploadGroupFragment, arrayList);
            object = SearchUploadGroupFragment.access$getMSearchKeywordAdapter$p(searchUploadGroupFragment);
            if (object != null) {
                ((BaseQuickAdapter)object).q1(arrayList);
            }
        } else {
            object = (d)searchUploadGroupFragment.getMViewBinding();
            if (object != null && (object = ((d)object).g) != null) {
                int n8 = 8;
                ((View)object).setVisibility(n8);
            }
        }
    }

    public void a(List list2) {
        Intrinsics.h(list2, "list");
        FragmentActivity fragmentActivity = this.a.getActivity();
        if (fragmentActivity != null) {
            SearchUploadGroupFragment searchUploadGroupFragment = this.a;
            s s8 = new s(list2, searchUploadGroupFragment);
            fragmentActivity.runOnUiThread(s8);
        }
    }
}

