/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import jg.a;
import kotlin.jvm.internal.Intrinsics;

public final class ProfileFragment$b
implements TabLayout$OnTabSelectedListener {
    ProfileFragment$b() {
    }

    public void onTabReselected(TabLayout$Tab tabLayout$Tab) {
    }

    public void onTabSelected(TabLayout$Tab object) {
        object = object != null ? ((TabLayout$Tab)object).getCustomView() : null;
        Intrinsics.f(object, "null cannot be cast to non-null type android.widget.TextView");
        object = (TextView)object;
        Object object2 = ((View)object).getContext();
        Intrinsics.g(object2, "getContext(...)");
        object2 = a.a((Context)object2);
        ((TextView)object).setTypeface((Typeface)object2);
    }

    public void onTabUnselected(TabLayout$Tab object) {
        object = object != null ? ((TabLayout$Tab)object).getCustomView() : null;
        if ((object = (TextView)object) == null) {
            return;
        }
        Object object2 = ((View)object).getContext();
        Intrinsics.g(object2, "getContext(...)");
        object2 = a.d((Context)object2);
        ((TextView)object).setTypeface((Typeface)object2);
    }
}

