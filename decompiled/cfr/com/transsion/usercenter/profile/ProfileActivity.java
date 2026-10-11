/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.profile.ProfileActivity$a;
import com.transsion.usercenter.profile.ProfileFragment;
import com.transsion.usercenter.profile.ProfileFragment$a;
import com.transsnet.loginapi.bean.UserInfo;
import fw.a1;
import kotlin.jvm.internal.Intrinsics;
import nh.m;

public final class ProfileActivity
extends BaseNewActivity {
    public static final ProfileActivity$a l;
    public UserInfo i;
    public String j;
    private Fragment k;

    static {
        ProfileActivity$a profileActivity$a;
        l = profileActivity$a = new ProfileActivity$a(null);
    }

    private final void F0() {
        Object object;
        Object object2 = this.getSupportFragmentManager();
        String string2 = "profile_fragment_tag";
        boolean bl = (object2 = ((FragmentManager)object2).k0(string2)) instanceof ProfileFragment;
        if (bl) {
            object2 = (ProfileFragment)object2;
        } else {
            object2 = ProfileFragment.u;
            object = this.j;
            UserInfo userInfo = this.i;
            object2 = ((ProfileFragment$a)object2).a((String)object, userInfo);
        }
        this.k = object2;
        object2 = this.getSupportFragmentManager();
        Intrinsics.g(object2, "getSupportFragmentManager(...)");
        object2 = ((FragmentManager)object2).p();
        Intrinsics.g(object2, "beginTransaction()");
        object = this.k;
        if (object != null) {
            int n8 = R$id.fl;
            ((w)object2).t(n8, (Fragment)object, string2);
        }
        ((w)object2).j();
    }

    public a1 G0() {
        a1 a12 = a1.c(this.getLayoutInflater());
        Intrinsics.g(a12, "inflate(...)");
        return a12;
    }

    public String getPageName() {
        return "profiledetail";
    }

    public String i0() {
        return "";
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
        this.v0();
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    protected void onNewIntent(Intent intent) {
        Intrinsics.h(intent, "intent");
        super.onNewIntent(intent);
        this.setIntent(intent);
        TheRouter.l(this);
        this.F0();
    }

    public void p0() {
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
        this.z0();
        m m8 = m.a;
        boolean bl = m8.e();
        if (bl) {
            this.x0();
            this.s0();
        } else {
            this.B0();
        }
    }

    public void s0() {
        this.F0();
    }
}

