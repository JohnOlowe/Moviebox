/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsCompat$Type;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import ao.e;
import com.blankj.utilcode.util.NetworkUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.base.report.athena.ClickType;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$string;
import com.transsion.home.tv.adapter.h;
import com.transsion.home.tv.bean.StreamItem;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.tv.bean.TvChannelListDataBean;
import com.transsion.home.tv.fragment.TvLiveDetailFragment$a;
import com.transsion.home.tv.fragment.TvLiveDetailFragment$b;
import com.transsion.home.tv.fragment.TvLiveDetailFragment$c;
import com.transsion.home.tv.fragment.TvLiveDetailFragment$d;
import com.transsion.home.tv.fragment.TvLiveDetailFragment$e;
import com.transsion.home.tv.fragment.TvLiveDetailFragment$special$$inlined$viewModels$default$1;
import com.transsion.home.tv.fragment.TvLiveDetailFragment$special$$inlined$viewModels$default$2;
import com.transsion.home.tv.fragment.TvLiveDetailFragment$special$$inlined$viewModels$default$3;
import com.transsion.home.tv.fragment.a0;
import com.transsion.home.tv.fragment.b0;
import com.transsion.home.tv.fragment.c0;
import com.transsion.home.tv.fragment.d0;
import com.transsion.home.tv.fragment.e0;
import com.transsion.home.tv.fragment.f0;
import com.transsion.home.tv.fragment.n;
import com.transsion.home.tv.fragment.o;
import com.transsion.home.tv.fragment.p;
import com.transsion.home.tv.fragment.q;
import com.transsion.home.tv.fragment.r;
import com.transsion.home.tv.fragment.s;
import com.transsion.home.tv.fragment.t;
import com.transsion.home.tv.fragment.u;
import com.transsion.home.tv.fragment.v;
import com.transsion.home.tv.fragment.w;
import com.transsion.home.tv.fragment.x;
import com.transsion.home.tv.fragment.y;
import com.transsion.home.tv.fragment.z;
import com.transsion.home.tv.g;
import com.transsion.player.ui.ORVideoView;
import hj.i;
import hl.b;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import ko.l0;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;
import nh.m;
import p6.d;
import pl.a;
import r6.f;
import uh.b$a;

