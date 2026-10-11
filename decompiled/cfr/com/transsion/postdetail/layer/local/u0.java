/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import android.app.Activity;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import bk.e;
import bo.c;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.y;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.tencent.mmkv.MMKV;
import com.tn.lib.view.SecondariesSeekBar;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.helper.d;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$string;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.player.enum.ScaleMode;
import com.transsion.postdetail.layer.BaseLayer;
import com.transsion.postdetail.layer.SystemTimeManager;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.layer.local.LocalUiType;
import com.transsion.postdetail.layer.local.a0;
import com.transsion.postdetail.layer.local.k0;
import com.transsion.postdetail.layer.local.l0;
import com.transsion.postdetail.layer.local.m0;
import com.transsion.postdetail.layer.local.n0;
import com.transsion.postdetail.layer.local.o0;
import com.transsion.postdetail.layer.local.p0;
import com.transsion.postdetail.layer.local.q0;
import com.transsion.postdetail.layer.local.r0;
import com.transsion.postdetail.layer.local.s0;
import com.transsion.postdetail.layer.local.t0;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsion.postdetail.ui.view.ImmScaleView;
import com.transsion.postdetail.ui.view.ImmScaleView$a;
import com.transsion.postdetail.ui.view.ImmSpeedView;
import hj.b;
import hj.i;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;
import sm.f;
import so.z;

