package com.transsion.edcation.list;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.v;
import bg.c;
import bk.b;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.edcation.CourseManager;
import com.transsion.edcation.R$string;
import com.transsion.edcation.bean.CourseBean;
import com.transsion.home.p000enum.BottomTabType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u000f\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/transsion/edcation/list/MyCourseListFragment;", "Lcom/transsion/baseui/fragment/BaseListFragment;", "Lcom/transsion/edcation/bean/CourseBean;", "<init>", "()V", "", "isShowPageStateLayoutTitle", "()Z", "", "s0", "()Ljava/lang/String;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "m0", "()Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "initViewData", "G0", "loadMore", "lazyLoadData", "initViewModel", "x0", "getPageStateLayoutTitle", "retryLoadData", "Landroid/view/View;", "q0", "()Landroid/view/View;", "b", "Ljava/lang/String;", "mPageNum", "Education_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MyCourseListFragment extends BaseListFragment<CourseBean> {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f53281b;

    /* access modifiers changed from: private */
    public static final Unit Q0(MyCourseListFragment myCourseListFragment) {
        Navigator.x(TheRouter.c("/main/tab").K("bottomTab", BottomTabType.TAB_CODE_HOME).K("topTab", "Education"), myCourseListFragment.requireContext(), (c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    public void G0() {
        I0(true);
        this.f53281b = "1";
        lazyLoadData();
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        super.initViewData();
        showLoadingView();
    }

    public void initViewModel() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new MyCourseListFragment$initViewModel$1(this, (Continuation<? super MyCourseListFragment$initViewModel$1>) null), 3, (Object) null);
        t1 unused2 = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new MyCourseListFragment$initViewModel$2(this, (Continuation<? super MyCourseListFragment$initViewModel$2>) null), 3, (Object) null);
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void lazyLoadData() {
        CourseManager courseManager = CourseManager.f53240a;
        String str = this.f53281b;
        if (str == null) {
            str = "1";
        }
        CourseManager.s(courseManager, str, (String) null, 2, (Object) null);
    }

    public void loadMore() {
        lazyLoadData();
    }

    public BaseQuickAdapter m0() {
        return new CourseListAdapter(0, 1, (DefaultConstructorMarker) null);
    }

    public View q0() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        StateView stateView = new StateView(requireContext);
        String string = getString(R$string.course_list_empy);
        Intrinsics.g(string, "getString(...)");
        stateView.showData(4, 1, false, "", string);
        String string2 = getString(R$string.course_explore_now);
        Intrinsics.g(string2, "getString(...)");
        stateView.setReTryTxt(string2);
        stateView.retry(new e(this));
        return stateView;
    }

    public void retryLoadData() {
        CourseManager.s(CourseManager.f53240a, (String) null, (String) null, 3, (Object) null);
    }

    public String s0() {
        return "";
    }

    public void x0() {
        super.x0();
        b bVar = (b) getMViewBinding();
        if (bVar != null) {
            bVar.f50317d.setPadding(0, 0, 0, a0.a(12.0f));
            u0();
            BaseListFragment.K0(this, (View) null, 1, (Object) null);
        }
    }
}
