/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.activity;

import ak.x;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.search.R$id;
import com.transsion.search.activity.SearchManagerActivity$a;
import com.transsion.search.fragment.SearchSubjectFragment;
import com.transsion.search.fragment.SearchSubjectFragment$a;
import com.transsion.search.fragment.group.SearchUploadGroupFragment;
import com.transsion.search.fragment.group.SearchUploadWorkFragment;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import rq.a;

public final class SearchManagerActivity
extends BaseNewActivity {
    public static final SearchManagerActivity$a m;
    private Fragment i;
    public String j;
    public int k = 3;
    public boolean l;

    static {
        SearchManagerActivity$a searchManagerActivity$a;
        m = searchManagerActivity$a = new SearchManagerActivity$a(null);
    }

    private final void G0() {
        Object object;
        Object object2 = this.i;
        if (object2 != null) {
            return;
        }
        object2 = this.getSupportFragmentManager();
        Intrinsics.g(object2, "getSupportFragmentManager(...)");
        object2 = ((FragmentManager)object2).p();
        Intrinsics.g(object2, "beginTransaction()");
        Object object3 = this.getIntent();
        Object object4 = "hot_search_word";
        object3 = ((Intent)object3).getStringExtra((String)object4);
        int n8 = this.k;
        int n9 = 2;
        if (n8 != n9) {
            n9 = 3;
            if (n8 != n9) {
                object3 = SearchUploadWorkFragment.j.a(n8);
            } else {
                object4 = SearchSubjectFragment.l;
                object = this.j;
                boolean bl = this.l;
                object3 = ((SearchSubjectFragment$a)object4).a((String)object3, (String)object, bl);
            }
        } else {
            object3 = SearchUploadGroupFragment.Companion.a(n8);
        }
        object4 = m;
        object = this.i;
        if (object != null) {
            object = object.getClass().getSimpleName();
        } else {
            n9 = 0;
            object = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fragment = ");
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        ((SearchManagerActivity$a)object4).a((String)object);
        n8 = R$id.fl_content;
        ((w)object2).s(n8, (Fragment)object3);
        this.i = object3;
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
    }

    protected void onDestroy() {
        Object object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        Fragment fragment = this.i;
        if (fragment != null) {
            ((w)object).r(fragment);
        }
        ((w)object).j();
        this.i = null;
        super.onDestroy();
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

