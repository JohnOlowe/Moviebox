/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.RemoteAction;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.PowerManager;
import android.util.Rational;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import cf.f;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.permissionx.guolindev.callback.PermissionDialogClickType;
import com.permissionx.guolindev.dialog.RationaleDialog;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.videofloat.R$mipmap;
import com.transsion.videofloat.R$string;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.bean.FloatPlayType;
import com.transsion.videofloat.dialog.VideoFloatPermissionDialog;
import com.transsion.videofloat.manager.VideoPipManagerImp$a;
import com.transsion.videofloat.manager.VideoPipManagerImp$b;
import com.transsion.videofloat.manager.VideoPipManagerImp$c;
import com.transsion.videofloat.manager.VideoPipManagerImp$closePip$1$1;
import com.transsion.videofloat.manager.VideoPipManagerImp$pipActionReceiver$1;
import com.transsion.videofloat.manager.c;
import com.transsion.videofloat.manager.l;
import com.transsion.videofloat.manager.m;
import com.transsion.videofloat.manager.n;
import com.transsion.videofloat.manager.o;
import com.transsion.videofloat.manager.p;
import com.transsion.videofloat.manager.q;
import com.transsion.videofloat.manager.r;
import com.transsion.videofloat.manager.s;
import com.transsion.videofloat.manager.t;
import com.transsion.videofloat.manager.u;
import com.transsion.videofloat.manager.v;
import com.transsion.videofloat.manager.w;
import com.transsion.videofloat.manager.x;
import com.transsion.videofloat.manager.y;
import com.transsion.videofloat.manager.z;
import ih.b;
import java.util.HashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import ox.e;
import ox.e$b;
import ye.a;

