/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.transsion.mbwidget.R$mipmap;
import com.transsion.mbwidget.utils.BitmapUtils$loadBitmap$1;
import com.transsion.mbwidget.utils.BitmapUtils$loadBitmap$bitmap$1;
import com.transsion.mbwidget.utils.BitmapUtils$loadImageWithRetry$1;
import com.transsion.mbwidget.utils.BitmapUtils$loadImageWithRetry$2;
import ej.g;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;

public final class BitmapUtils {
    public static final BitmapUtils a;

    static {
        BitmapUtils bitmapUtils;
        a = bitmapUtils = new BitmapUtils();
    }

    private BitmapUtils() {
    }

    public static final /* synthetic */ Object a(BitmapUtils bitmapUtils, Context context, String string2, int n8, Continuation continuation) {
        return bitmapUtils.e(context, string2, n8, continuation);
    }

    /*
     * Unable to fully structure code
     */
    private final Object e(Context var1_1, String var2_2, int var3_3, Continuation var4_4) {
        block18: {
            block17: {
                block20: {
                    block21: {
                        var5_6 = var4_4 instanceof BitmapUtils$loadImageWithRetry$1;
                        if (var5_6 == 0) ** GOTO lbl-1000
                        var6_7 = var4_4;
                        var6_7 = (BitmapUtils$loadImageWithRetry$1)var4_4;
                        var7_8 = var6_7.label;
                        var8_9 = -1 << -1;
                        var9_10 = var7_8 & var8_9;
                        if (var9_10 != 0) {
                            var6_7.label = var7_8 -= var8_9;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var6_7 = new BitmapUtils$loadImageWithRetry$1(this, (Continuation)var4_4);
                        }
                        var4_4 = var6_7.result;
                        var10_11 = IntrinsicsKt.f();
                        var8_9 = var6_7.label;
                        var9_10 = 1;
                        if (var8_9 == 0) break block20;
                        if (var8_9 != var9_10) break block21;
                        var11_12 = var6_7.I$1;
                        var12_13 = var6_7.I$0;
                        var13_14 = (String)var6_7.L$1;
                        var14_15 = (Context)var6_7.L$0;
                        try {
                            ResultKt.b(var4_4);
                            ** GOTO lbl71
                        }
                        catch (Exception var4_5) {
                            var15_17 = var6_7;
                            var5_6 = var12_13;
                            var2_2 = var14_15;
lbl29:
                            // 2 sources

                            while (true) {
                                var14_15 = var15_17;
                                break block17;
                                break;
                            }
                        }
                    }
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                ResultKt.b(var4_4);
                var4_4 = null;
                var15_17 = var2_2;
                var2_2 = var1_1;
                var11_12 = 0;
                var1_1 = null;
                var16_18 = var3_3;
                var13_14 = var15_17;
lbl44:
                // 2 sources

                while (true) {
                    block19: {
                        var8_9 = 0;
                        var14_15 = null;
                        if (var11_12 >= var16_18) break block18;
                        try {
                            var17_19 = y0.b();
                        }
                        catch (Exception var14_16) {
                            var15_17 = var6_7;
                            var5_6 = var16_18;
                            var4_4 = var14_16;
                            ** continue;
                        }
                        var18_20 = new BitmapUtils$loadImageWithRetry$2((Context)var2_2, var13_14, null);
                        var6_7.L$0 = var2_2;
                        var6_7.L$1 = var13_14;
                        var6_7.I$0 = var16_18;
                        var6_7.I$1 = var11_12;
                        var6_7.label = var9_10;
                        var4_4 = i.g((CoroutineContext)var17_19, (Function2)var18_20, (Continuation)var6_7);
                        if (var4_4 != var10_11) break block19;
                        return var10_11;
                    }
                    return var4_4;
                }
            }
            var17_19 = lg.a.a;
            var18_20 = new StringBuilder();
            var18_20.append("load Bitmap Failed-attempt-");
            var18_20.append(var11_12 += var9_10);
            var18_20.append(" :");
            var18_20.append(var13_14);
            var18_20 = var18_20.toString();
            var19_21 = "DeskWidget_";
            var17_19.c(var19_21, (String)var18_20, (boolean)var9_10);
            if (var11_12 == var5_6) {
                var4_4.printStackTrace();
            }
            var16_18 = var5_6;
            var6_7 = var14_15;
            ** while (true)
        }
        return null;
    }

    static /* synthetic */ Object f(BitmapUtils bitmapUtils, Context context, String string2, int n8, Continuation continuation, int n9, Object object) {
        if ((n9 &= 4) != 0) {
            n8 = 2;
        }
        return bitmapUtils.e(context, string2, n8, continuation);
    }

    public final Bitmap b(int n8) {
        Bitmap bitmap2 = BitmapFactory.decodeResource(((Context)Utils.a()).getResources(), n8);
        Intrinsics.g(bitmap2, "decodeResource(...)");
        return bitmap2;
    }

    public final Bitmap c() {
        int n8 = R$mipmap.ic_default_cover;
        return this.b(n8);
    }

    /*
     * Unable to fully structure code
     */
    public final Object d(Context var1_1, String var2_2, int var3_3, Continuation var4_4) {
        block10: {
            block9: {
                block7: {
                    block8: {
                        var5_5 = var3_3;
                        var6_6 = var4_4;
                        var7_7 = var4_4 instanceof BitmapUtils$loadBitmap$1;
                        if (!var7_7) ** GOTO lbl-1000
                        var8_8 = var4_4;
                        var8_8 = (BitmapUtils$loadBitmap$1)var4_4;
                        var9_9 = var8_8.label;
                        var10_10 = -1 << -1;
                        var11_11 = var9_9 & var10_10;
                        if (var11_11 != 0) {
                            var8_8.label = var9_9 -= var10_10;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var8_8 = new BitmapUtils$loadBitmap$1(this, (Continuation)var6_6);
                        }
                        var6_6 = var8_8.result;
                        var12_12 = IntrinsicsKt.f();
                        var11_11 = var8_8.label;
                        var13_13 = 1;
                        var14_14 = null;
                        if (var11_11 == 0) break block7;
                        if (var11_11 != var13_13) break block8;
                        ResultKt.b(var6_6);
                        break block9;
                    }
                    var15_15 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var15_15;
                }
                ResultKt.b(var6_6);
                if (var2_2 != null && (var16_17 = var2_2.length()) != 0) {
                    var6_6 = y0.b();
                    var17_18 = o0.a((CoroutineContext)var6_6);
                    if (var5_5 <= 0) {
                        var5_5 = y.e();
                    } else {
                        var16_17 = y.e();
                        var5_5 = RangesKt.i(var5_5, var16_17);
                    }
                    var18_19 = g.a;
                    var19_20 = 124;
                    var15_16 = g.b(var18_19, var2_2, var5_5, false, false, 0, false, 0, var19_20, null);
                    var6_6 = var1_1;
                    var20_21 = new BitmapUtils$loadBitmap$bitmap$1(var1_1, (String)var15_16, null);
                    var21_22 = 3;
                    var18_19 = null;
                    var15_16 = i.b(var17_18, null, null, var20_21, var21_22, null);
                    var8_8.label = var13_13;
                    var6_6 = var15_16.i(var8_8);
                    if (var6_6 == var12_12) {
                        return var12_12;
                    } else {
                        ** GOTO lbl49
                    }
                }
                break block10;
            }
            var6_6 = (Bitmap)var6_6;
            if (var6_6 != null && (var5_5 = (int)var6_6.isRecycled()) == 0 && (var15_16 = var6_6.getConfig()) != null) {
                var14_14 = var6_6.copy((Bitmap.Config)var15_16, (boolean)var13_13);
            }
        }
        return var14_14;
    }
}

