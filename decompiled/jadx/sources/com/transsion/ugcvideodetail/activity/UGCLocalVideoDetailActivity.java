package com.transsion.ugcvideodetail.activity;

import android.os.Bundle;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.report.l;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsion.ugcvideodetail.fragment.UGCLocalVideoDetailFragment;
import com.transsion.videofloat.manager.c;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;
import ox.e;
import qv.a;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u0014J\u000f\u0010\u001d\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ\u000f\u0010\u001e\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001e\u0010\u001aJ\u000f\u0010\u001f\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001f\u0010\u001aJ\u000f\u0010 \u001a\u00020\u0018H\u0016¢\u0006\u0004\b \u0010\u001aJ\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\u0005R\u0018\u0010*\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b,\u0010)R\u0018\u0010/\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b.\u0010)R\u0018\u00101\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b0\u0010)R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/transsion/ugcvideodetail/activity/UGCLocalVideoDetailActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lqv/a;", "Lcom/transsion/videofloat/manager/c;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "category", "G0", "(Ljava/lang/String;)V", "F0", "()Lqv/a;", "t0", "retryLoadData", "getPageName", "()Ljava/lang/String;", "onPause", "onDestroy", "j", "", "isMusicFloatingAttach", "()Z", "isChangeStatusBar", "i0", "r0", "q0", "isTranslucent", "isStatusDark", "", "statusColor", "()I", "o0", "p0", "n0", "s0", "i", "Ljava/lang/String;", "videoId", "resourceId", "k", "type", "l", "previousPageVideoId", "m", "previousPageTrackId", "Landroidx/fragment/app/Fragment;", "n", "Landroidx/fragment/app/Fragment;", "mFragment", "o", "Z", "hasHandledActivityLimit", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCLocalVideoDetailActivity extends BaseNewActivity<a> implements c {

    /* renamed from: i  reason: collision with root package name */
    public String f68109i;

    /* renamed from: j  reason: collision with root package name */
    public String f68110j;

    /* renamed from: k  reason: collision with root package name */
    public String f68111k;

    /* renamed from: l  reason: collision with root package name */
    public String f68112l;

    /* renamed from: m  reason: collision with root package name */
    public String f68113m;

    /* renamed from: n  reason: collision with root package name */
    private Fragment f68114n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f68115o;

    /* renamed from: F0 */
    public a getViewBinding() {
        a c11 = a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void G0(String str) {
        int i11;
        if (!this.f68115o) {
            if (Intrinsics.c(str, UGCVideoType.MUSIC.getValue())) {
                i11 = 1;
            } else {
                i11 = 3;
            }
            l.f1671a.x(i11, this);
            this.f68115o = true;
        }
    }

    public String getPageName() {
        return "/ugc_video/local_detail";
    }

    public String i0() {
        return "";
    }

    public boolean isChangeStatusBar() {
        return false;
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

    public void j() {
        UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment;
        Fragment fragment = this.f68114n;
        if (fragment instanceof UGCLocalVideoDetailFragment) {
            if (fragment instanceof UGCLocalVideoDetailFragment) {
                uGCLocalVideoDetailFragment = (UGCLocalVideoDetailFragment) fragment;
            } else {
                uGCLocalVideoDetailFragment = null;
            }
            if (uGCLocalVideoDetailFragment != null) {
                uGCLocalVideoDetailFragment.L0();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        j();
        e.f76209a.b().i(this);
    }

    public void onPause() {
        UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment;
        super.onPause();
        if (isFinishing()) {
            Fragment fragment = this.f68114n;
            if (fragment instanceof UGCLocalVideoDetailFragment) {
                if (fragment instanceof UGCLocalVideoDetailFragment) {
                    uGCLocalVideoDetailFragment = (UGCLocalVideoDetailFragment) fragment;
                } else {
                    uGCLocalVideoDetailFragment = null;
                }
                if (uGCLocalVideoDetailFragment != null) {
                    uGCLocalVideoDetailFragment.L0();
                }
            }
        }
    }

    public boolean q0() {
        return false;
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

    public int statusColor() {
        return R$color.black;
    }

    public void t0() {
        if (this.f68114n == null) {
            Fragment k02 = getSupportFragmentManager().k0("VideoDetailFragment");
            this.f68114n = k02;
            if (k02 == null) {
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
                w p11 = supportFragmentManager.p();
                Intrinsics.g(p11, "beginTransaction()");
                UGCLocalVideoDetailFragment a11 = UGCLocalVideoDetailFragment.f68244u.a();
                a11.setArguments(d.b(TuplesKt.a("id", this.f68109i), TuplesKt.a("resource_id", this.f68110j), TuplesKt.a("ugcCategory", this.f68111k), TuplesKt.a("parent_video_id", this.f68112l), TuplesKt.a("parent_track_id", this.f68113m)));
                p11.t(R$id.container, a11, "VideoDetailFragment");
                this.f68114n = a11;
                p11.j();
            }
        }
    }

    public void n0() {
    }

    public void o0() {
    }

    public void p0() {
    }

    public void s0() {
    }
}