public final class VideoPipManagerImp
implements e {
    public static final VideoPipManagerImp$a v;
    private final String b;
    private FragmentActivity c;
    private px.a d;
    private PowerManager.WakeLock e;
    private g f;
    private ORPlayerView g;
    private ViewGroup h;
    private ViewGroup i;
    private ViewGroup j;
    private float k;
    private Rect l;
    private int m;
    private boolean n;
    private boolean o;
    private VideoPipManagerImp$b p;
    private boolean q;
    private boolean r;
    private final VideoPipManagerImp$pipActionReceiver$1 s;
    private boolean t;
    private boolean u;

    static {
        VideoPipManagerImp$a videoPipManagerImp$a;
        v = videoPipManagerImp$a = new VideoPipManagerImp$a(null);
    }

    public VideoPipManagerImp() {
        Object object = VideoPipManagerImp.class.getSimpleName();
        this.b = object;
        this.k = 16.0f;
        this.s = object = new VideoPipManagerImp$pipActionReceiver$1(this);
        this.u = true;
    }

    public static final /* synthetic */ void A(VideoPipManagerImp videoPipManagerImp, ORPlayerView oRPlayerView) {
        videoPipManagerImp.g = oRPlayerView;
    }

    public static final /* synthetic */ void B(VideoPipManagerImp videoPipManagerImp, ViewGroup viewGroup) {
        videoPipManagerImp.i = viewGroup;
    }

    public static final /* synthetic */ void C(VideoPipManagerImp videoPipManagerImp, ViewGroup viewGroup) {
        videoPipManagerImp.h = viewGroup;
    }

    private final RemoteAction D(Context object, int n8, int n9, int n10, int n11) {
        com.transsion.videofloat.manager.n.a();
        Icon icon = Icon.createWithResource((Context)object, n8);
        String string2 = Utils.a().getString(n9);
        String string3 = Utils.a().getString(n9);
        Intent intent = new Intent("pip_action_control");
        Intent intent2 = intent.putExtra("control_type", n11);
        object = PendingIntent.getBroadcast((Context)object, n10, intent2, 0x4000000);
        return com.transsion.videofloat.manager.m.a(icon, string2, string3, (PendingIntent)object);
    }

    private static final Unit E(VideoPipManagerImp videoPipManagerImp, FragmentActivity fragmentActivity, px.a a9, FloatActionType floatActionType, boolean bl) {
        if (bl) {
            videoPipManagerImp.F(fragmentActivity, a9, floatActionType);
        }
        return Unit.a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void F(FragmentActivity var1_1, px.a var2_3, FloatActionType var3_4) {
        block20: {
            block19: {
                block18: {
                    block17: {
                        var4_5 = false;
                        var5_6 = null;
                        this.r = false;
                        var6_7 = this.n;
                        var7_8 = "VideoFloat-pip";
                        var8_9 = true;
                        if (var6_7 && (var6_7 = com.transsion.version.update.f.a((FragmentActivity)var1_1))) {
                            var1_1 = lg.a.a;
                            var2_3 = this.b;
                            var3_4 /* !! */  = new StringBuilder();
                            var3_4 /* !! */ .append((String)var2_3);
                            var3_4 /* !! */ .append(" enterPip--- \u5df2\u7ecf\u8fdb\u5165\uff0c\u65e0\u9700\u91cd\u590d\u8c03\u7528}");
                            var2_3 = var3_4 /* !! */ .toString();
                            var1_1.u(var7_8, (String)var2_3, var8_9);
                            return;
                        }
                        var9_10 /* !! */  = FloatActionType.ICON;
                        var10_11 = 0;
                        var11_12 = null;
                        if (var3_4 /* !! */  != var9_10 /* !! */  && !(var6_7 = Intrinsics.c(var1_1, (Object)(var9_10 /* !! */  = this.c)))) {
                            var9_10 /* !! */  = var1_1.getClass().getSimpleName();
                            var12_13 = this.c;
                            if (var12_13 != null) {
                                var12_13 = var12_13.getClass().getSimpleName();
                            } else {
                                var13_14 = false;
                                var12_13 = null;
                            }
                            var6_7 = Intrinsics.c((Object)var9_10 /* !! */ , var12_13);
                            if (var6_7) {
                                var5_6 = lg.a.a;
                                var9_10 /* !! */  = this.b;
                                var11_12 = this.c;
                                var12_13 = new StringBuilder();
                                var12_13.append((String)var9_10 /* !! */ );
                                var12_13.append(" \u4e0d\u662f\u76f8\u540c\u9875\u9762, pip activity:");
                                var12_13.append(var11_12);
                                var12_13.append(", cur activity:");
                                var12_13.append(var1_1);
                                var9_10 /* !! */  = var12_13.toString();
                                var5_6.u(var7_8, (String)var9_10 /* !! */ , var8_9);
                                var5_6 = FloatActionType.BACK;
                                if (var3_4 /* !! */  == var5_6) {
                                    var2_3 = var2_3.f();
                                    var2_3.release();
                                    var1_1.finish();
                                }
                                return;
                            }
                        }
                        if (var3_4 /* !! */  != (var9_10 /* !! */  = FloatActionType.HOME) && (var12_13 = this.c) != null && !(var13_14 = Intrinsics.c(var1_1, var12_13))) {
                            var12_13 = lg.a.a;
                            var14_15 = this.b;
                            var15_16 = new StringBuilder();
                            var15_16.append((String)var14_15);
                            var15_16.append(" \u4e3b\u52a8\u8fdb\u5165\u7684\uff0c\u4e0d\u662f\u540c\u4e00\u4e2aactivity\uff0c\u9700\u8981\u5173\u95ed\u4e0a\u4e00\u4e2apip");
                            var14_15 = var15_16.toString();
                            var12_13.u(var7_8, (String)var14_15, var8_9);
                            this.n = false;
                            e$b.b(this, null, (int)var8_9, null);
                            var12_13 = this.f;
                            if (var12_13 != null) {
                                var12_13.release();
                            }
                            this.f = null;
                            this.G();
                        }
                        this.f = null;
                        this.g = null;
                        this.h = null;
                        this.c = var1_1;
                        this.d = var2_3;
                        this.N();
                        var12_13 = lg.a.a;
                        var14_15 = this.b;
                        var15_16 = var2_3.f();
                        var16_17 = var15_16.isPlaying();
                        var17_18 = new StringBuilder();
                        var17_18.append((String)var14_15);
                        var17_18.append(" enterPip---, isPlaying:");
                        var17_18.append(var16_17);
                        var14_15 = var17_18.toString();
                        var12_13.u(var7_8, (String)var14_15, var8_9);
                        try {
                            var14_15 = Result.Companion;
                            this.f = var14_15 = var2_3.f();
                            this.g = var14_15 = var2_3.l();
                            var14_15 = "1------enterPictureInPictureMode ----";
                            var12_13.c(var7_8, (String)var14_15, var8_9);
                            this.h = var14_15 = var2_3.u();
                            var18_19 = this.o;
                            if (var18_19 == 0) {
                                this.o = var8_9;
                                var14_15 = var2_3.u();
                                if (var14_15 == null) break block17;
                                var14_15 = var14_15.getParent();
                                break block18;
                            }
                            ** GOTO lbl125
                        }
                        catch (Throwable var1_2) {
                            break block19;
                        }
                    }
                    var18_19 = 0;
                    var14_15 = null;
                }
                var16_17 = var14_15 instanceof ViewGroup;
                if (!var16_17) ** GOTO lbl114
                {
                    block21: {
                        var14_15 = (ViewGroup)var14_15;
                        break block21;
lbl114:
                        // 1 sources

                        var18_19 = 0;
                        var14_15 = null;
                    }
                    this.i = var14_15;
                    var14_15 = var2_3.l();
                    var14_15 = var14_15.getParent();
                }
                var16_17 = var14_15 instanceof ViewGroup;
                if (!var16_17) ** GOTO lbl124
                var11_12 = var14_15;
                {
                    var11_12 = (ViewGroup)var14_15;
lbl124:
                    // 2 sources

                    this.j = (ViewGroup)var11_12;
lbl125:
                    // 2 sources

                    if ((var10_11 = Build.VERSION.SDK_INT) < (var18_19 = 31) || var3_4 /* !! */  != var9_10 /* !! */ ) ** GOTO lbl129
                    var1_1 = " >=android12 ---2 wait auto into";
                }
                {
                    var12_13.i(var7_8, (String)var1_1, var8_9);
                    ** GOTO lbl140
lbl129:
                    // 1 sources

                    var3_4 /* !! */  = var2_3.i();
                    if (var3_4 /* !! */  != (var9_10 /* !! */  = FloatPlayType.SHORT_TV)) ** GOTO lbl-1000
                    var4_5 = var8_9;
                }
lbl-1000:
                // 2 sources

                {
                    var2_3 = var2_3.f();
                    var19_20 = var2_3.isPlaying();
                    if ((var2_3 = this.a((FragmentActivity)var1_1, var4_5, var19_20, (ViewGroup)(var3_4 /* !! */  = this.j))) != null) {
                        com.transsion.videofloat.manager.u.a((FragmentActivity)var1_1, (PictureInPictureParams)var2_3);
                    }
                    var2_3 = "enterPipNext ----";
                    var12_13.i(var7_8, (String)var2_3, var8_9);
                    this.K((FragmentActivity)var1_1);
lbl140:
                    // 2 sources

                    var1_1 = Unit.a;
                    var1_1 = Result.constructor-impl(var1_1);
                    break block20;
                }
            }
            var2_3 = Result.Companion;
            var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        }
        var1_1 = Result.exceptionOrNull-impl(var1_1);
        if (var1_1 != null) {
            var2_3 = lg.a.a;
            var3_4 /* !! */  = this.b;
            var5_6 = new StringBuilder();
            var5_6.append((String)var3_4 /* !! */ );
            var3_4 /* !! */  = " error:";
            var5_6.append((String)var3_4 /* !! */ );
            var5_6.append(var1_1);
            var5_6.append("}");
            var1_1 = var5_6.toString();
            var2_3.i(var7_8, (String)var1_1, var8_9);
            this.L();
        }
    }

    private final void G() {
        Object object;
        Object object2 = this.c;
        boolean bl = object2 instanceof c;
        if (bl) {
            object = "null cannot be cast to non-null type com.transsion.videofloat.manager.IVideoPipView";
            Intrinsics.f(object2, (String)object);
            object2 = (c)object2;
            object2.j();
        }
        if ((object2 = this.e) != null) {
            ((PowerManager.WakeLock)object2).release();
        }
        object2 = null;
        this.e = null;
        object = this.c;
        if (object != null) {
            ((Activity)object).finish();
        }
        this.c = null;
        this.o = false;
    }

    private final void H(boolean bl) {
        long l8;
        g g9;
        a$a a$a = lg.a.a;
        String string2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" -- forward :");
        stringBuilder.append(bl);
        string2 = stringBuilder.toString();
        boolean bl2 = true;
        String string3 = "VideoFloat-pip";
        a$a.u(string3, string2, bl2);
        int n8 = 10000;
        long l9 = 0L;
        if (bl) {
            g9 = this.f;
            long l10 = g9 != null ? g9.getCurrentPosition() : l9;
            long l11 = n8;
            l10 += l11;
            g9 = this.f;
            if (g9 != null) {
                l9 = g9.getDuration();
            }
            l8 = RangesKt.j(l10, l9);
        } else {
            g9 = this.f;
            long l12 = g9 != null ? g9.getCurrentPosition() : l9;
            long l13 = n8;
            l8 = RangesKt.g(l9, l12 -= l13);
        }
        g9 = this.f;
        if (g9 != null) {
            g9.seekTo(l8);
        }
    }

    private final List I(FragmentActivity object, boolean bl) {
        RemoteAction remoteAction;
        int n8 = 3;
        Object[] objectArray = new RemoteAction[n8];
        int n9 = R$mipmap.video_float_ic_backward;
        int n10 = R$string.video_pip_action_rewind;
        int n11 = 13;
        int n12 = 3;
        Object object2 = this;
        objectArray[0] = object2 = this.D((Context)object, n9, n10, n11, n12);
        if (bl) {
            n11 = R$mipmap.video_float_ic_pause;
            n12 = R$string.video_pip_action_play;
            int n13 = 11;
            int n14 = 1;
            remoteAction = this.D((Context)object, n11, n12, n13, n14);
        } else {
            n9 = R$mipmap.video_float_ic_play;
            n10 = R$string.video_pip_action_pause;
            n11 = 11;
            n12 = 1;
            object2 = this;
            remoteAction = this.D((Context)object, n9, n10, n11, n12);
        }
        objectArray[1] = remoteAction;
        n10 = R$mipmap.video_float_ic_forward;
        n11 = R$string.video_pip_action_fast_forword;
        objectArray[2] = object = this.D((Context)object, n10, n11, 12, 2);
        return CollectionsKt.o(objectArray);
    }

    private final boolean J() {
        block2: {
            int n8;
            block4: {
                int n9;
                block3: {
                    int n10 = this.t;
                    if (n10 != 0) break block2;
                    Object object = sm.f.c.a();
                    n9 = 2;
                    Object object2 = null;
                    Object object3 = "sa_pip_enable_memory";
                    n8 = 0;
                    n10 = (object = sm.f.d((sm.f)object, (String)object3, false, n9, null)) != null && (object = ((ConfigBean)object).getValue()) != null && (object = StringsKt.v((String)object)) != null ? (Integer)object : 4;
                    n9 = 1;
                    if (n10 <= 0) break block3;
                    object2 = ih.b.a;
                    object3 = Utils.a();
                    String string2 = "getApp(...)";
                    Intrinsics.g(object3, string2);
                    object2 = ((b)object2).k((Context)object3);
                    long l8 = ((ActivityManager.MemoryInfo)object2).totalMem;
                    double d9 = l8;
                    int n11 = 0x40000000;
                    double d10 = n11;
                    double d11 = n10;
                    double d12 = d9 - (d10 *= d11);
                    n10 = d12 == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1);
                    if (n10 <= 0) break block4;
                }
                n8 = n9;
            }
            this.u = n8;
        }
        return this.u;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void K(FragmentActivity callback) {
        int n8;
        Object object;
        Object object2;
        int n9;
        Object object3;
        Object object4;
        Object object5;
        int n10;
        int n11;
        block12: {
            Throwable throwable2;
            block11: {
                block10: {
                    block9: {
                        n11 = 1;
                        n10 = 0;
                        this.r = false;
                        int n12 = this.n;
                        if (n12 != 0) {
                            return;
                        }
                        object5 = this.f;
                        if (object5 != null) {
                            object5.play();
                        }
                        this.n = n11;
                        n12 = 0x1020002;
                        object5 = (FrameLayout)callback.findViewById(n12);
                        this.R();
                        object4 = this.g;
                        object3 = "VideoFloat-pip";
                        if (object4 == null) {
                            lg.a.a.i((String)object3, "onEnterPip playerView is null", n11 != 0);
                            return;
                        }
                        this.Q((FragmentActivity)callback);
                        callback = null;
                        try {
                            object4 = Result.Companion;
                            object4 = lg.a.a;
                            n9 = ((ViewGroup)object5).getChildCount();
                            object2 = new StringBuilder();
                            object = "onEnterPip childCount\uff1a";
                            ((StringBuilder)object2).append((String)object);
                            ((StringBuilder)object2).append(n9);
                            String string2 = ((StringBuilder)object2).toString();
                            ((a$a)object4).c((String)object3, string2, n11 != 0);
                            object4 = ((ViewGroup)object5).getChildAt(0);
                            if (object4 == null) break block9;
                            jg.c.g((View)object4);
                            object4 = Unit.a;
                            break block10;
                        }
                        catch (Throwable throwable2) {
                            break block11;
                        }
                    }
                    n8 = 0;
                    object4 = null;
                }
                Result.constructor-impl(object4);
                break block12;
            }
            object3 = Result.Companion;
            object4 = ResultKt.a(throwable2);
            Result.constructor-impl(object4);
        }
        object4 = this.g;
        n9 = -1;
        object3 = new FrameLayout.LayoutParams(n9, n9);
        ((ViewGroup)object5).addView((View)object4, (ViewGroup.LayoutParams)object3);
        object4 = this.h;
        if (object4 != null) {
            int n13;
            object3 = ((View)object4).getLayoutParams();
            object2 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams";
            Intrinsics.f(object3, (String)object2);
            this.m = n13 = ((ViewGroup.MarginLayoutParams)object3).bottomMargin;
            n8 = ((ViewGroup)object4).getChildCount();
            object3 = null;
            for (n13 = 0; n13 < n8; n13 += n11) {
                float f9;
                int n14;
                object2 = this.h;
                if (object2 == null || (object2 = ((ViewGroup)object2).getChildAt(n13)) == null || (object2 = (n14 = object2 instanceof SimpleSubtitleView) != 0 ? (SimpleSubtitleView)object2 : null) == null) continue;
                n14 = a0.c(((TextView)object2).getTextSize());
                this.k = f9 = (float)n14;
                int n15 = ((View)object2).getPaddingLeft();
                int n16 = ((View)object2).getPaddingTop();
                int n17 = ((View)object2).getPaddingRight();
                int n18 = ((View)object2).getPaddingBottom();
                this.l = object = new Rect(n15, n16, n17, n18);
                object = ((View)object2).getLayoutParams();
                ((ViewGroup.LayoutParams)object).width = n9;
                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
                if (n13 == n11) {
                    n14 = 0;
                    f9 = 0.0f;
                    object = null;
                    ((TextView)object2).setTextSize(0.0f);
                    ((View)object2).setPadding(0, 0, 0, 0);
                    continue;
                }
                ((TextView)object2).setTextSize(12.0f);
                f9 = 6.0f;
                n14 = a0.a(f9);
                ((View)object2).setPadding(n14, 0, n14, n14);
            }
        }
        if ((callback = this.h) != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n9, -2);
            layoutParams.gravity = n10 = 81;
            ((ViewGroup)object5).addView((View)callback, layoutParams);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void L() {
        block16: {
            block15: {
                block14: {
                    block13: {
                        var1_1 = 1;
                        var2_2 = 0;
                        var3_3 = null;
                        this.n = false;
                        this.o = false;
                        var4_5 = this.h;
                        if (var4_5 != null) {
                            var5_6 = var4_5.getChildCount();
                            var7_8 = null;
                            for (var6_7 = 0; var6_7 < var5_6; var6_7 += var1_1) {
                                var8_9 = this.h;
                                if (var8_9 == null || (var8_9 = var8_9.getChildAt(var6_7)) == null || (var8_9 = (var9_10 = var8_9 instanceof SimpleSubtitleView) != 0 ? (SimpleSubtitleView)var8_9 : null) == null) continue;
                                var10_11 = this.k;
                                var8_9.setTextSize(var10_11);
                                var11_12 = this.l;
                                if (var11_12 == null) continue;
                                var12_13 = var11_12.left;
                                var13_14 = var11_12.top;
                                var14_15 = var11_12.right;
                                var9_10 = var11_12.bottom;
                                var8_9.setPadding(var12_13, var13_14, var14_15, var9_10);
                            }
                        }
                        this.R();
                        try {
                            var4_5 = Result.Companion;
                            var4_5 = this.c;
                            if (var4_5 == null) break block13;
                            var6_7 = 0x1020002;
                            var4_5 = var4_5.findViewById(var6_7);
                            var4_5 = (FrameLayout)var4_5;
                            break block14;
                        }
                        catch (Throwable var3_4) {
                            break block15;
                        }
                    }
                    var5_6 = 0;
                    var4_5 = null;
                }
                if (var4_5 != null && (var3_3 = var4_5.getChildAt(0)) != null) {
                    jg.c.k((View)var3_3);
                    var3_3 = Unit.a;
                } else {
                    var2_2 = 0;
                    var3_3 = null;
                }
                Result.constructor-impl(var3_3);
                break block16;
            }
            var4_5 = Result.Companion;
            var3_3 = ResultKt.a(var3_4);
            Result.constructor-impl(var3_3);
        }
        e$b.b(this, null, var1_1, null);
        var3_3 = this.c;
        var4_5 = "VideoFloat-pip";
        if (var3_3 == null) ** GOTO lbl-1000
        Intrinsics.e(var3_3);
        var3_3 = var3_3.getLifecycle().b();
        var7_8 = Lifecycle$State.STARTED;
        var2_2 = var3_3.compareTo(var7_8);
        if (var2_2 < 0) {
            var3_3 = lg.a.a;
            var7_8 = this.b;
            var8_9 = new StringBuilder();
            var8_9.append((String)var7_8);
            var8_9.append(", \u7528\u6237\u4e3b\u52a8\u5173\u95edpip----\u5173\u95ed\u9875\u9762\uff0c\u91ca\u653e\u64ad\u653e\u5668");
            var7_8 = var8_9.toString();
            var7_8 = new String[]{var7_8};
            var3_3.p((String)var4_5, var7_8, (boolean)var1_1);
            var3_3 = this.f;
            if (var3_3 != null) {
                var3_3.release();
            }
            this.f = null;
            this.G();
        } else lbl-1000:
        // 2 sources

        {
            var3_3 = lg.a.a;
            var7_8 = this.b;
            var8_9 = new StringBuilder();
            var8_9.append((String)var7_8);
            var8_9.append(", \u9000\u51fa\u753b\u4e2d\u753b\u8fd4\u56de\u9875\u9762");
            var7_8 = var8_9.toString();
            var7_8 = new String[]{var7_8};
            var3_3.p((String)var4_5, var7_8, (boolean)var1_1);
            var3_3 = this.d;
            if (var3_3 != null) {
                var7_8 = var3_3.r();
                var8_9 = var3_3.e();
                var3_3 = var3_3.h();
                this.S((String)var7_8, (String)var8_9, (String)var3_3);
            }
        }
        var3_3 = lg.a.a;
        var7_8 = this.b;
        var8_9 = this.j;
        var11_12 = new StringBuilder();
        var11_12.append((String)var7_8);
        var11_12.append(", onExitPip----");
        var11_12.append(var8_9);
        var7_8 = var11_12.toString();
        var7_8 = new String[]{var7_8};
        var3_3.p((String)var4_5, var7_8, (boolean)var1_1);
        var15_16 = this.j;
        if (var15_16 != null) {
            var3_3 = this.g;
            var15_16.addView((View)var3_3);
        }
        if ((var15_16 = this.h) != null) {
            var2_2 = -2;
            var15_16 = new FrameLayout.LayoutParams(var2_2, var2_2);
            var15_16.gravity = 81;
            var15_16.bottomMargin = var2_2 = this.m;
            var3_3 = this.i;
            if (var3_3 != null) {
                var4_5 = this.h;
                var3_3.addView((View)var4_5, (ViewGroup.LayoutParams)var15_16);
            }
        }
        this.c = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.d = null;
    }

    private final void M() {
        boolean bl;
        Object object = lg.a.a;
        String string2 = this.b;
        Object object2 = this.f;
        if (object2 != null) {
            boolean bl2 = object2.isPlaying();
            object2 = bl2;
        } else {
            boolean bl3 = false;
            object2 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --onPlayOrPauseClick isPlaying:");
        stringBuilder.append(object2);
        string2 = stringBuilder.toString();
        object2 = "VideoFloat-pip";
        boolean bl4 = true;
        ((a$a)object).u((String)object2, string2, bl4);
        object = this.f;
        if (object != null && (bl = object.isPlaying()) == bl4) {
            this.q = bl4;
            object = this.f;
            if (object != null) {
                object.pause();
            }
        } else {
            object = this.f;
            if (object != null && (bl = object.isComplete()) == bl4 && (object = this.f) != null) {
                long l8 = 0L;
                object.seekTo(l8);
            }
            bl = false;
            this.q = false;
            object = this.f;
            if (object != null) {
                object.play();
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void N() {
        block5: {
            Throwable throwable2;
            block4: {
                Object object;
                block3: {
                    Object object2;
                    String string2;
                    Object object3;
                    block2: {
                        try {
                            object = Result.Companion;
                            object3 = lg.a.a;
                            string2 = "VideoFloat-pip";
                            object = this.b;
                            object2 = new StringBuilder();
                            ((StringBuilder)object2).append((String)object);
                            object = " start--registerReceiver";
                            ((StringBuilder)object2).append((String)object);
                            object2 = ((StringBuilder)object2).toString();
                            int n8 = 4;
                            a$a.f((a$a)object3, string2, (String)object2, false, n8, null);
                            int n9 = Build.VERSION.SDK_INT;
                            int n10 = 33;
                            string2 = "pip_action_control";
                            if (n9 < n10) break block2;
                            object = Utils.a();
                            object3 = this.s;
                            object2 = new IntentFilter(string2);
                            int n11 = 2;
                            object = com.transsion.commercialization.pslink.c.a((Application)object, (BroadcastReceiver)object3, (IntentFilter)object2, n11);
                            break block3;
                        }
                        catch (Throwable throwable2) {
                            break block4;
                        }
                    }
                    object = Utils.a();
                    object3 = this.s;
                    object2 = new IntentFilter(string2);
                    object = ((Context)object).registerReceiver((BroadcastReceiver)object3, (IntentFilter)object2);
                }
                Result.constructor-impl(object);
                break block5;
            }
            Result$Companion result$Companion = Result.Companion;
            Object object = ResultKt.a(throwable2);
            Result.constructor-impl(object);
        }
        this.O();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void O() {
        Throwable throwable2;
        Object object;
        block4: {
            Object object2;
            block3: {
                block2: {
                    object = new z(this);
                    object2 = new VideoPipManagerImp$b(this, (Function1)object);
                    this.p = object2;
                    object2 = new IntentFilter();
                    ((IntentFilter)object2).addAction("android.intent.action.SCREEN_OFF");
                    object = "android.intent.action.USER_PRESENT";
                    ((IntentFilter)object2).addAction((String)object);
                    try {
                        object = Result.Companion;
                        int n8 = Build.VERSION.SDK_INT;
                        int n9 = 33;
                        if (n8 < n9) break block2;
                        object = Utils.a();
                        VideoPipManagerImp$b videoPipManagerImp$b = this.p;
                        int n10 = 2;
                        object2 = com.transsion.commercialization.pslink.c.a((Application)object, videoPipManagerImp$b, (IntentFilter)object2, n10);
                        break block3;
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                object = Utils.a();
                VideoPipManagerImp$b videoPipManagerImp$b = this.p;
                object2 = ((Context)object).registerReceiver(videoPipManagerImp$b, (IntentFilter)object2);
            }
            Result.constructor-impl(object2);
            return;
        }
        object = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    private static final Unit P(VideoPipManagerImp object, boolean bl) {
        if (bl) {
            object = ((VideoPipManagerImp)object).f;
            if (object != null) {
                object.pause();
            }
        } else {
            bl = ((VideoPipManagerImp)object).q;
            if (!bl && (object = ((VideoPipManagerImp)object).f) != null) {
                object.play();
            }
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void Q(FragmentActivity var1_1) {
        block6: {
            block5: {
                block4: {
                    try {
                        var2_4 = Result.Companion;
                        var1_1 = var1_1.getSupportFragmentManager();
                        var1_1 = var1_1.y0();
                        var2_4 = "getFragments(...)";
                        Intrinsics.g(var1_1, (String)var2_4);
                        var1_1 = var1_1.iterator();
lbl8:
                        // 3 sources

                        while (var3_5 = var1_1.hasNext()) {
                            var2_4 = var1_1.next();
                            break block4;
                        }
                        break block5;
                    }
                    catch (Throwable var1_2) {
                        break block6;
                    }
                }
                var4_6 = (var2_4 = (Fragment)var2_4) instanceof DialogFragment;
                if (!var4_6) ** GOTO lbl8
                var2_4 = (DialogFragment)var2_4;
                var2_4.dismissAllowingStateLoss();
                ** GOTO lbl8
            }
            var1_1 = Unit.a;
            Result.constructor-impl(var1_1);
            return;
        }
        var2_4 = Result.Companion;
        var1_3 = ResultKt.a(var1_2);
        Result.constructor-impl(var1_3);
    }

    private final void R() {
        ViewParent viewParent = this.g;
        ViewParent viewParent2 = null;
        viewParent = viewParent != null ? ((View)((Object)viewParent)).getParent() : null;
        boolean bl = viewParent instanceof ViewGroup;
        if ((viewParent = bl ? (ViewGroup)viewParent : null) != null) {
            ORPlayerView oRPlayerView = this.g;
            ((ViewGroup)viewParent).removeView(oRPlayerView);
        }
        if (bl = (viewParent = (viewParent = this.h) != null ? ((View)((Object)viewParent)).getParent() : null) instanceof ViewGroup) {
            viewParent2 = viewParent;
            viewParent2 = (ViewGroup)viewParent;
        }
        if (viewParent2 != null) {
            viewParent = this.h;
            ((ViewGroup)viewParent2).removeView((View)((Object)viewParent));
        }
    }

    private final void S(String string2, String string3, String string4) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("subject_id", string2);
        hashMap.put("action", "float_back_page");
        string2 = "type";
        String string5 = "pip_float_back";
        hashMap.put(string2, string5);
        if (string3 == null) {
            string3 = "";
        }
        hashMap.put("ops", string3);
        hj.i.a.p(string4, hashMap);
    }

    private final void T(boolean bl, String string2, String string3, String string4) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string5 = "subject_id";
        hashMap.put(string5, string2);
        String string6 = bl ? "allow" : "cancel";
        hashMap.put("action", string6);
        string2 = "pip_permission_dialog";
        hashMap.put("type", string2);
        string6 = "page_from";
        hashMap.put(string6, string4);
        if (string3 == null) {
            string3 = "";
        }
        hashMap.put("ops", string3);
        hj.i.a.p("pip_permission_dialog_pip", hashMap);
    }

    private final void U(String string2, String string3, String string4) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string5 = "subject_id";
        hashMap.put(string5, string2);
        hashMap.put("page_from", string4);
        string2 = "type";
        string4 = "pip_permission_dialog";
        hashMap.put(string2, string4);
        if (string3 == null) {
            string3 = "";
        }
        hashMap.put("ops", string3);
        hj.i.a.s("pip_permission_dialog_pip", "dialog_show", hashMap);
    }

    private final void V(boolean bl) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = String.valueOf(bl);
        hashMap.put("has_permission", string2);
        hj.i.a.s("pip_opt", "app_perf", hashMap);
    }

    private final void W(FragmentActivity object, boolean bl, String string2, String string3, Function1 function1) {
        object = ye.c.a.e((FragmentActivity)object);
        Object object2 = new String[]{"android.permission.PICTURE_IN_PICTURE"};
        object = ((a)object).b((String)object2).b();
        object2 = new w(bl, this, string3, string2);
        object = object.c((ze.b)object2);
        Object object3 = new x(this, string3, string2);
        object = object.d((ze.a)object3);
        object3 = new y(this, function1);
        object.a((ze.c)object3);
    }

    private static final void X(boolean bl, VideoPipManagerImp videoPipManagerImp, String string2, String string3, f f9, List list2, boolean bl2, boolean bl3) {
        Object object;
        Intrinsics.h(f9, "scope");
        String string4 = "deniedList";
        Intrinsics.h(list2, string4);
        if (!bl2) {
            a$a.f(lg.a.a, "VideoFloat-pip", "pip \u8bf7\u6c42\u6743\u9650\u4e4b\u540e\uff0c", false, 4, null);
            return;
        }
        Object object2 = lg.a.a;
        Object object3 = new StringBuilder();
        string4 = "pip \u8bf7\u6c42\u6743\u9650\u524d\uff0c\u63d0\u793a\u5f39\u7a97\uff0cisFullLand\uff1a";
        ((StringBuilder)object3).append(string4);
        ((StringBuilder)object3).append(bl);
        String string5 = ((StringBuilder)object3).toString();
        int n8 = 4;
        Integer n9 = null;
        String string6 = "VideoFloat";
        String string7 = null;
        a$a.f((a$a)object2, string6, string5, false, n8, null);
        if (bl) {
            boolean bl4 = true;
            object = new VideoFloatPermissionDialog(bl4, list2);
            f9.d((RationaleDialog)object);
        } else {
            object3 = Utils.a();
            int n10 = R$string.video_float_tips_pip;
            string5 = ((Context)object3).getString(n10);
            object3 = Utils.a();
            int n11 = R$string.video_float_enable;
            string7 = ((Context)object3).getString(n11);
            Integer n12 = R$mipmap.video_float_ic_permission_img;
            int n13 = R$color.white_20;
            n9 = n13;
            int n14 = 1;
            string6 = null;
            object2 = object;
            object = new bf.a(null, string5, string7, n12, n9, n14, null);
            f9.e(list2, (bf.a)object);
        }
        object = videoPipManagerImp.d;
        if (object != null) {
            object = ((px.a)object).e();
        } else {
            bl = false;
            object = null;
        }
        videoPipManagerImp.U(string2, (String)object, string3);
    }

    private static final void Y(VideoPipManagerImp videoPipManagerImp, String string2, String string3, BaseDialog object, Boolean object2, PermissionDialogClickType permissionDialogClickType) {
        boolean bl;
        object = PermissionDialogClickType.POSITIVE;
        if (permissionDialogClickType == object) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        object2 = videoPipManagerImp.d;
        object2 = object2 != null ? ((px.a)object2).e() : null;
        videoPipManagerImp.T(bl, string2, (String)object2, string3);
    }

    private static final void Z(VideoPipManagerImp object, Function1 function1, boolean bl, List object2, List object3) {
        Intrinsics.h(object2, "grantedList");
        Intrinsics.h(object3, "deniedList");
        a$a a$a = lg.a.a;
        object2 = new StringBuilder();
        object3 = "pip \u8bf7\u6c42\u6743\u9650\u7ed3\u679c:";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(bl);
        String string2 = ((StringBuilder)object2).toString();
        int n8 = 4;
        String string3 = "VideoFloat-pip";
        a$a.f(a$a, string3, string2, false, n8, null);
        ((VideoPipManagerImp)object).V(bl);
        if (bl) {
            if (function1 != null) {
                object = Boolean.TRUE;
                function1.invoke(object);
            }
        } else if (function1 != null) {
            object = Boolean.FALSE;
            function1.invoke(object);
        }
    }

    public static /* synthetic */ Unit l(VideoPipManagerImp videoPipManagerImp, FragmentActivity fragmentActivity, px.a a9, FloatActionType floatActionType, boolean bl) {
        return VideoPipManagerImp.E(videoPipManagerImp, fragmentActivity, a9, floatActionType, bl);
    }

    public static /* synthetic */ Unit m(VideoPipManagerImp videoPipManagerImp, boolean bl) {
        return VideoPipManagerImp.P(videoPipManagerImp, bl);
    }

    public static /* synthetic */ void n(VideoPipManagerImp videoPipManagerImp, Function1 function1, boolean bl, List list2, List list3) {
        VideoPipManagerImp.Z(videoPipManagerImp, function1, bl, list2, list3);
    }

    public static /* synthetic */ void o(VideoPipManagerImp videoPipManagerImp, String string2, String string3, BaseDialog baseDialog, Boolean bl, PermissionDialogClickType permissionDialogClickType) {
        VideoPipManagerImp.Y(videoPipManagerImp, string2, string3, baseDialog, bl, permissionDialogClickType);
    }

    public static /* synthetic */ void p(boolean bl, VideoPipManagerImp videoPipManagerImp, String string2, String string3, f f9, List list2, boolean bl2, boolean bl3) {
        VideoPipManagerImp.X(bl, videoPipManagerImp, string2, string3, f9, list2, bl2, bl3);
    }

    public static final /* synthetic */ void q(VideoPipManagerImp videoPipManagerImp) {
        videoPipManagerImp.G();
    }

    public static final /* synthetic */ void r(VideoPipManagerImp videoPipManagerImp, boolean bl) {
        videoPipManagerImp.H(bl);
    }

    public static final /* synthetic */ px.a s(VideoPipManagerImp videoPipManagerImp) {
        return videoPipManagerImp.d;
    }

    public static final /* synthetic */ String t(VideoPipManagerImp videoPipManagerImp) {
        return videoPipManagerImp.b;
    }

    public static final /* synthetic */ FragmentActivity u(VideoPipManagerImp videoPipManagerImp) {
        return videoPipManagerImp.c;
    }

    public static final /* synthetic */ void v(VideoPipManagerImp videoPipManagerImp) {
        videoPipManagerImp.M();
    }

    public static final /* synthetic */ void w(VideoPipManagerImp videoPipManagerImp, px.a a9) {
        videoPipManagerImp.d = a9;
    }

    public static final /* synthetic */ void x(VideoPipManagerImp videoPipManagerImp, boolean bl) {
        videoPipManagerImp.n = bl;
    }

    public static final /* synthetic */ void y(VideoPipManagerImp videoPipManagerImp, g g9) {
        videoPipManagerImp.f = g9;
    }

    public static final /* synthetic */ void z(VideoPipManagerImp videoPipManagerImp, ViewGroup viewGroup) {
        videoPipManagerImp.j = viewGroup;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public PictureInPictureParams a(FragmentActivity fragmentActivity, boolean bl, boolean bl2, ViewGroup viewGroup) {
        VideoPipManagerImp videoPipManagerImp = this;
        Object object = fragmentActivity;
        boolean bl3 = bl2;
        ViewGroup viewGroup2 = viewGroup;
        Object object2 = "activity";
        Intrinsics.h(fragmentActivity, (String)object2);
        int n8 = fragmentActivity.isFinishing();
        int n9 = 0;
        float f9 = 0.0f;
        Object object3 = null;
        if (n8 != 0) return null;
        n8 = fragmentActivity.isDestroyed();
        if (n8 != 0) return null;
        n8 = this.r;
        if (n8 != 0 && !bl2) {
            a$a a$a = lg.a.a;
            object = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(" updatePictureInPictureParams isEntering return");
            String string2 = stringBuilder.toString();
            a$a.f(a$a, "VideoFloat-pip", string2, false, 4, null);
            return null;
        }
        a$a a$a = lg.a.a;
        object2 = videoPipManagerImp.b;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" updatePictureInPictureParams AutoEnterEnabled:");
        ((StringBuilder)object3).append(bl3);
        object2 = "}";
        ((StringBuilder)object3).append((String)object2);
        String string3 = ((StringBuilder)object3).toString();
        int n10 = 4;
        String string4 = "VideoFloat-pip";
        a$a.f(a$a, string4, string3, false, n10, null);
        n8 = 16;
        n9 = 9;
        f9 = 1.3E-44f;
        int n11 = bl ? n9 : n8;
        if (!bl) {
            n8 = n9;
        }
        object3 = new Rational(n11, n8);
        object2 = com.transsion.videofloat.manager.l.a();
        com.transsion.videofloat.manager.o.a((PictureInPictureParams.Builder)object2, (Rational)object3);
        object3 = videoPipManagerImp.I((FragmentActivity)object, bl3);
        com.transsion.videofloat.manager.p.a((PictureInPictureParams.Builder)object2, (List)object3);
        if (viewGroup2 != null) {
            object3 = new Rect();
            viewGroup2.getGlobalVisibleRect((Rect)object3);
            com.transsion.videofloat.manager.q.a((PictureInPictureParams.Builder)object2, (Rect)object3);
        }
        int n12 = Build.VERSION.SDK_INT;
        n9 = 31;
        f9 = 4.3E-44f;
        if (n12 >= n9) {
            com.transsion.videofloat.manager.r.a((PictureInPictureParams.Builder)object2, bl3);
        }
        PictureInPictureParams pictureInPictureParams = com.transsion.videofloat.manager.s.a((PictureInPictureParams.Builder)object2);
        try {
            com.transsion.videofloat.manager.t.a((FragmentActivity)object, pictureInPictureParams);
            return pictureInPictureParams;
        }
        catch (Throwable throwable) {
            return pictureInPictureParams;
        }
    }

    public boolean b(String string2) {
        Intrinsics.h(string2, "tag");
        Object object = this.d;
        if (object == null) {
            return false;
        }
        String string3 = ((px.a)object).r();
        int n8 = ((px.a)object).q();
        int n9 = ((px.a)object).c();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(n8);
        stringBuilder.append(n9);
        object = stringBuilder.toString();
        return Intrinsics.c(string2, object);
    }

    public boolean c() {
        int bl = Build.VERSION.SDK_INT;
        int n8 = 26;
        boolean bl2 = false;
        if (bl >= n8) {
            PackageManager packageManager = ((Context)Utils.a()).getPackageManager();
            String string2 = "android.software.picture_in_picture";
            boolean bl3 = packageManager.hasSystemFeature(string2);
            boolean bl4 = this.J();
            a$a a$a = lg.a.a;
            String string3 = this.b;
            CharSequence charSequence = new StringBuilder();
            charSequence.append(string3);
            charSequence.append(" --hasPipFeature:");
            charSequence.append(bl3);
            charSequence.append(", isMemoryEnable:");
            charSequence.append(bl4);
            charSequence.append(" ");
            string3 = charSequence.toString();
            charSequence = "VideoFloat-pip";
            boolean bl5 = true;
            a$a.u((String)charSequence, string3, bl5);
            if (bl3 && bl4) {
                bl2 = bl5;
            }
        }
        return bl2;
    }

    public void d(boolean bl) {
        Object object = Result.Companion;
        object = y0.c();
        Object object2 = o0.a((CoroutineContext)object);
        object = null;
        VideoPipManagerImp$closePip$1$1 videoPipManagerImp$closePip$1$1 = new VideoPipManagerImp$closePip$1$1(this, bl, null);
        int n8 = 3;
        String string2 = null;
        Object object3 = kotlinx.coroutines.i.d((n0)object2, null, null, videoPipManagerImp$closePip$1$1, n8, null);
        try {
            object3 = Result.constructor-impl(object3);
        }
        catch (Throwable throwable) {
            object = Result.Companion;
            object3 = Result.constructor-impl(ResultKt.a(throwable));
        }
        object3 = Result.exceptionOrNull-impl(object3);
        if (object3 != null) {
            object = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("closePip error:");
            ((StringBuilder)object2).append(object3);
            object3 = ((StringBuilder)object2).toString();
            boolean bl2 = true;
            string2 = "VideoFloat-pip";
            ((a$a)object).i(string2, (String)object3, bl2);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void e() {
        void var1_4;
        HashMap<String, Object> hashMap;
        Object object;
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        if (n8 >= n9) {
            object = ((Context)Utils.a()).getPackageManager();
            hashMap = "android.software.picture_in_picture";
            boolean bl = ((PackageManager)object).hasSystemFeature((String)((Object)hashMap));
        } else {
            boolean bl = true;
        }
        hashMap = new HashMap<String, Object>();
        object = String.valueOf((boolean)var1_4);
        hashMap.put("pip_opt", object);
        object = String.valueOf(this.c());
        hashMap.put("pip_enable", object);
        hj.i.a.s("pip", "app_perf", hashMap);
    }

    public boolean f(g g9) {
        Object object = lg.a.a;
        boolean bl = this.n;
        Object object2 = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "2-isEnterPip\uff1a";
        stringBuilder.append(string2);
        stringBuilder.append(bl);
        String string3 = ", ";
        stringBuilder.append(string3);
        stringBuilder.append(object2);
        stringBuilder.append(string3);
        stringBuilder.append(g9);
        stringBuilder.append(" ");
        object2 = stringBuilder.toString();
        int n8 = 4;
        stringBuilder = null;
        a$a.v((a$a)object, "VideoFloat-pip", (String)object2, false, n8, null);
        boolean bl2 = this.n;
        bl = false;
        string3 = null;
        if (bl2) {
            boolean bl3;
            object = this.f;
            if (object == null) {
                bl3 = false;
                g9 = null;
            } else {
                bl3 = Intrinsics.c(object, g9);
            }
            if (bl3) {
                bl = true;
            }
        }
        return bl;
    }

    public boolean g() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        if (n8 >= n9) {
            PackageManager packageManager = ((Context)Utils.a()).getPackageManager();
            String string2 = "android.software.picture_in_picture";
            n8 = packageManager.hasSystemFeature(string2);
        } else {
            n8 = 1;
        }
        return n8 != 0;
    }

    public void h(FragmentActivity object, px.a a9) {
        Intrinsics.h(object, "activity");
        Intrinsics.h(a9, "bean");
        this.c = object;
        this.d = a9;
        this.N();
        object = lg.a.a;
        Object object2 = this.b;
        boolean bl = a9.f().isPlaying();
        boolean bl2 = this.o;
        Object object3 = new StringBuilder();
        String string2 = ">=android12  ";
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" =====updateData---, isPlaying:");
        ((StringBuilder)object3).append(bl);
        ((StringBuilder)object3).append(", isSetData:");
        ((StringBuilder)object3).append(bl2);
        object2 = ((StringBuilder)object3).toString();
        object2 = new String[]{object2};
        String string3 = "VideoFloat-pip";
        bl2 = true;
        ((a$a)object).p(string3, (String[])object2, bl2);
        object2 = a9.u();
        this.h = object2;
        boolean bl3 = this.o;
        if (!bl3) {
            this.o = bl2;
            object2 = a9.u();
            object3 = null;
            if (object2 != null) {
                object2 = ((View)object2).getParent();
            } else {
                bl3 = false;
                object2 = null;
            }
            boolean bl4 = object2 instanceof ViewGroup;
            if (bl4) {
                object2 = (ViewGroup)object2;
            } else {
                bl3 = false;
                object2 = null;
            }
            this.i = object2;
            object2 = a9.l().getParent();
            bl4 = object2 instanceof ViewGroup;
            if (bl4) {
                object3 = object2;
                object3 = (ViewGroup)object2;
            }
            this.j = (ViewGroup)object3;
            object2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append((String)object2);
            stringBuilder.append(" =====updateData---, playerOriginalContainer:");
            stringBuilder.append(object3);
            object2 = stringBuilder.toString();
            ((a$a)object).c(string3, (String)object2, bl2);
        }
        this.f = object = a9.f();
        this.g = object = a9.l();
    }

    public void i(FragmentActivity object) {
        boolean bl;
        Object object2;
        if (object != null && (object2 = this.c) != null && !(bl = Intrinsics.c(object, object2))) {
            return;
        }
        object = Result.Companion;
        object2 = lg.a.a;
        String string2 = "VideoFloat-pip";
        object = this.b;
        String[] stringArray = new StringBuilder();
        stringArray.append((String)object);
        object = " --unregisterReceiver";
        stringArray.append((String)object);
        object = stringArray.toString();
        stringArray = new String[]{object};
        int n8 = 4;
        a$a.r((a$a)object2, string2, stringArray, false, n8, null);
        object = Utils.a();
        object2 = this.s;
        ((Context)object).unregisterReceiver((BroadcastReceiver)object2);
        object = Utils.a();
        object2 = this.p;
        ((Context)object).unregisterReceiver((BroadcastReceiver)object2);
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            Object object3 = ResultKt.a(throwable);
            Result.constructor-impl(object3);
        }
    }

    public boolean isPlaying() {
        boolean bl = this.n;
        boolean bl2 = false;
        if (!bl) {
            return false;
        }
        g g9 = this.f;
        if (g9 != null) {
            bl2 = g9.isPlaying();
        }
        return bl2;
    }

    public boolean j() {
        return this.n;
    }

    public void k(FragmentActivity object, px.a stringArray, FloatActionType floatActionType, boolean bl) {
        Object object2;
        Object object3;
        Intrinsics.h(object, "activity");
        Intrinsics.h(stringArray, "bean");
        String string2 = "actionType";
        Intrinsics.h((Object)floatActionType, string2);
        this.r = object3 = 1;
        Object object4 = Build.VERSION.SDK_INT;
        int n8 = 26;
        if (object4 < n8) {
            return;
        }
        n8 = 31;
        String string3 = "VideoFloat-pip";
        if (object4 >= n8 && floatActionType == (object2 = FloatActionType.HOME)) {
            this.r = false;
            object = lg.a.a;
            stringArray = new String[]{">=android12\uff0c\u89e6\u53d1home\u952e\uff0c\u4f7f\u7528\u81ea\u52a8\u6a21\u5f0f\uff0c\u4e0d\u4f7f\u7528home\u952e\u76d1\u542c"};
            ((a$a)object).p(string3, stringArray, (boolean)object3);
            return;
        }
        object2 = ye.c.a;
        object4 = ((ye.c)object2).c((Context)object);
        if (object4 == 0) {
            object2 = lg.a.a;
            String string4 = "\u753b\u4e2d\u753b \u6ca1\u6743\u9650";
            ((a$a)object2).c(string3, string4, (boolean)object3);
            object2 = VideoPipManagerImp$c.a;
            n8 = floatActionType.ordinal();
            object4 = (Object)object2[n8];
            if (object4 != object3) {
                Object object5 = 2;
                if (object4 != object5) {
                    Object object6 = 3;
                    if (object4 != object6) {
                        object = new NoWhenBranchMatchedException();
                        throw object;
                    }
                } else {
                    ((Activity)object).finish();
                }
            } else {
                String string5 = stringArray.h();
                String string6 = stringArray.r();
                v v8 = new v(this, (FragmentActivity)object, (px.a)stringArray, floatActionType);
                this.W((FragmentActivity)object, bl, string5, string6, v8);
            }
            this.r = false;
            return;
        }
        this.F((FragmentActivity)object, (px.a)stringArray, floatActionType);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onPipModeChanged(boolean bl) {
        Object object;
        int n8;
        Object object2 = this.c;
        boolean bl2 = false;
        Object object3 = null;
        if (object2 != null && (n8 = ((Activity)object2).isFinishing()) == 0 && (n8 = ((Activity)object2).isDestroyed()) == 0) {
            Throwable throwable3;
            block15: {
                Object object4;
                block14: {
                    a$a a$a = lg.a.a;
                    String[] stringArray = this.b;
                    String string2 = object2.getClass().getSimpleName();
                    CharSequence charSequence = new StringBuilder();
                    String string3 = "onPipModeChanged ";
                    charSequence.append(string3);
                    charSequence.append((String)stringArray);
                    charSequence.append(", activity:");
                    charSequence.append(string2);
                    charSequence.append(" onPictureInPictureModeChanged 2\uff0c isInPipMode:");
                    charSequence.append(bl);
                    stringArray = charSequence.toString();
                    stringArray = new String[]{stringArray};
                    boolean bl3 = true;
                    charSequence = "VideoFloat-pip";
                    a$a.p((String)charSequence, stringArray, bl3);
                    if (bl) {
                        Throwable throwable22;
                        block13: {
                            Object object5;
                            block12: {
                                block11: {
                                    this.K((FragmentActivity)object2);
                                    try {
                                        object5 = Result.Companion;
                                        object5 = "power";
                                        object5 = ((Context)object2).getSystemService((String)object5);
                                        object5 = (PowerManager)object5;
                                        if (object5 == null) break block11;
                                        object2 = "MB::PlayerPip";
                                        n8 = 26;
                                        object5 = ((PowerManager)object5).newWakeLock(n8, (String)object2);
                                        break block12;
                                    }
                                    catch (Throwable throwable22) {
                                        break block13;
                                    }
                                }
                                bl = false;
                                object5 = null;
                            }
                            this.e = object5;
                            if (object5 != null) {
                                ((PowerManager.WakeLock)object5).acquire();
                                object3 = Unit.a;
                            }
                            Result.constructor-impl(object3);
                            return;
                        }
                        object2 = Result.Companion;
                        Object object6 = ResultKt.a(throwable22);
                        Result.constructor-impl(object6);
                        return;
                    }
                    object4 = this.g;
                    if (object4 != null) {
                        ((View)object4).getKeepScreenOn();
                    }
                    this.L();
                    try {
                        object4 = Result.Companion;
                        object4 = this.e;
                        if (object4 == null) break block14;
                        ((PowerManager.WakeLock)object4).release();
                    }
                    catch (Throwable throwable3) {
                        break block15;
                    }
                }
                this.e = null;
                object4 = Unit.a;
                Result.constructor-impl(object4);
                return;
            }
            object2 = Result.Companion;
            Object object7 = ResultKt.a(throwable3);
            Result.constructor-impl(object7);
            return;
        }
        a$a a$a = lg.a.a;
        if (object2 != null) {
            n8 = ((Activity)object2).isFinishing();
            object = n8 != 0;
        } else {
            n8 = 0;
            object = null;
        }
        if (object2 != null) {
            bl2 = ((Activity)object2).isDestroyed();
            object3 = bl2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPipModeChanged, activity:");
        stringBuilder.append(object2);
        stringBuilder.append(" isFinishing:");
        stringBuilder.append(object);
        stringBuilder.append(", ");
        stringBuilder.append(object3);
        object = stringBuilder.toString();
        object2 = a$a;
        a$a.l(a$a, "CommonInfo", (String)object, false, 4, null);
    }
}

