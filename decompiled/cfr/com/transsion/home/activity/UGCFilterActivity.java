/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.activity;

import ak.g;
import ak.x;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import bl.e;
import bl.f;
import com.blankj.utilcode.util.d;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.home.R$id;
import com.transsion.home.R$mipmap;
import com.transsion.home.R$string;
import com.transsion.home.fragment.filter.FilterFragment;
import com.transsion.home.fragment.filter.FilterFragment$a;
import com.transsion.home.fragment.filter.UGCFilterFragment;
import com.transsion.home.fragment.filter.UGCFilterFragment$a;
import kotlin.jvm.internal.Intrinsics;
import yj.a;
import yj.a$a;
import yj.b;

public final class UGCFilterActivity
extends BaseActivity
implements com.transsion.baselib.report.g {
    public int a;
    public String b;
    public String c;
    public String d;
    public String e;

    public UGCFilterActivity() {
        String string2;
        this.b = string2 = "";
        this.d = string2;
        this.e = string2;
    }

    public static /* synthetic */ void e0(UGCFilterActivity uGCFilterActivity, View view) {
        UGCFilterActivity.i0(uGCFilterActivity, view);
    }

    public static /* synthetic */ void f0(UGCFilterActivity uGCFilterActivity, View view) {
        UGCFilterActivity.j0(uGCFilterActivity, view);
    }

    private final void h0() {
        int n8;
        Object object;
        Object object2 = g.a;
        boolean bl = ((g)object2).b();
        if (bl) {
            object = UGCFilterFragment.E;
            n8 = this.a;
            String string2 = this.b;
            String string3 = this.d;
            String string4 = this.c;
            String string5 = this.e;
            object2 = ((UGCFilterFragment$a)object).a(n8, string2, string3, string4, string5);
        } else {
            object2 = FilterFragment.z;
            int n9 = this.a;
            String string6 = this.b;
            String string7 = this.c;
            object2 = ((FilterFragment$a)object2).a(n9, string6, string7);
        }
        object = this.getSupportFragmentManager().p();
        n8 = R$id.container;
        ((w)object).s(n8, (Fragment)object2).k();
    }

    private static final void i0(UGCFilterActivity uGCFilterActivity, View object) {
        object = yj.a.a;
        Class<b> clazz = b.class;
        if ((object = (b)((a$a)object).a(clazz)) != null) {
            clazz = "";
            object.d((String)((Object)clazz), uGCFilterActivity);
        }
    }

    private static final void j0(UGCFilterActivity uGCFilterActivity, View view) {
        uGCFilterActivity.finish();
    }

    public th.a g0() {
        th.a a9 = th.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public String getPageName() {
        return "/home/ugc_filter";
    }

    public void initView(Bundle object) {
        object = ((th.a)this.getMViewBinding()).c;
        int n8 = R$mipmap.ic_search_movie;
        e e9 = new e(this);
        ((TitleLayout)object).setRightView(n8, (View.OnClickListener)e9);
        Object object2 = new f(this);
        ((TitleLayout)object).setLeftOnclick((View.OnClickListener)object2);
        n8 = R$string.filter;
        object2 = this.getString(n8);
        Intrinsics.g(object2, "getString(...)");
        ((TitleLayout)object).setTitleText((String)object2);
        int n9 = com.blankj.utilcode.util.d.c();
        ((View)object).setPadding(0, n9, 0, 0);
        this.h0();
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void retryLoadData() {
    }
}

