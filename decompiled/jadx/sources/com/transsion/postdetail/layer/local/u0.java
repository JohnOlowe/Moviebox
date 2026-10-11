package com.transsion.postdetail.layer.local;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bk.e;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.tn.lib.view.SecondariesSeekBar;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.SubtitleBean;
import com.transsion.baselib.helper.d;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$string;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.dialog.PlayerSettingDialog;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.ScaleMode;
import com.transsion.postdetail.layer.SystemTimeManager;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsion.postdetail.ui.view.ImmScaleView;
import com.transsion.postdetail.ui.view.ImmSpeedView;
import hj.i;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lg.a;
import sm.f;
import so.p0;
import so.z;

/* compiled from: source */
public final class u0 extends a0 {

    /* renamed from: b0  reason: collision with root package name */
    private final Fragment f57998b0;

    /* renamed from: c0  reason: collision with root package name */
    private z f57999c0;

    /* renamed from: d0  reason: collision with root package name */
    private int f58000d0;

    /* renamed from: e0  reason: collision with root package name */
    private int f58001e0;

    /* renamed from: f0  reason: collision with root package name */
    private final int f58002f0 = a0.a(24.0f);

    /* renamed from: g0  reason: collision with root package name */
    private final int f58003g0 = a0.a(16.0f);

    /* renamed from: h0  reason: collision with root package name */
    private final int f58004h0 = a0.a(20.0f);

    /* renamed from: i0  reason: collision with root package name */
    private int f58005i0;

    /* renamed from: j0  reason: collision with root package name */
    private int f58006j0;

    /* renamed from: k0  reason: collision with root package name */
    private int f58007k0;

    /* renamed from: l0  reason: collision with root package name */
    private int f58008l0;

    /* renamed from: m0  reason: collision with root package name */
    private int f58009m0;

    /* renamed from: n0  reason: collision with root package name */
    private float f58010n0;

    /* renamed from: o0  reason: collision with root package name */
    private int f58011o0;

    /* renamed from: p0  reason: collision with root package name */
    private int f58012p0;

    /* renamed from: q0  reason: collision with root package name */
    private float f58013q0 = 1.0f;

    /* renamed from: r0  reason: collision with root package name */
    private boolean f58014r0;

    /* renamed from: s0  reason: collision with root package name */
    private boolean f58015s0;

    /* renamed from: t0  reason: collision with root package name */
    private boolean f58016t0 = true;

    /* renamed from: u0  reason: collision with root package name */
    private View f58017u0;

    /* renamed from: v0  reason: collision with root package name */
    private long f58018v0;

    /* renamed from: w0  reason: collision with root package name */
    private final Lazy f58019w0 = LazyKt.b(new t0());

    /* renamed from: x0  reason: collision with root package name */
    private k0 f58020x0;

    /* renamed from: y0  reason: collision with root package name */
    private int f58021y0 = -1;

    /* renamed from: z0  reason: collision with root package name */
    private int f58022z0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public u0(Fragment fragment) {
        super(fragment);
        Intrinsics.h(fragment, "fragment");
        this.f57998b0 = fragment;
    }

    private final void A3(boolean z10, boolean z11) {
        LocalVideoDetailFragment localVideoDetailFragment;
        long j11;
        k0 C3;
        Fragment fragment = this.f57998b0;
        if (fragment instanceof LocalVideoDetailFragment) {
            localVideoDetailFragment = (LocalVideoDetailFragment) fragment;
        } else {
            localVideoDetailFragment = null;
        }
        if (localVideoDetailFragment != null) {
            localVideoDetailFragment.d2();
        }
        if (z11 && (C3 = C3()) != null) {
            C3.d(z10);
        }
        if (z10) {
            j11 = RangesKt.j(this.f58018v0 + ((long) 10000), n1());
        } else {
            j11 = RangesKt.g(this.f58018v0 - ((long) 10000), 0);
        }
        this.f58018v0 = j11;
        g H = H();
        if (H != null) {
            H.seekTo(j11);
        }
    }

    static /* synthetic */ void B3(u0 u0Var, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        u0Var.A3(z10, z11);
    }

