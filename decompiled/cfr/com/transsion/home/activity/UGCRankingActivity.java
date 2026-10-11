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
import com.transsion.home.fragment.ranking.UGCRankAllFragment;
import com.transsion.home.fragment.ranking.UGCRankAllFragment$a;
import gl.a;
import kotlin.jvm.internal.Intrinsics;

public final class UGCRankingActivity
extends BaseActivity {
    public String a;
    public String b = "0";
    public String c;
    public String d;

    public UGCRankingActivity() {
        String string2;
        this.c = string2 = "";
        this.d = string2;
    }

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
            Object object2 = UGCRankAllFragment.l;
            String string2 = this.a;
            String string3 = this.b;
            String string4 = this.c;
            String string5 = this.d;
            object2 = ((UGCRankAllFragment$a)object2).a(string2, string3, string4, string5);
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

