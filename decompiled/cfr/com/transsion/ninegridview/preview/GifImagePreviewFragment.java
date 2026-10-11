/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.y;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.R$drawable;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import com.transsion.ninegridview.preview.GifImagePreviewFragment$a;
import com.transsion.ninegridview.preview.GifImagePreviewFragment$b;
import com.transsion.ninegridview.preview.GifImagePreviewFragment$initView$5;
import com.transsion.ninegridview.preview.d;
import com.transsion.ninegridview.preview.e;
import com.transsion.photoview.PhotoView;
import com.transsion.photoview.i;
import ej.f;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import on.c;

public final class GifImagePreviewFragment
extends BaseFragment {
    public static final GifImagePreviewFragment$a d;
    private Image a;
    private int b;
    private Boolean c;

    static {
        GifImagePreviewFragment$a gifImagePreviewFragment$a;
        d = gifImagePreviewFragment$a = new GifImagePreviewFragment$a(null);
    }

    public GifImagePreviewFragment() {
        Boolean bl;
        this.c = bl = Boolean.FALSE;
    }

    public static /* synthetic */ void a0(GifImagePreviewFragment gifImagePreviewFragment, View view) {
        GifImagePreviewFragment.f0(gifImagePreviewFragment, view);
    }

    public static /* synthetic */ void b0(GifImagePreviewFragment gifImagePreviewFragment, View view) {
        GifImagePreviewFragment.e0(gifImagePreviewFragment, view);
    }

    public static final /* synthetic */ Image c0(GifImagePreviewFragment gifImagePreviewFragment) {
        return gifImagePreviewFragment.a;
    }

    private static final void e0(GifImagePreviewFragment object, View object2) {
        object2 = ((Fragment)object).getContext();
        boolean bl = object2 instanceof GifImagePreviewActivity;
        if (bl) {
            object = ((Fragment)object).getContext();
            object2 = "null cannot be cast to non-null type com.transsion.ninegridview.preview.GifImagePreviewActivity";
            Intrinsics.f(object, (String)object2);
            object = (GifImagePreviewActivity)object;
            ((BaseCommonActivity)object).finish();
        }
    }

    private static final void f0(GifImagePreviewFragment object, View object2) {
        object2 = ((Fragment)object).getContext();
        boolean bl = object2 instanceof GifImagePreviewActivity;
        if (bl) {
            object = ((Fragment)object).getContext();
            object2 = "null cannot be cast to non-null type com.transsion.ninegridview.preview.GifImagePreviewActivity";
            Intrinsics.f(object, (String)object2);
            object = (GifImagePreviewActivity)object;
            ((GifImagePreviewActivity)object).finishActivityAnim();
        }
    }

    public c d0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = on.c.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    /*
     * Unable to fully structure code
     */
    public void initView(View var1_1, Bundle var2_2) {
        block16: {
            block15: {
                var2_2 = "view";
                Intrinsics.h(var1_1, (String)var2_2);
                var1_1 = (c)this.getMViewBinding();
                if (var1_1 != null && (var1_1 = var1_1.b) != null) {
                    var2_2 = new d(this);
                    var1_1.setOnClickListener((View.OnClickListener)var2_2);
                }
                if ((var1_1 = this.a) != null && (var1_1 = var1_1.getWidth()) != null) {
                    var3_3 = var1_1.intValue();
lbl9:
                    // 2 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var3_3 = y.e();
                ** while (true)
                var4_4 = var3_3;
                var2_2 = this.a;
                if (var2_2 != null && (var2_2 = var2_2.getHeight()) != null) {
                    var5_5 = var2_2.intValue();
lbl17:
                    // 2 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var5_5 = y.c();
                ** while (true)
                var6_6 = var5_5;
                var7_7 = y.e();
                var8_8 = var7_7;
                var6_6 = var6_6 / var4_4 * var8_8;
                var1_1 = (c)this.getMViewBinding();
                if (var1_1 != null && (var1_1 = var1_1.e) != null) {
                    var9_9 = new e(this);
                    var1_1.setOnClickListener((View.OnClickListener)var9_9);
                }
                if ((var1_1 = (c)this.getMViewBinding()) != null && (var1_1 = var1_1.e) != null) {
                    var9_9 = new GifImagePreviewFragment$b(this);
                    var1_1.setSlideUpAndDownListener((i)var9_9);
                }
                if ((var1_1 = (c)this.getMViewBinding()) == null || (var1_1 = var1_1.e) == null) break block16;
                var9_9 = this.a;
                var10_10 = 0;
                var11_11 = null;
                if (var9_9 == null || (var9_9 = var9_9.getGifBean()) == null || (var9_9 = var9_9.getVideoUrl()) == null || (var12_12 = var9_9.length()) <= false) ** GOTO lbl45
                var9_9 = this.a;
                if (var9_9 != null && (var9_9 = var9_9.getGifBean()) != null) {
                    var9_9 = var9_9.getFirstFrameUrl();
                } else {
                    while (true) {
                        var12_12 = false;
                        var9_9 = null;
                        break block15;
                        break;
                    }
lbl45:
                    // 1 sources

                    if ((var9_9 = this.a) == null) ** continue;
                    var9_9 = var9_9.getUrl();
                }
            }
            var13_13 = this.c;
            var14_14 = Boolean.TRUE;
            var15_15 = Intrinsics.c(var13_13, var14_14);
            if (var15_15) {
                var2_2 = this.a;
                if (var2_2 != null) {
                    var2_2 = var2_2.getUrl();
                }
                var2_2 = y0.b();
                var13_13 = o0.a((CoroutineContext)var2_2);
                var16_16 = new GifImagePreviewFragment$initView$5(this, (PhotoView)var1_1, null);
                var17_17 = 3;
                var14_14 = null;
                kotlinx.coroutines.i.d((n0)var13_13, null, null, var16_16, var17_17, null);
            } else {
                var11_11 = this.a;
                if (var11_11 != null) {
                    var11_11 = var11_11.getUrl();
                }
                var11_11 = f.a;
                var13_13 = this.requireContext();
                var14_14 = "requireContext(...)";
                Intrinsics.g(var13_13, (String)var14_14);
                var11_11 = var11_11.m((Context)var13_13);
                if (var9_9 == null) {
                    var9_9 = "";
                }
                var9_9 = var11_11.g((String)var9_9);
                var10_10 = R$drawable.ic_default_color;
                var9_9 = var9_9.i(var10_10);
                var7_7 = (int)var8_8;
                var18_18 = var9_9.m(var7_7);
                var5_5 = (int)var6_6;
                var2_2 = var18_18.c(var5_5);
                var7_7 = 0;
                var8_8 = 0.0f;
                var18_18 = null;
                var2_2 = var2_2.j(0);
                var12_12 = true;
                var2_2 = var2_2.f(var12_12).e(var12_12).k(false).h(false);
                var2_2.d((ImageView)var1_1);
            }
        }
    }

    public void lazyLoadData() {
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null) {
            int n8;
            Object object2 = ((Bundle)object).getSerializable("image_list");
            boolean bl = object2 instanceof Image;
            if (bl) {
                object2 = (Image)object2;
            } else {
                n8 = 0;
                object2 = null;
            }
            this.a = object2;
            this.b = n8 = ((BaseBundle)object).getInt("CURRENT_ITEM");
            object2 = "IS_BUILTIN";
            bl = false;
            boolean bl2 = ((BaseBundle)object).getBoolean((String)object2, false);
            this.c = object = Boolean.valueOf(bl2);
        }
    }
}