public final class TvLiveDetailFragment
extends PageStatusFragment {
    public static final TvLiveDetailFragment$a w;
    public static final int x;
    private String a;
    private String b;
    private final Lazy c;
    private final h d;
    private b e;
    private final HashSet f;
    private ORVideoView g;
    private a h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private String n;
    private TvChannelItem o;
    private View p;
    private long q;
    private boolean r;
    private final Handler s;
    private final Runnable t;
    private final Runnable u;
    private final TvLiveDetailFragment$d v;

    static {
        TvLiveDetailFragment$a tvLiveDetailFragment$a;
        w = tvLiveDetailFragment$a = new TvLiveDetailFragment$a(null);
        x = 8;
    }

    public TvLiveDetailFragment() {
        boolean bl;
        Object object = new TvLiveDetailFragment$special$$inlined$viewModels$default$1(this);
        Object object2 = Reflection.b(g.class);
        TvLiveDetailFragment$special$$inlined$viewModels$default$2 tvLiveDetailFragment$special$$inlined$viewModels$default$2 = new TvLiveDetailFragment$special$$inlined$viewModels$default$2((Function0)object);
        TvLiveDetailFragment$special$$inlined$viewModels$default$3 tvLiveDetailFragment$special$$inlined$viewModels$default$3 = new TvLiveDetailFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.c = object = FragmentViewModelLazyKt.a(this, (KClass)object2, tvLiveDetailFragment$special$$inlined$viewModels$default$2, tvLiveDetailFragment$special$$inlined$viewModels$default$3);
        this.d = object = new h();
        object = new HashSet();
        this.f = object;
        this.k = bl = true;
        this.l = bl;
        this.q = -1;
        this.r = bl;
        object2 = Looper.getMainLooper();
        this.s = object = new Handler((Looper)object2);
        this.t = object = new x(this);
        this.u = object = new y(this);
        this.v = object = new TvLiveDetailFragment$d(this);
    }

    public static /* synthetic */ Unit A0(TvLiveDetailFragment tvLiveDetailFragment, TvChannelItem tvChannelItem) {
        return TvLiveDetailFragment.j1(tvLiveDetailFragment, tvChannelItem);
    }

    private final void A1(boolean bl) {
        boolean bl2 = this.j;
        boolean bl3 = true;
        if (bl2) {
            this.l = bl3;
            this.I1();
            if (bl) {
                this.u1();
            } else {
                Handler handler = this.s;
                Runnable runnable2 = this.u;
                handler.removeCallbacks(runnable2);
            }
            return;
        }
        this.k = bl3;
        this.l = bl3;
        this.I1();
        if (bl) {
            this.v1();
        } else {
            Handler handler = this.s;
            Runnable runnable3 = this.t;
            handler.removeCallbacks(runnable3);
        }
    }

    public static /* synthetic */ WindowInsetsCompat B0(RecyclerView recyclerView, int n8, View view, WindowInsetsCompat windowInsetsCompat) {
        return TvLiveDetailFragment.z1(recyclerView, n8, view, windowInsetsCompat);
    }

    /*
     * WARNING - void declaration
     */
    private final void B1(boolean bl) {
        int n8 = this.isAdded();
        if (n8 != 0) {
            Object object = this.getActivity();
            int n9 = 1;
            if (!(object != null && (n8 = ((Activity)object).isDestroyed()) == n9 || (object = this.getActivity()) != null && (n8 = ((Activity)object).isFinishing()) == n9)) {
                Object object2;
                int n10;
                object = (gl.c0)this.getMViewBinding();
                if (object == null) {
                    return;
                }
                Object object3 = this.p;
                if (object3 == null) {
                    object = ((gl.c0)object).s.inflate();
                    n9 = com.transsion.player.longvideo.R$id.tv_fail_right_btn;
                    object3 = (TextView)((View)object).findViewById(n9);
                    View.OnClickListener onClickListener = new u(this);
                    ((View)object3).setOnClickListener(onClickListener);
                    n9 = com.transsion.player.longvideo.R$id.iv_fail_back;
                    object3 = (ImageView)((View)object).findViewById(n9);
                    onClickListener = new v(this);
                    ((View)object3).setOnClickListener(onClickListener);
                    n9 = com.transsion.player.longvideo.R$id.tv_fail_left_btn;
                    object3 = (TextView)((View)object).findViewById(n9);
                    onClickListener = new w((View)object);
                    ((View)object3).setOnClickListener(onClickListener);
                    this.p = object;
                }
                if ((object = this.p) != null && (object = (TextView)((View)object).findViewById(n9 = com.transsion.player.longvideo.R$id.tv_fail_title)) != null) {
                    n9 = bl ? com.transsion.player.longvideo.R$string.long_vod_load_failed : com.tn.lib.widget.R$string.error_load_failed;
                    object3 = this.getString(n9);
                    ((TextView)object).setText((CharSequence)object3);
                }
                object = this.p;
                n9 = 0;
                object3 = null;
                if (object != null && (object = (TextView)((View)object).findViewById(n10 = com.transsion.player.longvideo.R$id.tv_fail_left_btn)) != null) {
                    void var1_4;
                    if (bl) {
                        boolean bl2 = false;
                        object2 = null;
                    } else {
                        int n11 = 8;
                    }
                    ((View)object).setVisibility((int)var1_4);
                }
                this.F1(false);
                object2 = this.s;
                object = this.t;
                ((Handler)object2).removeCallbacks((Runnable)object);
                object2 = this.s;
                object = this.u;
                ((Handler)object2).removeCallbacks((Runnable)object);
                object2 = this.g;
                if (object2 != null) {
                    ((ORVideoView)object2).pause();
                }
                if ((object2 = this.p) != null) {
                    ((View)object2).setVisibility(0);
                }
            }
        }
    }

    public static final /* synthetic */ h C0(TvLiveDetailFragment tvLiveDetailFragment) {
        return tvLiveDetailFragment.d;
    }

    private static final void C1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        tvLiveDetailFragment.s1();
    }

    public static final /* synthetic */ HashSet D0(TvLiveDetailFragment tvLiveDetailFragment) {
        return tvLiveDetailFragment.f;
    }

    private static final void D1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        tvLiveDetailFragment.T0();
    }

    public static final /* synthetic */ a E0(TvLiveDetailFragment tvLiveDetailFragment) {
        return tvLiveDetailFragment.h;
    }

    private static final void E1(View object, View view) {
        object = Result.Companion;
        NetworkUtils.v();
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            Object object2 = ResultKt.a(throwable);
            Result.constructor-impl(object2);
        }
    }

    public static final /* synthetic */ void F0(TvLiveDetailFragment tvLiveDetailFragment) {
        tvLiveDetailFragment.T0();
    }

    private final void F1(boolean n8) {
        Object object = (gl.c0)this.getMViewBinding();
        if (object != null && (object = ((gl.c0)object).k) != null) {
            n8 = n8 != 0 ? 0 : 8;
            ((View)object).setVisibility(n8);
        }
    }

    public static final /* synthetic */ void G0(TvLiveDetailFragment tvLiveDetailFragment) {
        tvLiveDetailFragment.Y0();
    }

    private final void G1() {
        boolean bl;
        boolean bl2 = this.i;
        if (!bl2) {
            return;
        }
        bl2 = this.j;
        this.j = bl = bl2 ^ true;
        bl = true;
        if (!bl2) {
            bl2 = false;
            this.k = false;
            this.l = bl;
            Handler handler = this.s;
            Runnable runnable2 = this.t;
            handler.removeCallbacks(runnable2);
            this.u1();
            this.I1();
        } else {
            this.k = bl;
            this.l = bl;
            Handler handler = this.s;
            Runnable runnable3 = this.u;
            handler.removeCallbacks(runnable3);
            this.I1();
            this.v1();
        }
    }

    public static final /* synthetic */ boolean H0(TvLiveDetailFragment tvLiveDetailFragment) {
        return tvLiveDetailFragment.i;
    }

    private final void H1(ORVideoView oRVideoView) {
        TvLiveDetailFragment$d tvLiveDetailFragment$d = this.v;
        oRVideoView.removePayerListener(tvLiveDetailFragment$d);
    }

    public static final /* synthetic */ void I0(TvLiveDetailFragment tvLiveDetailFragment, boolean bl) {
        tvLiveDetailFragment.m = bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void I1() {
        String string2;
        int n8;
        Object object;
        int n9;
        Object object2 = (gl.c0)this.getMViewBinding();
        if (object2 == null) {
            return;
        }
        int n10 = this.isAdded();
        if (n10 == 0) return;
        KeyEvent.Callback callback = this.getActivity();
        int n11 = 1;
        if (callback != null && (n10 = ((Activity)callback).isDestroyed()) == n11) {
            return;
        }
        callback = this.getActivity();
        if (callback != null && (n10 = ((Activity)callback).isFinishing()) == n11) {
            return;
        }
        n10 = this.i;
        int n12 = 0;
        if (n10 == 0 || (n9 = this.j) == 0 && (n9 = this.k) != 0) {
            n9 = n11;
        } else {
            n9 = 0;
            object = null;
        }
        Object object3 = ((gl.c0)object2).e;
        String string3 = "fsControls";
        Intrinsics.g(object3, string3);
        if (n10 != 0 && ((n8 = this.i) == 0 || n9 == 0)) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = n11;
        }
        int n13 = 8;
        if (n8 != 0) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = n13;
        }
        ((View)object3).setVisibility(n8);
        object3 = ((gl.c0)object2).c;
        string3 = "btnHelp";
        Intrinsics.g(object3, string3);
        if (n10 != 0 && ((n8 = (int)(this.i ? 1 : 0)) == 0 || n9 == 0)) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = n11;
        }
        if (n8 != 0) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = n13;
        }
        ((View)object3).setVisibility(n8);
        object3 = ((gl.c0)object2).f;
        string3 = "ivBack";
        Intrinsics.g(object3, string3);
        if (n9 != 0) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = n13;
        }
        ((View)object3).setVisibility(n8);
        object3 = ((gl.c0)object2).o;
        string3 = "topGradient";
        Intrinsics.g(object3, string3);
        if (n9 != 0) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = n13;
        }
        ((View)object3).setVisibility(n8);
        object3 = ((gl.c0)object2).p;
        string3 = "tvChannelName";
        Intrinsics.g(object3, string3);
        n8 = this.i ? 1 : 0;
        if (n8 != 0 && n9 != 0) {
            n9 = n11;
        } else {
            n9 = 0;
            object = null;
        }
        if (n9 != 0) {
            n9 = 0;
            object = null;
        } else {
            n9 = n13;
        }
        ((View)object3).setVisibility(n9);
        object = ((gl.c0)object2).p;
        object3 = this.n;
        ((TextView)object).setText((CharSequence)object3);
        if (n10 != 0 && (n9 = (int)(this.k ? 1 : 0)) == 0) {
            n9 = 0;
            object = null;
        } else {
            n9 = n11;
        }
        object3 = ((gl.c0)object2).b;
        string3 = "bottomGradient";
        Intrinsics.g(object3, string3);
        if (n9 != 0) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = n13;
        }
        ((View)object3).setVisibility(n8);
        object3 = ((gl.c0)object2).i;
        string3 = "liveBadge";
        Intrinsics.g(object3, string3);
        if (n9 != 0) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = n13;
        }
        ((View)object3).setVisibility(n8);
        object3 = ((gl.c0)object2).g;
        string3 = "ivFullscreen";
        Intrinsics.g(object3, string3);
        if (n10 == 0 && n9 != 0) {
            n10 = n11;
        } else {
            n10 = 0;
            callback = null;
        }
        if (n10 != 0) {
            n10 = 0;
            callback = null;
        } else {
            n10 = n13;
        }
        ((View)object3).setVisibility(n10);
        callback = ((gl.c0)object2).n;
        object = "tapToLockLayout";
        Intrinsics.g(callback, (String)object);
        n9 = this.i ? 1 : 0;
        if (n9 == 0 || (n9 = (n9 = (int)(this.j ? 1 : 0)) != 0 ? (int)(this.l ? 1 : 0) : (int)(this.k ? 1 : 0)) == 0) {
            n11 = 0;
            string2 = null;
        }
        if (n11 == 0) {
            n12 = n13;
        }
        ((View)callback).setVisibility(n12);
        callback = ((gl.c0)object2).r;
        n11 = this.j ? 1 : 0;
        n11 = n11 != 0 ? com.transsion.baseui.R$string.play_tap_unlock : R$string.home_tv_fullscreen_tap_to_lock;
        string2 = this.getString(n11);
        ((TextView)callback).setText(string2);
        object2 = ((gl.c0)object2).h;
        n10 = this.j ? 1 : 0;
        ((ImageView)object2).setSelected(n10 != 0);
    }

    public static final /* synthetic */ void J0(TvLiveDetailFragment tvLiveDetailFragment, boolean bl) {
        tvLiveDetailFragment.A1(bl);
    }

    public static final /* synthetic */ void K0(TvLiveDetailFragment tvLiveDetailFragment, boolean bl) {
        tvLiveDetailFragment.B1(bl);
    }

    public static final /* synthetic */ void L0(TvLiveDetailFragment tvLiveDetailFragment, boolean bl) {
        tvLiveDetailFragment.F1(bl);
    }

    private final void M0(boolean bl) {
        Object object = this.t1();
        if (object == null) {
            return;
        }
        if ((object = ((Activity)object).getWindow()) == null) {
            return;
        }
        boolean bl2 = bl ^ true;
        WindowCompat.setDecorFitsSystemWindows((Window)object, bl2);
        View view = ((Window)object).getDecorView();
        WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat((Window)object, view);
        if (bl) {
            int n8 = WindowInsetsCompat$Type.systemBars();
            windowInsetsControllerCompat.hide(n8);
            int n9 = 2;
            windowInsetsControllerCompat.setSystemBarsBehavior(n9);
        } else {
            int n10 = WindowInsetsCompat$Type.systemBars();
            windowInsetsControllerCompat.show(n10);
        }
    }

    private final void N0(ORVideoView oRVideoView) {
        TvLiveDetailFragment$d tvLiveDetailFragment$d = this.v;
        oRVideoView.addPlayerListener(tvLiveDetailFragment$d);
    }

    private final void O0() {
        boolean bl;
        this.i = bl = true;
        this.j = false;
        this.k = bl;
        this.l = bl;
        this.requireActivity().setRequestedOrientation(6);
        this.M0(bl);
        this.Q0();
        this.A1(bl);
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("module_name", "full_screen");
        hashMap.put("type", "icon");
        i i8 = hj.i.a;
        ClickType clickType = ClickType.FEATURE;
        i8.q("tv_channel_detail", hashMap, clickType);
    }

    private final void P0() {
        this.i = false;
        this.j = false;
        int n8 = 1;
        this.k = n8;
        this.l = n8;
        this.requireActivity().setRequestedOrientation(n8);
        this.M0(false);
        this.r1();
        HashMap<String, String> hashMap = this.s;
        Object object = this.t;
        ((Handler)((Object)hashMap)).removeCallbacks((Runnable)object);
        hashMap = this.s;
        object = this.u;
        ((Handler)((Object)hashMap)).removeCallbacks((Runnable)object);
        hashMap = new HashMap<String, String>();
        hashMap.put("module_name", "back");
        hashMap.put("type", "icon");
        object = hj.i.a;
        ClickType clickType = ClickType.FEATURE;
        ((i)object).q("tv_channel_detail", hashMap, clickType);
    }

    private final void Q0() {
        Object object = (gl.c0)this.getMViewBinding();
        if (object == null) {
            return;
        }
        Object object2 = ((gl.c0)object).j.getLayoutParams();
        int n8 = object2 instanceof ConstraintLayout$b;
        object2 = n8 != 0 ? (ConstraintLayout$b)object2 : null;
        if (object2 == null) {
            return;
        }
        ((ConstraintLayout$b)object2).I = null;
        ((ConstraintLayout$b)object2).i = 0;
        ((ConstraintLayout$b)object2).j = -1;
        ((ConstraintLayout$b)object2).l = 0;
        ((gl.c0)object).j.setLayoutParams((ViewGroup.LayoutParams)object2);
        object2 = ((gl.c0)object).l;
        Intrinsics.g(object2, "rvChannels");
        n8 = 8;
        ((View)object2).setVisibility(n8);
        object = ((gl.c0)object).m;
        Intrinsics.g(object, "statusBarPlaceholder");
        ((View)object).setVisibility(n8);
        this.I1();
    }

    private final g S0() {
        return (g)this.c.getValue();
    }

    private final void T0() {
        boolean bl = this.i;
        if (bl) {
            this.P0();
        } else {
            FragmentActivity fragmentActivity = this.getActivity();
            if (fragmentActivity != null) {
                fragmentActivity.finish();
            }
        }
    }

    private final void U0() {
        boolean bl = this.m1();
        if (bl) {
            return;
        }
        bl = this.i;
        if (!bl) {
            return;
        }
        bl = this.j;
        boolean bl2 = true;
        if (bl) {
            this.l = bl = this.l ^ bl2;
            this.I1();
            bl = this.l;
            if (bl) {
                this.u1();
            } else {
                Handler handler = this.s;
                Runnable runnable2 = this.u;
                handler.removeCallbacks(runnable2);
            }
            return;
        }
        bl = this.k;
        if (bl) {
            this.W0();
        } else {
            this.A1(bl2);
        }
    }

    private static final void V0(TvLiveDetailFragment tvLiveDetailFragment) {
        boolean bl = tvLiveDetailFragment.i;
        if (bl && (bl = tvLiveDetailFragment.j) && (bl = tvLiveDetailFragment.m)) {
            bl = false;
            tvLiveDetailFragment.l = false;
            tvLiveDetailFragment.I1();
        }
    }

    private final void W0() {
        boolean bl = this.j;
        if (bl) {
            return;
        }
        this.k = false;
        this.l = false;
        Handler handler = this.s;
        Runnable runnable2 = this.t;
        handler.removeCallbacks(runnable2);
        this.I1();
    }

    private static final void X0(TvLiveDetailFragment tvLiveDetailFragment) {
        boolean bl = tvLiveDetailFragment.i;
        if (bl && !(bl = tvLiveDetailFragment.j) && (bl = tvLiveDetailFragment.m)) {
            bl = false;
            tvLiveDetailFragment.k = false;
            tvLiveDetailFragment.I1();
        }
    }

    private final void Y0() {
        View view = this.p;
        if (view != null) {
            int n8 = 8;
            view.setVisibility(n8);
        }
    }

    private static final void Z0(TvLiveDetailFragment tvLiveDetailFragment) {
        String string2 = tvLiveDetailFragment.b;
        if (string2 == null) {
            return;
        }
        tvLiveDetailFragment.S0().k(string2);
    }

    private static final void a1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        boolean bl = tvLiveDetailFragment.i;
        tvLiveDetailFragment.A1(bl);
        tvLiveDetailFragment.T0();
    }

    private static final void b1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        boolean bl = tvLiveDetailFragment.i;
        tvLiveDetailFragment.A1(bl);
        bl = tvLiveDetailFragment.i;
        if (bl) {
            tvLiveDetailFragment.P0();
        } else {
            tvLiveDetailFragment.O0();
        }
    }

    private static final void c1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        boolean bl = tvLiveDetailFragment.i;
        tvLiveDetailFragment.A1(bl);
        tvLiveDetailFragment.n1();
    }

    private static final void d1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        boolean bl = tvLiveDetailFragment.i;
        tvLiveDetailFragment.A1(bl);
        tvLiveDetailFragment.o1();
    }

    private static final void e1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        tvLiveDetailFragment.G1();
    }

    private static final ViewGroup f1(TvLiveDetailFragment object, FragmentActivity fragmentActivity) {
        if ((object = ((TvLiveDetailFragment)object).t1()) != null) {
            int n8 = 0x1020002;
            object = (ViewGroup)fragmentActivity.findViewById(n8);
        } else {
            boolean bl = false;
            object = null;
        }
        return object;
    }

    private static final void g1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        tvLiveDetailFragment.U0();
    }

    private final void h1() {
        Object object = (gl.c0)this.getMViewBinding();
        if (object != null && (object = ((gl.c0)object).j) != null) {
            n n8 = new n(this);
            ((View)object).setOnClickListener(n8);
        }
    }

    private static final void i1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        tvLiveDetailFragment.U0();
    }

    private final void initExposureHelper() {
        b b9 = this.e;
        if (b9 != null) {
            return;
        }
        TvLiveDetailFragment$b tvLiveDetailFragment$b = new TvLiveDetailFragment$b(this);
        b9 = new b(0.6f, tvLiveDetailFragment$b, false, 4, null);
        b9.l(2);
        this.e = b9;
    }

    private final void initPlayer() {
        Object object = this.t1();
        if (object == null) {
            return;
        }
        Object object2 = new a();
        ((a)object2).b();
        this.h = object2;
        object2 = new ORVideoView((Context)object);
        Object object3 = l0.a.s();
        ((ORVideoView)object2).initCreatePlayer((Context)object, (com.transsion.player.orplayer.g)object3);
        object3 = new a0(this, (FragmentActivity)object);
        ((ORVideoView)object2).setActivityContainerCallback((Function0)object3);
        this.N0((ORVideoView)object2);
        object = new b0(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object);
        this.g = object2;
        object = (gl.c0)this.getMViewBinding();
        if (object != null && (object = ((gl.c0)object).j) != null) {
            int n8 = -1;
            object3 = new ViewGroup.LayoutParams(n8, n8);
            ((ViewGroup)object).addView((View)object2, (ViewGroup.LayoutParams)object3);
        }
        this.showLoadingView();
        this.loadData();
    }

    public static /* synthetic */ void j0(View view, View view2) {
        TvLiveDetailFragment.E1(view, view2);
    }

    private static final Unit j1(TvLiveDetailFragment object, TvChannelItem tvChannelItem) {
        String string2;
        boolean bl;
        Object object2 = ((TvLiveDetailFragment)object).t1();
        if (object2 == null) {
            return Unit.a;
        }
        ((PageStatusFragment)object).showContentView();
        if (tvChannelItem == null) {
            object = uh.b.a;
            int n8 = R$string.home_tv_play_error;
            ((b$a)object).d(n8);
            return Unit.a;
        }
        object2 = ((PageStatusFragment)object).getLogViewConfig();
        if (object2 != null && !(bl = ((hj.b)object2).i())) {
            object2 = ((PageStatusFragment)object).getLogViewConfig();
            if (object2 != null) {
                boolean bl2 = true;
                ((hj.b)object2).k(bl2);
            }
            if ((object2 = ((PageStatusFragment)object).getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
                long l8 = System.currentTimeMillis();
                long l9 = ((TvLiveDetailFragment)object).q;
                string2 = String.valueOf(l8 -= l9);
                String string3 = "load_duration";
                object2 = ((HashMap)object2).put(string3, string2);
            }
        }
        object2 = ((TvLiveDetailFragment)object).d;
        string2 = tvChannelItem.getChannelId();
        ((h)object2).H1(string2);
        super.p1(tvChannelItem);
        return Unit.a;
    }

    public static /* synthetic */ Unit k0(TvLiveDetailFragment tvLiveDetailFragment, int n8) {
        return TvLiveDetailFragment.x1(tvLiveDetailFragment, n8);
    }

    private static final Unit k1(TvLiveDetailFragment object, TvChannelListDataBean object2) {
        boolean bl;
        Object object3;
        boolean bl2;
        if (object2 == null) {
            object2 = ((TvLiveDetailFragment)object).d.h0();
            boolean bl22 = ((f)object2).r();
            if (bl22) {
                object = ((TvLiveDetailFragment)object).d.h0();
                ((f)object).v();
            }
            return Unit.a;
        }
        if ((object2 = ((TvChannelListDataBean)object2).getItems()) == null) {
            object2 = CollectionsKt.l();
        }
        if (bl2 = ((g)(object3 = super.S0())).i()) {
            object3 = ((TvLiveDetailFragment)object).d;
            object2 = (Collection)object2;
            ((BaseQuickAdapter)object3).n1((Collection)object2);
        } else {
            object3 = ((TvLiveDetailFragment)object).d;
            object2 = (Collection)object2;
            ((BaseQuickAdapter)object3).q((Collection)object2);
        }
        object2 = ((TvLiveDetailFragment)object).d.h0();
        boolean n8 = ((f)object2).r();
        if (n8) {
            object2 = ((TvLiveDetailFragment)object).d.h0();
            ((f)object2).s();
        }
        if (!(bl = ((g)(object2 = super.S0())).h())) {
            object = ((TvLiveDetailFragment)object).d.h0();
            int n9 = 1;
            bl2 = false;
            object3 = null;
            r6.f.u((f)object, false, n9, null);
        }
        return Unit.a;
    }

    public static /* synthetic */ void l0(TvLiveDetailFragment tvLiveDetailFragment) {
        TvLiveDetailFragment.X0(tvLiveDetailFragment);
    }

    private static final void l1(TvLiveDetailFragment object, BaseQuickAdapter object2, View object3, int n8) {
        int n9;
        Object object4 = "<unused var>";
        Intrinsics.h(object2, (String)object4);
        Intrinsics.h(object3, (String)object4);
        object2 = (TvChannelItem)((TvLiveDetailFragment)object).d.getItem(n8);
        object3 = ((TvChannelItem)object2).getChannelId();
        if (object3 != null && (n9 = object3.length()) != 0) {
            object4 = ((TvLiveDetailFragment)object).a;
            n9 = Intrinsics.c(object3, object4) ? 1 : 0;
            if (n9 != 0) {
                return;
            }
            object4 = new Object();
            if ((object2 = ((TvChannelItem)object2).getStreams()) == null || (object2 = (StreamItem)object2.get(0)) == null || (object2 = ((StreamItem)object2).getUrl()) == null) {
                object2 = "";
            }
            object4.put("content_id", object2);
            object2 = String.valueOf(n8 + 1);
            object4.put("position", object2);
            object2 = hj.i.a;
            ClickType clickType = ClickType.CONTENT;
            ((i)object2).q("tv_channel_detail", (Map)object4, clickType);
            object2 = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("switchChannel channelId=");
            charSequence.append((String)object3);
            charSequence = charSequence.toString();
            ((a$a)object2).c("TvLiveDetailFragment", (String)charSequence, false);
            ((TvLiveDetailFragment)object).a = object3;
            super.S0().j((String)object3);
            return;
        }
        object = uh.b.a;
        int n10 = R$string.home_tv_play_error;
        ((b$a)object).d(n10);
    }

    private final void loadData() {
        g g9;
        long l8;
        this.q = l8 = System.currentTimeMillis();
        String string2 = this.a;
        if (string2 != null) {
            g9 = this.S0();
            g9.j(string2);
        }
        if ((string2 = this.b) != null) {
            g9 = this.S0();
            g9.l(string2);
        }
    }

    public static /* synthetic */ void m0(TvLiveDetailFragment tvLiveDetailFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        TvLiveDetailFragment.l1(tvLiveDetailFragment, baseQuickAdapter, view, n8);
    }

    private final boolean m1() {
        int n8;
        View view = this.p;
        boolean bl = false;
        if (view != null && (n8 = view.getVisibility()) == 0) {
            bl = true;
        }
        return bl;
    }

    public static /* synthetic */ void n0(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        TvLiveDetailFragment.c1(tvLiveDetailFragment, view);
    }

    private final void n1() {
        Navigator navigator = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_PLAY");
        String string2 = this.a;
        navigator = navigator.K("subject_id", string2);
        Context context = this.requireContext();
        Navigator.x(navigator, context, null, 2, null);
    }

    public static /* synthetic */ void o0(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        TvLiveDetailFragment.D1(tvLiveDetailFragment, view);
    }

    private final void o1() {
        Navigator navigator = TheRouter.c("/profile/watch_option");
        Context context = this.requireContext();
        Navigator.x(navigator, context, null, 2, null);
    }

    public static /* synthetic */ ViewGroup p0(TvLiveDetailFragment tvLiveDetailFragment, FragmentActivity fragmentActivity) {
        return TvLiveDetailFragment.f1(tvLiveDetailFragment, fragmentActivity);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void p1(TvChannelItem object) {
        int n8;
        int n9;
        Object object2 = ((TvChannelItem)object).getStreams();
        if (object2 != null && (object2 = (StreamItem)CollectionsKt.k0((List)object2)) != null) {
            object2 = ((StreamItem)object2).getUrl();
        } else {
            n9 = 0;
            object2 = null;
        }
        Object object3 = object2;
        object2 = "TvLiveDetailFragment";
        boolean bl = true;
        if (object3 != null && (n8 = object3.length()) != 0) {
            Object object4 = lg.a.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("playStream url=");
            stringBuilder.append((String)object3);
            String string2 = stringBuilder.toString();
            ((a$a)object4).c((String)object2, string2, false);
            n9 = this.r ? 1 : 0;
            if (n9 != 0) {
                this.r = false;
            } else {
                object2 = this.h;
                if (object2 != null) {
                    ((a)object2).a();
                }
            }
            object2 = this.h;
            if (object2 != null) {
                ((a)object2).f((String)object3);
            }
            this.n = object2 = ((TvChannelItem)object).getTitle();
            this.o = object;
            this.Y0();
            this.F1(bl);
            this.A1(false);
            boolean bl2 = this.i;
            if (bl2 && (object = (gl.c0)this.getMViewBinding()) != null && (object = ((gl.c0)object).p) != null) {
                object2 = this.n;
                ((TextView)object).setText((CharSequence)object2);
            }
            n9 = ((String)object3).hashCode();
            String string3 = String.valueOf(n9);
            int n10 = 28;
            object4 = object;
            object = new e(string3, (String)object3, 0, null, null, n10, null);
            ((e)object).r(bl);
            ((e)object).p(bl);
            ((e)object).s(bl);
            object2 = this.g;
            if (object2 != null) {
                ((ORVideoView)object2).setMediaData((e)object);
                ((ORVideoView)object2).prepare();
                ((ORVideoView)object2).play();
            }
            return;
        }
        a$a a$a = lg.a.a;
        object = ((TvChannelItem)object).getChannelId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("playStream: stream url is empty for channel=");
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        a$a.x((String)object2, (String)object, bl);
        object = uh.b.a;
        n9 = R$string.home_tv_play_error;
        ((b$a)object).d(n9);
    }

    public static /* synthetic */ void q0(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        TvLiveDetailFragment.g1(tvLiveDetailFragment, view);
    }

    private final void q1() {
        Object object = this.h;
        if (object != null) {
            ((a)object).a();
        }
        object = null;
        this.h = null;
        Object object2 = this.g;
        if (object2 != null) {
            this.H1((ORVideoView)object2);
        }
        if ((object2 = this.g) != null) {
            ((ORVideoView)object2).release();
        }
        this.g = null;
        this.m = false;
        this.o = null;
        this.p = null;
        this.F1(false);
        object = this.s;
        object2 = this.t;
        ((Handler)object).removeCallbacks((Runnable)object2);
        object = this.s;
        object2 = this.u;
        ((Handler)object).removeCallbacks((Runnable)object2);
    }

    public static /* synthetic */ void r0(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        TvLiveDetailFragment.a1(tvLiveDetailFragment, view);
    }

    private final void r1() {
        int n8;
        Object object = (gl.c0)this.getMViewBinding();
        if (object == null) {
            return;
        }
        Object object2 = ((gl.c0)object).j.getLayoutParams();
        int n9 = object2 instanceof ConstraintLayout$b;
        object2 = n9 != 0 ? (ConstraintLayout$b)object2 : null;
        if (object2 == null) {
            return;
        }
        ((ConstraintLayout$b)object2).I = "h,16:9";
        ((ConstraintLayout$b)object2).i = n9 = -1;
        ((ConstraintLayout$b)object2).j = n8 = R$id.statusBarPlaceholder;
        ((ConstraintLayout$b)object2).l = n9;
        ((gl.c0)object).j.setLayoutParams((ViewGroup.LayoutParams)object2);
        object2 = ((gl.c0)object).l;
        Intrinsics.g(object2, "rvChannels");
        ((View)object2).setVisibility(0);
        object = ((gl.c0)object).m;
        Intrinsics.g(object, "statusBarPlaceholder");
        ((View)object).setVisibility(0);
        this.I1();
    }

    public static /* synthetic */ void s0(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        TvLiveDetailFragment.b1(tvLiveDetailFragment, view);
    }

    private final void s1() {
        int n8;
        Object object = nh.m.a;
        boolean bl = ((m)object).e();
        if (!bl) {
            return;
        }
        object = this.o;
        if (object != null) {
            this.p1((TvChannelItem)object);
            return;
        }
        object = this.a;
        if (object != null && (n8 = object.length()) != 0) {
            this.S0().j((String)object);
            return;
        }
        object = uh.b.a;
        n8 = R$string.home_tv_play_error;
        ((b$a)object).d(n8);
    }

    public static /* synthetic */ Unit t0(TvLiveDetailFragment tvLiveDetailFragment, TvChannelListDataBean tvChannelListDataBean) {
        return TvLiveDetailFragment.k1(tvLiveDetailFragment, tvChannelListDataBean);
    }

    private final FragmentActivity t1() {
        boolean bl;
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null || (bl = fragmentActivity.isDestroyed()) || (bl = fragmentActivity.isFinishing())) {
            fragmentActivity = null;
        }
        return fragmentActivity;
    }

    public static /* synthetic */ void u0(TvLiveDetailFragment tvLiveDetailFragment) {
        TvLiveDetailFragment.V0(tvLiveDetailFragment);
    }

    private final void u1() {
        Handler handler = this.s;
        Runnable runnable2 = this.u;
        handler.removeCallbacks(runnable2);
        boolean bl = this.i;
        if (bl && (bl = this.j) && (bl = this.m)) {
            handler = this.s;
            runnable2 = this.u;
            long l8 = 3000L;
            handler.postDelayed(runnable2, l8);
        }
    }

    public static /* synthetic */ void v0(TvLiveDetailFragment tvLiveDetailFragment) {
        TvLiveDetailFragment.Z0(tvLiveDetailFragment);
    }

    private final void v1() {
        Handler handler = this.s;
        Runnable runnable2 = this.t;
        handler.removeCallbacks(runnable2);
        boolean bl = this.i;
        if (bl && !(bl = this.j) && (bl = this.m)) {
            handler = this.s;
            runnable2 = this.t;
            long l8 = 3000L;
            handler.postDelayed(runnable2, l8);
        }
    }

    public static /* synthetic */ void w0(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        TvLiveDetailFragment.C1(tvLiveDetailFragment, view);
    }

    private final void w1() {
        this.initExposureHelper();
        Object object = this.d;
        Object object2 = new z(this);
        ((h)object).G1((Function1)object2);
        object = (gl.c0)this.getMViewBinding();
        if (object != null && (object = ((gl.c0)object).l) != null) {
            Context context = ((View)object).getContext();
            object2 = new NpaLinearLayoutManager(context);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            ((RecyclerView)object).setItemAnimator(null);
            object2 = this.d;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            object2 = this.e;
            if (object2 != null) {
                ((RecyclerView)object).removeOnScrollListener((RecyclerView$r)object2);
                ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object2);
            }
        }
    }

    public static /* synthetic */ void x0(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        TvLiveDetailFragment.d1(tvLiveDetailFragment, view);
    }

    private static final Unit x1(TvLiveDetailFragment object, int n8) {
        boolean bl;
        Object object2 = (gl.c0)((PageStatusFragment)object).getMViewBinding();
        Object object3 = null;
        if (object2 != null && (object2 = ((gl.c0)object2).l) != null) {
            object2 = ((RecyclerView)object2).getLayoutManager();
        } else {
            bl = false;
            object2 = null;
        }
        boolean bl2 = object2 instanceof LinearLayoutManager;
        if (bl2) {
            object3 = object2;
            object3 = (LinearLayoutManager)object2;
        }
        if (object3 != null && (object = ((TvLiveDetailFragment)object).e) != null) {
            bl = true;
            ((b)object).h((LinearLayoutManager)object3, n8, bl);
        }
        return Unit.a;
    }

    public static /* synthetic */ void y0(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        TvLiveDetailFragment.i1(tvLiveDetailFragment, view);
    }

    private final void y1() {
        gl.c0 c02 = (gl.c0)this.getMViewBinding();
        if (c02 == null) {
            return;
        }
        RecyclerView recyclerView = c02.l;
        Intrinsics.g(recyclerView, "rvChannels");
        int n8 = recyclerView.getPaddingBottom();
        ConstraintLayout constraintLayout = c02.b();
        t t8 = new t(recyclerView, n8);
        ViewCompat.setOnApplyWindowInsetsListener(constraintLayout, t8);
        ViewCompat.requestApplyInsets(c02.b());
    }

    public static /* synthetic */ void z0(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        TvLiveDetailFragment.e1(tvLiveDetailFragment, view);
    }

    private static final WindowInsetsCompat z1(RecyclerView recyclerView, int n8, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.h(view, "<unused var>");
        Intrinsics.h(windowInsetsCompat, "insets");
        int n9 = WindowInsetsCompat$Type.navigationBars();
        n9 = windowInsetsCompat.getInsets((int)n9).d;
        int n10 = recyclerView.getPaddingLeft();
        int n11 = recyclerView.getPaddingTop();
        int n12 = recyclerView.getPaddingRight();
        recyclerView.setPadding(n10, n11, n12, n8 += n9);
        return windowInsetsCompat;
    }

    public gl.c0 R0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = gl.c0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public View getLoadingView() {
        LayoutInflater layoutInflater = LayoutInflater.from(this.requireContext());
        int n8 = R$layout.default_tv_live_detail_skeleton_drawing_layout;
        FrameLayout frameLayout = this.getFlStateView();
        return layoutInflater.inflate(n8, (ViewGroup)frameLayout, false);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        Object object = (gl.c0)this.getMViewBinding();
        if (object == null) {
            return;
        }
        Object object2 = ((gl.c0)object).f;
        View.OnClickListener onClickListener = new f0(this);
        ((View)object2).setOnClickListener(onClickListener);
        object2 = ((gl.c0)object).g;
        onClickListener = new o(this);
        ((View)object2).setOnClickListener(onClickListener);
        object2 = ((gl.c0)object).c;
        onClickListener = new p(this);
        ((View)object2).setOnClickListener(onClickListener);
        object2 = ((gl.c0)object).d;
        onClickListener = new q(this);
        ((View)object2).setOnClickListener(onClickListener);
        object = ((gl.c0)object).n;
        object2 = new r(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.d.h0();
        object2 = new s(this);
        ((f)object).D((p6.f)object2);
        object = new TvLiveDetailFragment$c(this);
        this.requireActivity().getOnBackPressedDispatcher().i(this, (androidx.activity.u)object);
    }

    public void initViewData() {
        Object object = (gl.c0)this.getMViewBinding();
        if (object != null && (object = ((gl.c0)object).m) != null && (object = ((View)object).getLayoutParams()) != null) {
            int n8;
            ((ViewGroup.LayoutParams)object).height = n8 = com.blankj.utilcode.util.d.c();
        }
        if ((object = (gl.c0)this.getMViewBinding()) != null && (object = ((gl.c0)object).m) != null) {
            ((View)object).requestLayout();
        }
        this.w1();
        this.y1();
        this.initPlayer();
        this.h1();
        this.I1();
    }

    public void initViewModel() {
        Object object = this.S0().e();
        Object object2 = this.getViewLifecycleOwner();
        Function1 function1 = new c0(this);
        TvLiveDetailFragment$e tvLiveDetailFragment$e = new TvLiveDetailFragment$e(function1);
        ((LiveData)object).j((androidx.lifecycle.u)object2, tvLiveDetailFragment$e);
        object = this.S0().f();
        object2 = this.getViewLifecycleOwner();
        function1 = new d0(this);
        tvLiveDetailFragment$e = new TvLiveDetailFragment$e(function1);
        ((LiveData)object).j((androidx.lifecycle.u)object2, tvLiveDetailFragment$e);
        object = this.d;
        object2 = new e0(this);
        ((BaseQuickAdapter)object).w1((d)object2);
    }

    public boolean isRegisteDeviceKeyMonitor() {
        return true;
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("tv_channel_detail", false, 2, null);
        return b9;
    }

    public void onDestroyView() {
        b b9;
        boolean bl = this.i;
        if (bl) {
            this.P0();
        } else {
            bl = false;
            b9 = null;
            this.M0(false);
        }
        super.onDestroyView();
        this.q1();
        b9 = this.e;
        if (b9 != null) {
            b9.e();
        }
        this.e = null;
    }

    public void onResume() {
        boolean bl;
        super.onResume();
        boolean bl2 = this.i;
        this.M0(bl2);
        Object object = this.g;
        if (!(object != null && (bl2 = ((ORVideoView)object).isComplete()) == (bl = true) || (bl2 = this.m1()))) {
            a a9;
            object = this.g;
            if (object != null) {
                ((ORVideoView)object).play();
            }
            if ((object = this.o) != null && (object = ((TvChannelItem)object).getStreams()) != null && (object = (StreamItem)CollectionsKt.k0((List)object)) != null && (object = ((StreamItem)object).getUrl()) != null && (a9 = this.h) != null) {
                a9.f((String)object);
            }
        }
        if (bl2 = this.i) {
            this.v1();
            this.u1();
        }
    }

    public void onStop() {
        boolean bl;
        boolean bl2;
        super.onStop();
        Object object = this.g;
        if (object != null) {
            ((ORVideoView)object).pause();
        }
        if ((object = this.e) != null) {
            ((b)object).e();
        }
        object = this.s;
        Runnable runnable2 = this.t;
        ((Handler)object).removeCallbacks(runnable2);
        object = this.s;
        runnable2 = this.u;
        ((Handler)object).removeCallbacks(runnable2);
        object = this.getActivity();
        if (object != null && (bl2 = ((Activity)object).isFinishing()) == (bl = true)) {
            this.q1();
        } else {
            object = this.h;
            if (object != null) {
                ((a)object).a();
            }
        }
    }

    public void receiveArguments() {
        Object object = this.getArguments();
        String string2 = null;
        if (object != null) {
            String string3 = "channelId";
            object = ((BaseBundle)object).getString(string3);
        } else {
            object = null;
        }
        this.a = object;
        object = this.getArguments();
        if (object != null) {
            string2 = ((BaseBundle)object).getString("countryCode");
        }
        this.b = string2;
    }

    public void retryLoadData() {
        this.loadData();
    }
}

