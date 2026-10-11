/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat$Type;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.t;
import androidx.lifecycle.v;
import androidx.viewpager2.widget.ViewPager2;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.y;
import com.tencent.mmkv.MMKV;
import com.tn.lib.view.SecondariesSeekBar;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.toast.core.h;
import com.transsion.ad.scene.a;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.enum.ScaleMode;
import com.transsion.player.orplayer.g;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.layer.local.LocalBackAdHelper;
import com.transsion.postdetail.layer.local.LocalUiType;
import com.transsion.postdetail.layer.local.LocalVideoMiddleLayer$a;
import com.transsion.postdetail.layer.local.LocalVideoMiddleLayer$b;
import com.transsion.postdetail.layer.local.LocalVideoMiddleLayer$bindMovieDetail$1;
import com.transsion.postdetail.layer.local.a0;
import com.transsion.postdetail.layer.local.a1;
import com.transsion.postdetail.layer.local.b1;
import com.transsion.postdetail.layer.local.c1;
import com.transsion.postdetail.layer.local.d1;
import com.transsion.postdetail.layer.local.e1;
import com.transsion.postdetail.layer.local.i0;
import com.transsion.postdetail.layer.local.w0;
import com.transsion.postdetail.layer.local.x0;
import com.transsion.postdetail.layer.local.y0;
import com.transsion.postdetail.layer.local.z0;
import com.transsion.postdetail.ui.fragment.LocalVideoMiddleSeriesListFragment;
import com.transsion.postdetail.ui.view.LocalVideoMiddleHeaderView;
import com.transsion.postdetail.viewmodel.LocalVideoDetailViewModel;
import com.transsion.publish.view.PublishStateView;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView;
import com.transsnet.downloader.manager.DownloadEsHelper;
import ii.b;
import jg.c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import nh.m;
import so.b0;
import tn.e;

