/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.fragment;

import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.transsion.shorttv._channel.ui.fragment.ShortTvMovieFragment;
import java.util.HashMap;
import lg.a;
import lg.a$a;
import ms.a0;
import tr.b;

public final class ShortTvMovieFragment$b
implements TabLayout$OnTabSelectedListener {
    final /* synthetic */ ShortTvMovieFragment a;

    ShortTvMovieFragment$b(ShortTvMovieFragment shortTvMovieFragment) {
        this.a = shortTvMovieFragment;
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
        a$a.f((a$a)object3, (String)object2, (String)charSequence, false, n8, null);
        if (object != null) {
            object3 = this.a;
            boolean bl = true;
            ((ShortTvMovieFragment)object3).i1((TabLayout$Tab)object, bl);
        }
        object3 = this.a;
        long l8 = SystemClock.elapsedRealtime();
        ShortTvMovieFragment.A0((ShortTvMovieFragment)object3, l8);
        object3 = this.a;
        object2 = ((ShortTvMovieFragment)object3).M0();
        ShortTvMovieFragment.z0((ShortTvMovieFragment)object3, (String)object2);
        if (object == null) {
            return;
        }
        object3 = this.a;
        int n9 = ((TabLayout$Tab)object).getPosition();
        ShortTvMovieFragment.q0((ShortTvMovieFragment)object3, n9);
        object3 = ShortTvMovieFragment.v0(this.a);
        object2 = ShortTvMovieFragment.v0(this.a);
        int n10 = 60;
        charSequence = null;
        n8 = 0;
        b.e((String)object3, (String)object2, null, null, null, null, n10, null);
        object = ShortTvMovieFragment.u0(this.a);
        if (object != null) {
            ((xr.b)object).e();
        }
        object = this.a;
        object3 = ShortTvMovieFragment.t0((ShortTvMovieFragment)object);
        ShortTvMovieFragment.y0((ShortTvMovieFragment)object, (String)object3);
        object = this.a;
        object3 = ShortTvMovieFragment.w0((ShortTvMovieFragment)object);
        object2 = ShortTvMovieFragment.t0(this.a);
        object3 = (HashMap)((HashMap)object3).get(object2);
        ShortTvMovieFragment.B0((ShortTvMovieFragment)object, (HashMap)object3);
        object = (a0)this.a.getMViewBinding();
        if (object != null && (object = ((a0)object).c) != null) {
            object3 = null;
            ((RecyclerView)object).scrollToPosition(0);
        }
    }

    public void onTabUnselected(TabLayout$Tab object) {
        Object object2;
        if (object != null) {
            object2 = this.a;
            ((ShortTvMovieFragment)object2).i1((TabLayout$Tab)object, false);
        }
        long l8 = SystemClock.elapsedRealtime();
        String string2 = this.a.M0();
        String string3 = ShortTvMovieFragment.v0(this.a);
        long l9 = ShortTvMovieFragment.x0(this.a);
        object2 = String.valueOf(l8 -= l9);
        b.f(string2, string3, (String)object2);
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
        String string4 = ((StringBuilder)object2).toString();
        a$a.f(a$a, "MovieFragment", string4, false, 4, null);
    }
}

