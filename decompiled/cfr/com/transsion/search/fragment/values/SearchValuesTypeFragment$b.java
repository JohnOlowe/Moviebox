/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.values;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.bean.SearchSubject;
import com.transsion.search.fragment.values.SearchValuesFragment;
import com.transsion.search.fragment.values.SearchValuesFragment$a;
import com.transsion.search.fragment.values.SearchValuesTypeFragment;
import java.util.List;
import kh.a$b;
import kotlin.collections.CollectionsKt;

public final class SearchValuesTypeFragment$b
implements a$b {
    final /* synthetic */ SearchValuesTypeFragment a;

    SearchValuesTypeFragment$b(SearchValuesTypeFragment searchValuesTypeFragment) {
        this.a = searchValuesTypeFragment;
    }

    public int a() {
        int n8;
        Object object = SearchValuesTypeFragment.r0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        return n8;
    }

    public void onItemViewVisible(boolean bl, int n8) {
        if (bl) {
            String string2;
            Object object = SearchValuesTypeFragment.r0(this.a);
            String string3 = null;
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                object = (SearchSubject)CollectionsKt.l0((List)object, n8);
            } else {
                bl = false;
                object = null;
            }
            SearchValuesFragment$a searchValuesFragment$a = SearchValuesFragment.j;
            String string4 = object != null ? (string2 = ((Subject)object).getSubjectId()) : null;
            if (object != null) {
                string3 = ((Subject)object).getOps();
            }
            int n9 = 3;
            string2 = "";
            String string5 = "";
            searchValuesFragment$a.d(string2, string4, string5, string3, n8, n9);
        }
    }
}

