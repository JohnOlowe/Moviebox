package com.transsion.shorttv._channel.ui.activity;

import android.app.Activity;
import android.os.Bundle;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv._channel.ShortTvCategoryFragment;
import com.transsion.shorttv.base.activity.BaseActivity;
import ds.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ms.m;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/transsion/shorttv/_channel/ui/activity/ShortTvCategoryActivity;", "Lcom/transsion/shorttv/base/activity/BaseActivity;", "Lms/m;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "a0", "()Lms/m;", "initView", "", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "isExpand", "Z", "(Z)V", "", "g", "Ljava/lang/String;", "categoryType", "h", "showType", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvCategoryActivity extends BaseActivity<m> {

    /* renamed from: g  reason: collision with root package name */
    public String f64792g;

    /* renamed from: h  reason: collision with root package name */
    public String f64793h = "1";

    public final void Z(boolean z10) {
        ImmersionBar with = ImmersionBar.with((Activity) this);
        boolean z11 = false;
        if (z10 && !g.f72918a.a()) {
            z11 = true;
        }
        with.statusBarDarkFont(z11).init();
    }

    /* renamed from: a0 */
    public m getViewBinding() {
        m c11 = m.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(Bundle bundle) {
        if (bundle == null) {
            getSupportFragmentManager().p().s(R$id.container, ShortTvCategoryFragment.f64780p.a(this.f64792g, this.f64793h)).k();
        }
    }

    public boolean isChangeStatusBar() {
        return false;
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
}