public final class u0
extends a0 {
    private final Fragment b0;
    private z c0;
    private int d0;
    private int e0;
    private final int f0;
    private final int g0;
    private final int h0;
    private int i0;
    private int j0;
    private int k0;
    private int l0;
    private int m0;
    private float n0;
    private int o0;
    private int p0;
    private float q0;
    private boolean r0;
    private boolean s0;
    private boolean t0;
    private View u0;
    private long v0;
    private final Lazy w0;
    private k0 x0;
    private int y0;
    private int z0;

    public u0(Fragment object) {
        int n8;
        Intrinsics.h(object, "fragment");
        super((Fragment)object);
        this.b0 = object;
        this.f0 = n8 = com.blankj.utilcode.util.a0.a(24.0f);
        this.g0 = n8 = com.blankj.utilcode.util.a0.a(16.0f);
        this.h0 = n8 = com.blankj.utilcode.util.a0.a(20.0f);
        this.q0 = 1.0f;
        this.t0 = true;
        object = new t0();
        this.w0 = object = LazyKt.b((Function0)object);
        this.y0 = -1;
    }

    private final void A3(boolean bl, boolean bl2) {
        long l8;
        k0 k02;
        Object object = this.b0;
        boolean bl3 = object instanceof LocalVideoDetailFragment;
        object = bl3 ? (LocalVideoDetailFragment)object : null;
        if (object != null) {
            ((LocalVideoDetailFragment)object).d2();
        }
        if (bl2 && (k02 = this.C3()) != null) {
            k02.d(bl);
        }
        int n8 = 10000;
        if (bl) {
            long l10 = this.v0;
            l8 = n8;
            l10 += l8;
            l8 = this.n1();
            l8 = RangesKt.j(l10, l8);
        } else {
            long l9 = this.v0;
            l8 = n8;
            l9 -= l8;
            l8 = RangesKt.g(l9, 0L);
        }
        this.v0 = l8;
        object = this.H();
        if (object != null) {
            object.seekTo(l8);
        }
    }

    static /* synthetic */ void B3(u0 u02, boolean bl, boolean bl2, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl2 = true;
        }
        u02.A3(bl, bl2);
    }

    private final k0 C3() {
        Object object = this.x0;
        if (object == null && (object = this.c0) != null && (object = ((z)object).S) != null && (object = ((ViewStub)object).inflate()) != null) {
            k0 k02;
            object = so.a0.a((View)object);
            String string2 = "bind(...)";
            Intrinsics.g(object, string2);
            this.x0 = k02 = new k0((so.a0)object);
        }
        return this.x0;
    }

    private final boolean D3() {
        return (Boolean)this.w0.getValue();
    }

    private final Map E3(String object) {
        Pair pair = new Pair("module_name", object);
        Object object2 = this.k1();
        object = new Pair("subject_id", object2);
        object2 = this.S0();
        object2 = object2 != null ? ((DownloadBean)object2).getOps() : null;
        Pair pair2 = new Pair("ops", object2);
        String string2 = this.i1();
        object2 = new Pair("resource_id", string2);
        Pair[] pairArray = new Pair[]{pair, object, pair2, object2};
        return MapsKt.l(pairArray);
    }

    private final void F3() {
        Object object = this.c0;
        if (object != null) {
            boolean bl;
            Object object2;
            boolean bl2 = this.D3();
            if (!bl2) {
                object2 = ((z)object).h;
                bl = false;
                ((TextView)object2).setText(null);
                object2 = ((z)object).v;
                String string2 = "tvPlayScale";
                Intrinsics.g(object2, string2);
                jg.c.g((View)object2);
                object2 = ((z)object).t;
                ((TextView)object2).setText(null);
            }
            object = ((z)object).w;
            object2 = d.a;
            float f9 = ((d)object2).d();
            bl = true;
            ((ImmSpeedView)object).updateSpeed(f9, bl);
        }
    }

    private final void G3() {
        int n8;
        int n9;
        float f9;
        this.q0 = f9 = 0.7222222f;
        int n10 = this.d0;
        this.j0 = n9 = (int)((float)n10 * f9);
        n10 -= n9;
        int n11 = 2;
        this.i0 = n10 /= n11;
        n10 = this.f0;
        int n12 = n10 * 2;
        this.m0 = n9 += n12;
        float f10 = n9 * 9;
        float f11 = 1.0f;
        float f12 = 16;
        this.l0 = n9 = (int)((f10 *= f11) / f12);
        int n13 = this.e0;
        this.k0 = n8 = (int)((float)n13 * f9);
        int n14 = n13 - n8;
        int n15 = n10 / 3;
        this.p0 = n14 = (n14 - n15 - n9) / n11;
        this.o0 = n10 = n10 / 3 + n9 + n14;
        f9 = (float)(n13 - n8) * f11;
        float f13 = n11;
        f9 /= f13;
        f13 = n14;
        this.n0 = f9 -= f13;
        a$a a$a = a.a;
        String string2 = this.m1();
        Intrinsics.g(string2, "<get-TAG>(...)");
        n8 = this.p0;
        n11 = this.o0;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("initAdHW ,playerStartSpace = ");
        stringBuilder.append(n8);
        stringBuilder.append(", playerEndSpace = ");
        stringBuilder.append(n11);
        String string3 = stringBuilder.toString();
        a$a.f(a$a, string2, string3, false, 4, null);
    }

    private final void H3(int n8) {
        Object object = this.m1();
        CharSequence charSequence = new StringBuilder();
        Object object2 = "initSpace rotation:";
        charSequence.append((String)object2);
        charSequence.append(n8);
        charSequence = charSequence.toString();
        Log.e((String)object, (String)charSequence);
        int n9 = this.y0;
        if (n9 == n8) {
            return;
        }
        this.y0 = n8;
        n9 = this.z0;
        if (n9 == 0) {
            this.z0 = n9 = com.blankj.utilcode.util.d.c();
        }
        object = this.c0;
        int n10 = -2;
        if (object == null || (object = ((z)object).E) == null || (object = ((View)object).getLayoutParams()) == null) {
            object = new ConstraintLayout$b(n10, n10);
        }
        int n11 = 1;
        int n12 = 0;
        if (n8 == n11) {
            n11 = this.z0;
        } else {
            n11 = 0;
            object2 = null;
        }
        ((ViewGroup.LayoutParams)object).width = n11;
        object2 = this.c0;
        if (object2 != null && (object2 = ((z)object2).E) != null) {
            ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
        }
        if ((object = this.c0) == null || (object = ((z)object).D) == null || (object = ((View)object).getLayoutParams()) == null) {
            object = new ConstraintLayout$b(n10, n10);
        }
        if (n8 == (n10 = 3)) {
            n12 = this.z0;
        }
        ((ViewGroup.LayoutParams)object).width = n12;
        Object object3 = this.c0;
        if (object3 != null && (object3 = ((z)object3).D) != null) {
            ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object);
        }
    }

    private final void I3(String string2, boolean bl) {
    }

    private static final void J3(u0 object, String object2, LocalVideoDetailFragment localVideoDetailFragment, View view) {
        int n8;
        Object object3;
        int n9 = 1;
        boolean bl = view.isSelected() ^ n9;
        view.setSelected(bl);
        bl = view.isSelected();
        Object object4 = "null cannot be cast to non-null type android.app.Activity";
        if (bl) {
            ((a0)object).v1(n9 != 0);
            Intrinsics.e(view);
            jg.c.k(view);
            object3 = view.getContext();
            Intrinsics.f(object3, (String)object4);
            object3 = (Activity)object3;
            n8 = 11;
            ((Activity)object3).setRequestedOrientation(n8);
        } else {
            object3 = view.getContext();
            Intrinsics.f(object3, (String)object4);
            object3 = (Activity)object3;
            n8 = 6;
            ((Activity)object3).setRequestedOrientation(n8);
            ((a0)object).A2(n9 != 0);
        }
        object3 = i.a;
        object4 = new Pair("module_name", "lock");
        Object object5 = ((a0)object).k1();
        Pair pair = new Pair("subject_id", object5);
        Object object6 = ((a0)object).S0();
        object6 = object6 != null ? ((DownloadBean)object6).getOps() : null;
        Object object7 = "ops";
        object5 = new Pair(object7, object6);
        int n10 = view.isSelected();
        object7 = n10 != 0 ? "1" : "0";
        object6 = new Pair("type", object7);
        n10 = 4;
        object7 = new Pair[n10];
        object7[0] = object4;
        object7[n9] = pair;
        object7[2] = object5;
        n8 = 3;
        object7[n8] = object6;
        object4 = MapsKt.m(object7);
        ((i)object3).p((String)object2, (Map)object4);
        boolean bl2 = view.isSelected();
        localVideoDetailFragment.a3(bl2);
        object2 = ((a0)object).W0();
        int n11 = view.isSelected() ^ n9;
        ((com.transsion.baseui.widget.f)object2).l(n11 != 0);
        bl2 = ((u0)object).D3();
        if (bl2 && (object2 = ((u0)object).c0) != null && (object2 = ((z)object2).h) != null) {
            n11 = view.isSelected();
            if (n11 != 0) {
                object = ((u0)object).b0;
                n11 = R$string.play_tap_unlock;
                object = ((Fragment)object).getString(n11);
            } else {
                object = ((u0)object).b0;
                n11 = R$string.play_tap_lock;
                object = ((Fragment)object).getString(n11);
            }
            ((TextView)object2).setText((CharSequence)object);
        }
    }

    private static final void K3(u0 object, View view) {
        object = ((u0)object).c0;
        if (object != null && (object = ((z)object).i) != null) {
            ((View)object).performClick();
        }
    }

    private static final void L3(u0 object, ScaleMode scaleMode, String string2) {
        Intrinsics.h((Object)scaleMode, "scaleMode");
        Intrinsics.h(string2, "name");
        Object object2 = ((BaseLayer)object).H();
        if (object2 != null) {
            object2.setScaleMode(scaleMode);
        }
        if ((object2 = ((u0)object).c0) != null && (object2 = ((z)object2).v) != null) {
            ((TextView)object2).setText(string2);
        }
        a0.B2((a0)object, false, 1, null);
        a$a a$a = a.a;
        String string3 = ((a0)object).m1();
        Intrinsics.g(string3, "<get-TAG>(...)");
        object = new StringBuilder();
        ((StringBuilder)object).append("scaleMode:");
        ((StringBuilder)object).append((Object)scaleMode);
        String string4 = ((StringBuilder)object).toString();
        a$a.f(a$a, string3, string4, false, 4, null);
    }

    private static final void M3(u0 u02, View object) {
        object = i.a;
        Map map2 = u02.E3("forward");
        ((i)object).p("local_video_detail", map2);
        u02.v1(false);
        u02.A3(true, false);
    }

    private static final void N3(u0 u02, View object) {
        object = i.a;
        Map map2 = u02.E3("backward");
        ((i)object).p("local_video_detail", map2);
        u02.v1(false);
        u02.A3(false, false);
    }

    private static final void O3(u0 u02, View object) {
        object = c.a;
        String string2 = u02.k1();
        Object object2 = u02.S0();
        object2 = object2 != null ? ((DownloadBean)object2).getOps() : null;
        ((c)object).a("local_video_detail", string2, (String)object2, true);
        a0.e2(u02, null, false, 3, null);
    }

    private static final void P3(u0 object, String string2, View linkedHashMap) {
        linkedHashMap = new LinkedHashMap<String, Object>();
        Object object2 = ((u0)object).b0;
        ((BaseDialog)((Object)linkedHashMap)).l0((Fragment)object2, "PlayerSettingDialog");
        linkedHashMap = new LinkedHashMap<String, Object>();
        object2 = ((a0)object).S0();
        String string3 = null;
        object2 = object2 != null ? ((DownloadBean)object2).getSubjectId() : null;
        String string4 = "subject_id";
        linkedHashMap.put(string4, object2);
        object2 = ((a0)object).S0();
        object2 = object2 != null ? ((DownloadBean)object2).getOps() : null;
        string4 = "subject_ops";
        linkedHashMap.put(string4, object2);
        object2 = ((a0)object).S0();
        object2 = object2 != null ? ((DownloadBean)object2).getOps() : null;
        string4 = "ops";
        linkedHashMap.put(string4, object2);
        object2 = ((a0)object).S0();
        object2 = object2 != null ? ((DownloadBean)object2).getSubjectName() : null;
        string4 = "subject_name";
        linkedHashMap.put(string4, object2);
        object2 = ((a0)object).S0();
        object2 = object2 != null ? ((DownloadBean)object2).getTitleName() : null;
        string4 = "title_name";
        linkedHashMap.put(string4, object2);
        object = ((a0)object).S0();
        if (object != null) {
            int n8 = ((DownloadBean)object).getSubjectType();
            object = n8;
            string3 = ((Integer)object).toString();
        }
        linkedHashMap.put("subject_type", string3);
        linkedHashMap.put("module_name", "video_setting");
        i.a.p(string2, linkedHashMap);
    }

    private final void Q3() {
    }

    private static final void R3(u0 u02) {
        a$a a$a = a.a;
        String string2 = u02.m1();
        Intrinsics.g(string2, "<get-TAG>(...)");
        a$a.f(a$a, string2, "land onBackPressed", false, 4, null);
        u02.x3();
    }

    private static final boolean S3() {
        int n8;
        Object object = f.c.a();
        String string2 = "pk_player_ui_key";
        boolean bl = false;
        int n9 = 2;
        String string3 = null;
        if ((object = f.d((f)object, string2, false, n9, null)) != null) {
            string3 = ((ConfigBean)object).getValue();
        }
        if (string3 == null || (n8 = string3.length()) == 0) {
            bl = true;
        }
        return bl;
    }

    public static /* synthetic */ void o3(u0 u02, View view) {
        com.transsion.postdetail.layer.local.u0.O3(u02, view);
    }

    public static /* synthetic */ void p3(u0 u02, String string2, View view) {
        com.transsion.postdetail.layer.local.u0.P3(u02, string2, view);
    }

    public static /* synthetic */ void q3(u0 u02, View view) {
        com.transsion.postdetail.layer.local.u0.K3(u02, view);
    }

    public static /* synthetic */ void r3(u0 u02, View view) {
        com.transsion.postdetail.layer.local.u0.N3(u02, view);
    }

    public static /* synthetic */ boolean s3() {
        return com.transsion.postdetail.layer.local.u0.S3();
    }

    public static /* synthetic */ void t3(u0 u02) {
        com.transsion.postdetail.layer.local.u0.R3(u02);
    }

    public static /* synthetic */ void u3(u0 u02, String string2, LocalVideoDetailFragment localVideoDetailFragment, View view) {
        com.transsion.postdetail.layer.local.u0.J3(u02, string2, localVideoDetailFragment, view);
    }

    public static /* synthetic */ void v3(u0 u02, View view) {
        com.transsion.postdetail.layer.local.u0.M3(u02, view);
    }

    public static /* synthetic */ void w3(u0 u02, ScaleMode scaleMode, String string2) {
        com.transsion.postdetail.layer.local.u0.L3(u02, scaleMode, string2);
    }

    private final void x3() {
        Enum enum_;
        Object object;
        Object object2 = this.b0.getActivity();
        if (object2 != null) {
            object = ImmersionBar.with((Activity)object2);
            enum_ = BarHide.FLAG_SHOW_BAR;
            object = ((ImmersionBar)object).hideBar((BarHide)enum_);
            ((ImmersionBar)object).init();
            int n8 = 7;
            ((Activity)object2).setRequestedOrientation(n8);
        }
        object2 = LayerFlag.LOCAL_UI_CHANGED;
        object = new Object[1];
        enum_ = LocalUiType.MIDDLE;
        object[0] = enum_;
        this.F((LayerFlag)((Object)object2), (Object[])object);
    }

    private final void y3() {
        boolean bl;
        Object object = this.S0();
        if (object != null) {
            object = ((DownloadBean)object).getSubtitleList();
        } else {
            bl = false;
            object = null;
        }
        object = (Collection)object;
        if (object != null && !(bl = object.isEmpty())) {
            return;
        }
        bl = this.t0;
        if (!bl) {
            return;
        }
        object = com.transsion.baselib.report.launch.b.a;
        MMKV mMKV = ((com.transsion.baselib.report.launch.b)object).b();
        boolean bl2 = mMKV.getBoolean("subtitle_is_search_downloaded", false);
        String string2 = "subtitle_land_guide";
        if (bl2) {
            this.t0 = false;
            ((com.transsion.baselib.report.launch.b)object).b().putBoolean(string2, false);
            return;
        }
        this.t0 = false;
        ((com.transsion.baselib.report.launch.b)object).b().putBoolean(string2, false);
        this.A2(false);
    }

    private final void z3(int n8, int n9) {
        int n10;
        if (n8 > 0 && (n10 = this.p1()) != n8 || n9 > 0 && (n10 = this.Y0()) != n9) {
            this.z2(n8);
            this.t2(n9);
        }
    }

    public View A0() {
        Object object = this.c0;
        object = object != null ? ((z)object).K : null;
        return object;
    }

    public void B(int n8) {
        super.B(n8);
        this.H3(n8);
    }

    public boolean C0() {
        return false;
    }

    public ViewGroup D0() {
        Object object = this.c0;
        object = object != null ? ((z)object).I : null;
        return object;
    }

    public ViewGroup E0() {
        Object object = this.c0;
        object = object != null && (object = ((z)object).b) != null ? ((e)object).b() : null;
        return object;
    }

    public View F0() {
        Object object = this.c0;
        object = object != null && (object = ((z)object).b) != null ? ((e)object).f : null;
        return object;
    }

    public TextView G0() {
        return null;
    }

    public TextView H0() {
        return null;
    }

    public TextView I0() {
        Object object = this.c0;
        object = object != null ? ((z)object).J : null;
        return object;
    }

    protected void J2(boolean bl) {
        super.J2(bl);
        Object object = this.c0;
        if (object != null && (object = ((z)object).b) != null && (object = ((e)object).d) != null) {
            int n8;
            View view = this.F0();
            if (view != null && (n8 = view.getVisibility()) == 0) {
                n8 = 4;
            } else {
                n8 = 0;
                view = null;
            }
            ((View)object).setVisibility(n8);
        }
    }

    public boolean M1() {
        return this.s0;
    }

    public ViewGroup N2() {
        Object object = this.c0;
        object = object != null ? ((z)object).d : null;
        return object;
    }

    public ImageView O0() {
        Object object = this.c0;
        object = object != null ? ((z)object).g : null;
        return object;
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
        Object object = this.c0;
        object = object != null ? ((z)object).C : null;
        return object;
    }

    public TextView Q2() {
        return null;
    }

    public TextView R2() {
        Object object = this.c0;
        object = object != null ? ((z)object).t : null;
        return object;
    }

    public SimpleSubtitleView S2() {
        return null;
    }

    public SimpleSubtitleView T2() {
        Object object = this.c0;
        object = object != null ? ((z)object).F : null;
        return object;
    }

    public ViewGroup U2() {
        Object object = this.c0;
        object = object != null ? ((z)object).e : null;
        return object;
    }

    public void V1() {
        this.x3();
    }

    public SimpleSubtitleView V2() {
        Object object = this.c0;
        object = object != null ? ((z)object).G : null;
        return object;
    }

    public void W1(boolean bl) {
    }

    public TextView W2() {
        Object object = this.c0;
        object = object != null ? ((z)object).O : null;
        return object;
    }

    public TextView X2() {
        Object object = this.c0;
        object = object != null ? ((z)object).A : null;
        return object;
    }

    public void Y1() {
        this.V1();
    }

    public TextView Y2() {
        Object object = this.c0;
        object = object != null ? ((z)object).B : null;
        return object;
    }

    public void Z1() {
        super.Z1();
        this.s0 = false;
    }

    public Group Z2() {
        Object object = this.c0;
        object = object != null ? ((z)object).L : null;
        return object;
    }

    public void a(LocalUiType localUiType) {
        Object object;
        Object object2;
        Object object3;
        Intrinsics.h((Object)localUiType, "uiType");
        LocalUiType localUiType2 = LocalUiType.LAND;
        boolean bl = true;
        if (localUiType == localUiType2) {
            int n8;
            int n9;
            this.r0 = bl;
            object3 = this.H();
            if (object3 != null) {
                n9 = object3.getVideoWidth();
            } else {
                n9 = 0;
                object3 = null;
            }
            object2 = this.H();
            if (object2 != null) {
                n8 = object2.getVideoHeight();
            } else {
                n8 = 0;
                object2 = null;
            }
            this.z3(n9, n8);
            object = a.a;
            String string2 = this.m1();
            Intrinsics.g(string2, "<get-TAG>(...)");
            int n10 = 4;
            String string3 = "onLocalUiChanged 2 land";
            a$a.f((a$a)object, string2, string3, false, n10, null);
            object3 = this.b0.getActivity();
            if (object3 != null) {
                object3 = ImmersionBar.with((Activity)object3);
                object2 = BarHide.FLAG_HIDE_BAR;
                object3 = ((ImmersionBar)object3).hideBar((BarHide)((Object)object2));
                ((ImmersionBar)object3).init();
            }
            this.z0();
            this.v1(false);
            object3 = this.l1();
            if (object3 != null) {
                ((SystemTimeManager)object3).d();
            }
            if ((object3 = this.c0) != null && (object3 = ((z)object3).H) != null && (object3 = ((so.p0)object3).b()) != null) {
                jg.c.g((View)object3);
            }
            this.y3();
            object3 = this.b0.getActivity();
            if (object3 != null && (object3 = ((Activity)object3).getWindowManager()) != null && (object3 = object3.getDefaultDisplay()) != null) {
                n9 = ((Display)object3).getRotation();
                this.B(n9);
            }
        } else {
            boolean bl2 = this.s0;
            if (bl2) {
                this.K0();
            }
        }
        object3 = a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("land, onLocalUiChanged uiType = ");
        ((StringBuilder)object2).append((Object)localUiType);
        object2 = ((StringBuilder)object2).toString();
        object = "long_video_play";
        ((a$a)object3).c((String)object, (String)object2, bl);
        if (localUiType != localUiType2) {
            bl = false;
        }
        this.T1(bl);
        super.a(localUiType);
    }

    public void a2(View view) {
        String string2 = "view";
        Intrinsics.h(view, string2);
        super.a2(view);
        view = this.u0;
        if (view != null) {
            jg.c.g(view);
        }
    }

    public LocalUiType a3() {
        return LocalUiType.LAND;
    }

    public View b1() {
        Object object = this.c0;
        object = object != null ? ((z)object).h : null;
        return object;
    }

    public void c() {
        super.c();
        this.r0 = false;
    }

    public ImageView f2() {
        Object object = this.c0;
        object = object != null ? ((z)object).M : null;
        return object;
    }

    public ViewGroup g2() {
        return null;
    }

    public TextView h2() {
        return null;
    }

    public TextView h3() {
        Object object = this.c0;
        object = object != null ? ((z)object).P : null;
        return object;
    }

    public View i2() {
        Object object = this.c0;
        object = object != null ? ((z)object).u : null;
        return object;
    }

    public void i3() {
        super.i3();
    }

    public void initPlayer() {
        super.initPlayer();
        this.s0 = false;
    }

    public View j1() {
        Object object = this.c0;
        object = object != null ? ((z)object).y : null;
        return object;
    }

    public FrameLayout j3() {
        Object object = this.c0;
        object = object != null ? ((z)object).R : null;
        return object;
    }

    public void k(DownloadBean downloadBean, String string2, boolean n8) {
        int n9;
        String string3;
        int n10;
        int n11;
        String string4 = "pageFrom";
        Intrinsics.h(string2, string4);
        super.k(downloadBean, string2, n8 != 0);
        if (downloadBean == null || (string2 = downloadBean.getResourceId()) == null) {
            string2 = downloadBean != null ? downloadBean.getUrl() : "";
        }
        n8 = 0;
        Object object = null;
        if (downloadBean != null) {
            n11 = downloadBean.isSeries();
        } else {
            n11 = 0;
            string4 = null;
        }
        this.I3(string2, n11 != 0);
        string2 = null;
        if (downloadBean != null && (n11 = downloadBean.getType()) == (n10 = 6) && (string4 = downloadBean.getPath()) != null && (n8 = StringsKt.c0(string4, string3 = ".mp3", false, n9 = 2, null)) == (n11 = 1)) {
            object = downloadBean.getCover();
            this.s2((String)object);
        }
        if ((object = this.c0) != null && (object = ((z)object).w) != null) {
            if (downloadBean != null) {
                string4 = downloadBean.getOps();
            } else {
                n11 = 0;
                string4 = null;
            }
            ((ImmSpeedView)object).setOps(string4);
        }
        if ((object = this.c0) != null && (object = ((z)object).i) != null) {
            if (downloadBean != null) {
                string2 = downloadBean.getOps();
            }
            ((ImmScaleView)object).setOps(string2);
        }
    }

    public View k2() {
        Object object = this.c0;
        object = object != null ? ((z)object).x : null;
        return object;
    }

    public TextView k3() {
        Object object = this.c0;
        object = object != null ? ((z)object).Q : null;
        return object;
    }

    public void m(LocalUiType localUiType) {
        Intrinsics.h((Object)localUiType, "newConfig");
        super.m(localUiType);
        LocalUiType localUiType2 = LocalUiType.MIDDLE;
        if (localUiType == localUiType2) {
            this.x3();
        }
    }

    public ViewStub m3() {
        Object object = this.c0;
        object = object != null ? ((z)object).U : null;
        return object;
    }

    public ConstraintLayout n2() {
        Object object = this.c0;
        object = object != null ? ((z)object).l : null;
        return object;
    }

    public ViewStub n3() {
        Object object = this.c0;
        object = object != null ? ((z)object).V : null;
        return object;
    }

    public void o(float f9) {
        super.o(f9);
        Object object = this.c0;
        if (object != null && (object = ((z)object).w) != null) {
            int n8 = 2;
            ImmSpeedView.updateSpeed$default((ImmSpeedView)object, f9, false, n8, null);
        }
    }

    public void onBackPressed() {
        Object object = this.c0;
        if (object != null && (object = ((z)object).l) != null) {
            s0 s02 = new s0(this);
            long l8 = 30;
            ((View)object).postDelayed(s02, l8);
        }
    }

    public void onCompletion(ao.e e9) {
        super.onCompletion(e9);
    }

    public void onProgress(long l8, ao.e e9) {
        super.onProgress(l8, e9);
        boolean bl = this.isVisible();
        if (!bl) {
            return;
        }
        this.v0 = l8;
    }

    public void onVideoPause(ao.e e9) {
        super.onVideoPause(e9);
        this.isVisible();
    }

    public void onVideoSizeChanged(int n8, int n9) {
        this.z3(n8, n9);
        super.onVideoSizeChanged(n8, n9);
        a$a a$a = a.a;
        String string2 = this.m1();
        Intrinsics.g(string2, "<get-TAG>(...)");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onVideoSizeChanged, width = ");
        stringBuilder.append(n8);
        stringBuilder.append(", height = ");
        stringBuilder.append(n9);
        String string3 = stringBuilder.toString();
        a$a.c(string2, string3, true);
    }

    public void onVideoStart(ao.e e9) {
        super.onVideoStart(e9);
        this.isVisible();
    }

    public void p(String string2, String string3, String object, boolean bl, boolean bl2) {
        Intrinsics.h(string2, "resourceId");
        Intrinsics.h(string3, "subjectId");
        String string4 = "postId";
        Intrinsics.h(object, string4);
        super.p(string2, string3, (String)object, bl, bl2);
        this.v2(string3);
        object = this.b0;
        Object object2 = "null cannot be cast to non-null type com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment";
        Intrinsics.f(object, (String)object2);
        object = ((LocalVideoDetailFragment)object).getLogViewConfig();
        if (object == null || (object = ((b)object).f()) == null) {
            object = "";
        }
        if ((object2 = this.c0) != null && (object2 = ((z)object2).w) != null) {
            ((ImmSpeedView)object2).setPageParams((String)object, string3);
        }
        if ((object2 = this.c0) != null && (object2 = ((z)object2).i) != null) {
            ((ImmScaleView)object2).setPageParams((String)object, string3);
        }
        this.I3(string2, bl2);
    }

    public View p2() {
        return null;
    }

    public void q(int n8, int n9) {
        super.q(n8, n9);
        a$a a$a = a.a;
        String string2 = this.m1();
        Intrinsics.g(string2, "<get-TAG>(...)");
        CharSequence charSequence = new StringBuilder();
        charSequence.append("addSurface, width = ");
        charSequence.append(n8);
        charSequence.append(", height = ");
        charSequence.append(n9);
        charSequence = charSequence.toString();
        a$a.f(a$a, string2, (String)charSequence, false, 4, null);
    }

    public View q1() {
        Object object = this.c0;
        object = object != null ? ((z)object).n : null;
        return object;
    }

    public SecondariesSeekBar q2() {
        Object object = this.c0;
        object = object != null ? ((z)object).N : null;
        return object;
    }

    public void r(View object, LocalUiType object2) {
        View.OnClickListener onClickListener;
        int n8;
        Intrinsics.h(object, "rootView");
        Intrinsics.h(object2, "uiType");
        Object object3 = LocalUiType.LAND;
        if (object2 != object3) {
            return;
        }
        object3 = z.a((View)object);
        this.c0 = object3;
        super.r((View)object, (LocalUiType)((Object)object2));
        this.d0 = n8 = y.c();
        this.e0 = n8 = y.e();
        int n9 = this.d0;
        if (n8 < n9) {
            this.e0 = n9;
            this.d0 = n8;
        }
        if ((n8 = com.blankj.utilcode.util.d.a()) > (n9 = 10)) {
            this.e0 = n9 = this.e0 - n8;
        }
        object = this.b0;
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment");
        object = (LocalVideoDetailFragment)object;
        object2 = ((PageStatusFragment)object).getLogViewConfig();
        if (object2 == null || (object2 = ((b)object2).f()) == null) {
            object2 = "";
        }
        if ((object3 = this.c0) != null && (object3 = ((z)object3).h) != null) {
            onClickListener = new l0(this, (String)object2, (LocalVideoDetailFragment)object);
            ((View)object3).setOnClickListener(onClickListener);
        }
        object = com.transsion.baselib.report.launch.b.a.b();
        object3 = "subtitle_land_guide";
        boolean bl = true;
        n8 = ((MMKV)object).getBoolean((String)object3, bl) ? 1 : 0;
        this.t0 = n8;
        this.G3();
        this.Q3();
        object = this.c0;
        if (object != null && (object = ((z)object).q) != null) {
            object3 = new m0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object3);
        }
        if ((object = this.c0) != null && (object = ((z)object).i) != null) {
            object3 = new n0(this);
            ((ImmScaleView)object).setOnModelChangeListener((ImmScaleView$a)object3);
        }
        if ((object = this.c0) != null && (object = ((z)object).b) != null) {
            object3 = ((e)object).e;
            onClickListener = new o0(this);
            ((View)object3).setOnClickListener(onClickListener);
            object3 = ((e)object).c;
            onClickListener = new p0(this);
            ((View)object3).setOnClickListener(onClickListener);
            object = ((e)object).d;
            object3 = new q0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object3);
        }
        if ((object = this.c0) != null && (object = ((z)object).z) != null) {
            object3 = new r0(this, (String)object2);
            ((View)object).setOnClickListener((View.OnClickListener)object3);
        }
        this.F3();
    }

    public View r1() {
        Object object = this.c0;
        object = object != null ? ((z)object).m : null;
        return object;
    }

    public void s1(MotionEvent motionEvent, boolean n8) {
        if (n8 != 0 && motionEvent != null) {
            n8 = y.e() / 3;
            float f9 = motionEvent.getRawX();
            int n9 = (int)f9;
            int n10 = 2;
            if (n9 >= 0 && n9 <= n8) {
                com.transsion.postdetail.layer.local.u0.B3(this, false, false, n10, null);
            } else if (n9 > (n8 *= n10)) {
                boolean bl = true;
                com.transsion.postdetail.layer.local.u0.B3(this, bl, false, n10, null);
            } else {
                super.s1(motionEvent, false);
            }
        } else {
            super.s1(motionEvent, false);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void u2(boolean bl) {
        super.u2(bl);
        Object object = this.c0;
        if (object != null && (object = ((z)object).b) != null && (object = ((e)object).d) != null) {
            void var1_4;
            if (bl) {
                int n8 = R$drawable.ic_player_pause;
            } else {
                int n9 = R$drawable.ic_player_play;
            }
            ((AppCompatImageView)object).setImageResource((int)var1_4);
        }
    }
}

