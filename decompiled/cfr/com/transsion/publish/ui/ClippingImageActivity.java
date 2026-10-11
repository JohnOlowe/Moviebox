/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.blankj.utilcode.util.n;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.ui.ClippingImageActivity$a;
import com.transsion.publish.ui.ClippingImageActivity$b;
import com.transsion.publish.ui.a;
import com.transsion.publish.ui.b;
import com.transsion.publish.ui.c;
import com.transsion.publish.view.clip.ClipImageView;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.k;
import io.reactivex.rxjava3.core.l;
import io.reactivex.rxjava3.core.o;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import mp.e;
import mp.g;

public final class ClippingImageActivity
extends BaseActivity {
    public static final ClippingImageActivity$a j;
    private String a;
    private io.reactivex.rxjava3.disposables.c b;
    private String c = "ClipHandler";
    private int d;
    private int e;
    private int f;
    private int g;
    private long h;
    private int i;

    static {
        ClippingImageActivity$a clippingImageActivity$a;
        j = clippingImageActivity$a = new ClippingImageActivity$a(null);
    }

    public static /* synthetic */ void e0(ClippingImageActivity clippingImageActivity, View view) {
        ClippingImageActivity.q0(clippingImageActivity, view);
    }

    public static /* synthetic */ void f0(ClippingImageActivity clippingImageActivity, View view) {
        ClippingImageActivity.p0(clippingImageActivity, view);
    }

    public static /* synthetic */ void g0(ClippingImageActivity clippingImageActivity, ClipImageView clipImageView, k k8) {
        ClippingImageActivity.v0(clippingImageActivity, clipImageView, k8);
    }

    public static final /* synthetic */ int h0(ClippingImageActivity clippingImageActivity) {
        return clippingImageActivity.g;
    }

    public static final /* synthetic */ long i0(ClippingImageActivity clippingImageActivity) {
        return clippingImageActivity.h;
    }

    /*
     * Unable to fully structure code
     */
    private final void initData() {
        var1_1 = this.getIntent();
        var2_2 = 0;
        this.i = var3_3 = var1_1.getIntExtra("source", 0);
        var1_1 = this.getIntent().getStringExtra("uri");
        var4_4 = ((hp.a)this.getMViewBinding()).e;
        var4_4.setStart(0);
        if (var1_1 != null) {
            var4_4 = ((hp.a)this.getMViewBinding()).f;
            var5_5 = "srcPic";
            Intrinsics.g(var4_4, var5_5);
            this.r0((ClipImageView)var4_4, (String)var1_1);
        }
        var1_1 = ((hp.a)this.getMViewBinding()).b;
        var4_4 = new a(this);
        var1_1.setOnClickListener((View.OnClickListener)var4_4);
        var1_1 = ((hp.a)this.getMViewBinding()).g;
        var4_4 = new b(this);
        var1_1.setOnClickListener((View.OnClickListener)var4_4);
        var3_3 = this.i;
        var6_6 = true;
        if (var3_3 == 0) ** GOTO lbl-1000
        var7_7 = 5;
        var8_8 = 7.0E-45f;
        if (var7_7 != var3_3) {
            var1_1 = ((hp.a)this.getMViewBinding()).e;
            var1_1.setStart((int)var6_6);
        } else lbl-1000:
        // 2 sources

        {
            this.d = var3_3 = y.b() + -2;
            var1_1 = mp.g.a;
            var8_8 = 202.0f;
            this.e = var3_3 = var1_1.a(this, var8_8);
            ((hp.a)this.getMViewBinding()).e.setSizeNeedChange(false);
            var1_1 = ((hp.a)this.getMViewBinding()).e;
            var7_7 = this.d;
            var9_9 = this.e;
            var1_1.setStartWH(var7_7, var9_9);
            ((hp.a)this.getMViewBinding()).e.setSizeNeedChange(false);
            var1_1 = ((hp.a)this.getMViewBinding()).f;
            var2_2 = this.d;
            var7_7 = this.e;
            var1_1.setCropWH(var2_2, var7_7);
        }
        var1_1 = this.getLogViewConfig();
        if (var1_1 != null) {
            var1_1.k(var6_6);
        }
    }

    private final void initView() {
        this.s0(this);
    }

    public static final /* synthetic */ int j0(ClippingImageActivity clippingImageActivity) {
        return clippingImageActivity.f;
    }

    public static final /* synthetic */ io.reactivex.rxjava3.disposables.c k0(ClippingImageActivity clippingImageActivity) {
        return clippingImageActivity.b;
    }

    public static final /* synthetic */ String l0(ClippingImageActivity clippingImageActivity) {
        return clippingImageActivity.c;
    }

    public static final /* synthetic */ void m0(ClippingImageActivity clippingImageActivity, io.reactivex.rxjava3.disposables.c c9) {
        clippingImageActivity.b = c9;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final File n0(ClipImageView var1_1) {
        block27: {
            block28: {
                block26: {
                    block25: {
                        var1_1 = null;
                        try {
                            var2_5 = this.i;
                            if (var2_5 == 0 || (var3_6 = 5) == var2_5) break block25;
                            var4_8 = this.getMViewBinding();
                            var4_8 = (hp.a)var4_8;
                            var4_8 = var4_8.f;
                            var4_8 = var4_8.clip();
                            break block26;
                        }
                        catch (Throwable var4_9) {
                            break block27;
                        }
                        catch (IOException var4_10) {
                            var3_7 = false;
                            var5_16 = null;
                            ** GOTO lbl-1000
                        }
                    }
                    var4_8 = this.getMViewBinding();
                    var4_8 = (hp.a)var4_8;
                    var4_8 = var4_8.e;
                    var4_8 = var4_8.rect();
                    var5_16 = "rect(...)";
                    Intrinsics.g(var4_8, (String)var5_16);
                    var5_16 = this.getMViewBinding();
                    var5_16 = (hp.a)var5_16;
                    var5_16 = var5_16.f;
                    var4_8 = var5_16.clip((Rect)var4_8);
                }
                var6_18 = this.a;
                var5_16 = new File((String)var6_18);
                var7_19 = System.currentTimeMillis();
                var9_20 = new StringBuilder();
                var9_20.append(var7_19);
                var6_18 = "temp_crop.png";
                var9_20.append((String)var6_18);
                var6_18 = var9_20.toString();
                var10_21 = var5_16.exists();
                if (!var10_21 && !(var10_21 = var5_16.mkdirs())) {
                    var9_20 = lg.a.a;
                    var11_22 = this.c;
                    var12_23 = var5_16.getAbsolutePath();
                    var13_24 /* !! */  = new StringBuilder();
                    var14_25 = "cropImage, mkdirs failed, file is ";
                    var13_24 /* !! */ .append(var14_25);
                    var13_24 /* !! */ .append((String)var12_23);
                    var13_24 /* !! */  = var13_24 /* !! */ .toString();
                    var15_26 = 4;
                    var14_25 = null;
                    a$a.f((a$a)var9_20, var11_22, (String)var13_24 /* !! */ , false, var15_26, null);
                }
                var12_23 = new File((File)var5_16, (String)var6_18);
                var5_16 = new FileOutputStream((File)var12_23);
                if (var4_8 == null) break block28;
                try {
                    var6_18 = Bitmap.CompressFormat.JPEG;
                    var16_27 = 100;
                    var4_8.compress((Bitmap.CompressFormat)var6_18, var16_27, (OutputStream)var5_16);
                }
                catch (Throwable var4_11) {
                    var1_1 = var5_16;
                    break block27;
                }
                catch (IOException var4_12) {
                    ** GOTO lbl-1000
                }
            }
            if (var4_8 != null) {
                var17_28 = var4_8.getWidth();
                var6_18 = var17_28;
            } else {
                var17_28 = 0;
                var6_18 = null;
            }
            Intrinsics.e(var6_18);
            this.f = var17_28 = var6_18.intValue();
            if (var4_8 != null) {
                var2_5 = var4_8.getHeight();
                var4_8 = var2_5;
            } else {
                var2_5 = 0;
                var4_8 = null;
            }
            Intrinsics.e(var4_8);
            this.g = var2_5 = var4_8.intValue();
            var17_28 = this.f * var2_5;
            var18_29 = var17_28;
            {
                this.h = var18_29;
            }
            try {
                var5_16.flush();
            }
            catch (IOException var1_2) {
                var1_2.printStackTrace();
            }
            try {
                var5_16.close();
                return var12_23;
            }
            catch (IOException var1_3) {
                var1_3.printStackTrace();
            }
            return var12_23;
lbl-1000:
            // 2 sources

            {
                var4_8.printStackTrace();
                if (var5_16 == null) return null;
            }
            try {
                var5_16.flush();
            }
            catch (IOException var4_13) {
                var4_13.printStackTrace();
            }
            try {
                var5_16.close();
                return null;
            }
            catch (IOException var4_14) {
                var4_14.printStackTrace();
            }
            return null;
        }
        if (var1_1 == null) throw var4_15;
        try {
            var1_1.flush();
        }
        catch (IOException var5_17) {
            var5_17.printStackTrace();
        }
        try {
            var1_1.close();
            throw var4_15;
        }
        catch (IOException var1_4) {
            var1_4.printStackTrace();
        }
        throw var4_15;
    }

    private static final void p0(ClippingImageActivity clippingImageActivity, View view) {
        clippingImageActivity.finish();
    }

    private static final void q0(ClippingImageActivity clippingImageActivity, View view) {
        view = ((hp.a)clippingImageActivity.getMViewBinding()).d;
        Intrinsics.g(view, "clipLoading");
        jg.c.k(view);
        view = ((hp.a)clippingImageActivity.getMViewBinding()).f;
        Intrinsics.g(view, "srcPic");
        clippingImageActivity.u0((ClipImageView)view);
    }

    private final void r0(ClipImageView clipImageView, String object) {
        Comparable<File> comparable = new File((String)object);
        object = Glide.with(clipImageView);
        comparable = Uri.fromFile(comparable);
        ((RequestManager)object).load((Uri)comparable).into(clipImageView);
    }

    private final void s0(Context object) {
        boolean bl;
        String string2;
        boolean bl2;
        Object object2 = this.a;
        if (object2 == null || object2 != null && (bl2 = StringsKt.W((String)object2, string2 = "/data/user/", false, 2, null)) == (bl = true)) {
            object2 = mp.e.a((Context)object);
            String string3 = "/crop/";
            if (object2 != null) {
                object = ((File)object2).getAbsolutePath();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append((String)object);
                ((StringBuilder)object2).append(string3);
                object = ((StringBuilder)object2).toString();
            } else {
                object = ((Context)object).getCacheDir().getAbsolutePath();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append((String)object);
                ((StringBuilder)object2).append(string3);
                object = ((StringBuilder)object2).toString();
            }
            this.a = object;
        }
        object = this.a;
        this.t0((String)object);
    }

    private final void t0(String string2) {
        if (string2 == null) {
            return;
        }
        n.b(string2);
    }

    private final void u0(ClipImageView object) {
        Object object2 = new c(this, (ClipImageView)object);
        object = io.reactivex.rxjava3.core.j.g((l)object2);
        object2 = io.reactivex.rxjava3.android.schedulers.b.c();
        object = ((j)object).v((Scheduler)object2);
        object2 = qz.a.c();
        object = ((j)object).E((Scheduler)object2);
        object2 = new ClippingImageActivity$b(this);
        ((j)object).subscribe((o)object2);
    }

    private static final void v0(ClippingImageActivity object, ClipImageView clipImageView, k k8) {
        String string2 = "emitter";
        Intrinsics.h(k8, string2);
        a$a a$a = lg.a.a;
        String string3 = ((ClippingImageActivity)object).c;
        int n8 = 4;
        String string4 = "start....";
        a$a.f(a$a, string3, string4, false, n8, null);
        object = ((ClippingImageActivity)object).n0(clipImageView);
        boolean bl = k8.isDisposed();
        if (!bl && object != null) {
            k8.onNext(object);
        }
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("clipping_image", false, 2, null);
        return b9;
    }

    public hp.a o0() {
        hp.a a9 = hp.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.initView();
        this.initData();
    }
}

