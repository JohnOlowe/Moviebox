/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.activity;

import ak.x;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.blankj.utilcode.util.d;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.transsion.baselib.helper.a;
import com.transsion.baselib.report.g;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.home.R$id;
import com.transsion.home.R$mipmap;
import com.transsion.home.R$string;
import com.transsion.home.fragment.filter.FilterFragment;
import com.transsion.home.fragment.filter.FilterFragment$a;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import yj.a$a;
import yj.b;

public final class FilterActivity
extends BaseActivity
implements g {
    public int a;
    public String b;
    public String c;
    public String d;

    public FilterActivity() {
        String string2;
        this.b = string2 = "";
        this.d = string2;
    }

    public static /* synthetic */ void e0(FilterActivity filterActivity, View view) {
        FilterActivity.j0(filterActivity, view);
    }

    public static /* synthetic */ void f0(FilterActivity filterActivity, View view) {
        FilterActivity.i0(filterActivity, view);
    }

    private final void h0() {
        Object object = FilterFragment.z;
        int n8 = this.a;
        String string2 = this.b;
        String string3 = this.c;
        object = ((FilterFragment$a)object).a(n8, string2, string3);
        w w8 = this.getSupportFragmentManager().p();
        int n9 = R$id.container;
        w8.s(n9, (Fragment)object).k();
    }

    private static final void i0(FilterActivity filterActivity, View object) {
        object = yj.a.a;
        Class<b> clazz = b.class;
        if ((object = (b)((a$a)object).a(clazz)) != null) {
            clazz = "";
            object.d((String)((Object)clazz), filterActivity);
        }
    }

    private static final void j0(FilterActivity filterActivity, View view) {
        filterActivity.l0();
        filterActivity.finish();
    }

    private final void k0() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("event_type", "back_browse");
        Object object = String.valueOf(this.a);
        hashMap.put("tabId", (String)object);
        object = com.transsion.baselib.helper.a.a;
        String string2 = this.getPageName();
        ((a)object).e(string2, hashMap);
    }

    private final void l0() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("event_type", "back_click");
        Object object = String.valueOf(this.a);
        hashMap.put("tabId", (String)object);
        object = com.transsion.baselib.helper.a.a;
        String string2 = this.getPageName();
        ((a)object).f(string2, hashMap);
    }

    public th.a g0() {
        th.a a9 = th.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public String getPageName() {
        return "home_filter_page";
    }

    public void initView(Bundle object) {
        object = ((th.a)this.getMViewBinding()).c;
        int n8 = R$mipmap.ic_search_movie;
        bl.a a9 = new bl.a(this);
        ((TitleLayout)object).setRightView(n8, (View.OnClickListener)a9);
        Object object2 = new bl.b(this);
        ((TitleLayout)object).setLeftOnclick((View.OnClickListener)object2);
        this.k0();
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

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        b9.l(true);
        return b9;
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void retryLoadData() {
    }
}

