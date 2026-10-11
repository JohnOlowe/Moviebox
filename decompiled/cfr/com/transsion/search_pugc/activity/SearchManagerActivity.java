/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.activity;

import ak.x;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.v0;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.search.R$id;
import com.transsion.search_pugc.fragment.SearchSubjectFragment;
import com.transsion.search_pugc.fragment.SearchSubjectFragment$a;
import com.transsion.search_pugc.g;
import gr.c;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import rq.a;

public final class SearchManagerActivity
extends BaseNewActivity {
    private Fragment i;
    public String j;
    public int k = 3;
    public boolean l;
    public String m;

    private final void G0() {
        Object object = this.i;
        if (object != null) {
            return;
        }
        object = this.getIntent().getStringExtra("hot_search_word");
        Object object2 = this.getSupportFragmentManager();
        Intrinsics.g(object2, "getSupportFragmentManager(...)");
        object2 = ((FragmentManager)object2).p();
        Intrinsics.g(object2, "beginTransaction()");
        SearchSubjectFragment$a searchSubjectFragment$a = SearchSubjectFragment.o;
        String string2 = this.j;
        boolean bl = this.l;
        String string3 = this.m;
        this.i = object = searchSubjectFragment$a.a((String)object, string2, bl, string3);
        int n8 = R$id.fl_content;
        Intrinsics.e(object);
        ((w)object2).s(n8, (Fragment)object);
        ((w)object2).j();
    }

    public a F0() {
        a a9 = a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public String getPageName() {
        return "searchpage";
    }

    public String i0() {
        return "";
    }

    public boolean isChangeStatusBar() {
        return x.a.a() ^ true;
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
        Object object = new v0(this);
        object = (c)((v0)object).a(c.class);
        g g9 = g.h.d(this);
        object = ((c)object).g();
        g9.F((String)object);
    }

    public void p0() {
    }

    public boolean q0() {
        int n8 = this.k;
        int n9 = 1;
        if (n8 == n9) {
            n9 = 0;
        }
        return n9 != 0;
    }

    public void retryLoadData() {
        this.z0();
        m m8 = nh.m.a;
        boolean bl = m8.e();
        if (bl) {
            this.x0();
            this.G0();
        } else {
            this.B0();
        }
    }

    public void s0() {
    }

    public void t0() {
        super.t0();
        this.G0();
    }
}