public final class LocalVideoMiddleLayer
extends a0 {
    public static final LocalVideoMiddleLayer$a k0;
    private final Fragment b0;
    private b0 c0;
    private w0 d0;
    private long e0;
    private LocalVideoMiddleSeriesListFragment f0;
    private e g0;
    private boolean h0;
    private boolean i0;
    private LocalBackAdHelper j0;

    static {
        LocalVideoMiddleLayer$a localVideoMiddleLayer$a;
        k0 = localVideoMiddleLayer$a = new LocalVideoMiddleLayer$a(null);
    }

    public LocalVideoMiddleLayer(Fragment fragment) {
        Intrinsics.h(fragment, "fragment");
        super(fragment);
        this.b0 = fragment;
    }

    private final w0 A3() {
        Object object = this.d0;
        if (object == null && (object = this.c0) != null && (object = ((b0)object).U) != null && (object = ((ViewStub)object).inflate()) != null) {
            w0 w02;
            object = so.a0.a((View)object);
            String string2 = "bind(...)";
            Intrinsics.g(object, string2);
            this.d0 = w02 = new w0((so.a0)object);
        }
        return this.d0;
    }

    private final LocalBackAdHelper B3() {
        LocalBackAdHelper localBackAdHelper = this.j0;
        if (localBackAdHelper == null) {
            LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this.b0);
            b1 b12 = new b1(this);
            c1 c12 = new c1(this);
            int n8 = 16;
            String string2 = "LocalVideoBackInterstitialV2Scene";
            this.j0 = localBackAdHelper = new LocalBackAdHelper(string2, lifecycleCoroutineScope, b12, c12, false, n8, null);
        }
        return localBackAdHelper;
    }

    private static final Activity C3(LocalVideoMiddleLayer object) {
        boolean bl;
        object = ((LocalVideoMiddleLayer)object).b0.getActivity();
        if (object == null || (bl = ((Activity)object).isDestroyed()) || (bl = ((Activity)object).isFinishing())) {
            object = null;
        }
        return object;
    }

    private static final Unit D3(LocalVideoMiddleLayer localVideoMiddleLayer) {
        Object object = localVideoMiddleLayer.c0;
        if (object != null && (object = ((b0)object).b()) != null) {
            d1 d12 = new d1(localVideoMiddleLayer);
            long l8 = 200L;
            ((View)object).postDelayed(d12, l8);
        }
        return Unit.a;
    }

    private static final void E3(LocalVideoMiddleLayer localVideoMiddleLayer) {
        LocalVideoMiddleLayer.J3(localVideoMiddleLayer, false, 1, null);
    }

    private final void F3() {
        Object object = this.c0;
        if (object != null && (object = ((b0)object).y) != null) {
            x0 x02 = new x0(this);
            ((View)object).setOnClickListener(x02);
        }
    }

    private static final void G3(LocalVideoMiddleLayer object, View object2) {
        boolean bl = ((View)object2).isSelected();
        if (bl) {
            bl = false;
            Object var3_3 = null;
            ((View)object2).setSelected(false);
            ((LocalVideoMiddleLayer)object).M3(false);
            object2 = ((a0)object).S0();
            if (object2 != null) {
                object = ((a0)object).T0();
                object.G((DownloadBean)object2);
            }
        } else {
            m m8 = m.a;
            bl = m8.e();
            if (!bl) {
                object = h.a;
                int n8 = com.transsion.baseui.R$string.base_network_fail;
                ((h)object).k(n8);
                return;
            }
            bl = true;
            ((View)object2).setSelected(bl);
            super.M3(bl);
            object2 = ((a0)object).S0();
            if (object2 != null) {
                object = ((a0)object).T0();
                object.k((DownloadBean)object2);
            }
        }
    }

    private final void H3() {
        Object object = this.b0.getChildFragmentManager();
        String string2 = "LocalVideoMiddleSeriesList";
        boolean bl = (object = ((FragmentManager)object).k0(string2)) instanceof LocalVideoMiddleSeriesListFragment;
        if (bl) {
            object = (LocalVideoMiddleSeriesListFragment)object;
            bl = true;
            ((LocalVideoMiddleSeriesListFragment)object).n0(bl);
        }
    }

    private final void I3(boolean bl) {
        Object object = Result.Companion;
        object = this.b0;
        object = ((Fragment)object).getLifecycle();
        Object object2 = new LocalVideoMiddleLayer$b(this);
        ((Lifecycle)object).a((t)object2);
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            Object object3 = ResultKt.a(throwable);
            Result.constructor-impl(object3);
        }
        if (bl) {
            Object object4 = FloatActionType.BACK;
            bl = this.e((FloatActionType)((Object)object4));
            if (!bl && (object4 = this.b0.getActivity()) != null) {
                ((Activity)object4).finish();
            }
        } else {
            Object object5 = this.c0;
            if (object5 != null && (object5 = ((b0)object5).v) != null) {
                ((LocalVideoMiddleHeaderView)object5).destroy();
            }
        }
    }

    static /* synthetic */ void J3(LocalVideoMiddleLayer localVideoMiddleLayer, boolean bl, int n8, Object object) {
        int n9;
        int n10 = 1;
        if ((var2_3 &= n10) != 0) {
            n9 = n10;
        }
        localVideoMiddleLayer.I3(n9 != 0);
    }

    private final void K3() {
        LocalBackAdHelper localBackAdHelper = this.B3();
        Object object = this.S0();
        object = object != null ? ((DownloadBean)object).getGenre() : null;
        localBackAdHelper.q((String)object);
    }

    private final void L3(DownloadBean object) {
        if (object == null) {
            return;
        }
        Object object2 = DownloadEsHelper.m.a();
        String string2 = ((DownloadBean)object).getResourceId();
        if (string2 == null) {
            string2 = ((DownloadBean)object).getUrl();
        }
        if ((object2 = ((DownloadEsHelper)object2).q(string2)) != null) {
            object = object2;
        }
        this.r2((DownloadBean)object, true);
    }

    private final void M3(boolean bl) {
        if (bl) {
            int n8;
            Object object;
            Object object2 = this.c0;
            if (object2 != null && (object2 = ((b0)object2).z) != null) {
                object = this.b0;
                n8 = R$string.download_playing_downloading_tips;
                object = ((Fragment)object).getString(n8);
                ((TextView)object2).setText((CharSequence)object);
            }
            if ((object2 = this.c0) != null && (object2 = ((b0)object2).y) != null) {
                object = this.b0;
                n8 = R$string.download_playing_pause;
                object = ((Fragment)object).getString(n8);
                ((TextView)object2).setText((CharSequence)object);
            }
        } else {
            int n9;
            Object object;
            Object object3 = this.c0;
            if (object3 != null && (object3 = ((b0)object3).z) != null) {
                object = this.b0;
                n9 = R$string.download_playing_pause_tips;
                object = ((Fragment)object).getString(n9);
                ((TextView)object3).setText((CharSequence)object);
            }
            if ((object3 = this.c0) != null && (object3 = ((b0)object3).y) != null) {
                object = this.b0;
                n9 = R$string.download_playing_resume;
                object = ((Fragment)object).getString(n9);
                ((TextView)object3).setText((CharSequence)object);
            }
        }
    }

    private final void N3() {
        PublishStateView publishStateView;
        Object object;
        Object object2 = this.S0();
        if (object2 != null && (object = this.c0) != null && (publishStateView = ((b0)object).m) != null) {
            object = ((DownloadBean)object2).getGroupId();
            String string2 = "";
            Object object3 = object == null ? string2 : object;
            object = ((DownloadBean)object2).getCover();
            Object object4 = object == null ? string2 : object;
            object2 = ((DownloadBean)object2).getName();
            Object object5 = object2 == null ? string2 : object2;
            int n8 = 30;
            int n9 = 4;
            boolean bl = true;
            PublishStateView.publishSource$default(publishStateView, n9, null, null, null, null, (String)object3, (String)object5, (String)object4, bl, n8, null);
        }
    }

    private final void O3(String object) {
        int n8;
        object = a.a;
        Object object2 = "LocalVideoBackInterstitialV2Scene";
        int n9 = ((a)object).k((String)object2);
        MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
        String string2 = "show_LocalVideoBackInterstitialV2Scene_timestamp";
        long l8 = mMKV.getLong(string2, 0L);
        long l9 = System.currentTimeMillis() - l8;
        long l10 = l9 - (l8 = (long)(n9 * (n8 = 60000)));
        n9 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n9 < 0) {
            object = b.a;
            n8 = 2;
            string2 = null;
            b.d((b)object, (String)object2, false, n8, null);
            object = this.c0;
            if (object != null && (object = ((b0)object).b()) != null) {
                object2 = new a1(this);
                l8 = 200L;
                ((View)object).postDelayed((Runnable)object2, l8);
            }
            return;
        }
        this.R3();
    }

    private static final void P3(LocalVideoMiddleLayer localVideoMiddleLayer) {
        LocalVideoMiddleLayer.J3(localVideoMiddleLayer, false, 1, null);
    }

    private final void Q3(boolean n8) {
        Object object = this.c0;
        if (object != null && (object = ((b0)object).d) != null) {
            n8 = n8 != 0 ? 0 : 8;
            ((View)object).setVisibility(n8);
        }
    }

    private final void R3() {
        LocalBackAdHelper localBackAdHelper = this.B3();
        Object object = this.S0();
        object = object != null ? ((DownloadBean)object).getGenre() : null;
        localBackAdHelper.r((String)object);
    }

    private final void S3() {
        LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment = LocalVideoMiddleSeriesListFragment.i.a();
        Object object = this.S0();
        String string2 = this.e1();
        localVideoMiddleSeriesListFragment.r0((DownloadBean)object, string2);
        object = new e1(this);
        localVideoMiddleSeriesListFragment.s0((Function2)object);
        object = this.b0;
        int n8 = R$id.fl_series_list_container;
        localVideoMiddleSeriesListFragment.t0((Fragment)object, n8);
        this.f0 = localVideoMiddleSeriesListFragment;
    }

    private static final Unit T3(LocalVideoMiddleLayer localVideoMiddleLayer, DownloadBean downloadBean, int n8) {
        Intrinsics.h(downloadBean, "bean");
        localVideoMiddleLayer.L3(downloadBean);
        return Unit.a;
    }

    private static final Unit U3(LocalVideoMiddleLayer localVideoMiddleLayer, DownloadBean downloadBean) {
        localVideoMiddleLayer.L3(downloadBean);
        return Unit.a;
    }

    private static final Unit V3(LocalVideoMiddleLayer localVideoMiddleLayer) {
        localVideoMiddleLayer.S3();
        return Unit.a;
    }

    public static /* synthetic */ Unit o3(LocalVideoMiddleLayer localVideoMiddleLayer) {
        return LocalVideoMiddleLayer.V3(localVideoMiddleLayer);
    }

    public static /* synthetic */ void p3(LocalVideoMiddleLayer localVideoMiddleLayer) {
        LocalVideoMiddleLayer.P3(localVideoMiddleLayer);
    }

    public static /* synthetic */ void q3(LocalVideoMiddleLayer localVideoMiddleLayer) {
        LocalVideoMiddleLayer.E3(localVideoMiddleLayer);
    }

    public static /* synthetic */ Unit r3(LocalVideoMiddleLayer localVideoMiddleLayer, DownloadBean downloadBean) {
        return LocalVideoMiddleLayer.U3(localVideoMiddleLayer, downloadBean);
    }

    public static /* synthetic */ Unit s3(LocalVideoMiddleLayer localVideoMiddleLayer, DownloadBean downloadBean, int n8) {
        return LocalVideoMiddleLayer.T3(localVideoMiddleLayer, downloadBean, n8);
    }

    public static /* synthetic */ Activity t3(LocalVideoMiddleLayer localVideoMiddleLayer) {
        return LocalVideoMiddleLayer.C3(localVideoMiddleLayer);
    }

    public static /* synthetic */ void u3(LocalVideoMiddleLayer localVideoMiddleLayer, View view) {
        LocalVideoMiddleLayer.G3(localVideoMiddleLayer, view);
    }

    public static /* synthetic */ Unit v3(LocalVideoMiddleLayer localVideoMiddleLayer) {
        return LocalVideoMiddleLayer.D3(localVideoMiddleLayer);
    }

    public static final /* synthetic */ LocalBackAdHelper w3(LocalVideoMiddleLayer localVideoMiddleLayer) {
        return localVideoMiddleLayer.j0;
    }

    public static final /* synthetic */ b0 x3(LocalVideoMiddleLayer localVideoMiddleLayer) {
        return localVideoMiddleLayer.c0;
    }

    private final void y3(boolean bl, boolean bl2) {
        long l8;
        w0 w02;
        if (bl2 && (w02 = this.A3()) != null) {
            w02.d(bl);
        }
        int n8 = 10000;
        if (bl) {
            long l10 = this.e0;
            l8 = n8;
            l10 += l8;
            l8 = this.n1();
            l8 = RangesKt.j(l10, l8);
        } else {
            long l9 = this.e0;
            l8 = n8;
            l9 -= l8;
            l8 = RangesKt.g(l9, 0L);
        }
        this.e0 = l8;
        g g9 = this.H();
        if (g9 != null) {
            g9.seekTo(l8);
        }
    }

    static /* synthetic */ void z3(LocalVideoMiddleLayer localVideoMiddleLayer, boolean bl, boolean bl2, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl2 = true;
        }
        localVideoMiddleLayer.y3(bl, bl2);
    }

    public View A0() {
        Object object = this.c0;
        object = object != null ? ((b0)object).L : null;
        return object;
    }

    protected void B0(Subject subject) {
        e e9;
        Object object;
        Object object2;
        Object object3;
        boolean bl;
        int n9;
        Object object4;
        Object object5;
        super.B0(subject);
        boolean bl2 = this.h0;
        if (bl2) {
            return;
        }
        this.h0 = bl2 = true;
        boolean bl3 = false;
        Object object6 = null;
        if (subject != null) {
            int n8;
            object5 = o0.a(kotlinx.coroutines.y0.b());
            object4 = new LocalVideoMiddleLayer$bindMovieDetail$1(this, subject, null);
            n9 = 3;
            bl = false;
            boolean n82 = false;
            object3 = null;
            object2 = null;
            i.d((n0)object5, null, null, (Function2)object4, n9, null);
            object = subject.getOps();
            if (object == null || (n8 = object.length()) == 0) {
                object = this.S0();
                if (object != null) {
                    object = ((DownloadBean)object).getOps();
                } else {
                    n8 = 0;
                    object = null;
                }
                subject.setOps((String)object);
            }
        }
        if (subject == null) {
            subject = xn.a.a(this.S0());
        }
        object = lg.a.a;
        object5 = this.m1();
        Intrinsics.g(object5, "<get-TAG>(...)");
        object3 = this.S0();
        if (object3 != null) {
            boolean bl4 = ((DownloadBean)object3).isInnerSubjectRes();
            object3 = bl4;
        } else {
            boolean bl5 = false;
            object3 = null;
        }
        object2 = new StringBuilder();
        object4 = "bindMovieDetail, isInnerVideo:";
        ((StringBuilder)object2).append((String)object4);
        ((StringBuilder)object2).append(object3);
        object3 = ((StringBuilder)object2).toString();
        int n10 = 4;
        n9 = 0;
        String string2 = null;
        object2 = null;
        a$a.f((a$a)object, (String)object5, (String)object3, false, n10, null);
        object5 = this.b0;
        object = this.c0;
        object2 = object != null ? (object3 = ((b0)object).r) : null;
        if (object != null) {
            object6 = ((b0)object).u;
        }
        object4 = object6;
        object6 = this.S0();
        bl3 = object6 != null ? ((DownloadBean)object6).isInnerSubjectRes() : bl2;
        boolean bl6 = bl3 ^ true;
        int n11 = 128;
        string2 = "local_video_detail";
        bl = true;
        object = e9;
        object3 = subject;
        this.g0 = e9 = new e((Fragment)object5, subject, (MagicIndicator)object2, (ViewPager2)object4, string2, bl, bl6, null, n11, null);
        object5 = this.b0;
        int n12 = R$id.subjectDetailLayout;
        object6 = this.S0();
        bl3 = object6 != null ? ((DownloadBean)object6).isInnerSubjectRes() : bl2;
        bl6 = bl3 ^ true;
        object2 = subject;
        object = new tn.g((Fragment)object5, n12, subject, "local_video_detail", "download_subject", true, bl6);
        this.Q3(false);
    }

    public boolean C0() {
        return false;
    }

    public ViewGroup D0() {
        Object object = this.c0;
        object = object != null ? ((b0)object).J : null;
        return object;
    }

    public void E(DownloadBean object) {
        boolean bl;
        Object object2 = "bean";
        Intrinsics.h(object, (String)object2);
        super.E((DownloadBean)object);
        boolean bl2 = ((DownloadBean)object).getStatus();
        Object object3 = "<get-TAG>(...)";
        String string2 = null;
        boolean bl3 = true;
        if (bl2 != bl3 && bl2 != (bl = 2 != 0) && bl2 != (bl = 3 != 0)) {
            boolean bl4 = 5 != 0;
            if (bl2 == bl4) {
                boolean bl5;
                a$a a$a = lg.a.a;
                String string3 = this.m1();
                Intrinsics.g(string3, (String)object3);
                object2 = ((DownloadBean)object).getResourceId();
                object3 = this.S0();
                object3 = object3 != null ? ((DownloadBean)object3).getResourceId() : null;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onDownloadCallback, success  resourceId = ");
                stringBuilder.append((String)object2);
                stringBuilder.append(", cur resourceId = ");
                stringBuilder.append((String)object3);
                String string4 = stringBuilder.toString();
                int n8 = 4;
                a$a.v(a$a, string3, string4, false, n8, null);
                object = ((DownloadBean)object).getResourceId();
                object2 = this.S0();
                if (object2 != null) {
                    string2 = ((DownloadBean)object2).getResourceId();
                }
                if ((bl5 = Intrinsics.c(object, string2)) && (object = this.c0) != null && (object = ((b0)object).e) != null) {
                    c.g((View)object);
                }
            }
        } else {
            boolean bl6;
            boolean bl7 = this.i0;
            if (!bl7) {
                object2 = this.S0();
                if (object2 != null) {
                    object2 = ((DownloadBean)object2).getSubjectId();
                } else {
                    boolean bl8 = false;
                    object2 = null;
                }
                Object object4 = ((DownloadBean)object).getSubjectId();
                boolean bl9 = Intrinsics.c(object2, object4);
                if (bl9) {
                    object4 = lg.a.a;
                    String string5 = this.m1();
                    Intrinsics.g(string5, (String)object3);
                    int n9 = ((DownloadBean)object).getEpse();
                    object3 = new StringBuilder();
                    ((StringBuilder)object3).append("onDownloadCallback, refresh  epse = ");
                    ((StringBuilder)object3).append(n9);
                    String string6 = ((StringBuilder)object3).toString();
                    int n10 = 4;
                    a$a.v((a$a)object4, string5, string6, false, n10, null);
                    this.i0 = bl3;
                    object2 = this.o1();
                    object3 = this.S0();
                    ((LocalVideoDetailViewModel)object2).h((DownloadBean)object3);
                }
            }
            object = ((DownloadBean)object).getResourceId();
            object2 = this.S0();
            if (object2 != null) {
                string2 = ((DownloadBean)object2).getResourceId();
            }
            if ((bl6 = Intrinsics.c(object, string2)) && (object = this.c0) != null && (object = ((b0)object).y) != null && !(bl6 = ((View)object).isSelected())) {
                object = this.c0;
                if (object != null && (object = ((b0)object).y) != null) {
                    ((TextView)object).setSelected(bl3);
                }
                this.M3(bl3);
            }
        }
    }

    public ViewGroup E0() {
        return null;
    }

    public View F0() {
        Object object = this.c0;
        object = object != null ? ((b0)object).Q : null;
        return object;
    }

    public TextView G0() {
        Object object = this.c0;
        object = object != null ? ((b0)object).D : null;
        return object;
    }

    public TextView H0() {
        Object object = this.c0;
        object = object != null ? ((b0)object).B : null;
        return object;
    }

    public TextView I0() {
        Object object = this.c0;
        object = object != null ? ((b0)object).K : null;
        return object;
    }

    public ViewGroup N2() {
        Object object = this.c0;
        object = object != null ? ((b0)object).g : null;
        return object;
    }

    public ImageView O0() {
        Object object = this.c0;
        object = object != null ? ((b0)object).k : null;
        return object;
    }

    public ImageView O2() {
        return null;
    }

    public View P1() {
        Object object = this.c0;
        object = object != null ? ((b0)object).l : null;
        return object;
    }

    public ProgressBar P2() {
        return null;
    }

    public View Q0() {
        Object object = this.c0;
        object = object != null ? ((b0)object).G : null;
        return object;
    }

    public TextView Q2() {
        return null;
    }

    public TextView R2() {
        return null;
    }

    public SimpleSubtitleView S2() {
        return null;
    }

    public SimpleSubtitleView T2() {
        Object object = this.c0;
        object = object != null ? ((b0)object).H : null;
        return object;
    }

    public ViewGroup U2() {
        Object object = this.c0;
        object = object != null ? ((b0)object).i : null;
        return object;
    }

    public void V1() {
        this.O3("onBackClick");
    }

    public SimpleSubtitleView V2() {
        Object object = this.c0;
        object = object != null ? ((b0)object).I : null;
        return object;
    }

    public TextView W2() {
        return null;
    }

    public TextView X2() {
        Object object = this.c0;
        object = object != null ? ((b0)object).E : null;
        return object;
    }

    public TextView Y2() {
        Object object = this.c0;
        object = object != null ? ((b0)object).F : null;
        return object;
    }

    public Group Z2() {
        Object object = this.c0;
        object = object != null ? ((b0)object).M : null;
        return object;
    }

    public void a(LocalUiType localUiType) {
        String string2;
        Object object;
        Object object2;
        Intrinsics.h((Object)localUiType, "uiType");
        boolean bl = false;
        this.j(false);
        Object object3 = this.g0;
        boolean bl2 = true;
        if (object3 != null) {
            boolean bl3;
            object2 = LocalUiType.MIDDLE;
            if (localUiType != object2) {
                bl3 = bl2;
            } else {
                bl3 = false;
                object2 = null;
            }
            ((e)object3).x(bl3);
        }
        if (localUiType == (object3 = LocalUiType.MIDDLE)) {
            object2 = lg.a.a;
            object = this.m1();
            Intrinsics.g(object, "<get-TAG>(...)");
            int n8 = 4;
            string2 = "onLocalUiChanged 2 middle";
            a$a.f((a$a)object2, (String)object, string2, false, n8, null);
            object2 = this.H();
            if (object2 != null) {
                object = ScaleMode.SCALE_ASPECT_FIT;
                object2.setScaleMode((ScaleMode)((Object)object));
            }
            if ((object2 = this.b0.getActivity()) != null && (object2 = ((Activity)object2).getWindow()) != null) {
                object = ((Window)object2).getDecorView();
                object2 = WindowCompat.getInsetsController((Window)object2, (View)object);
                object = "getInsetsController(...)";
                Intrinsics.g(object2, (String)object);
                int n9 = WindowInsetsCompat$Type.navigationBars();
                ((WindowInsetsControllerCompat)object2).show(n9);
            }
            this.z0();
        }
        object2 = lg.a.a;
        object = new StringBuilder();
        object.append("middle, onLocalUiChanged uiType = ");
        object.append((Object)localUiType);
        object = object.toString();
        string2 = "long_video_play";
        ((a$a)object2).c(string2, (String)object, bl2);
        if (localUiType == object3) {
            bl = bl2;
        }
        this.T1(bl);
        super.a(localUiType);
    }

    public LocalUiType a3() {
        return LocalUiType.MIDDLE;
    }

    public void c() {
        super.c();
        this.I3(false);
        this.c0 = null;
    }

    public void f(boolean bl, String string2) {
        Intrinsics.h(string2, "requestKey");
    }

    public ImageView f2() {
        Object object = this.c0;
        object = object != null ? ((b0)object).N : null;
        return object;
    }

    public ViewGroup g2() {
        return null;
    }

    public void h(String object, String object2) {
        Intrinsics.h(object, "subjectId");
        Intrinsics.h(object2, "resourceId");
        super.h((String)object, (String)object2);
        a$a a$a = lg.a.a;
        String string2 = this.m1();
        Intrinsics.g(string2, "<get-TAG>(...)");
        a$a.v(a$a, string2, "initSeries", false, 4, null);
        object = this.o1();
        object2 = this.S0();
        ((LocalVideoDetailViewModel)object).h((DownloadBean)object2);
    }

    public TextView h2() {
        return null;
    }

    public TextView h3() {
        return null;
    }

    public View i2() {
        return null;
    }

    public boolean isVisible() {
        int n8;
        Object object = this.c0;
        boolean bl = false;
        if (object != null && (object = ((b0)object).s) != null && (n8 = ((View)object).getVisibility()) == 0) {
            bl = true;
        }
        return bl;
    }

    public void j(boolean n8) {
        Object object = this.c0;
        if (object != null && (object = ((b0)object).T) != null) {
            n8 = n8 != 0 ? 0 : 8;
            ((View)object).setVisibility(n8);
        }
    }

    public View j1() {
        return null;
    }

    public FrameLayout j3() {
        Object object = this.c0;
        object = object != null ? ((b0)object).S : null;
        return object;
    }

    public void k(DownloadBean object, String object2, boolean bl) {
        LocalVideoMiddleHeaderView localVideoMiddleHeaderView;
        boolean bl2;
        Object object3;
        boolean bl3;
        boolean bl4;
        Object object4 = "pageFrom";
        Intrinsics.h(object2, (String)object4);
        super.k((DownloadBean)object, (String)object2, bl);
        boolean bl5 = true;
        if ((object == null || (bl4 = ((DownloadBean)object).getStatus()) != (bl3 = 5 != 0)) && object != null && (bl4 = (boolean)((DownloadBean)object).isInnerRes()) == bl5) {
            object4 = this.c0;
            if (object4 != null && (object4 = ((b0)object4).e) != null) {
                c.k((View)object4);
            }
            object4 = this.T0();
            bl4 = object4.A((DownloadBean)object);
            object3 = this.c0;
            if (object3 != null && (object3 = ((b0)object3).y) != null) {
                ((TextView)object3).setSelected(bl4);
            }
            this.M3(bl4);
        } else {
            object4 = this.c0;
            if (object4 != null && (object4 = ((b0)object4).e) != null) {
                c.g((View)object4);
            }
        }
        bl4 = false;
        object4 = null;
        if (object != null && (bl3 = ((DownloadBean)object).getType()) == (bl2 = 6 != 0) && (object3 = ((DownloadBean)object).getPath()) != null) {
            bl2 = false;
            String string2 = ".mp3";
            int n8 = 2;
            bl3 = StringsKt.c0((CharSequence)object3, string2, false, n8, null);
            if (bl3 == bl5) {
                object2 = ((DownloadBean)object).getCover();
                this.s2((String)object2);
            }
        }
        this.N3();
        object2 = this.c0;
        if (object2 != null && (object2 = ((b0)object2).v) != null) {
            ((LocalVideoMiddleHeaderView)object2).updateDownloadBean((DownloadBean)object);
        }
        object2 = this.o1();
        if (object != null) {
            object3 = ((DownloadBean)object).getSubjectId();
        } else {
            bl3 = false;
            object3 = null;
        }
        ((LocalVideoDetailViewModel)object2).d((String)object3);
        if (bl && (object2 = this.c0) != null && (localVideoMiddleHeaderView = ((b0)object2).v) != null) {
            if (object2 != null) {
                object4 = ((b0)object2).t;
            }
            object2 = v.a(this.b0);
            localVideoMiddleHeaderView.init((DownloadBean)object, (NativeCardPageView)object4, (LifecycleCoroutineScope)object2);
            object = new y0(this);
            localVideoMiddleHeaderView.setItemClickCallback((Function1)object);
            object = new z0(this);
            localVideoMiddleHeaderView.setAllListClickCallback((Function0)object);
        }
    }

    public View k2() {
        Object object = this.c0;
        object = object != null ? ((b0)object).C : null;
        return object;
    }

    public TextView k3() {
        Object object = this.c0;
        object = object != null ? ((b0)object).R : null;
        return object;
    }

    public void m(LocalUiType localUiType) {
        Intrinsics.h((Object)localUiType, "newConfig");
        super.m(localUiType);
        LocalUiType localUiType2 = LocalUiType.LAND;
        if (localUiType == localUiType2) {
            this.Y1();
        }
    }

    public ViewStub m3() {
        Object object = this.c0;
        object = object != null ? ((b0)object).V : null;
        return object;
    }

    public ConstraintLayout n2() {
        Object object = this.c0;
        object = object != null ? ((b0)object).s : null;
        return object;
    }

    public ViewStub n3() {
        Object object = this.c0;
        object = object != null ? ((b0)object).W : null;
        return object;
    }

    public void onBackPressed() {
        boolean bl;
        Object object = lg.a.a;
        String string2 = this.m1();
        Intrinsics.g(string2, "<get-TAG>(...)");
        int n8 = 4;
        String string3 = "middle onBackPressed";
        a$a.f((a$a)object, string2, string3, false, n8, null);
        object = this.f0;
        if (object != null && !(bl = ((LocalVideoMiddleSeriesListFragment)object).m0())) {
            object = this.f0;
            if (object != null) {
                int n9 = 1;
                string3 = null;
                LocalVideoMiddleSeriesListFragment.o0((LocalVideoMiddleSeriesListFragment)object, false, n9, null);
            }
        } else {
            object = "onBackPressed";
            this.O3((String)object);
        }
    }

    public void onProgress(long l8, ao.e object) {
        super.onProgress(l8, (ao.e)object);
        boolean bl = this.isVisible();
        if (!bl) {
            return;
        }
        this.e0 = l8;
        object = com.transsion.postdetail.layer.local.i0.v.a();
        long l9 = this.n1();
        ((i0)object).t(l8, l9);
    }

    public View p2() {
        Object object = this.c0;
        object = object != null ? ((b0)object).O : null;
        return object;
    }

    public View q1() {
        Object object = this.c0;
        object = object != null ? ((b0)object).o : null;
        return object;
    }

    public SecondariesSeekBar q2() {
        Object object = this.c0;
        object = object != null ? ((b0)object).P : null;
        return object;
    }

    public void r(View object, LocalUiType object2) {
        int n8;
        boolean bl;
        Intrinsics.h(object, "rootView");
        Intrinsics.h(object2, "uiType");
        Object object3 = LocalUiType.MIDDLE;
        if (object2 != object3) {
            return;
        }
        object3 = so.b0.a((View)object);
        this.c0 = object3;
        super.r((View)object, (LocalUiType)((Object)object2));
        object = this.c0;
        if (object != null && (object = ((b0)object).j) != null) {
            object = ((View)object).getLayoutParams();
        } else {
            bl = false;
            object = null;
        }
        object2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
        Intrinsics.f(object, (String)object2);
        object = (ConstraintLayout$b)object;
        ((ViewGroup.MarginLayoutParams)object).topMargin = n8 = d.c();
        bl = true;
        this.Q3(bl);
        this.F3();
        this.H3();
        this.K3();
        object = this.c0;
        if (object != null && (object = ((b0)object).m) != null) {
            n8 = R$mipmap.libui_ic_base_whit_publish;
            ((PublishStateView)object).setImageResource(n8);
        }
        this.b3(false);
    }

    public View r1() {
        Object object = this.c0;
        object = object != null ? ((b0)object).n : null;
        return object;
    }

    public void s1(MotionEvent motionEvent, boolean n8) {
        Object object = this.c0;
        if (object != null && (object = ((b0)object).T) != null) {
            c.g((View)object);
        }
        object = null;
        if (n8 != 0 && motionEvent != null) {
            n8 = y.e() / 3;
            float f9 = motionEvent.getRawX();
            int n9 = (int)f9;
            int n10 = 2;
            if (n9 >= 0 && n9 <= n8) {
                LocalVideoMiddleLayer.z3(this, false, false, n10, null);
            } else if (n9 > (n8 *= n10)) {
                boolean bl = true;
                LocalVideoMiddleLayer.z3(this, bl, false, n10, null);
            } else {
                super.s1(motionEvent, false);
            }
        } else {
            super.s1(motionEvent, false);
        }
    }

    public void u(String object, String string2) {
        String string3 = "subjectId";
        Intrinsics.h(object, string3);
        Intrinsics.h(string2, "resourceId");
        object = this.c0;
        if (object != null && (object = ((b0)object).v) != null && (object = ((LocalVideoMiddleHeaderView)object).getDownloadBean(string2)) != null) {
            boolean bl = true;
            this.r2((DownloadBean)object, bl);
        }
    }

    public void v(boolean bl) {
        super.v(bl);
    }
}

