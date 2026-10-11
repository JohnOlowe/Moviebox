/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.transsion.baselib.helper.a;
import com.transsion.home.bean.FilterItems;
import com.transsion.home.fragment.tab.MovieFragment;
import gl.s;
import hl.b;
import java.util.HashMap;
import lg.a$a;

public final class MovieFragment$b
implements TabLayout$OnTabSelectedListener {
    final /* synthetic */ MovieFragment a;

    MovieFragment$b(MovieFragment movieFragment) {
        this.a = movieFragment;
    }

    public void onTabReselected(TabLayout$Tab object) {
        a$a a$a = lg.a.a;
        if (object != null) {
            int n8 = ((TabLayout$Tab)object).getPosition();
            object = n8;
        } else {
            boolean bl = false;
            object = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("release tab ");
        stringBuilder.append(object);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "MovieFragment", string2, false, 4, null);
    }

    public void onTabSelected(TabLayout$Tab object) {
        Object object2;
        Object object3 = lg.a.a;
        if (object != null) {
            int bl = ((TabLayout$Tab)object).getPosition();
            object2 = bl;
        } else {
            boolean bl = false;
            object2 = null;
        }
        CharSequence charSequence = new StringBuilder();
        charSequence.append("selected tab ");
        charSequence.append(object2);
        charSequence = charSequence.toString();
        int n8 = 4;
        object2 = "MovieFragment";
        String string2 = null;
        a$a.f((a$a)object3, (String)object2, (String)charSequence, false, n8, null);
        if (object != null) {
            object3 = this.a;
            boolean bl = true;
            ((MovieFragment)object3).B1((TabLayout$Tab)object, bl);
        }
        object3 = this.a;
        long l8 = SystemClock.elapsedRealtime();
        MovieFragment.T0((MovieFragment)object3, l8);
        object3 = this.a;
        object2 = MovieFragment.K0((MovieFragment)object3);
        object2 = ((MovieFragment)object3).f1((FilterItems)object2);
        MovieFragment.S0((MovieFragment)object3, (String)object2);
        if (object == null) {
            return;
        }
        object3 = this.a;
        int n9 = ((TabLayout$Tab)object).getPosition();
        MovieFragment.E0((MovieFragment)object3, n9);
        object2 = com.transsion.baselib.helper.a.a;
        charSequence = MovieFragment.N0(this.a);
        string2 = MovieFragment.N0(this.a);
        int n10 = 60;
        n8 = 0;
        com.transsion.baselib.helper.a.j((a)object2, (String)charSequence, string2, null, null, null, null, n10, null);
        object = MovieFragment.J0(this.a);
        if (object != null) {
            ((b)object).e();
        }
        object = this.a;
        object3 = MovieFragment.I0((MovieFragment)object);
        MovieFragment.R0((MovieFragment)object, (String)object3);
        object = this.a;
        object3 = MovieFragment.O0((MovieFragment)object);
        object2 = MovieFragment.I0(this.a);
        object3 = (HashMap)((HashMap)object3).get(object2);
        MovieFragment.U0((MovieFragment)object, (HashMap)object3);
        object = (s)this.a.getMViewBinding();
        if (object != null && (object = ((s)object).c) != null) {
            object3 = null;
            ((RecyclerView)object).scrollToPosition(0);
        }
    }

    public void onTabUnselected(TabLayout$Tab object) {
        Object object2;
        if (object != null) {
            object2 = this.a;
            ((MovieFragment)object2).B1((TabLayout$Tab)object, false);
        }
        long l8 = SystemClock.elapsedRealtime();
        a a9 = com.transsion.baselib.helper.a.a;
        Object object3 = this.a;
        Object object4 = MovieFragment.K0((MovieFragment)object3);
        object3 = ((MovieFragment)object3).f1((FilterItems)object4);
        object4 = MovieFragment.N0(this.a);
        long l9 = MovieFragment.P0(this.a);
        object2 = String.valueOf(l8 -= l9);
        a9.k((String)object3, (String)object4, (String)object2);
        a$a a$a = lg.a.a;
        if (object != null) {
            int n8 = ((TabLayout$Tab)object).getPosition();
            object = n8;
        } else {
            boolean bl = false;
            object = null;
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("unselected tab ");
        ((StringBuilder)object2).append(object);
        String string2 = ((StringBuilder)object2).toString();
        a$a.f(a$a, "MovieFragment", string2, false, 4, null);
    }
}

