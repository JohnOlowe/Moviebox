/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.activity.likes;

import android.view.KeyEvent;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.transsion.room.sub.activity.likes.UgcLikesActivity;
import kotlin.jvm.internal.Intrinsics;

public final class UgcLikesActivity$a
implements TabLayout$OnTabSelectedListener {
    final /* synthetic */ UgcLikesActivity a;
    final /* synthetic */ ViewPager2 b;

    UgcLikesActivity$a(UgcLikesActivity ugcLikesActivity, ViewPager2 viewPager2) {
        this.a = ugcLikesActivity;
        this.b = viewPager2;
    }

    public void onTabReselected(TabLayout$Tab tabLayout$Tab) {
    }

    public void onTabSelected(TabLayout$Tab tabLayout$Tab) {
        KeyEvent.Callback callback = this.a;
        Intrinsics.e(tabLayout$Tab);
        boolean bl = true;
        UgcLikesActivity.g0((UgcLikesActivity)callback, tabLayout$Tab, bl);
        callback = this.b;
        int n8 = tabLayout$Tab.getPosition();
        ((ViewPager2)callback).setCurrentItem(n8, bl);
    }

    public void onTabUnselected(TabLayout$Tab tabLayout$Tab) {
        UgcLikesActivity ugcLikesActivity = this.a;
        Intrinsics.e(tabLayout$Tab);
        UgcLikesActivity.g0(ugcLikesActivity, tabLayout$Tab, false);
    }
}

