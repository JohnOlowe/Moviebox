/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.myactivity;

import ak.x;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.myactivity.MyActivityActivity$a;
import com.transsion.postdetail.myactivity.MyActivityFragment;
import kotlin.jvm.internal.Intrinsics;
import so.c;

public final class MyActivityActivity
extends BaseNewActivity {
    private static final MyActivityActivity$a i;

    static {
        MyActivityActivity$a myActivityActivity$a;
        i = myActivityActivity$a = new MyActivityActivity$a(null);
    }

    public c F0() {
        c c9 = c.c(this.getLayoutInflater());
        Intrinsics.g(c9, "inflate(...)");
        return c9;
    }

    public String getPageName() {
        return "my_activity";
    }

    public String i0() {
        int n8 = R$string.my_activity;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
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
        this.s0();
    }

    public void s0() {
        Object object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        int n8 = R$id.fragmentContainer;
        MyActivityFragment myActivityFragment = MyActivityFragment.g.a();
        ((w)object).s(n8, myActivityFragment);
        ((w)object).j();
    }
}

