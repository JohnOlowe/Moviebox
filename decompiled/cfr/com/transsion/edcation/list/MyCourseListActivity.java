/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.list;

import ak.x;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$id;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.edcation.R$string;
import com.transsion.edcation.list.MyCourseListFragment;
import com.transsion.edcation.list.c;
import com.transsion.edcation.list.d;
import kotlin.jvm.internal.Intrinsics;
import th.a;

public final class MyCourseListActivity
extends BaseActivity {
    public static /* synthetic */ void e0(MyCourseListActivity myCourseListActivity, View view) {
        MyCourseListActivity.j0(myCourseListActivity, view);
    }

    public static /* synthetic */ void f0(MyCourseListActivity myCourseListActivity, View view) {
        MyCourseListActivity.i0(myCourseListActivity, view);
    }

    private final void h0() {
        w w8 = this.getSupportFragmentManager().p();
        int n8 = R$id.container;
        MyCourseListFragment myCourseListFragment = new MyCourseListFragment();
        w8.s(n8, myCourseListFragment).k();
    }

    private static final void i0(MyCourseListActivity myCourseListActivity, View view) {
        Navigator.x(TheRouter.c("/edu/history"), myCourseListActivity, null, 2, null);
    }

    private static final void j0(MyCourseListActivity myCourseListActivity, View view) {
        myCourseListActivity.finish();
    }

    public a g0() {
        a a9 = a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public String getPageName() {
        return "MyCourse List";
    }

    public void initView(Bundle object) {
        object = ((a)this.getMViewBinding()).c;
        int n8 = R$drawable.ic_history;
        c c9 = new c(this);
        ((TitleLayout)object).setRightView(n8, (View.OnClickListener)c9);
        d d9 = new d(this);
        ((TitleLayout)object).setLeftOnclick(d9);
        n8 = R$string.course_list;
        ((TitleLayout)object).setTitleText(n8);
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
}

