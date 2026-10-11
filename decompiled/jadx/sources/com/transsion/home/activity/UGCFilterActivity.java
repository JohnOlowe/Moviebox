package com.transsion.home.activity;

import ak.x;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import bl.e;
import bl.f;
import com.blankj.utilcode.util.d;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.transsion.baselib.report.g;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.home.R$id;
import com.transsion.home.R$mipmap;
import com.transsion.home.R$string;
import com.transsion.home.fragment.filter.FilterFragment;
import com.transsion.home.fragment.filter.UGCFilterFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import th.a;
import yj.b;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00148\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010!\u001a\u00020\u00148\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0016\u0010#\u001a\u00020\u00148\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001c¨\u0006$"}, d2 = {"Lcom/transsion/home/activity/UGCFilterActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lth/a;", "Lcom/transsion/baselib/report/g;", "<init>", "()V", "", "h0", "", "isTranslucent", "()Z", "isStatusDark", "g0", "()Lth/a;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initView", "retryLoadData", "", "getPageName", "()Ljava/lang/String;", "", "a", "I", "tabId", "b", "Ljava/lang/String;", "tabCode", "c", "mFilterJson", "d", "videoType", "e", "fromOptId", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCFilterActivity extends BaseActivity<a> implements g {

    /* renamed from: a  reason: collision with root package name */
    public int f53365a;

    /* renamed from: b  reason: collision with root package name */
    public String f53366b = "";

    /* renamed from: c  reason: collision with root package name */
    public String f53367c;

    /* renamed from: d  reason: collision with root package name */
    public String f53368d = "";

    /* renamed from: e  reason: collision with root package name */
    public String f53369e = "";

    private final void h0() {
        Fragment fragment;
        if (ak.g.f50097a.b()) {
            fragment = UGCFilterFragment.E.a(this.f53365a, this.f53366b, this.f53368d, this.f53367c, this.f53369e);
        } else {
            fragment = FilterFragment.f54083z.a(this.f53365a, this.f53366b, this.f53367c);
        }
        getSupportFragmentManager().p().s(R$id.container, fragment).k();
    }

    /* access modifiers changed from: private */
    public static final void i0(UGCFilterActivity uGCFilterActivity, View view) {
        b bVar = (b) yj.a.f64358a.a(b.class);
        if (bVar != null) {
            bVar.d("", uGCFilterActivity);
        }
    }

    /* access modifiers changed from: private */
    public static final void j0(UGCFilterActivity uGCFilterActivity, View view) {
        uGCFilterActivity.finish();
    }

    /* renamed from: g0 */
    public a getViewBinding() {
        a c11 = a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageName() {
        return "/home/ugc_filter";
    }

    public void initView(Bundle bundle) {
        TitleLayout titleLayout = ((a) getMViewBinding()).f35408c;
        titleLayout.setRightView(R$mipmap.ic_search_movie, (View.OnClickListener) new e(this));
        titleLayout.setLeftOnclick(new f(this));
        String string = getString(R$string.filter);
        Intrinsics.g(string, "getString(...)");
        titleLayout.setTitleText(string);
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

    public void retryLoadData() {
    }
}
