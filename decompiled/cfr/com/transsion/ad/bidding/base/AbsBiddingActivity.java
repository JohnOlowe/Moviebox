/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import ao.e;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.RequestListener;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.ad.MBAd;
import com.transsion.ad.MBAd$a;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.bidding.base.AbsBiddingActivity$a;
import com.transsion.ad.bidding.base.AbsBiddingActivity$b;
import com.transsion.ad.bidding.base.AbsBiddingActivity$c;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.l;
import com.transsion.ad.bidding.base.m;
import com.transsion.ad.bidding.base.n;
import com.transsion.ad.bidding.base.o;
import com.transsion.ad.bidding.base.v;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.monopoly.model.MbAdVideo;
import com.transsion.ad.scene.a;
import com.transsion.ad.scene.b;
import com.transsion.ad.strategy.i;
import com.transsion.ad.strategy.r;
import com.transsion.ad.strategy.r$a;
import com.transsion.ad.strategy.r$a$a;
import com.transsion.player.enum.ScaleMode;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.g$a;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import mo.c;
import mo.d;
import oi.b$a;

public abstract class AbsBiddingActivity
extends AppCompatActivity
implements r$a,
oi.b,
f {
    public static final AbsBiddingActivity$a q;
    private AdPlans a;
    private BiddingIntermediateMaterialBean b;
    private AdMaterialList c;
    private int d;
    private String e;
    private long f;
    private AtomicBoolean g;
    private AtomicBoolean h;
    private boolean i;
    private final Handler j;
    private int k;
    private g l;
    private boolean m;
    private float n;
    private float o;
    private final Runnable p;

    static {
        AbsBiddingActivity$a absBiddingActivity$a;
        q = absBiddingActivity$a = new AbsBiddingActivity$a(null);
    }

    public AbsBiddingActivity() {
        Object object = new AtomicBoolean(false);
        this.g = object;
        object = new AtomicBoolean(false);
        this.h = object;
        this.i = true;
        Looper looper = Looper.getMainLooper();
        this.j = object = new Handler(looper);
        this.p = object = new l(this);
    }

    private final void A0() {
        OnBackPressedDispatcher onBackPressedDispatcher = this.getOnBackPressedDispatcher();
        AbsBiddingActivity$b absBiddingActivity$b = new AbsBiddingActivity$b();
        onBackPressedDispatcher.i(this, absBiddingActivity$b);
    }

    private static final void D0(AbsBiddingActivity absBiddingActivity, String object) {
        Object object2;
        Object object3 = absBiddingActivity.getIntent();
        if (object3 != null) {
            object2 = "show_error";
            object3 = ((Intent)object3).getStringExtra((String)object2);
        } else {
            object3 = null;
        }
        if (object3 != null) {
            object2 = new Intent((String)object3);
            object3 = absBiddingActivity.b;
            if (object3 != null) {
                ((BiddingIntermediateMaterialBean)object3).setErrorMsg((String)object);
            }
            object3 = absBiddingActivity.b;
            ((Intent)object2).putExtra("ad_max_ecpm_object", (Parcelable)object3);
            object = r1.a.b(absBiddingActivity);
            ((r1.a)object).d((Intent)object2);
        }
        absBiddingActivity.d0();
    }

    private final void F0() {
        this.j.removeCallbacksAndMessages(null);
    }

    private final void G0() {
        AbsBiddingActivity absBiddingActivity = this;
        FrameLayout frameLayout = this.o0();
        if (frameLayout != null) {
            boolean bl;
            TextureView textureView = new TextureView(this);
            Object object = new g$a(this);
            int n8 = 94207;
            Object object2 = null;
            int n9 = 0;
            long l8 = 0L;
            boolean bl2 = true;
            Object object3 = new bo.d(null, false, 0, 0, 0, 0, 0, 0, l8, 0, 0, false, bl2, false, false, false, null, n8, null);
            object = ((g$a)object).b((bo.d)object3).a();
            int n10 = this.r0();
            object.setMute(n10 != 0);
            object.setTextureView(textureView);
            n10 = this.m0();
            object.setLooping(n10 != 0);
            object.setPlayerListener(this);
            this.l = object;
            object = this.f0();
            if (object != null && (object = ((AdMaterialList)object).getVideo()) != null) {
                object = ((MbAdVideo)object).getPath();
            } else {
                bl = false;
                object = null;
            }
            bl = TextUtils.isEmpty((CharSequence)object);
            object3 = "";
            object2 = !(bl ? (object = this.f0()) == null || (object = ((AdMaterialList)object).getVideo()) == null || (object = ((MbAdVideo)object).getUrl()) == null : (object = this.f0()) == null || (object = ((AdMaterialList)object).getVideo()) == null || (object = ((MbAdVideo)object).getPath()) == null) ? object : object3;
            object = absBiddingActivity.l;
            if (object != null) {
                object3 = this.v0();
                object.setScaleMode((ScaleMode)((Object)object3));
            }
            if ((object = absBiddingActivity.l) != null) {
                n9 = 28;
                object3 = new e((String)object2, (String)object2, 0, null, null, n9, null);
                object.setDataSource((e)object3);
            }
            if ((object = absBiddingActivity.l) != null) {
                object.prepare();
            }
            int n11 = 9;
            object3 = null;
            String string2 = "mOrPlayer?.prepare()";
            String string3 = "zxb_video";
            object = this;
            b$a.c(this, 0, string2, string3, false, n11, null);
            n10 = -1;
            object = new ViewGroup.LayoutParams(n10, n10);
            frameLayout.addView((View)textureView, (ViewGroup.LayoutParams)object);
        } else {
            String string4 = "\u89c6\u9891\u5e7f\u544a\u5bb9\u5668\u4e3a\u7a7a";
            this.C0(string4);
        }
    }

    private final void K0() {
        Object object;
        Object object2;
        long l8 = this.f;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0 && (object2 = this.getIntent()) != null && (object2 = ((Intent)object2).getStringExtra((String)(object = "action_display_timestamp"))) != null) {
            object = new Intent((String)object2);
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.b;
            ((Intent)object).putExtra("ad_max_ecpm_object", biddingIntermediateMaterialBean);
            long l12 = SystemClock.elapsedRealtime();
            long l13 = this.f;
            ((Intent)object).putExtra("display_timestamp", l12 -= l13);
            object2 = r1.a.b(this);
            ((r1.a)object2).d((Intent)object);
            this.f = l9;
        }
    }

    private final boolean L0() {
        boolean bl;
        this.i = bl = this.i ^ true;
        g g9 = this.s0();
        if (g9 != null) {
            boolean bl2 = this.i;
            g9.setMute(bl2);
        }
        return this.i;
    }

    private final void P0() {
        Object object = this.o0();
        if (object != null) {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this);
            int n8 = -1;
            Object object2 = new FrameLayout.LayoutParams(n8, n8);
            appCompatImageView.setLayoutParams((ViewGroup.LayoutParams)object2);
            object2 = this.l0();
            appCompatImageView.setScaleType((ImageView.ScaleType)((Object)object2));
            object2 = this.f0();
            if (object2 != null && (object2 = ((AdMaterialList)object2).getImage()) != null) {
                Object object3 = ((MbAdImage)object2).getPath();
                Object object4 = ((MbAdImage)object2).getUrl();
                if (object3 != null) {
                    File file = new File((String)object3);
                    boolean bl = file.exists();
                    if (!bl) {
                        n8 = 0;
                        object3 = null;
                    }
                    if (object3 != null) {
                        object4 = new File((String)object3);
                    }
                }
                object3 = Glide.with(this).load(object4);
                object4 = new AbsBiddingActivity$c(this, appCompatImageView);
                ((RequestBuilder)object3).listener((RequestListener)object4).into(appCompatImageView);
                object3 = ((MbAdImage)object2).getWidth();
                if (object3 != null && (object3 = ((MbAdImage)object2).getHeight()) != null) {
                    object3 = ((MbAdImage)object2).getWidth();
                    object2 = ((MbAdImage)object2).getHeight();
                    this.B0(appCompatImageView, (Integer)object3, (Integer)object2);
                } else {
                    int n9 = y.e();
                    object2 = n9;
                    n8 = y.c();
                    object3 = n8;
                    this.B0(appCompatImageView, (Integer)object2, (Integer)object3);
                }
            } else {
                object2 = "\u56fe\u7247\u5e7f\u544a\u7d20\u6750\u4e3a\u7a7a";
                this.C0((String)object2);
            }
            ((ViewGroup)object).removeAllViews();
            ((ViewGroup)object).addView(appCompatImageView);
        } else {
            object = "\u56fe\u7247\u5e7f\u544a\u5bb9\u5668\u4e3a\u7a7a";
            this.C0((String)object);
        }
    }

    private final void Q0() {
        boolean bl;
        Object object = this.f0();
        if (object != null) {
            object = ((AdMaterialList)object).getType();
        } else {
            bl = false;
            object = null;
        }
        Object object2 = "TextAdMaterial";
        bl = Intrinsics.c(object, object2);
        if (bl) {
            this.P0();
        } else {
            this.G0();
        }
        object = this.o0();
        if (object != null) {
            ti.g g9;
            m m8 = new m(this);
            int n8 = 1;
            long l8 = 0L;
            object2 = g9;
            g9 = new ti.g(l8, m8, n8, null);
            ((View)object).setOnClickListener(g9);
        }
        this.S0();
        object = this.e0();
        if (object != null) {
            object2 = com.transsion.ad.strategy.i.a;
            ((i)object2).a((View)object);
        }
    }

    public static /* synthetic */ void R(AbsBiddingActivity absBiddingActivity, AppCompatImageView appCompatImageView, View view) {
        AbsBiddingActivity.T0(absBiddingActivity, appCompatImageView, view);
    }

    private static final Unit R0(AbsBiddingActivity absBiddingActivity, View view) {
        Intrinsics.h(view, "it");
        absBiddingActivity.W();
        return Unit.a;
    }

    private final void S0() {
        FrameLayout frameLayout = this.w0();
        if (frameLayout != null) {
            int n8;
            Object object = this.f0();
            if (object != null) {
                object = ((AdMaterialList)object).getType();
            } else {
                n8 = 0;
                object = null;
            }
            Object object2 = "TextAdMaterial";
            n8 = Intrinsics.c(object, object2);
            if (n8 != 0) {
                n8 = 8;
            } else {
                object = new AppCompatImageView(this);
                int n9 = R$mipmap.ad_volumeoff;
                ((AppCompatImageView)object).setImageResource(n9);
                frameLayout.removeAllViews();
                n9 = -1;
                frameLayout.addView((View)object, n9, n9);
                object2 = new o(this, (AppCompatImageView)object);
                frameLayout.setOnClickListener((View.OnClickListener)object2);
                n8 = 0;
                object = null;
            }
            frameLayout.setVisibility(n8);
        }
    }

    public static /* synthetic */ void T(AbsBiddingActivity absBiddingActivity) {
        AbsBiddingActivity.b0(absBiddingActivity);
    }

    private static final void T0(AbsBiddingActivity absBiddingActivity, AppCompatImageView appCompatImageView, View view) {
        int n8 = absBiddingActivity.L0();
        if (n8 != 0) {
            n8 = R$mipmap.ad_volumeoff;
            appCompatImageView.setImageResource(n8);
        } else {
            n8 = R$mipmap.ad_volumeon;
            appCompatImageView.setImageResource(n8);
        }
    }

    public static /* synthetic */ Unit U(AbsBiddingActivity absBiddingActivity, View view) {
        return AbsBiddingActivity.R0(absBiddingActivity, view);
    }

    private final void U0() {
        this.F0();
        int n8 = this.k;
        if (n8 >= 0) {
            Handler handler = this.j;
            Runnable runnable2 = this.p;
            long l8 = 1000L;
            handler.postDelayed(runnable2, l8);
        }
    }

    public static /* synthetic */ void V(AbsBiddingActivity absBiddingActivity, String string2) {
        AbsBiddingActivity.D0(absBiddingActivity, string2);
    }

    private final void X() {
        Object object;
        Object object2 = this.getIntent();
        if (object2 != null && (object2 = ((Intent)object2).getStringExtra((String)(object = "action_close"))) != null) {
            object = new Intent((String)object2);
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.b;
            ((Intent)object).putExtra("ad_max_ecpm_object", biddingIntermediateMaterialBean);
            object2 = r1.a.b(this);
            ((r1.a)object2).d((Intent)object);
        }
    }

    private static final void b0(AbsBiddingActivity absBiddingActivity) {
        int n8 = absBiddingActivity.k;
        absBiddingActivity.H0(n8);
        n8 = absBiddingActivity.j0();
        int n9 = absBiddingActivity.k;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("countdownRunnable() --> times = ");
        stringBuilder.append(n8);
        String string2 = " --> i = ";
        stringBuilder.append(string2);
        stringBuilder.append(n9);
        String string3 = stringBuilder.toString();
        int n10 = 4;
        int n11 = 3;
        b$a.c(absBiddingActivity, n11, string3, null, false, n10, null);
        n8 = absBiddingActivity.k;
        if (n8 == 0) {
            absBiddingActivity.z0();
        }
        absBiddingActivity.k = n8 = absBiddingActivity.k + -1;
        absBiddingActivity.U0();
    }

    private final g s0() {
        return this.l;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void x0() {
        block26: {
            block22: {
                block24: {
                    block23: {
                        block21: {
                            block20: {
                                try {
                                    var1_1 = Result.Companion;
                                    var1_1 = this.getIntent();
                                    var2_4 = null;
                                    if (var1_1 == null) break block20;
                                    var3_5 = "scene_id";
                                    var1_1 = var1_1.getStringExtra((String)var3_5);
                                    break block21;
                                }
                                catch (Throwable var1_2) {
                                    break block22;
                                }
                            }
                            var4_12 = 0;
                            var1_1 = null;
                        }
                        this.e = var1_1;
                        var1_1 = this.getIntent();
                        var5_13 = 0;
                        var3_5 = null;
                        if (var1_1 != null) {
                            var6_6 = "app_layout_id";
                            var4_12 = var1_1.getIntExtra((String)var6_6, 0);
                        } else {
                            var4_12 = 0;
                            var1_1 = null;
                        }
                        this.d = var4_12;
                        try {
                            var1_1 = this.getIntent();
                            if (var1_1 == null) break block23;
                            var1_1 = var1_1.getExtras();
                            break block24;
                        }
                        catch (Throwable var1_3) {
                            ** GOTO lbl-1000
                        }
                    }
                    var4_12 = 0;
                    var1_1 = null;
                }
                if (var1_1 != null && (var6_6 = var1_1.keySet()) != null) {
                    var6_6 = (Iterable)var6_6;
                    var6_6 = var6_6.iterator();
                    while ((var7_7 = (int)var6_6.hasNext()) != 0) {
                        var8_14 /* !! */  = var6_6.next();
                        var9_8 = var1_1.get((String)(var8_14 /* !! */  = (String)var8_14 /* !! */ ));
                        if (var9_8 != null) {
                            var9_8 = var9_8.getClass();
                            var9_8 = var9_8.getName();
                        } else {
                            var9_8 = null;
                        }
                        var10_9 = new StringBuilder();
                        var11_10 = "\u5904\u7406 FM Parcelable \u5f02\u5e38 --> Bundle key = ";
                        var10_9.append(var11_10);
                        var10_9.append((String)var8_14 /* !! */ );
                        var8_14 /* !! */  = ", valueClass = ";
                        var10_9.append((String)var8_14 /* !! */ );
                        var10_9.append((String)var9_8);
                        var8_14 /* !! */  = var10_9.toString();
                        var9_8 = "parcelable";
                        var12_11 = 6;
                        this.onLog(var12_11, (String)var8_14 /* !! */ , (String)var9_8, false);
                    }
                    var1_1 = Unit.a;
                } else {
                    var4_12 = 0;
                    var1_1 = null;
                }
                Result.constructor-impl(var1_1);
                ** GOTO lbl75
lbl-1000:
                // 1 sources

                {
                    block25: {
                        block27: {
                            var3_5 = Result.Companion;
                            var1_1 = ResultKt.a(var1_3);
                            Result.constructor-impl(var1_1);
lbl75:
                            // 2 sources

                            var4_12 = Build.VERSION.SDK_INT;
                            var5_13 = 33;
                            var6_6 = "ad_max_ecpm_object";
                            if (var4_12 < var5_13) break block27;
                            var1_1 = this.getIntent();
                            if (var1_1 != null) {
                                var3_5 = BiddingIntermediateMaterialBean.class;
                                var1_1 = com.cloud.hisavana.sdk.common.activity.c.a((Intent)var1_1, var6_6, var3_5);
                                var1_1 = (BiddingIntermediateMaterialBean)var1_1;
                                break block25;
                            } else {
                                while (true) {
                                    var4_12 = 0;
                                    var1_1 = null;
                                    break block25;
                                    break;
                                }
                            }
                        }
                        if ((var1_1 = this.getIntent()) == null) ** continue;
                        var1_1 = var1_1.getParcelableExtra((String)var6_6);
                        var1_1 = (BiddingIntermediateMaterialBean)var1_1;
                    }
                    this.b = var1_1;
                    if (var1_1 != null) {
                        var1_1 = var1_1.getPlans();
                    } else {
                        var4_12 = 0;
                        var1_1 = null;
                    }
                    this.a = var1_1;
                    if (var1_1 == null || (var1_1 = var1_1.getAdMaterialList()) == null) ** GOTO lbl111
                    var1_1 = (Collection)var1_1;
                    var4_12 = (int)var1_1.isEmpty();
                    var5_13 = 1;
                    if ((var4_12 ^= var5_13) != var5_13) ** GOTO lbl111
                }
                {
                    var1_1 = this.a;
                    if (var1_1 != null && (var1_1 = var1_1.getAdMaterialList()) != null) {
                        var2_4 = var1_1 = CollectionsKt.k0((List)var1_1);
                        var2_4 = (AdMaterialList)var1_1;
                    }
                    this.c = var2_4;
lbl111:
                    // 3 sources

                    var1_1 = Unit.a;
                    var1_1 = Result.constructor-impl(var1_1);
                    break block26;
                }
            }
            var2_4 = Result.Companion;
            var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        }
        var1_1 = Result.exceptionOrNull-impl(var1_1);
        if (var1_1 == null) {
            return;
        }
        var1_1 = var1_1.getMessage();
        var2_4 = new StringBuilder();
        var3_5 = "initExtData() --> it = ";
        var2_4.append((String)var3_5);
        var2_4.append((String)var1_1);
        var9_8 = var2_4.toString();
        var13_15 = 12;
        var7_7 = 6;
        var12_11 = 0;
        var10_9 = null;
        var11_10 = null;
        var6_6 = this;
        b$a.c(this, var7_7, (String)var9_8, null, false, var13_15, null);
    }

    public void B0(AppCompatImageView appCompatImageView, Integer n8, Integer n9) {
    }

    public final void C0(String string2) {
        FrameLayout frameLayout = this.o0();
        if (frameLayout != null) {
            n n8 = new n(this, string2);
            frameLayout.post(n8);
        }
    }

    public void E0() {
        a a9 = com.transsion.ad.scene.a.a;
        String string2 = this.getSceneId();
        boolean bl = a9.v(string2);
        if (bl) {
            this.W();
        }
    }

    public abstract void H0(int var1);

    public final void I0() {
        long l8 = this.f;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 == false) {
            this.f = l8 = SystemClock.elapsedRealtime();
            this.U0();
        }
    }

    public final void J0() {
        AtomicBoolean atomicBoolean = this.g;
        boolean bl = atomicBoolean.get();
        if (!bl && (bl = (atomicBoolean = this.h).get())) {
            atomicBoolean = this.g;
            boolean bl2 = true;
            atomicBoolean.set(bl2);
            this.c0();
        }
    }

    public void M0() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        if (n8 != n9) {
            n8 = 1;
            this.setRequestedOrientation(n8);
        }
    }

    public final void N0(boolean bl) {
        if (bl) {
            g g9 = this.s0();
            if (g9 != null) {
                g9.pause();
            }
            this.F0();
        } else {
            g g10 = this.s0();
            if (g10 != null) {
                g10.play();
            }
            this.U0();
        }
    }

    public abstract void O0();

    public final void V0() {
        Object object = MBAd.a.c();
        if (object != null && (object = ((MBAd$a)object).e()) != null) {
            String string2 = this.getSceneId();
            object.c(string2);
        }
    }

    public final void W() {
        Object object;
        Object object2 = this.getIntent();
        if (object2 != null && (object2 = ((Intent)object2).getStringExtra((String)(object = "action_click"))) != null) {
            object = new Intent((String)object2);
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.b;
            ((Intent)object).putExtra("ad_max_ecpm_object", biddingIntermediateMaterialBean);
            object2 = r1.a.b(this);
            ((r1.a)object2).d((Intent)object);
        }
    }

    public void W0(ImmersionBar immersionBar) {
        Intrinsics.h(immersionBar, "with");
    }

    public final void Y() {
        Object object;
        Object object2 = this.getIntent();
        if (object2 != null && (object2 = ((Intent)object2).getStringExtra((String)(object = "action_resume"))) != null) {
            object = new Intent((String)object2);
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.b;
            ((Intent)object).putExtra("ad_max_ecpm_object", biddingIntermediateMaterialBean);
            object2 = r1.a.b(this);
            ((r1.a)object2).d((Intent)object);
        }
    }

    public final void Z() {
        Object object;
        Object object2 = this.getIntent();
        if (object2 != null && (object2 = ((Intent)object2).getStringExtra((String)(object = "action_rewarded"))) != null) {
            object = new Intent((String)object2);
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.b;
            ((Intent)object).putExtra("ad_max_ecpm_object", biddingIntermediateMaterialBean);
            object2 = r1.a.b(this);
            ((r1.a)object2).d((Intent)object);
        }
    }

    protected final void a0(View object) {
        int n8;
        Intrinsics.h(object, "view");
        ViewGroup.LayoutParams layoutParams = ((View)object).getLayoutParams();
        int n9 = layoutParams instanceof ConstraintLayout$b;
        if (n9 != 0) {
            layoutParams = (ConstraintLayout$b)layoutParams;
        } else {
            n8 = 0;
            layoutParams = null;
        }
        if (layoutParams != null) {
            n8 = ((ViewGroup.MarginLayoutParams)layoutParams).topMargin;
        } else {
            n8 = 0;
            layoutParams = null;
        }
        n9 = ImmersionBar.getStatusBarHeight(this);
        ViewGroup.LayoutParams layoutParams2 = ((View)object).getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2 = (ConstraintLayout$b)layoutParams2;
            ((ViewGroup.MarginLayoutParams)layoutParams2).topMargin = n9 += n8;
            ((View)object).setLayoutParams(layoutParams2);
            return;
        }
        object = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        throw object;
    }

    public final void c0() {
        Object object;
        Object object2 = this.getIntent();
        if (object2 != null && (object2 = ((Intent)object2).getStringExtra((String)(object = "action_display"))) != null) {
            object = new Intent((String)object2);
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.b;
            ((Intent)object).putExtra("ad_max_ecpm_object", biddingIntermediateMaterialBean);
            object2 = r1.a.b(this);
            ((r1.a)object2).d((Intent)object);
        }
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public final void d0() {
        v v8 = v.a;
        int n8 = this.h0();
        if ((n8 = (int)(v8.a(n8) ? 1 : 0)) != 0) {
            v8.c();
        }
        this.finish();
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        String string2 = "ev";
        Intrinsics.h(motionEvent, string2);
        boolean bl = motionEvent.getActionMasked();
        if (bl) {
            boolean bl2 = true;
            if (bl == bl2) {
                float f13 = motionEvent.getX();
                float f9 = this.n;
                f13 -= f9;
                f9 = motionEvent.getY();
                float f10 = this.o;
                f9 -= f10;
                f13 *= f13;
                f9 *= f9;
                float f11 = (f13 += f9) - (f9 = 10000.0f);
                float f12 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
                if (f12 > 0) {
                    this.E0();
                    return bl2;
                }
            }
        } else {
            float f13;
            this.n = f13 = motionEvent.getX();
            this.o = f13 = motionEvent.getY();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public abstract View e0();

    public final AdMaterialList f0() {
        return this.c;
    }

    public final AdPlans g0() {
        return this.a;
    }

    public String getClassTag() {
        return b$a.a(this);
    }

    public String getSceneId() {
        String string2 = this.e;
        if (string2 == null) {
            string2 = "";
        }
        return string2;
    }

    public double getVisibilityThreshold() {
        return r$a$a.a(this);
    }

    public View getVisibilityView() {
        return this.o0();
    }

    public abstract int h0();

    public final int i0() {
        return this.d;
    }

    public void initPlayer() {
        f$a.b(this);
    }

    public int j0() {
        Object object;
        int n8 = this.h0();
        int n9 = 4;
        int n10 = 3;
        if (n8 != n10) {
            if (n8 != n9) {
                n8 = 0;
                object = null;
            } else {
                object = com.transsion.ad.scene.a.a;
                String string2 = this.getSceneId();
                object = ((a)object).j(string2);
            }
        } else {
            object = com.transsion.ad.scene.a.a;
            String string3 = this.getSceneId();
            object = ((a)object).u(string3);
        }
        if (object == null) {
            n8 = this.h0();
            if (n8 != n10) {
                if (n8 != n9) {
                    n8 = 0;
                    object = null;
                } else {
                    object = com.transsion.ad.scene.b.a;
                    n8 = ((b)object).c();
                }
            } else {
                object = com.transsion.ad.scene.b.a;
                n8 = ((b)object).h();
            }
            object = n8;
        }
        return (Integer)object;
    }

    public final int k0() {
        a a9 = com.transsion.ad.scene.a.a;
        String string2 = this.getSceneId();
        return a9.e(string2);
    }

    public ImageView.ScaleType l0() {
        return ImageView.ScaleType.FIT_CENTER;
    }

    public boolean m0() {
        return true;
    }

    protected final BiddingIntermediateMaterialBean n0() {
        return this.b;
    }

    public abstract FrameLayout o0();

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e e9) {
        f$a.c(this, e9);
    }

    public void onBufferedPosition(long l8, e e9) {
        f$a.d(this, l8, e9);
    }

    public void onCompletion(e e9) {
        f$a.e(this, e9);
    }

    protected void onCreate(Bundle object) {
        this.M0();
        super.onCreate((Bundle)object);
        object = ImmersionBar.with(this);
        int n8 = 0;
        ((ImmersionBar)object).statusBarAlpha(0.0f);
        Intrinsics.e(object);
        this.W0((ImmersionBar)object);
        ((ImmersionBar)object).init();
        object = this.u0();
        this.setContentView((View)object);
        object = this.t0();
        if (object != null) {
            this.a0((View)object);
        }
        object = this.getWindow();
        n8 = -1;
        ((Window)object).setLayout(n8, n8);
        int n9 = 0;
        this.setFinishOnTouchOutside(false);
        this.x0();
        object = this.g0();
        if (object != null && (n9 = TextUtils.isEmpty((CharSequence)(object = this.getSceneId()))) == 0) {
            int n10 = 4;
            int n11 = 3;
            String string2 = "onCreate() --> \u5f00\u59cb\u5c55\u793a\u5e7f\u544a";
            b$a.c(this, n11, string2, null, false, n10, null);
            this.k = n9 = this.j0();
            r.a.g(this);
            this.O0();
            this.Q0();
            this.A0();
            object = this.getIntent();
            n8 = 1;
            if (object != null) {
                String string3 = "is_show_member_btn";
                n9 = ((Intent)object).getBooleanExtra(string3, n8 != 0) ? 1 : 0;
                object = n9 != 0;
            } else {
                n9 = 0;
                object = null;
            }
            if (object != null && (n9 = (Boolean)object ^ n8) == n8) {
                object = this.p0();
                n8 = 8;
                if (object != null) {
                    ((View)object).setVisibility(n8);
                }
                if ((object = this.q0()) != null) {
                    ((View)object).setVisibility(n8);
                }
            }
        } else {
            object = "onCreate() --> \u5f00\u59cb\u5c55\u793a\u5e7f\u544a --> getAdPlan() == null || getSceneId() is empty";
            this.C0((String)object);
        }
    }

    protected void onDestroy() {
        super.onDestroy();
        this.j.removeCallbacksAndMessages(null);
        r.a.n(this);
        g g9 = this.s0();
        if (g9 != null) {
            g9.release();
        }
        this.K0();
        this.X();
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        f$a.h(this, bl);
    }

    public void onLoadingBegin(e e9) {
        f$a.i(this, e9);
    }

    public void onLoadingEnd(e e9) {
        f$a.k(this, e9);
    }

    public void onLoadingProgress(int n8, float f9, e e9) {
        f$a.m(this, n8, f9, e9);
    }

    public void onLog(int n8, String string2, String string3, boolean bl) {
        b$a.b(this, n8, string2, string3, bl);
    }

    public void onLoopingStart() {
        f$a.o(this);
    }

    public void onMediaItemTransition(String string2) {
        f$a.p(this, string2);
    }

    public void onPlayError(PlayError object, e e9) {
        Intrinsics.h(object, "errorInfo");
        f$a.q(this, (PlayError)object, e9);
        object = ((PlayError)object).getErrorMessage();
        this.C0((String)object);
    }

    public void onPlayerRelease(e e9) {
        f$a.t(this, e9);
    }

    public void onPlayerReset() {
        f$a.v(this);
    }

    public void onPrepare(e object) {
        f$a.w(this, (e)object);
        object = this.s0();
        if (object != null) {
            object.play();
        }
    }

    public void onProgress(long l8, e e9) {
        f$a.y(this, l8, e9);
    }

    public void onRenderFirstFrame() {
        f$a.A(this);
        this.h.set(true);
        b$a.c(this, 0, "onRenderFirstFrame", "zxb_video", false, 9, null);
    }

    protected void onResume() {
        super.onResume();
        com.transsion.ad.scene.c c9 = com.transsion.ad.scene.c.a;
        Object object = this.e;
        boolean bl = c9.g((String)object);
        if (bl) {
            int n8 = 13;
            String string2 = "onResume() --> \u91cd\u65b0\u8fdb\u5165\u9875\u9762\u7684\u65f6\u5019\u9700\u8981\u6821\u9a8c\u4e00\u4e0b\uff0cisVipSkipAd == true";
            object = this;
            b$a.c(this, 0, string2, null, false, n8, null);
            this.d0();
        }
    }

    public void onSetDataSource() {
        f$a.B(this);
    }

    public void onTracksAudioBitrateChange(int n8) {
        f$a.C(this, n8);
    }

    public void onTracksChange(c c9) {
        f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        f$a.E(this, n8);
    }

    public void onVideoPause(e e9) {
        f$a.F(this, e9);
    }

    public void onVideoSizeChanged(int n8, int n9) {
        f$a.H(this, n8, n9);
    }

    public void onVideoStart(e e9) {
        f$a.I(this, e9);
    }

    public void onVisibilityChanged(boolean bl) {
        boolean bl2 = this.m;
        if (!bl2 && bl) {
            this.Y();
        }
        this.m = bl;
        if (bl) {
            this.I0();
            g g9 = this.s0();
            if (g9 != null && !(bl = g9.isPlaying()) && (g9 = this.s0()) != null) {
                g9.play();
            }
            this.J0();
        } else {
            g g10 = this.s0();
            if (g10 != null) {
                g10.pause();
            }
            this.K0();
            this.F0();
        }
    }

    public abstract View p0();

    public abstract View q0();

    public boolean r0() {
        return true;
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }

    protected View t0() {
        return null;
    }

    public abstract View u0();

    public ScaleMode v0() {
        return ScaleMode.SCALE_ASPECT_FIT;
    }

    public abstract FrameLayout w0();

    protected final AtomicBoolean y0() {
        return this.h;
    }

    public abstract void z0();
}

