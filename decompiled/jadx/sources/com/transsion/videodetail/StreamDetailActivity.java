package com.transsion.videodetail;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.transsion.baselib.report.l;
import com.transsion.moviedetail.R$id;
import com.transsion.videofloat.manager.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;
import ox.e;

@SourceDebugExtension
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/transsion/videodetail/StreamDetailActivity;", "Lcom/transsion/videodetail/BaseDetailActivity;", "Lcn/a;", "Lcom/transsion/videofloat/manager/c;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "s0", "retryLoadData", "J0", "()Lcn/a;", "", "getPageName", "()Ljava/lang/String;", "onResume", "onPause", "j", "", "isChangeStatusBar", "()Z", "isShowMemberPushViewTip", "", "u", "J", "tsEnter", "v", "a", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class StreamDetailActivity extends BaseDetailActivity<cn.a> implements c {

    /* renamed from: v  reason: collision with root package name */
    public static final a f69671v = new a((DefaultConstructorMarker) null);

    /* renamed from: u  reason: collision with root package name */
    public long f69672u;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* renamed from: J0 */
    public cn.a getViewBinding() {
        cn.a c11 = cn.a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageName() {
        return "subjectdetail";
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isShowMemberPushViewTip() {
        return true;
    }

    public void j() {
        StreamDetailFragment streamDetailFragment;
        Fragment G0 = G0();
        if (G0 instanceof StreamDetailFragment) {
            streamDetailFragment = (StreamDetailFragment) G0;
        } else {
            streamDetailFragment = null;
        }
        if (streamDetailFragment != null) {
            streamDetailFragment.Y1();
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        l.f1671a.x(3, this);
    }

    public void onPause() {
        StreamDetailFragment streamDetailFragment;
        super.onPause();
        if (isFinishing()) {
            Fragment G0 = G0();
            if (G0 instanceof StreamDetailFragment) {
                streamDetailFragment = (StreamDetailFragment) G0;
            } else {
                streamDetailFragment = null;
            }
            if (streamDetailFragment != null) {
                streamDetailFragment.Y1();
            }
            e.f76209a.b().i(this);
        }
    }

    public void onResume() {
        super.onResume();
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
        if (G0() == null) {
            H0(getSupportFragmentManager().k0("VideoDetailFragment"));
            if (G0() == null) {
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
                w p11 = supportFragmentManager.p();
                Intrinsics.g(p11, "beginTransaction()");
                StreamDetailFragment a11 = StreamDetailFragment.T.a();
                Bundle bundle = new Bundle();
                bundle.putString("id", this.f69655i);
                bundle.putString("ops", this.f69656j);
                bundle.putBoolean("auto_download", this.f69657k);
                bundle.putBoolean("auto_play", this.f69658l);
                bundle.putString("auto_play_resource_id", this.f69659m);
                bundle.putString("module_name", this.f69660n);
                bundle.putInt("yy_preload_id", this.f69661o);
                bundle.putInt("season", this.f69662p);
                bundle.putInt("episode", this.f69663q);
                bundle.putLong("ts_enter", this.f69672u);
                a11.setArguments(bundle);
                p11.t(R$id.container, a11, "VideoDetailFragment");
                H0(a11);
                p11.j();
            }
        }
    }
}
