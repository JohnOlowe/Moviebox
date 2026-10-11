package com.transsion.home.activity;

import ak.x;
import android.os.Bundle;
import android.view.View;
import com.blankj.utilcode.util.d;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.transsion.baselib.report.g;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.home.R$id;
import com.transsion.home.R$mipmap;
import com.transsion.home.R$string;
import com.transsion.home.fragment.filter.FilterFragment;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import th.a;
import yj.b;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001c8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00168\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010&\u001a\u00020\u00168\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b%\u0010!¨\u0006'"}, d2 = {"Lcom/transsion/home/activity/FilterActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lth/a;", "Lcom/transsion/baselib/report/g;", "<init>", "()V", "", "h0", "l0", "k0", "", "isTranslucent", "()Z", "isStatusDark", "g0", "()Lth/a;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initView", "retryLoadData", "", "getPageName", "()Ljava/lang/String;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "", "a", "I", "tabId", "b", "Ljava/lang/String;", "tabCode", "c", "mFilterJson", "d", "videoType", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class FilterActivity extends BaseActivity<a> implements g {

    /* renamed from: a  reason: collision with root package name */
    public int f53338a;

    /* renamed from: b  reason: collision with root package name */
    public String f53339b = "";

    /* renamed from: c  reason: collision with root package name */
    public String f53340c;

    /* renamed from: d  reason: collision with root package name */
    public String f53341d = "";

    private final void h0() {
        getSupportFragmentManager().p().s(R$id.container, FilterFragment.f54083z.a(this.f53338a, this.f53339b, this.f53340c)).k();
    }

    /* access modifiers changed from: private */
    public static final void i0(FilterActivity filterActivity, View view) {
        b bVar = (b) yj.a.f64358a.a(b.class);
        if (bVar != null) {
            bVar.d("", filterActivity);
        }
    }

    /* access modifiers changed from: private */
    public static final void j0(FilterActivity filterActivity, View view) {
        filterActivity.l0();
        filterActivity.finish();
    }

    private final void k0() {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "back_browse");
        hashMap.put("tabId", String.valueOf(this.f53338a));
        com.transsion.baselib.helper.a.f52514a.e(getPageName(), hashMap);
    }

    private final void l0() {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "back_click");
        hashMap.put("tabId", String.valueOf(this.f53338a));
        com.transsion.baselib.helper.a.f52514a.f(getPageName(), hashMap);
    }

    /* renamed from: g0 */
    public a getViewBinding() {
        a c11 = a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageName() {
        return "home_filter_page";
    }

    public void initView(Bundle bundle) {
        TitleLayout titleLayout = ((a) getMViewBinding()).f35408c;
        titleLayout.setRightView(R$mipmap.ic_search_movie, (View.OnClickListener) new bl.a(this));
        titleLayout.setLeftOnclick(new bl.b(this));
        k0();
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

    public hj.b newLogViewConfig() {
        hj.b bVar = new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
        bVar.l(true);
        return bVar;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void retryLoadData() {
    }
}
