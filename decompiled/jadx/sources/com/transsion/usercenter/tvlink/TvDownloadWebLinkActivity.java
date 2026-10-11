package com.transsion.usercenter.tvlink;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.R$id;
import fw.n;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/transsion/usercenter/tvlink/TvDownloadWebLinkActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/n;", "<init>", "()V", "e0", "()Lfw/n;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "", "isStatusDark", "()Z", "isTranslucent", "", "a", "I", "initialTabIndex", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TvDownloadWebLinkActivity extends BaseActivity<n> {

    /* renamed from: a  reason: collision with root package name */
    public int f69596a;

    /* renamed from: e0 */
    public n getViewBinding() {
        n c11 = n.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void onBackPressed() {
        TvDownloadWebLinkFragment tvDownloadWebLinkFragment;
        Fragment j02 = getSupportFragmentManager().j0(R$id.fragmentContainer);
        if (j02 instanceof TvDownloadWebLinkFragment) {
            tvDownloadWebLinkFragment = (TvDownloadWebLinkFragment) j02;
        } else {
            tvDownloadWebLinkFragment = null;
        }
        if (tvDownloadWebLinkFragment == null || !tvDownloadWebLinkFragment.m0()) {
            super.onBackPressed();
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
        FragmentContainerView fragmentContainerView = ((n) getMViewBinding()).f73436b;
        Intrinsics.g(fragmentContainerView, "fragmentContainer");
        c.e(fragmentContainerView);
        if (bundle == null) {
            getSupportFragmentManager().p().s(R$id.fragmentContainer, TvDownloadWebLinkFragment.f69597f.a(this.f69596a)).i();
        }
    }
}
