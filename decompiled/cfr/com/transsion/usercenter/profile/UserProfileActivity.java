/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import ak.x;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.profile.fragment.UserProfileFragment;
import com.transsion.usercenter.profile.fragment.UserProfileFragment$a;
import fw.p;
import kotlin.jvm.internal.Intrinsics;

public final class UserProfileActivity
extends BaseNewActivity {
    public String i;
    public String j = "";
    private UserProfileFragment k;

    private final void G0() {
        Object object = this.k;
        if (object == null) {
            object = this.getSupportFragmentManager();
            Intrinsics.g(object, "getSupportFragmentManager(...)");
            object = ((FragmentManager)object).p();
            Intrinsics.g(object, "beginTransaction()");
            Object object2 = UserProfileFragment.B;
            String string2 = this.i;
            String string3 = this.j;
            object2 = ((UserProfileFragment$a)object2).a(string2, string3);
            int n8 = R$id.container;
            ((w)object).s(n8, (Fragment)object2);
            this.k = object2;
            ((w)object).j();
        }
    }

    public p F0() {
        p p8 = p.c(this.getLayoutInflater());
        Intrinsics.g(p8, "inflate(...)");
        return p8;
    }

    public String getPageName() {
        return "Userpage";
    }

    public String i0() {
        return "";
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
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

    public void p0() {
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
    }

    public void s0() {
        this.G0();
    }
}

