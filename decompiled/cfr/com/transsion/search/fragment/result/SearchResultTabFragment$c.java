/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.bean.VerticalRank;
import com.transsion.search.fragment.result.ResultWrapData;
import com.transsion.search.fragment.result.SearchResultTabFragment;
import com.transsion.search.fragment.result.SearchResultTabFragment$c$a;
import com.transsion.search.fragment.result.adapter.a;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsion.search.widget.d;
import com.transsion.search.widget.d$a;

public final class SearchResultTabFragment$c
implements sj.a {
    final /* synthetic */ SearchResultTabFragment a;

    SearchResultTabFragment$c(SearchResultTabFragment searchResultTabFragment) {
        this.a = searchResultTabFragment;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void a(int n8, long l8, View object) {
        int n9;
        object = SearchResultTabFragment.n0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n9 = object.size();
        } else {
            n9 = 0;
            object = null;
        }
        if (n8 >= n9) {
            return;
        }
        object = SearchResultTabFragment.n0(this.a);
        if (object == null || (object = ((a)object).Q1()) == null) {
            object = SearchResultTabFragment.k0(this.a);
        }
        Object object2 = object;
        object = SearchResultTabFragment.n0(this.a);
        int n10 = 0;
        Object object3 = null;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            object = (ResultWrapData)object.get(n8);
        } else {
            n9 = 0;
            object = null;
        }
        if (object != null) {
            object3 = ((ResultWrapData)object).getType();
        }
        if (object3 == null) {
            return;
        }
        int[] nArray = SearchResultTabFragment$c$a.a;
        n10 = ((Enum)object3).ordinal();
        n10 = nArray[n10];
        int n11 = 1;
        String string2 = "mb_sug";
        if (n10 != n11) {
            n11 = 2;
            if (n10 != n11) {
                n11 = 3;
                if (n10 != n11) {
                    n11 = 4;
                    if (n10 != n11) {
                        return;
                    }
                    object3 = d.a;
                    VerticalRank verticalRank = ((ResultWrapData)object).getVerticalRank();
                    String string3 = SearchResultTabFragment.l0(this.a);
                    String string4 = SearchResultTabFragment.o0(this.a);
                    object = SearchResultTabFragment.p0(this.a);
                    Object object4 = object != null && (object = ((SearchViewModel)object).s()) != null ? object : string2;
                    ((d$a)object3).j(verticalRank, n8, l8, string3, string4, (String)object2, (String)object4);
                    return;
                }
                object3 = d.a;
                Group group = ((ResultWrapData)object).getGroups();
                String string5 = SearchResultTabFragment.l0(this.a);
                String string6 = SearchResultTabFragment.o0(this.a);
                object = SearchResultTabFragment.p0(this.a);
                Object object5 = object != null && (object = ((SearchViewModel)object).s()) != null ? object : string2;
                ((d$a)object3).a(group, n8, l8, string5, string6, (String)object2, (String)object5);
                return;
            }
            object3 = d.a;
            Staff staff = ((ResultWrapData)object).getStaff();
            String string7 = SearchResultTabFragment.l0(this.a);
            String string8 = SearchResultTabFragment.o0(this.a);
            object = SearchResultTabFragment.p0(this.a);
            Object object6 = object != null && (object = ((SearchViewModel)object).s()) != null ? object : string2;
            ((d$a)object3).r(staff, n8, l8, string7, string8, (String)object2, (String)object6);
            return;
        }
        object3 = d.a;
        Subject subject = ((ResultWrapData)object).getSubject();
        String string9 = SearchResultTabFragment.l0(this.a);
        String string10 = SearchResultTabFragment.o0(this.a);
        object = SearchResultTabFragment.p0(this.a);
        Object object7 = object != null && (object = ((SearchViewModel)object).s()) != null ? object : string2;
        ((d$a)object3).t(subject, n8, l8, string9, string10, (String)object2, (String)object7);
    }
}

