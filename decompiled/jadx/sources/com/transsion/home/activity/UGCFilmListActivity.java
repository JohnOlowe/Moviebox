package com.transsion.home.activity;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.therouter.TheRouter;
import com.transsion.baselib.report.g;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.home.R$id;
import com.transsion.home.fragment.film.UGCFilmListFragment;
import gl.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00148\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00148\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010!\u001a\u00020\u00148\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0016\u0010#\u001a\u00020\u00148\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001c¨\u0006$"}, d2 = {"Lcom/transsion/home/activity/UGCFilmListActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lgl/b;", "Lcom/transsion/baselib/report/g;", "<init>", "()V", "", "f0", "", "isTranslucent", "()Z", "isStatusDark", "e0", "()Lgl/b;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initView", "retryLoadData", "", "getPageName", "()Ljava/lang/String;", "", "a", "I", "tabId", "b", "Ljava/lang/String;", "filmType", "c", "filmListTitle", "d", "videoType", "e", "fromOptId", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCFilmListActivity extends BaseActivity<b> implements g {

    /* renamed from: a  reason: collision with root package name */
    public int f53360a;

    /* renamed from: b  reason: collision with root package name */
    public String f53361b = "";

    /* renamed from: c  reason: collision with root package name */
    public String f53362c = "";

    /* renamed from: d  reason: collision with root package name */
    public String f53363d = "";

    /* renamed from: e  reason: collision with root package name */
    public String f53364e = "";

    private final void f0() {
        getSupportFragmentManager().p().s(R$id.fragment_container, UGCFilmListFragment.a.b(UGCFilmListFragment.f54064p, String.valueOf(this.f53360a), this.f53361b, this.f53362c, false, this.f53363d, this.f53364e, 8, (Object) null)).i();
    }

    /* renamed from: e0 */
    public b getViewBinding() {
        b c11 = b.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageName() {
        return "/home/ugc_film_list";
    }

    public void initView(Bundle bundle) {
        f0();
    }

    public boolean isStatusDark() {
        return false;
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
        Fragment j02 = getSupportFragmentManager().j0(R$id.fragment_container);
        if (j02 != null && (j02 instanceof UGCFilmListFragment)) {
            ((UGCFilmListFragment) j02).retryLoadData();
        }
    }
}
