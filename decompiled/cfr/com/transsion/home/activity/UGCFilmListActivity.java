/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.activity;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baselib.report.g;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.home.R$id;
import com.transsion.home.fragment.film.UGCFilmListFragment;
import com.transsion.home.fragment.film.UGCFilmListFragment$a;
import gl.b;
import kotlin.jvm.internal.Intrinsics;

public final class UGCFilmListActivity
extends BaseActivity
implements g {
    public int a;
    public String b;
    public String c;
    public String d;
    public String e;

    public UGCFilmListActivity() {
        String string2;
        this.b = string2 = "";
        this.c = string2;
        this.d = string2;
        this.e = string2;
    }

    private final void f0() {
        Object object = UGCFilmListFragment.p;
        Object object2 = String.valueOf(this.a);
        String string2 = this.b;
        String string3 = this.c;
        String string4 = this.d;
        String string5 = this.e;
        object = UGCFilmListFragment$a.b((UGCFilmListFragment$a)object, (String)object2, string2, string3, false, string4, string5, 8, null);
        object2 = this.getSupportFragmentManager().p();
        int n8 = R$id.fragment_container;
        ((w)object2).s(n8, (Fragment)object).i();
    }

    public b e0() {
        b b9 = gl.b.c(this.getLayoutInflater());
        Intrinsics.g(b9, "inflate(...)");
        return b9;
    }

    public String getPageName() {
        return "/home/ugc_film_list";
    }

    public void initView(Bundle bundle) {
        this.f0();
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void retryLoadData() {
        Object object = this.getSupportFragmentManager();
        int n8 = R$id.fragment_container;
        if ((object = ((FragmentManager)object).j0(n8)) != null && (n8 = object instanceof UGCFilmListFragment) != 0) {
            object = (UGCFilmListFragment)object;
            ((UGCFilmListFragment)object).retryLoadData();
        }
    }
}

