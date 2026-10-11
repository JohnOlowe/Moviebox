/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.transsion.usercenter.profile.fragment.UserProfileFragment$c;

public final class p
implements View.OnClickListener {
    public final /* synthetic */ ViewPager2 a;
    public final /* synthetic */ int b;

    public /* synthetic */ p(ViewPager2 viewPager2, int n8) {
        this.a = viewPager2;
        this.b = n8;
    }

    public final void onClick(View view) {
        ViewPager2 viewPager2 = this.a;
        int n8 = this.b;
        UserProfileFragment$c.i(viewPager2, n8, view);
    }
}

