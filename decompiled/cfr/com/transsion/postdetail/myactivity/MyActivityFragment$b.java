/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.myactivity;

import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.transsion.postdetail.myactivity.MyActivityFragment;

public final class MyActivityFragment$b
implements TabLayout$OnTabSelectedListener {
    final /* synthetic */ MyActivityFragment a;

    MyActivityFragment$b(MyActivityFragment myActivityFragment) {
        this.a = myActivityFragment;
    }

    public void onTabReselected(TabLayout$Tab object) {
        MyActivityFragment myActivityFragment = this.a;
        if (object != null) {
            int n8 = ((TabLayout$Tab)object).getPosition();
            object = n8;
        } else {
            boolean bl = false;
            object = null;
        }
        MyActivityFragment.g0(myActivityFragment, (Integer)object);
    }

    public void onTabSelected(TabLayout$Tab object) {
        MyActivityFragment myActivityFragment = this.a;
        boolean bl = true;
        MyActivityFragment.h0(myActivityFragment, (TabLayout$Tab)object, bl);
        myActivityFragment = this.a;
        if (object != null) {
            int n8 = ((TabLayout$Tab)object).getPosition();
            object = n8;
        } else {
            boolean bl2 = false;
            object = null;
        }
        MyActivityFragment.g0(myActivityFragment, (Integer)object);
    }

    public void onTabUnselected(TabLayout$Tab tabLayout$Tab) {
        MyActivityFragment.h0(this.a, tabLayout$Tab, false);
    }
}

