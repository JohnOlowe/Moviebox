/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.activity;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.home.activity.MovieFilterActivity;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.fragment.tab.MovieFragment;
import com.transsion.home.fragment.tab.MovieFragment$a;

public final class MovieFilterActivity$a
extends FragmentStateAdapter {
    final /* synthetic */ MovieFilterActivity a;

    MovieFilterActivity$a(MovieFilterActivity movieFilterActivity) {
        this.a = movieFilterActivity;
        super(movieFilterActivity);
    }

    public Fragment createFragment(int n8) {
        int n9;
        Object object = this.a;
        int n10 = ((MovieFilterActivity)object).a;
        if ((object = ((HomeTabItem)MovieFilterActivity.g0((MovieFilterActivity)object).get(n8)).getTabId()) != null && n10 == (n9 = ((Integer)object).intValue())) {
            object = this.a.d;
        } else {
            n9 = 0;
            object = null;
        }
        MovieFragment$a movieFragment$a = MovieFragment.A;
        Integer n11 = ((HomeTabItem)MovieFilterActivity.g0(this.a).get(n8)).getTabId();
        int n12 = n11 != null ? n11 : 2;
        String string2 = ((HomeTabItem)MovieFilterActivity.g0(this.a).get(n8)).getTabCode();
        return movieFragment$a.a(n12, true, (String)object, string2);
    }

    public int getItemCount() {
        return MovieFilterActivity.g0(this.a).size();
    }
}

