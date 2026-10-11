/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import android.view.View;
import com.tn.lib.view.expand.ExpandView;
import com.tn.lib.view.expand.ExpandView$c;
import com.transsion.usercenter.profile.fragment.UserProfileFragment;
import com.transsion.usercenter.profile.fragment.r;
import com.transsion.usercenter.profile.fragment.s;
import com.transsion.usercenter.profile.fragment.t;
import com.transsion.usercenter.profile.fragment.u;
import fw.q0;

public final class UserProfileFragment$g
implements ExpandView$c {
    final /* synthetic */ UserProfileFragment a;

    UserProfileFragment$g(UserProfileFragment userProfileFragment) {
        this.a = userProfileFragment;
    }

    public static /* synthetic */ void c(UserProfileFragment userProfileFragment) {
        UserProfileFragment$g.h(userProfileFragment);
    }

    public static /* synthetic */ void d(UserProfileFragment userProfileFragment) {
        UserProfileFragment$g.i(userProfileFragment);
    }

    public static /* synthetic */ void e(UserProfileFragment userProfileFragment) {
        UserProfileFragment$g.j(userProfileFragment);
    }

    public static /* synthetic */ void f(UserProfileFragment userProfileFragment) {
        UserProfileFragment$g.g(userProfileFragment);
    }

    private static final void g(UserProfileFragment userProfileFragment) {
        UserProfileFragment.N0(userProfileFragment);
    }

    private static final void h(UserProfileFragment userProfileFragment) {
        int n8 = UserProfileFragment.C0(userProfileFragment);
        int n9 = UserProfileFragment.D0(userProfileFragment);
        UserProfileFragment.M0(userProfileFragment, n8, n9);
    }

    private static final void i(UserProfileFragment userProfileFragment) {
        UserProfileFragment.N0(userProfileFragment);
    }

    private static final void j(UserProfileFragment userProfileFragment) {
        int n8 = UserProfileFragment.C0(userProfileFragment);
        int n9 = UserProfileFragment.D0(userProfileFragment);
        UserProfileFragment.M0(userProfileFragment, n8, n9);
    }

    public void a(ExpandView object) {
        Runnable runnable2;
        UserProfileFragment userProfileFragment;
        object = (q0)this.a.getMViewBinding();
        if (object != null && (object = ((q0)object).d) != null) {
            userProfileFragment = this.a;
            runnable2 = new r(userProfileFragment);
            ((View)object).post(runnable2);
        }
        if ((object = (q0)this.a.getMViewBinding()) != null && (object = ((q0)object).b()) != null) {
            userProfileFragment = this.a;
            runnable2 = new s(userProfileFragment);
            ((View)object).post(runnable2);
        }
    }

    public void b(ExpandView object) {
        Runnable runnable2;
        UserProfileFragment userProfileFragment;
        object = (q0)this.a.getMViewBinding();
        if (object != null && (object = ((q0)object).d) != null) {
            userProfileFragment = this.a;
            runnable2 = new t(userProfileFragment);
            ((View)object).post(runnable2);
        }
        if ((object = (q0)this.a.getMViewBinding()) != null && (object = ((q0)object).b()) != null) {
            userProfileFragment = this.a;
            runnable2 = new u(userProfileFragment);
            ((View)object).post(runnable2);
        }
    }
}

