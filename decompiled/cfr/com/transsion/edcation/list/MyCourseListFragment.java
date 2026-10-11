/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.list;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import bk.b;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.edcation.CourseManager;
import com.transsion.edcation.R$string;
import com.transsion.edcation.list.CourseListAdapter;
import com.transsion.edcation.list.MyCourseListFragment$initViewModel$1;
import com.transsion.edcation.list.MyCourseListFragment$initViewModel$2;
import com.transsion.edcation.list.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class MyCourseListFragment
extends BaseListFragment {
    private String b;

    public static /* synthetic */ Unit O0(MyCourseListFragment myCourseListFragment) {
        return MyCourseListFragment.Q0(myCourseListFragment);
    }

    public static final /* synthetic */ void P0(MyCourseListFragment myCourseListFragment, String string2) {
        myCourseListFragment.b = string2;
    }

    private static final Unit Q0(MyCourseListFragment object) {
        Navigator navigator = TheRouter.c("/main/tab").K("bottomTab", "HOME").K("topTab", "Education");
        object = ((Fragment)object).requireContext();
        Navigator.x(navigator, (Context)object, null, 2, null);
        return Unit.a;
    }

    public void G0() {
        this.I0(true);
        this.b = "1";
        this.lazyLoadData();
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        super.initViewData();
        this.showLoadingView();
    }

    public void initViewModel() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        MyCourseListFragment$initViewModel$1 myCourseListFragment$initViewModel$1 = new MyCourseListFragment$initViewModel$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, myCourseListFragment$initViewModel$1, 3, null);
        LifecycleCoroutineScope lifecycleCoroutineScope2 = v.a(this);
        MyCourseListFragment$initViewModel$2 myCourseListFragment$initViewModel$2 = new MyCourseListFragment$initViewModel$2(this, null);
        i.d(lifecycleCoroutineScope2, null, null, myCourseListFragment$initViewModel$2, 3, null);
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void lazyLoadData() {
        CourseManager courseManager = CourseManager.a;
        String string2 = this.b;
        if (string2 == null) {
            string2 = "1";
        }
        CourseManager.s(courseManager, string2, null, 2, null);
    }

    public void loadMore() {
        this.lazyLoadData();
    }

    public BaseQuickAdapter m0() {
        CourseListAdapter courseListAdapter = new CourseListAdapter(0, 1, null);
        return courseListAdapter;
    }

    public View q0() {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        int n8 = R$string.course_list_empy;
        String string2 = this.getString(n8);
        String string3 = "getString(...)";
        Intrinsics.g(string2, string3);
        object = stateView;
        stateView.showData(4, 1, false, "", string2);
        n8 = R$string.course_explore_now;
        object = this.getString(n8);
        Intrinsics.g(object, string3);
        stateView.setReTryTxt((String)object);
        object = new e(this);
        stateView.retry((Function0)object);
        return stateView;
    }

    public void retryLoadData() {
        CourseManager.s(CourseManager.a, null, null, 3, null);
    }

    public String s0() {
        return "";
    }

    public void x0() {
        super.x0();
        Object object = (b)this.getMViewBinding();
        if (object != null) {
            object = ((b)object).d;
            int n8 = a0.a(12.0f);
            ((View)object).setPadding(0, 0, 0, n8);
            this.u0();
            int n9 = 1;
            n8 = 0;
            BaseListFragment.K0(this, null, n9, null);
        }
    }
}

