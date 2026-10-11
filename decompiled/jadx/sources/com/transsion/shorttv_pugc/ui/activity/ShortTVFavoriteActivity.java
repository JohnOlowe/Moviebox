package com.transsion.shorttv_pugc.ui.activity;

import android.widget.FrameLayout;
import androidx.activity.u;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv_pugc.base.activity.BaseNewActivity;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVFavoriteFragment;
import ct.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import ms.l;

@Metadata(d1 = {"\u0000/\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\b\u0005*\u0001\u0015\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/activity/ShortTVFavoriteActivity;", "Lcom/transsion/shorttv_pugc/base/activity/BaseNewActivity;", "Lms/l;", "<init>", "()V", "o0", "()Lms/l;", "", "Y", "()Ljava/lang/String;", "", "e0", "j0", "", "isTranslucent", "()Z", "isStatusDark", "f0", "d0", "i0", "retryLoadData", "com/transsion/shorttv_pugc/ui/activity/ShortTVFavoriteActivity$a", "j", "Lcom/transsion/shorttv_pugc/ui/activity/ShortTVFavoriteActivity$a;", "onBackPress", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTVFavoriteActivity extends BaseNewActivity<l> {

    /* renamed from: j  reason: collision with root package name */
    private final a f66197j = new a(this);

    /* compiled from: source */
    public static final class a extends u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVFavoriteActivity f66198a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(ShortTVFavoriteActivity shortTVFavoriteActivity) {
            super(true);
            this.f66198a = shortTVFavoriteActivity;
        }

        public void handleOnBackPressed() {
            a.C0299a.g(lg.a.f27369a, "ShortTVFavoriteActivity --> onBackPress --> handleOnBackPressed() --> setResult(RESULT_OK)", false, 2, (Object) null);
            this.f66198a.finish();
        }
    }

    public String Y() {
        return "";
    }

    public void e0() {
        FrameLayout b11 = ((l) getMViewBinding()).getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        b.a(b11);
        l0();
    }

    public void f0() {
        getOnBackPressedDispatcher().i(this, this.f66197j);
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void j0() {
        super.j0();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        w p11 = supportFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        p11.t(R$id.flContent, ShortTVFavoriteFragment.f66357s.a(), "ShortTVFavoriteFragment");
        p11.j();
    }

    /* renamed from: o0 */
    public l getViewBinding() {
        l c11 = l.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void d0() {
    }

    public void i0() {
    }

    public void retryLoadData() {
    }
}