    private final k0 C3() {
        z zVar;
        ViewStub viewStub;
        View inflate;
        if (!(this.f58020x0 != null || (zVar = this.f57999c0) == null || (viewStub = zVar.S) == null || (inflate = viewStub.inflate()) == null)) {
            so.a0 a11 = so.a0.a(inflate);
            Intrinsics.g(a11, "bind(...)");
            this.f58020x0 = new k0(a11);
        }
        return this.f58020x0;
    }

    private final boolean D3() {
        return ((Boolean) this.f58019w0.getValue()).booleanValue();
    }

    private final Map E3(String str) {
        String str2;
        Pair pair = new Pair("module_name", str);
        Pair pair2 = new Pair("subject_id", k1());
        DownloadBean S0 = S0();
        if (S0 != null) {
            str2 = S0.getOps();
        } else {
            str2 = null;
        }
        return MapsKt.l(pair, pair2, new Pair("ops", str2), new Pair("resource_id", i1()));
    }

    private final void F3() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            if (!D3()) {
                zVar.f63632h.setText((CharSequence) null);
                TextView textView = zVar.f63646v;
                Intrinsics.g(textView, "tvPlayScale");
                c.g(textView);
                zVar.f63644t.setText((CharSequence) null);
            }
            zVar.f63647w.updateSpeed(d.f52517a.d(), true);
        }
    }

    private final void G3() {
        this.f58013q0 = 0.7222222f;
        int i11 = this.f58000d0;
        int i12 = (int) (((float) i11) * 0.7222222f);
        this.f58006j0 = i12;
        this.f58005i0 = (i11 - i12) / 2;
        int i13 = this.f58002f0;
        int i14 = i12 + (i13 * 2);
        this.f58009m0 = i14;
        int i15 = (int) ((((float) (i14 * 9)) * 1.0f) / ((float) 16));
        this.f58008l0 = i15;
        int i16 = this.f58001e0;
        int i17 = (int) (((float) i16) * 0.7222222f);
        this.f58007k0 = i17;
        int i18 = (((i16 - i17) - (i13 / 3)) - i15) / 2;
        this.f58012p0 = i18;
        this.f58011o0 = (i13 / 3) + i15 + i18;
        this.f58010n0 = ((((float) (i16 - i17)) * 1.0f) / ((float) 2)) - ((float) i18);
        a.C0299a aVar = a.f27369a;
        String m12 = m1();
        Intrinsics.g(m12, "<get-TAG>(...)");
        int i19 = this.f58012p0;
        int i20 = this.f58011o0;
        a.C0299a.f(aVar, m12, "initAdHW ,playerStartSpace = " + i19 + ", playerEndSpace = " + i20, false, 4, (Object) null);
    }

    private final void H3(int i11) {
        ViewGroup.LayoutParams layoutParams;
        int i12;
        ViewGroup.LayoutParams layoutParams2;
        View view;
        View view2;
        View view3;
        View view4;
        Log.e(m1(), "initSpace rotation:" + i11);
        if (this.f58021y0 != i11) {
            this.f58021y0 = i11;
            if (this.f58022z0 == 0) {
                this.f58022z0 = com.blankj.utilcode.util.d.c();
            }
            z zVar = this.f57999c0;
            if (zVar == null || (view4 = zVar.E) == null || (layoutParams = view4.getLayoutParams()) == null) {
                layoutParams = new ConstraintLayout.b(-2, -2);
            }
            int i13 = 0;
            if (i11 == 1) {
                i12 = this.f58022z0;
            } else {
                i12 = 0;
            }
            layoutParams.width = i12;
            z zVar2 = this.f57999c0;
            if (!(zVar2 == null || (view3 = zVar2.E) == null)) {
                view3.setLayoutParams(layoutParams);
            }
            z zVar3 = this.f57999c0;
            if (zVar3 == null || (view2 = zVar3.D) == null || (layoutParams2 = view2.getLayoutParams()) == null) {
                layoutParams2 = new ConstraintLayout.b(-2, -2);
            }
            if (i11 == 3) {
                i13 = this.f58022z0;
            }
            layoutParams2.width = i13;
            z zVar4 = this.f57999c0;
            if (zVar4 != null && (view = zVar4.D) != null) {
                view.setLayoutParams(layoutParams2);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void J3(u0 u0Var, String str, LocalVideoDetailFragment localVideoDetailFragment, View view) {
        String str2;
        String str3;
        z zVar;
        AppCompatTextView appCompatTextView;
        String str4;
        view.setSelected(!view.isSelected());
        if (view.isSelected()) {
            u0Var.v1(true);
            Intrinsics.e(view);
            c.k(view);
            Context context = view.getContext();
            Intrinsics.f(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).setRequestedOrientation(11);
        } else {
            Context context2 = view.getContext();
            Intrinsics.f(context2, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context2).setRequestedOrientation(6);
            u0Var.A2(true);
        }
        i iVar = i.f61672a;
        Pair pair = new Pair("module_name", "lock");
        Pair pair2 = new Pair("subject_id", u0Var.k1());
        DownloadBean S0 = u0Var.S0();
        if (S0 != null) {
            str2 = S0.getOps();
        } else {
            str2 = null;
        }
        Pair pair3 = new Pair("ops", str2);
        if (view.isSelected()) {
            str3 = "1";
        } else {
            str3 = "0";
        }
        iVar.p(str, MapsKt.m(pair, pair2, pair3, new Pair(NativeComponentConstants.KEY_COMPONENT_TYPE, str3)));
        localVideoDetailFragment.a3(view.isSelected());
        u0Var.W0().l(!view.isSelected());
        if (u0Var.D3() && (zVar = u0Var.f57999c0) != null && (appCompatTextView = zVar.f63632h) != null) {
            if (view.isSelected()) {
                str4 = u0Var.f57998b0.getString(R$string.play_tap_unlock);
            } else {
                str4 = u0Var.f57998b0.getString(R$string.play_tap_lock);
            }
            appCompatTextView.setText(str4);
        }
    }

    /* access modifiers changed from: private */
    public static final void K3(u0 u0Var, View view) {
        ImmScaleView immScaleView;
        z zVar = u0Var.f57999c0;
        if (zVar != null && (immScaleView = zVar.f63633i) != null) {
            immScaleView.performClick();
        }
    }

    /* access modifiers changed from: private */
    public static final void L3(u0 u0Var, ScaleMode scaleMode, String str) {
        TextView textView;
        Intrinsics.h(scaleMode, "scaleMode");
        Intrinsics.h(str, "name");
        g H = u0Var.H();
        if (H != null) {
            H.setScaleMode(scaleMode);
        }
        z zVar = u0Var.f57999c0;
        if (!(zVar == null || (textView = zVar.f63646v) == null)) {
            textView.setText(str);
        }
        a0.B2(u0Var, false, 1, (Object) null);
        a.C0299a aVar = a.f27369a;
        String m12 = u0Var.m1();
        Intrinsics.g(m12, "<get-TAG>(...)");
        a.C0299a.f(aVar, m12, "scaleMode:" + scaleMode, false, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void M3(u0 u0Var, View view) {
        i.f61672a.p("local_video_detail", u0Var.E3(ToolBar.FORWARD));
        u0Var.v1(false);
        u0Var.A3(true, false);
    }

    /* access modifiers changed from: private */
    public static final void N3(u0 u0Var, View view) {
        i.f61672a.p("local_video_detail", u0Var.E3(ToolBar.BACKWARD));
        u0Var.v1(false);
        u0Var.A3(false, false);
    }

    /* access modifiers changed from: private */
    public static final void O3(u0 u0Var, View view) {
        String str;
        bo.c cVar = bo.c.f50378a;
        String k12 = u0Var.k1();
        DownloadBean S0 = u0Var.S0();
        if (S0 != null) {
            str = S0.getOps();
        } else {
            str = null;
        }
        cVar.a("local_video_detail", k12, str, true);
        a0.e2(u0Var, (MotionEvent) null, false, 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void P3(u0 u0Var, String str, View view) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        new PlayerSettingDialog().l0(u0Var.f57998b0, "PlayerSettingDialog");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DownloadBean S0 = u0Var.S0();
        String str7 = null;
        if (S0 != null) {
            str2 = S0.getSubjectId();
        } else {
            str2 = null;
        }
        linkedHashMap.put("subject_id", str2);
        DownloadBean S02 = u0Var.S0();
        if (S02 != null) {
            str3 = S02.getOps();
        } else {
            str3 = null;
        }
        linkedHashMap.put("subject_ops", str3);
        DownloadBean S03 = u0Var.S0();
        if (S03 != null) {
            str4 = S03.getOps();
        } else {
            str4 = null;
        }
        linkedHashMap.put("ops", str4);
        DownloadBean S04 = u0Var.S0();
        if (S04 != null) {
            str5 = S04.getSubjectName();
        } else {
            str5 = null;
        }
        linkedHashMap.put("subject_name", str5);
        DownloadBean S05 = u0Var.S0();
        if (S05 != null) {
            str6 = S05.getTitleName();
        } else {
            str6 = null;
        }
        linkedHashMap.put("title_name", str6);
        DownloadBean S06 = u0Var.S0();
        if (S06 != null) {
            str7 = Integer.valueOf(S06.getSubjectType()).toString();
        }
        linkedHashMap.put("subject_type", str7);
        linkedHashMap.put("module_name", "video_setting");
        i.f61672a.p(str, linkedHashMap);
    }

    /* access modifiers changed from: private */
    public static final void R3(u0 u0Var) {
        a.C0299a aVar = a.f27369a;
        String m12 = u0Var.m1();
        Intrinsics.g(m12, "<get-TAG>(...)");
        a.C0299a.f(aVar, m12, "land onBackPressed", false, 4, (Object) null);
        u0Var.x3();
    }

    /* access modifiers changed from: private */
    public static final boolean S3() {
        String str = null;
        ConfigBean d11 = f.d(f.f2508c.a(), LongVodPlayerView.PK_NEW_PLAYER_UI_KEY, false, 2, (Object) null);
        if (d11 != null) {
            str = d11.getValue();
        }
        if (str == null || str.length() == 0) {
            return true;
        }
        return false;
    }

    private final void x3() {
        FragmentActivity activity = this.f57998b0.getActivity();
        if (activity != null) {
            ImmersionBar.with((Activity) activity).hideBar(BarHide.FLAG_SHOW_BAR).init();
            activity.setRequestedOrientation(7);
        }
        F(LayerFlag.LOCAL_UI_CHANGED, LocalUiType.MIDDLE);
    }

    private final void y3() {
        List<SubtitleBean> list;
        DownloadBean S0 = S0();
        if (S0 != null) {
            list = S0.getSubtitleList();
        } else {
            list = null;
        }
        Collection collection = list;
        if ((collection == null || collection.isEmpty()) && this.f58016t0) {
            b bVar = b.f1681a;
            if (bVar.b().getBoolean("subtitle_is_search_downloaded", false)) {
                this.f58016t0 = false;
                bVar.b().putBoolean("subtitle_land_guide", false);
                return;
            }
            this.f58016t0 = false;
            bVar.b().putBoolean("subtitle_land_guide", false);
            A2(false);
        }
    }

    private final void z3(int i11, int i12) {
        if ((i11 > 0 && p1() != i11) || (i12 > 0 && Y0() != i12)) {
            z2(i11);
            t2(i12);
        }
    }

    public View A0() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.K;
        }
        return null;
    }

    public void B(int i11) {
        super.B(i11);
        H3(i11);
    }

    public boolean C0() {
        return false;
    }

    public ViewGroup D0() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.I;
        }
        return null;
    }

    public ViewGroup E0() {
        e eVar;
        z zVar = this.f57999c0;
        if (zVar == null || (eVar = zVar.f63626b) == null) {
            return null;
        }
        return eVar.getRoot();
    }

    public View F0() {
        e eVar;
        z zVar = this.f57999c0;
        if (zVar == null || (eVar = zVar.f63626b) == null) {
            return null;
        }
        return eVar.f50334f;
    }

    public TextView G0() {
        return null;
    }

    public TextView H0() {
        return null;
    }

    public TextView I0() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.J;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public void J2(boolean z10) {
        e eVar;
        AppCompatImageView appCompatImageView;
        int i11;
        super.J2(z10);
        z zVar = this.f57999c0;
        if (zVar != null && (eVar = zVar.f63626b) != null && (appCompatImageView = eVar.f50332d) != null) {
            View F0 = F0();
            if (F0 == null || F0.getVisibility() != 0) {
                i11 = 0;
            } else {
                i11 = 4;
            }
            appCompatImageView.setVisibility(i11);
        }
    }

    public boolean M1() {
        return this.f58015s0;
    }

    public ViewGroup N2() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.f63628d;
        }
        return null;
    }

    public ImageView O0() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.f63631g;
        }
        return null;
    }

    public ImageView O2() {
        return null;
    }

    public View P1() {
        return null;
    }

    public ProgressBar P2() {
        return null;
    }

    public View Q0() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.C;
        }
        return null;
    }

    public TextView Q2() {
        return null;
    }

    public TextView R2() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.f63644t;
        }
        return null;
    }

    public SimpleSubtitleView S2() {
        return null;
    }

    public SimpleSubtitleView T2() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.F;
        }
        return null;
    }

    public ViewGroup U2() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.f63629e;
        }
        return null;
    }

    public void V1() {
        x3();
    }

    public SimpleSubtitleView V2() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.G;
        }
        return null;
    }

    public TextView W2() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.O;
        }
        return null;
    }

    public TextView X2() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.A;
        }
        return null;
    }

    public void Y1() {
        V1();
    }

    public TextView Y2() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.B;
        }
        return null;
    }

    public void Z1() {
        super.Z1();
        this.f58015s0 = false;
    }

    public Group Z2() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.L;
        }
        return null;
    }

    public void a(LocalUiType localUiType) {
        int i11;
        int i12;
        WindowManager windowManager;
        Display defaultDisplay;
        p0 p0Var;
        LinearLayout b11;
        Intrinsics.h(localUiType, "uiType");
        LocalUiType localUiType2 = LocalUiType.LAND;
        boolean z10 = true;
        if (localUiType == localUiType2) {
            this.f58014r0 = true;
            g H = H();
            if (H != null) {
                i11 = H.getVideoWidth();
            } else {
                i11 = 0;
            }
            g H2 = H();
            if (H2 != null) {
                i12 = H2.getVideoHeight();
            } else {
                i12 = 0;
            }
            z3(i11, i12);
            a.C0299a aVar = a.f27369a;
            String m12 = m1();
            Intrinsics.g(m12, "<get-TAG>(...)");
            a.C0299a.f(aVar, m12, "onLocalUiChanged 2 land", false, 4, (Object) null);
            FragmentActivity activity = this.f57998b0.getActivity();
            if (activity != null) {
                ImmersionBar.with((Activity) activity).hideBar(BarHide.FLAG_HIDE_BAR).init();
            }
            z0();
            v1(false);
            SystemTimeManager l12 = l1();
            if (l12 != null) {
                l12.d();
            }
            z zVar = this.f57999c0;
            if (!(zVar == null || (p0Var = zVar.H) == null || (b11 = p0Var.getRoot()) == null)) {
                c.g(b11);
            }
            y3();
            FragmentActivity activity2 = this.f57998b0.getActivity();
            if (!(activity2 == null || (windowManager = activity2.getWindowManager()) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null)) {
                B(defaultDisplay.getRotation());
            }
        } else if (this.f58015s0) {
            K0();
        }
        a.f27369a.c("long_video_play", "land, onLocalUiChanged uiType = " + localUiType, true);
        if (localUiType != localUiType2) {
            z10 = false;
        }
        T1(z10);
        super.a(localUiType);
    }

    public void a2(View view) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.a2(view);
        View view2 = this.f58017u0;
        if (view2 != null) {
            c.g(view2);
        }
    }

    public LocalUiType a3() {
        return LocalUiType.LAND;
    }

    public View b1() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.f63632h;
        }
        return null;
    }

    public void c() {
        super.c();
        this.f58014r0 = false;
    }

    public ImageView f2() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.M;
        }
        return null;
    }

    public ViewGroup g2() {
        return null;
    }

    public TextView h2() {
        return null;
    }

    public TextView h3() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.P;
        }
        return null;
    }

    public View i2() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.f63645u;
        }
        return null;
    }

    public void i3() {
        super.i3();
    }

    public void initPlayer() {
        super.initPlayer();
        this.f58015s0 = false;
    }

    public View j1() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.f63649y;
        }
        return null;
    }

    public FrameLayout j3() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.R;
        }
        return null;
    }

    public void k(DownloadBean downloadBean, String str, boolean z10) {
        String str2;
        boolean z11;
        ImmScaleView immScaleView;
        ImmSpeedView immSpeedView;
        String str3;
        String path;
        Intrinsics.h(str, "pageFrom");
        super.k(downloadBean, str, z10);
        if (downloadBean == null || (str2 = downloadBean.getResourceId()) == null) {
            if (downloadBean != null) {
                str2 = downloadBean.getUrl();
            } else {
                str2 = "";
            }
        }
        if (downloadBean != null) {
            z11 = downloadBean.isSeries();
        } else {
            z11 = false;
        }
        I3(str2, z11);
        String str4 = null;
        if (downloadBean != null && downloadBean.getType() == 6 && (path = downloadBean.getPath()) != null && StringsKt.c0(path, ".mp3", false, 2, (Object) null)) {
            s2(downloadBean.getCover());
        }
        z zVar = this.f57999c0;
        if (!(zVar == null || (immSpeedView = zVar.f63647w) == null)) {
            if (downloadBean != null) {
                str3 = downloadBean.getOps();
            } else {
                str3 = null;
            }
            immSpeedView.setOps(str3);
        }
        z zVar2 = this.f57999c0;
        if (zVar2 != null && (immScaleView = zVar2.f63633i) != null) {
            if (downloadBean != null) {
                str4 = downloadBean.getOps();
            }
            immScaleView.setOps(str4);
        }
    }

    public View k2() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.f63648x;
        }
        return null;
    }

    public TextView k3() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.Q;
        }
        return null;
    }

    public void m(LocalUiType localUiType) {
        Intrinsics.h(localUiType, "newConfig");
        super.m(localUiType);
        if (localUiType == LocalUiType.MIDDLE) {
            x3();
        }
    }

    public ViewStub m3() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.U;
        }
        return null;
    }

    public ConstraintLayout n2() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.f63636l;
        }
        return null;
    }

    public ViewStub n3() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.V;
        }
        return null;
    }

    public void o(float f11) {
        ImmSpeedView immSpeedView;
        super.o(f11);
        z zVar = this.f57999c0;
        if (zVar != null && (immSpeedView = zVar.f63647w) != null) {
            ImmSpeedView.updateSpeed$default(immSpeedView, f11, false, 2, (Object) null);
        }
    }

    public void onBackPressed() {
        ConstraintLayout constraintLayout;
        z zVar = this.f57999c0;
        if (zVar != null && (constraintLayout = zVar.f63636l) != null) {
            constraintLayout.postDelayed(new s0(this), 30);
        }
    }

    public void onCompletion(ao.e eVar) {
        super.onCompletion(eVar);
    }

    public void onProgress(long j11, ao.e eVar) {
        super.onProgress(j11, eVar);
        if (isVisible()) {
            this.f58018v0 = j11;
        }
    }

    public void onVideoPause(ao.e eVar) {
        super.onVideoPause(eVar);
        isVisible();
    }

    public void onVideoSizeChanged(int i11, int i12) {
        z3(i11, i12);
        super.onVideoSizeChanged(i11, i12);
        a.C0299a aVar = a.f27369a;
        String m12 = m1();
        Intrinsics.g(m12, "<get-TAG>(...)");
        aVar.c(m12, "onVideoSizeChanged, width = " + i11 + ", height = " + i12, true);
    }

    public void onVideoStart(ao.e eVar) {
        super.onVideoStart(eVar);
        isVisible();
    }

    public void p(String str, String str2, String str3, boolean z10, boolean z11) {
        String str4;
        ImmScaleView immScaleView;
        ImmSpeedView immSpeedView;
        Intrinsics.h(str, "resourceId");
        Intrinsics.h(str2, "subjectId");
        Intrinsics.h(str3, "postId");
        super.p(str, str2, str3, z10, z11);
        v2(str2);
        Fragment fragment = this.f57998b0;
        Intrinsics.f(fragment, "null cannot be cast to non-null type com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment");
        hj.b logViewConfig = ((LocalVideoDetailFragment) fragment).getLogViewConfig();
        if (logViewConfig == null || (str4 = logViewConfig.f()) == null) {
            str4 = "";
        }
        z zVar = this.f57999c0;
        if (!(zVar == null || (immSpeedView = zVar.f63647w) == null)) {
            immSpeedView.setPageParams(str4, str2);
        }
        z zVar2 = this.f57999c0;
        if (!(zVar2 == null || (immScaleView = zVar2.f63633i) == null)) {
            immScaleView.setPageParams(str4, str2);
        }
        I3(str, z11);
    }

    public View p2() {
        return null;
    }

    public void q(int i11, int i12) {
        super.q(i11, i12);
        a.C0299a aVar = a.f27369a;
        String m12 = m1();
        Intrinsics.g(m12, "<get-TAG>(...)");
        a.C0299a.f(aVar, m12, "addSurface, width = " + i11 + ", height = " + i12, false, 4, (Object) null);
    }

    public View q1() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.f63638n;
        }
        return null;
    }

    public SecondariesSeekBar q2() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.N;
        }
        return null;
    }

    public void r(View view, LocalUiType localUiType) {
        String str;
        AppCompatTextView appCompatTextView;
        e eVar;
        ImmScaleView immScaleView;
        LinearLayout linearLayout;
        AppCompatTextView appCompatTextView2;
        Intrinsics.h(view, "rootView");
        Intrinsics.h(localUiType, "uiType");
        if (localUiType == LocalUiType.LAND) {
            this.f57999c0 = z.a(view);
            super.r(view, localUiType);
            this.f58000d0 = y.c();
            int e11 = y.e();
            this.f58001e0 = e11;
            int i11 = this.f58000d0;
            if (e11 < i11) {
                this.f58001e0 = i11;
                this.f58000d0 = e11;
            }
            int a11 = com.blankj.utilcode.util.d.a();
            if (a11 > 10) {
                this.f58001e0 -= a11;
            }
            Fragment fragment = this.f57998b0;
            Intrinsics.f(fragment, "null cannot be cast to non-null type com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment");
            LocalVideoDetailFragment localVideoDetailFragment = (LocalVideoDetailFragment) fragment;
            hj.b logViewConfig = localVideoDetailFragment.getLogViewConfig();
            if (logViewConfig == null || (str = logViewConfig.f()) == null) {
                str = "";
            }
            z zVar = this.f57999c0;
            if (!(zVar == null || (appCompatTextView2 = zVar.f63632h) == null)) {
                appCompatTextView2.setOnClickListener(new l0(this, str, localVideoDetailFragment));
            }
            this.f58016t0 = b.f1681a.b().getBoolean("subtitle_land_guide", true);
            G3();
            Q3();
            z zVar2 = this.f57999c0;
            if (!(zVar2 == null || (linearLayout = zVar2.f63641q) == null)) {
                linearLayout.setOnClickListener(new m0(this));
            }
            z zVar3 = this.f57999c0;
            if (!(zVar3 == null || (immScaleView = zVar3.f63633i) == null)) {
                immScaleView.setOnModelChangeListener(new n0(this));
            }
            z zVar4 = this.f57999c0;
            if (!(zVar4 == null || (eVar = zVar4.f63626b) == null)) {
                eVar.f50333e.setOnClickListener(new o0(this));
                eVar.f50331c.setOnClickListener(new p0(this));
                eVar.f50332d.setOnClickListener(new q0(this));
            }
            z zVar5 = this.f57999c0;
            if (!(zVar5 == null || (appCompatTextView = zVar5.f63650z) == null)) {
                appCompatTextView.setOnClickListener(new r0(this, str));
            }
            F3();
        }
    }

    public View r1() {
        z zVar = this.f57999c0;
        if (zVar != null) {
            return zVar.f63637m;
        }
        return null;
    }

    public void s1(MotionEvent motionEvent, boolean z10) {
        if (!z10 || motionEvent == null) {
            super.s1(motionEvent, false);
            return;
        }
        int e11 = y.e() / 3;
        int rawX = (int) motionEvent.getRawX();
        if (rawX >= 0 && rawX <= e11) {
            B3(this, false, false, 2, (Object) null);
        } else if (rawX > e11 * 2) {
            B3(this, true, false, 2, (Object) null);
        } else {
            super.s1(motionEvent, false);
        }
    }

    public void u2(boolean z10) {
        e eVar;
        AppCompatImageView appCompatImageView;
        int i11;
        super.u2(z10);
        z zVar = this.f57999c0;
        if (zVar != null && (eVar = zVar.f63626b) != null && (appCompatImageView = eVar.f50332d) != null) {
            if (z10) {
                i11 = R$drawable.ic_player_pause;
            } else {
                i11 = R$drawable.ic_player_play;
            }
            appCompatImageView.setImageResource(i11);
        }
    }

    private final void Q3() {
    }

    public void W1(boolean z10) {
    }

    private final void I3(String str, boolean z10) {
    }
}
