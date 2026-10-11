/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.usercenter.profile.adapter.c;
import com.transsion.usercenter.profile.fragment.UserProfileVideoFragment;
import p6.d;

public final class w
implements d {
    public final /* synthetic */ c a;
    public final /* synthetic */ UserProfileVideoFragment b;

    public /* synthetic */ w(c c9, UserProfileVideoFragment userProfileVideoFragment) {
        this.a = c9;
        this.b = userProfileVideoFragment;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        c c9 = this.a;
        UserProfileVideoFragment userProfileVideoFragment = this.b;
        UserProfileVideoFragment.a0(c9, userProfileVideoFragment, baseQuickAdapter, view, n8);
    }
}

