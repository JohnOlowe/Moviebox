/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.mbwidget.PlayWidgetProvider$Companion$bindHistory$1;
import com.transsion.mbwidget.PlayWidgetProvider$Companion$updateWidget$1;
import com.transsion.mbwidget.R$id;
import com.transsion.mbwidget.R$mipmap;
import com.transsion.mbwidget.data.WidgetDataManager;
import com.transsion.mbwidget.utils.BitmapUtils;
import com.transsion.mbwidget.utils.a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class PlayWidgetProvider$Companion {
    private PlayWidgetProvider$Companion() {
    }

    public /* synthetic */ PlayWidgetProvider$Companion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final /* synthetic */ Object a(PlayWidgetProvider$Companion playWidgetProvider$Companion, Context context, RemoteViews remoteViews, int n8, Continuation continuation) {
        return playWidgetProvider$Companion.b(context, remoteViews, n8, continuation);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object b(Context var1_1, RemoteViews var2_2, int var3_3, Continuation var4_4) {
        block18: {
            block21: {
                block19: {
                    block20: {
                        var5_5 = var4_4;
                        var6_9 = var4_4 instanceof PlayWidgetProvider$Companion$bindHistory$1;
                        if (!var6_9) ** GOTO lbl-1000
                        var7_10 = var4_4;
                        var7_10 = (PlayWidgetProvider$Companion$bindHistory$1)var4_4;
                        var8_11 = var7_10.label;
                        var9_12 = -1 << -1;
                        var10_13 = var8_11 & var9_12;
                        if (var10_13 != 0) {
                            var7_10.label = var8_11 -= var9_12;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var7_10 = new PlayWidgetProvider$Companion$bindHistory$1(this, (Continuation)var5_5);
                        }
                        var5_5 = var7_10.result;
                        var11_14 = IntrinsicsKt.f();
                        var10_13 = var7_10.label;
                        var12_15 = 154;
                        var13_16 = 1;
                        var14_17 = 2;
                        if (var10_13 == 0) break block19;
                        if (var10_13 == var13_16) break block20;
                        if (var10_13 != var14_17) {
                            var5_5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var5_5;
                        }
                        var9_12 = var7_10.I$0;
                        var15_18 = (Ref$ObjectRef)var7_10.L$3;
                        var16_19 = (VideoDetailPlayBean)var7_10.L$2;
                        var17_20 = (RemoteViews)var7_10.L$1;
                        var7_10 = (Context)var7_10.L$0;
                        try {
                            ResultKt.b(var5_5);
                        }
                        catch (Throwable var5_6) {
                            ** GOTO lbl136
                        }
                    }
                    var10_13 = var7_10.I$0;
                    var16_19 = (RemoteViews)var7_10.L$1;
                    var17_20 = (Context)var7_10.L$0;
                    ResultKt.b(var5_5);
                    var18_21 = var10_13;
                    var15_18 = var17_20;
                    break block21;
                }
                ResultKt.b(var5_5);
                var5_5 = WidgetDataManager.a;
                var15_18 = var1_1;
                var7_10.L$0 = var1_1;
                var17_20 = var2_2;
                var7_10.L$1 = var2_2;
                var18_21 = var3_3;
                var7_10.I$0 = var3_3;
                var7_10.label = var13_16;
                var5_5 = var5_5.p((Continuation)var7_10);
                if (var5_5 == var11_14) {
                    return var11_14;
                }
                var16_19 = var2_2;
            }
            var5_5 = (VideoDetailPlayBean)var5_5;
            var17_20 = new Ref$ObjectRef();
            var19_22 = Result.Companion;
            if (var5_5 != null) {
                var19_22 = BitmapUtils.a;
                var20_23 = Utils.a();
                var21_24 = "getApp(...)";
                Intrinsics.g(var20_23, var21_24);
                var21_24 = var5_5.getCoverUrl();
                var22_25 = dk.a.b(var12_15);
                var7_10.L$0 = var15_18;
                var7_10.L$1 = var16_19;
                var7_10.L$2 = var5_5;
                var7_10.L$3 = var17_20;
                var7_10.I$0 = var18_21;
                var7_10.label = var14_17;
                var7_10 = var19_22.d(var20_23, var21_24, var22_25, (Continuation)var7_10);
                if (var7_10 == var11_14) {
                    return var11_14;
                }
                var9_12 = var18_21;
                var23_26 = var16_19;
                var16_19 = var5_5;
                var5_5 = var7_10;
                var7_10 = var15_18;
                var15_18 = var17_20;
                var17_20 = var23_26;
            }
            ** GOTO lbl120
            {
                block16: {
                    block17: {
                        catch (Throwable var5_7) {
                            var7_10 = var15_18;
                            var15_18 = var17_20;
                            var9_12 = var18_21;
                            var17_20 = var16_19;
                            break block16;
                        }
                        var5_5 = (Bitmap)var5_5;
                        if (var5_5 != null && (var18_21 = var5_5.getByteCount()) != 0) lbl-1000:
                        // 2 sources

                        {
                            while (true) {
                                var19_22 = var5_5;
                                var24_27 = Utils.a();
                                var25_28 = 140;
                                var26_29 = dk.a.b(var25_28);
                                var27_30 = dk.a.b(var12_15);
                                var25_28 = 16;
                                var28_31 = dk.a.b(var25_28);
                                var22_25 = 0;
                                var5_5 = kg.a.a((Context)var24_27, (Bitmap)var5_5, var26_29, var27_30, false, var28_31);
                                var12_15 = R$id.widget_img;
                                var17_20.setImageViewBitmap(var12_15, (Bitmap)var5_5);
                                var5_5 = WidgetDataManager.a;
                                var29_32 = Boxing.d(var9_12);
                                var24_27 = var16_19.getSubjectId();
                                var15_18.element = var5_5 = var5_5.v((Context)var7_10, false, (Integer)var29_32, (String)var24_27);
                                var5_5 = a.a;
                                var29_32 = "subject";
                                var24_27 = var16_19.getSubjectId();
                                var5_5.d((String)var29_32, (String)var24_27);
                                var5_5 = var16_19;
                                break block17;
                                break;
                            }
                        } else {
                            var5_5 = BitmapUtils.a;
                            var18_21 = R$mipmap.bg_img_widget_small;
                            var5_5 = var5_5.b(var18_21);
                            ** continue;
                        }
lbl120:
                        // 1 sources

                        var7_10 = var15_18;
                        var15_18 = var17_20;
                        var9_12 = var18_21;
                        var17_20 = var16_19;
                    }
                    if (var5_5 == null) {
                        var5_5 = a.a;
                        var29_32 = "root";
                        a.e((a)var5_5, (String)var29_32, null, var14_17, null);
                        var25_28 = R$id.widget_img;
                        var12_15 = R$mipmap.bg_img_widget_small;
                        var17_20.setImageViewResource(var25_28, var12_15);
                    }
                    var5_5 = Unit.a;
                    Result.constructor-impl(var5_5);
                    break block18;
                }
                var29_32 = Result.Companion;
            }
            var5_8 = ResultKt.a((Throwable)var5_8);
            Result.constructor-impl(var5_8);
        }
        var25_28 = R$id.widget_root;
        var15_18 = (PendingIntent)var15_18.element;
        if (var15_18 == null) {
            var15_18 = WidgetDataManager.a;
            var29_32 = Boxing.d(var9_12);
            var15_18 = var15_18.m((Context)var7_10, false, (Integer)var29_32);
        }
        var17_20.setOnClickPendingIntent(var25_28, (PendingIntent)var15_18);
        var25_28 = R$id.widget_search;
        var15_18 = WidgetDataManager.a;
        var11_14 = Boxing.d(var9_12);
        var7_10 = var15_18.s((Context)var7_10, false, (Integer)var11_14);
        var17_20.setOnClickPendingIntent(var25_28, (PendingIntent)var7_10);
        a.e(a.a, "search", null, var14_17, null);
        return Unit.a;
    }

    public final void c(Context context, AppWidgetManager appWidgetManager, int n8) {
        Intrinsics.h(context, "context");
        Intrinsics.h(appWidgetManager, "appWidgetManager");
        n0 n02 = o0.a(y0.b());
        PlayWidgetProvider$Companion$updateWidget$1 playWidgetProvider$Companion$updateWidget$1 = new PlayWidgetProvider$Companion$updateWidget$1(n8, context, appWidgetManager, null);
        i.d(n02, null, null, playWidgetProvider$Companion$updateWidget$1, 3, null);
    }
}

