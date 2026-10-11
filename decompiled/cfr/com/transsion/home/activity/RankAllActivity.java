/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.activity;

import ak.x;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.home.R$id;
import com.transsion.home.fragment.rank.RankAllFragment;
import com.transsion.home.fragment.rank.RankAllFragment$a;
import gl.a;
import kotlin.jvm.internal.Intrinsics;

public final class RankAllActivity
extends BaseActivity {
    public String a;
    public int b;
    public String c;
    public String d;

    public a e0() {
        TheRouter.l(this);
        a a9 = gl.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public void initView(Bundle object) {
        if (object == null) {
            object = this.getSupportFragmentManager().p();
            int n8 = R$id.container;
            Object object2 = RankAllFragment.g;
            String string2 = this.a;
            int n9 = this.b;
            Integer n10 = n9;
            String string3 = this.c;
            String string4 = this.d;
            object2 = ((RankAllFragment$a)object2).a(string2, n10, string3, string4);
            object = ((w)object).s(n8, (Fragment)object2);
            ((w)object).k();
        }
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }
}

