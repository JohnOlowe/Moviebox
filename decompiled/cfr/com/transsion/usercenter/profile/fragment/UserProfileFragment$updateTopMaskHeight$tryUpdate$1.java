/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.profile.fragment.UserProfileFragment;
import fw.q0;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class UserProfileFragment$updateTopMaskHeight$tryUpdate$1
implements Runnable {
    final /* synthetic */ q0 $vb;
    final /* synthetic */ UserProfileFragment this$0;

    UserProfileFragment$updateTopMaskHeight$tryUpdate$1(q0 q02, UserProfileFragment userProfileFragment) {
        this.$vb = q02;
        this.this$0 = userProfileFragment;
    }

    public void run() {
        Object object;
        int n8;
        Object object2;
        int n9;
        Object object3 = this.$vb.k;
        int n10 = ((View)object3).getHeight();
        int n11 = n10 + (n9 = ((View)(object2 = this.$vb.u)).getHeight()) + (n8 = ((View)(object = this.$vb.c)).getHeight());
        if (n11 > 0) {
            int n12;
            UserProfileFragment userProfileFragment = this.this$0;
            UserProfileFragment.J0(userProfileFragment, n10);
            UserProfileFragment.K0(this.this$0, n9);
            UserProfileFragment.L0(this.this$0, n8);
            object3 = this.$vb.b();
            n9 = R$id.v_top_bg_color;
            object3 = ((View)object3).findViewById(n9);
            object2 = ((View)object3).getLayoutParams();
            object = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
            Intrinsics.f(object2, (String)object);
            object2 = (ConstraintLayout$b)object2;
            ((ViewGroup.MarginLayoutParams)object2).height = n12 = n11 + 300;
            ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object2);
            object3 = this.$vb.l.getLayoutParams();
            Intrinsics.f(object3, (String)object);
            object3 = (ConstraintLayout$b)object3;
            ((ViewGroup.MarginLayoutParams)object3).height = n11;
            this.$vb.l.setLayoutParams((ViewGroup.LayoutParams)object3);
            object3 = this.$vb.k;
            object2 = "ivTopBg";
            Intrinsics.g(object3, (String)object2);
            c.e((View)object3);
        } else {
            object3 = this.$vb.b();
            ((View)object3).post(this);
        }
    }
}

