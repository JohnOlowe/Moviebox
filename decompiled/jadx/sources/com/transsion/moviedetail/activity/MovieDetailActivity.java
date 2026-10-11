package com.transsion.moviedetail.activity;

import android.os.Bundle;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.report.l;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.fragment.MovieDetailFragment;
import com.transsion.videofloat.manager.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;
import ox.e;

@SourceDebugExtension
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001BB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u0010J\u000f\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u0010J\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\rJ\u000f\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\u0010J\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010\u0010R\u0018\u0010'\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b#\u0010&R\u0016\u0010+\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b.\u0010&R\u0018\u00101\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b0\u0010&R\u0016\u00104\u001a\u00020\u001d8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u001d8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u00108\u001a\u00020\u001d8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b7\u00103R\u0016\u0010<\u001a\u0002098\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006C"}, d2 = {"Lcom/transsion/moviedetail/activity/MovieDetailActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lcn/a;", "Lcom/transsion/videofloat/manager/c;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "i0", "()Ljava/lang/String;", "", "r0", "()Z", "q0", "isMonitorNetworkState", "o0", "p0", "n0", "s0", "retryLoadData", "G0", "()Lcn/a;", "isTranslucent", "isStatusDark", "isChangeStatusBar", "", "statusColor", "()I", "getPageName", "isMusicFloatingAttach", "onPause", "j", "isShowMemberPushViewTip", "i", "Ljava/lang/String;", "id", "ops", "k", "Z", "autoDownload", "l", "autoPlay", "m", "autoPlayResourceId", "n", "moduleName", "o", "I", "preloadId", "p", "curSeason", "q", "subjectYpe", "", "r", "J", "tsEnter", "Landroidx/fragment/app/Fragment;", "s", "Landroidx/fragment/app/Fragment;", "mFragment", "t", "a", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MovieDetailActivity extends BaseNewActivity<cn.a> implements c {

    /* renamed from: t  reason: collision with root package name */
    public static final a f55825t = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    public String f55826i;

    /* renamed from: j  reason: collision with root package name */
    public String f55827j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f55828k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f55829l;

    /* renamed from: m  reason: collision with root package name */
    public String f55830m;

    /* renamed from: n  reason: collision with root package name */
    public String f55831n;

    /* renamed from: o  reason: collision with root package name */
    public int f55832o;

    /* renamed from: p  reason: collision with root package name */
    public int f55833p = 1;

    /* renamed from: q  reason: collision with root package name */
    public int f55834q = -1;

    /* renamed from: r  reason: collision with root package name */
    public long f55835r;

    /* renamed from: s  reason: collision with root package name */
    private Fragment f55836s;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(String str) {
            Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
            Log.w("zxb_log_movie_detail", str);
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void H0() {
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.x(0.0f);
        }
    }

    /* renamed from: G0 */
    public cn.a getViewBinding() {
        cn.a c11 = cn.a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageName() {
        return "subjectdetail";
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

    public boolean isShowMemberPushViewTip() {
        return true;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void j() {
        MovieDetailFragment movieDetailFragment;
        Fragment fragment = this.f55836s;
        if (fragment instanceof MovieDetailFragment) {
            if (fragment instanceof MovieDetailFragment) {
                movieDetailFragment = (MovieDetailFragment) fragment;
            } else {
                movieDetailFragment = null;
            }
            if (movieDetailFragment != null) {
                movieDetailFragment.C1();
            }
        }
    }

    public void o0() {
        v0();
        ((cn.a) getMViewBinding()).getRoot().post(new an.a());
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
        l.f1671a.x(3, this);
    }

    public void onPause() {
        MovieDetailFragment movieDetailFragment;
        super.onPause();
        if (isFinishing()) {
            Fragment fragment = this.f55836s;
            if (fragment instanceof MovieDetailFragment) {
                movieDetailFragment = (MovieDetailFragment) fragment;
            } else {
                movieDetailFragment = null;
            }
            if (movieDetailFragment != null) {
                movieDetailFragment.C1();
            }
            e.f76209a.b().i(this);
        }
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
        if (this.f55836s == null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
            w p11 = supportFragmentManager.p();
            Intrinsics.g(p11, "beginTransaction()");
            MovieDetailFragment a11 = MovieDetailFragment.M.a();
            Bundle bundle = new Bundle();
            bundle.putString("id", this.f55826i);
            bundle.putString("ops", this.f55827j);
            bundle.putBoolean("auto_download", this.f55828k);
            bundle.putBoolean("auto_play", this.f55829l);
            bundle.putString("auto_play_resource_id", this.f55830m);
            bundle.putString("module_name", this.f55831n);
            bundle.putInt("season", this.f55833p);
            bundle.putInt("subject_type", this.f55834q);
            bundle.putInt("yy_preload_id", this.f55832o);
            bundle.putLong("ts_enter", this.f55835r);
            a11.setArguments(bundle);
            p11.s(R$id.container, a11);
            this.f55836s = a11;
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
