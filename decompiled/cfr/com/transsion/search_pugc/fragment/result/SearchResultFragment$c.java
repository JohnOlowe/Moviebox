/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.transsion.baseui.util.f;
import com.transsion.search_pugc.fragment.result.SearchResultFragment;
import rq.g;

public final class SearchResultFragment$c
extends f {
    final /* synthetic */ SearchResultFragment e;
    final /* synthetic */ int f;

    SearchResultFragment$c(SearchResultFragment searchResultFragment, int n8) {
        this.e = searchResultFragment;
        this.f = n8;
    }

    public void c(View view) {
    }

    public void d(View object) {
        object = (g)this.e.getMViewBinding();
        if (object != null && (object = ((g)object).f) != null) {
            int n8 = this.f;
            ((ViewPager2)object).setCurrentItem(n8, false);
        }
    }
}

