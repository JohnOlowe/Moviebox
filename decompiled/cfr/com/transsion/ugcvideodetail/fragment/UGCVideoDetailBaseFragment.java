/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.u;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.ad.strategy.d;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.player.orplayer.g;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment$a;
import com.transsion.ugcvideodetail.fragment.i0;
import com.transsion.ugcvideodetail.fragment.j0;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailPlayListView;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView;
import fo.a;
import hj.i;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import ox.b;
import ox.c;
import ox.e;

public abstract class UGCVideoDetailBaseFragment
extends PageStatusFragment
implements yn.a {
    private String a;
    private String b;
    private String c;
    private LongVodUiType d;
    private a e;
    private com.transsion.ugcvideodetail.hepler.e f;
    private Function0 g;
    private String h;
    private String i;
    private String j;
    private long k;
    private NativeCardPageAdHelper l;
    private boolean m;

    public UGCVideoDetailBaseFragment() {
        Object object;
        this.d = object = LongVodUiType.MIDDLE;
        object = UUID.randomUUID().toString();
        Intrinsics.g(object, "toString(...)");
        this.h = object;
    }

    private static final void G0(UGCVideoDetailBaseFragment e9, View object) {
        object = ((UGCVideoDetailBaseFragment)e9).e;
        if (object != null) {
            object = FloatActionType.BACK;
            boolean bl = ((UGCVideoDetailBaseFragment)e9).V0((FloatActionType)((Object)object));
            if (!bl && (e9 = ((Fragment)e9).getActivity()) != null) {
                ((Activity)((Object)e9)).finish();
            }
        } else if ((e9 = ((Fragment)e9).getActivity()) != null) {
            ((Activity)((Object)e9)).finish();
        }
    }

    private final void I0() {
        Object object = (qv.i)this.getMViewBinding();
        if (object != null && (object = ((qv.i)object).b()) != null) {
            j0 j02 = new j0(this);
            ((View)object).post(j02);
        }
    }

    private static final void J0(UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment) {
        FragmentActivity fragmentActivity = uGCVideoDetailBaseFragment.getActivity();
        if (fragmentActivity != null) {
            b b9 = ox.b.a.c();
            String string2 = uGCVideoDetailBaseFragment.B0();
            String string3 = uGCVideoDetailBaseFragment.b;
            String string4 = uGCVideoDetailBaseFragment.x0();
            String string5 = uGCVideoDetailBaseFragment.w0();
            b9.e(fragmentActivity, string2, string3, string4, string5);
        }
    }

    public static /* synthetic */ void j0(UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        UGCVideoDetailBaseFragment.G0(uGCVideoDetailBaseFragment, view);
    }

    public static /* synthetic */ void k0(UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment) {
        UGCVideoDetailBaseFragment.J0(uGCVideoDetailBaseFragment);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void n0(FragmentManager var1_1) {
        block6: {
            block7: {
                block5: {
                    try {
                        var1_1 = var1_1.y0();
                        var2_4 = "getFragments(...)";
                        Intrinsics.g(var1_1, (String)var2_4);
                        var1_1 = (Iterable)var1_1;
                        var1_1 = var1_1.iterator();
lbl7:
                        // 5 sources

                        while (var3_5 = var1_1.hasNext()) {
                            var2_4 = var1_1.next();
                            break block5;
                        }
                        return;
                    }
                    catch (Exception var1_2) {
                        var6_8 = var1_2;
                        break block6;
                    }
                }
                var4_6 = (var2_4 = (Fragment)var2_4) instanceof BaseBottomDialogFragment;
                if (var4_6 == 0) break block7;
                {
                    var2_4 = (BaseBottomDialogFragment)var2_4;
                    var4_6 = 1;
                    var5_7 /* !! */  = null;
                    var6_8 = null;
                    BaseBottomDialogFragment.m0((BaseBottomDialogFragment)var2_4, false, var4_6, null);
                    ** GOTO lbl7
                }
            }
            var4_6 = var2_4 instanceof DialogFragment;
            if (var4_6 == 0) ** GOTO lbl7
            var7_9 = var2_4;
            {
                var7_9 = (DialogFragment)var2_4;
                var4_6 = var7_9.isAdded();
                if (var4_6 == 0) ** GOTO lbl7
                var2_4 = (DialogFragment)var2_4;
                var2_4.dismissAllowingStateLoss();
                ** GOTO lbl7
            }
        }
        var2_4 = lg.a.a;
        var7_9 = this.getTAG();
        var1_3 = var1_2.getMessage();
        var5_7 /* !! */  = new StringBuilder();
        var5_7 /* !! */ .append("dismissDialogsInFragmentManager error: ");
        var5_7 /* !! */ .append(var1_3);
        var5_7 /* !! */  = var5_7 /* !! */ .toString();
        var8_10 = 8;
        a$a.k((a$a)var2_4, (String)var7_9, (String)var5_7 /* !! */ , var6_8, false, var8_10, null);
    }

    public static /* synthetic */ void p0(UGCVideoDetailBaseFragment object, go.a a9, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                a9 = null;
            }
            ((UGCVideoDetailBaseFragment)object).o0(a9);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: feedback");
        throw object;
    }

    public String A0() {
        return this.i;
    }

    protected String B0() {
        return null;
    }

    public String C0() {
        return this.h;
    }

    protected final String D0() {
        return this.b;
    }

    public qv.i E0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = qv.i.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    protected abstract void F0();

    protected abstract void H0();

    protected final void K0(String object) {
        boolean bl = this.m;
        if (bl) {
            return;
        }
        Object object2 = (qv.i)this.getMViewBinding();
        if (object2 != null && (object2 = ((qv.i)object2).m) != null) {
            Object object3;
            boolean bl2;
            this.m = bl2 = true;
            jg.c.g((View)object2);
            NativeCardPageAdHelper nativeCardPageAdHelper = this.l;
            if (nativeCardPageAdHelper != null && (nativeCardPageAdHelper = nativeCardPageAdHelper.G((String)(object3 = "StreamingMediaContentScene"))) != null) {
                object3 = com.transsion.ad.strategy.d.a;
                object = ((d)object3).a((String)object);
                if ((object = nativeCardPageAdHelper.F((Map)object)) != null) {
                    ((NativeCardPageAdHelper)object).u((NativeCardPageView)object2);
                }
            }
        }
    }

    public final void L0() {
        Object object = ox.c.a;
        Object object2 = this.e;
        object2 = object2 != null ? object2.getPlayer() : null;
        boolean bl = ((c)object).c((g)object2);
        if (!bl && (object = this.e) != null) {
            object.release();
        }
        if ((object = this.e) != null) {
            object.onPageDestroy();
        }
    }

    public void M0() {
        long l8;
        this.k = l8 = System.currentTimeMillis();
        a$a a$a = lg.a.a;
        String string2 = this.getTAG();
        l8 = this.k;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("resetPageLoadStartTime: ");
        charSequence.append(l8);
        charSequence = charSequence.toString();
        a$a.f(a$a, string2, (String)charSequence, false, 4, null);
    }

    protected final void N0(com.transsion.ugcvideodetail.hepler.e e9) {
        this.f = e9;
    }

    protected final void O0(LongVodUiType longVodUiType) {
        Intrinsics.h((Object)longVodUiType, "<set-?>");
        this.d = longVodUiType;
    }

    protected final void P0(a a9) {
        this.e = a9;
    }

    public void Q0(String string2) {
        this.j = string2;
    }

    public void R(Function0 function0) {
        this.g = function0;
    }

    public void R0(String string2) {
        this.i = string2;
    }

    public void S0(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.h = string2;
    }

    protected final void T0(String string2) {
        this.b = string2;
    }

    protected final void U0(String string2) {
        this.c = string2;
    }

    protected boolean V0(FloatActionType floatActionType) {
        Intrinsics.h((Object)floatActionType, "actionType");
        return false;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public abstract String getTAG();

    public void initListener() {
        Object object = (qv.i)this.getMViewBinding();
        if (object != null && (object = ((qv.i)object).i) != null) {
            i0 i02 = new i0(this);
            ((View)object).setOnClickListener(i02);
        }
    }

    public void initViewData() {
        Object object;
        Object object2 = (qv.i)this.getMViewBinding();
        if (object2 != null && (object2 = ((qv.i)object2).r) != null) {
            object = ((View)object2).getLayoutParams();
            if (object != null) {
                int n8;
                object = (ConstraintLayout$b)object;
                ((ViewGroup.MarginLayoutParams)object).height = n8 = com.blankj.utilcode.util.d.c();
                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
            } else {
                object2 = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                throw object2;
            }
        }
        object = v.a(this);
        this.l = object2 = new NativeCardPageAdHelper((LifecycleCoroutineScope)object);
        object2 = new UGCVideoDetailBaseFragment$a(this);
        this.requireActivity().getOnBackPressedDispatcher().i(this, (u)object2);
        this.F0();
        this.H0();
        this.q0();
        this.I0();
    }

    protected final void l0() {
        long l8 = this.k;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            String string2;
            Object object;
            l8 = System.currentTimeMillis();
            l9 = this.k;
            l8 -= l9;
            Object object2 = this.getLogViewConfig();
            if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
                object = "load_duration";
                string2 = String.valueOf(l8);
                object2 = ((HashMap)object2).put(object, string2);
            }
            object = lg.a.a;
            string2 = this.getTAG();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("load_duration: ");
            ((StringBuilder)object2).append(l8);
            String string3 = " ms";
            ((StringBuilder)object2).append(string3);
            String string4 = ((StringBuilder)object2).toString();
            int n8 = 4;
            a$a.f((a$a)object, string2, string4, false, n8, null);
        }
    }

    protected final void m0() {
        block6: {
            Object object = this.getChildFragmentManager();
            Object object2 = "getChildFragmentManager(...)";
            Intrinsics.g(object, (String)object2);
            this.n0((FragmentManager)object);
            object = this.getActivity();
            if (object == null) break block6;
            object = ((FragmentActivity)object).getSupportFragmentManager();
            if (object == null) break block6;
            try {
                this.n0((FragmentManager)object);
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                object2 = lg.a.a;
                String string2 = this.getTAG();
                String string3 = exception.getMessage();
                CharSequence charSequence = new StringBuilder();
                charSequence.append("dismissAllDialogs error: ");
                charSequence.append(string3);
                charSequence = charSequence.toString();
                int n8 = 8;
                a$a.k((a$a)object2, string2, (String)charSequence, exception2, false, n8, null);
            }
        }
    }

    public hj.b newLogViewConfig() {
        String string2 = this.x0();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    protected void o0(go.a object) {
        object = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_PLAY");
        String string2 = this.b;
        object = ((Navigator)object).K("ugc_video_id", string2);
        Context context = this.requireContext();
        Navigator.x((Navigator)object, context, null, 2, null);
    }

    public void onDestroy() {
        super.onDestroy();
        this.setMViewBinding(null);
        NativeCardPageAdHelper nativeCardPageAdHelper = this.l;
        if (nativeCardPageAdHelper != null) {
            nativeCardPageAdHelper.x();
        }
        this.l = null;
    }

    public void onHiddenChanged(boolean bl) {
        Object object;
        super.onHiddenChanged(bl);
        if (bl && (object = (qv.i)this.getMViewBinding()) != null && (object = ((qv.i)object).n) != null) {
            ((UGCVideoDetailPlayListView)object).clearExposureCache();
        }
    }

    public void onHomeClick() {
        super.onHomeClick();
        a$a.f(lg.a.a, "VideoFloat", "StreamDetail onHomeClick", false, 4, null);
        FloatActionType floatActionType = FloatActionType.HOME;
        this.V0(floatActionType);
    }

    public void onPause() {
        super.onPause();
        Object object = this.l;
        if (object != null) {
            ((NativeCardPageAdHelper)object).C();
        }
        if ((object = (qv.i)this.getMViewBinding()) != null && (object = ((qv.i)object).n) != null) {
            ((UGCVideoDetailPlayListView)object).clearExposureCache();
        }
    }

    public void onPictureInPictureModeChanged(boolean bl) {
        a a9;
        Object object;
        super.onPictureInPictureModeChanged(bl);
        if (bl) {
            boolean bl2;
            object = this.getActivity();
            if (object != null && !(bl2 = ((Activity)object).isDestroyed()) && !(bl2 = ((Activity)object).isFinishing())) {
                int n8;
                int n9;
                px.a a10 = this.u0();
                if (a10 != null && (n9 = Build.VERSION.SDK_INT) >= (n8 = 31)) {
                    a$a a$a = lg.a.a;
                    int n10 = 4;
                    String string2 = "VideoFloat-pip";
                    String string3 = "onPictureInPictureModeChanged stream--- updateData==2";
                    a$a.f(a$a, string2, string3, false, n10, null);
                    e e9 = ox.e.a.b();
                    e9.h((FragmentActivity)object, a10);
                }
            } else {
                return;
            }
        }
        ox.e.a.b().onPipModeChanged(bl);
        object = this.e;
        if (object != null) {
            object.onPipModeChanged(bl);
        }
        if (!bl && (a9 = this.e) != null) {
            a9.exitFullScreen();
        }
    }

    public void onRecentClick() {
        super.onRecentClick();
        a$a.f(lg.a.a, "VideoFloat", "StreamDetail onRecentClick", false, 4, null);
        FloatActionType floatActionType = FloatActionType.HOME;
        this.V0(floatActionType);
    }

    public void onResume() {
        super.onResume();
        a a9 = this.e;
        if (a9 != null) {
            a9.onViewResume();
        }
    }

    public void onStop() {
        super.onStop();
        Object object = this.e;
        if (object != null) {
            object.onSaveHistory();
        }
        object = ox.c.a;
        Object object2 = this.e;
        object2 = object2 != null ? object2.getPlayer() : null;
        boolean bl = ((c)object).c((g)object2);
        if (!bl && (object = this.e) != null) {
            object.onViewPause();
        }
    }

    protected abstract void q0();

    protected final Function0 r0() {
        return this.g;
    }

    public void receiveArguments() {
        Object object;
        String string2;
        long l8;
        super.receiveArguments();
        this.k = l8 = System.currentTimeMillis();
        Object object2 = hj.i.a.i();
        this.a = object2;
        object2 = this.getLogViewConfig();
        if (object2 != null) {
            string2 = this.a;
            ((hj.b)object2).j(string2);
        }
        object2 = this.getArguments();
        string2 = "parent_track_id";
        object2 = object2 != null ? ((BaseBundle)object2).getString(string2) : null;
        this.R0((String)object2);
        object2 = this.getLogViewConfig();
        if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
            object = "track_id";
            String string3 = this.C0();
            object2 = ((HashMap)object2).put(object, string3);
        }
        if ((object2 = this.A0()) != null && (object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = (String)((HashMap)object).put(string2, object2);
        }
    }

    protected final com.transsion.ugcvideodetail.hepler.e s0() {
        return this.f;
    }

    protected final LongVodUiType t0() {
        return this.d;
    }

    protected abstract px.a u0();

    protected final String v0() {
        return this.a;
    }

    public String w0() {
        return null;
    }

    public abstract String x0();

    protected final a y0() {
        return this.e;
    }

    public String z0() {
        return this.j;
    }
}

