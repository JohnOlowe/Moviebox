/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha;

import ak.x;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.commercialization.R$id;
import com.transsion.commercialization.aha.AhaGameAllFragment;
import kk.a;
import kotlin.jvm.internal.Intrinsics;

public final class AhaGameAllActivity
extends BaseNewActivity {
    public boolean i;

    public a F0() {
        a a9 = a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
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
        TheRouter.l(this);
        Object object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        AhaGameAllFragment ahaGameAllFragment = new AhaGameAllFragment();
        int n8 = R$id.flRoot;
        ((w)object).s(n8, ahaGameAllFragment);
        ((w)object).j();
    }

    public void p0() {
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}

