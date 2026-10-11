package com.transsion.edcation.list;

import ak.x;
import android.os.Bundle;
import android.view.View;
import bg.c;
import com.blankj.utilcode.util.d;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$id;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.edcation.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import th.a;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/transsion/edcation/list/MyCourseListActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lth/a;", "<init>", "()V", "", "h0", "g0", "()Lth/a;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initView", "", "isTranslucent", "()Z", "isStatusDark", "", "getPageName", "()Ljava/lang/String;", "Education_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MyCourseListActivity extends BaseActivity<a> {
    private final void h0() {
        getSupportFragmentManager().p().s(R$id.container, new MyCourseListFragment()).k();
    }

    /* access modifiers changed from: private */
    public static final void i0(MyCourseListActivity myCourseListActivity, View view) {
        Navigator.x(TheRouter.c("/edu/history"), myCourseListActivity, (c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void j0(MyCourseListActivity myCourseListActivity, View view) {
        myCourseListActivity.finish();
    }

    /* renamed from: g0 */
    public a getViewBinding() {
        a c11 = a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageName() {
        return "MyCourse List";
    }

    public void initView(Bundle bundle) {
        TitleLayout titleLayout = ((a) getMViewBinding()).f35408c;
        titleLayout.setRightView(R$drawable.ic_history, (View.OnClickListener) new c(this));
        titleLayout.setLeftOnclick(new d(this));
        titleLayout.setTitleText(R$string.course_list);
        titleLayout.setPadding(0, d.c(), 0, 0);
        h0();
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }
}
