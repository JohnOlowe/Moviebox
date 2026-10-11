/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.usercenter.profile.FixAppBarLayoutBehavior;

class FixAppBarLayoutBehavior$b
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ FixAppBarLayoutBehavior a;

    FixAppBarLayoutBehavior$b(FixAppBarLayoutBehavior fixAppBarLayoutBehavior) {
        this.a = fixAppBarLayoutBehavior;
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        Object object = FixAppBarLayoutBehavior.A0(this.a);
        View view = ((ViewGroup)object).getChildAt(n8);
        if (view != null) {
            object = this.a;
            FixAppBarLayoutBehavior.C0((FixAppBarLayoutBehavior)object, view);
        }
    }
}

