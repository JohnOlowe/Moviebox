package com.transsion.home.tv;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.cloud.tmc.integration.params.TmcStartParams;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.home.R$id;
import com.transsion.home.tv.fragment.TvLiveDetailFragment;
import gl.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;

@SourceDebugExtension
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u000fJ\u000f\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u000fJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\fJ\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u000fJ\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0004R\u0018\u0010$\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/transsion/home/tv/TvLiveDetailActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lgl/f;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "i0", "()Ljava/lang/String;", "", "r0", "()Z", "q0", "isMonitorNetworkState", "o0", "p0", "n0", "s0", "retryLoadData", "F0", "()Lgl/f;", "isTranslucent", "isStatusDark", "isChangeStatusBar", "", "statusColor", "()I", "getPageName", "isMusicFloatingAttach", "onPause", "i", "Ljava/lang/String;", "channelId", "j", "countryCode", "Landroidx/fragment/app/Fragment;", "k", "Landroidx/fragment/app/Fragment;", "mFragment", "l", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TvLiveDetailActivity extends BaseNewActivity<f> {

    /* renamed from: l  reason: collision with root package name */
    public static final a f54669l = new a((DefaultConstructorMarker) null);

    /* renamed from: m  reason: collision with root package name */
    public static final int f54670m = 8;

    /* renamed from: i  reason: collision with root package name */
    public String f54671i;

    /* renamed from: j  reason: collision with root package name */
    public String f54672j;

    /* renamed from: k  reason: collision with root package name */
    private Fragment f54673k;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* renamed from: F0 */
    public f getViewBinding() {
        f c11 = f.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageName() {
        return "tv_channel_detail";
    }

    public String i0() {
        return "";
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public boolean isMusicFloatingAttach() {
        return false;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void o0() {
        v0();
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void onPause() {
        super.onPause();
        isFinishing();
    }

    public boolean q0() {
        return true;
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
        z0();
        if (m.f34545a.e()) {
            x0();
            s0();
            return;
        }
        B0();
    }

    public void s0() {
        if (this.f54673k == null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
            w p11 = supportFragmentManager.p();
            Intrinsics.g(p11, "beginTransaction()");
            TvLiveDetailFragment a11 = TvLiveDetailFragment.f54708w.a();
            Bundle bundle = new Bundle();
            bundle.putString(TmcStartParams.KEY_CHANNEL_ID, this.f54671i);
            bundle.putString("countryCode", this.f54672j);
            a11.setArguments(bundle);
            p11.s(R$id.container, a11);
            this.f54673k = a11;
            p11.j();
        }
    }

    public int statusColor() {
        return R$color.black;
    }

    public void n0() {
    }

    public void p0() {
    }
}
