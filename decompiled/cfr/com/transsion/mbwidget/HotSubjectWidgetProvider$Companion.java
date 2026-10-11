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
import com.transsion.mbwidget.HotSubjectWidgetProvider;
import com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$bindList$1;
import com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$getCoverBitmap$1;
import com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$updateWidget$1;
import com.transsion.mbwidget.R$id;
import com.transsion.mbwidget.data.WidgetDataManager;
import com.transsion.mbwidget.data.b;
import com.transsion.mbwidget.utils.BitmapUtils;
import com.transsion.mbwidget.utils.a;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class HotSubjectWidgetProvider$Companion {
    private HotSubjectWidgetProvider$Companion() {
    }

    public /* synthetic */ HotSubjectWidgetProvider$Companion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final /* synthetic */ Object a(HotSubjectWidgetProvider$Companion hotSubjectWidgetProvider$Companion, Context context, RemoteViews remoteViews, int n8, String string2, Continuation continuation) {
        return hotSubjectWidgetProvider$Companion.c(context, remoteViews, n8, string2, continuation);
    }

    public static final /* synthetic */ Object b(HotSubjectWidgetProvider$Companion hotSubjectWidgetProvider$Companion, String string2, int n8, Continuation continuation) {
        return hotSubjectWidgetProvider$Companion.d(string2, n8, continuation);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object c(Context var1_1, RemoteViews var2_2, int var3_3, String var4_4, Continuation var5_5) {
        block36: {
            block31: {
                block30: {
                    block32: {
                        block33: {
                            block34: {
                                block35: {
                                    var6_6 = var1_1;
                                    var7_11 = var2_2;
                                    var8_12 = var5_5;
                                    var9_13 = var5_5 instanceof HotSubjectWidgetProvider$Companion$bindList$1;
                                    if (!var9_13) ** GOTO lbl-1000
                                    var10_14 = var5_5;
                                    var10_14 = (HotSubjectWidgetProvider$Companion$bindList$1)var5_5;
                                    var11_15 = var10_14.label;
                                    var12_16 = -1 << -1;
                                    var13_17 = var11_15 & var12_16;
                                    if (var13_17 != 0) {
                                        var10_14.label = var11_15 -= var12_16;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        var10_14 = new HotSubjectWidgetProvider$Companion$bindList$1(this, (Continuation)var8_12);
                                    }
                                    var8_12 = var10_14.result;
                                    var14_18 = IntrinsicsKt.f();
                                    var13_17 = var10_14.label;
                                    var15_19 = 4;
                                    var16_20 = 3;
                                    var17_21 = 2;
                                    var18_22 = 1;
                                    if (var13_17 == 0) break block32;
                                    if (var13_17 == var18_22) break block33;
                                    if (var13_17 == var17_21) break block34;
                                    if (var13_17 == var16_20) break block35;
                                    if (var13_17 != var15_19) {
                                        var6_6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw var6_6;
                                    }
                                    var19_23 = var10_14.I$0;
                                    var7_11 = (VideoDetailPlayBean)var10_14.L$2;
                                    var14_18 = (RemoteViews)var10_14.L$1;
                                    var10_14 = (Context)var10_14.L$0;
                                    try {
                                        ResultKt.b(var8_12);
                                        var20_24 = var7_11;
                                        var7_11 = var14_18;
                                        ** GOTO lbl-1000
                                    }
                                    catch (Throwable var6_7) {
                                        var7_11 = var14_18;
                                        break block30;
                                    }
                                }
                                var19_23 = var10_14.I$1;
                                var21_25 = var10_14.I$0;
                                var20_24 = (Subject)var10_14.L$4;
                                var22_26 = (Iterator)var10_14.L$3;
                                var23_27 = (VideoDetailPlayBean)var10_14.L$2;
                                var24_28 = (RemoteViews)var10_14.L$1;
                                var25_29 = (Context)var10_14.L$0;
                                ResultKt.b(var8_12);
                                ** GOTO lbl-1000
                            }
                            var19_23 = var10_14.I$0;
                            var7_11 = (VideoDetailPlayBean)var10_14.L$2;
                            var20_24 = (RemoteViews)var10_14.L$1;
                            var22_26 = (Context)var10_14.L$0;
                            try {
                                ResultKt.b(var8_12);
                                var26_30 = var20_24;
                                var20_24 = var7_11;
                                var7_11 = var26_30;
                                ** GOTO lbl119
                            }
                            catch (Throwable var6_9) {
                                var7_11 = var20_24;
                                break block30;
                            }
                        }
                        var19_23 = var10_14.I$0;
                        var7_11 = (String)var10_14.L$2;
                        var20_24 = (RemoteViews)var10_14.L$1;
                        var22_26 = (Context)var10_14.L$0;
                        ResultKt.b(var8_12);
                        var26_30 = var8_12;
                        var8_12 = var7_11;
                        var7_11 = var20_24;
                        var20_24 = var26_30;
                        ** GOTO lbl106
                    }
                    ResultKt.b(var8_12);
                    var27_31 = R$id.bg_search;
                    var20_24 = WidgetDataManager.a;
                    var22_26 = Boxing.d(var3_3);
                    var22_26 = var20_24.s((Context)var6_6, (boolean)var18_22, (Integer)var22_26);
                    var7_11.setOnClickPendingIntent(var27_31, (PendingIntent)var22_26);
                    var27_31 = R$id.ic_refresh;
                    var22_26 = Boxing.d(var3_3);
                    var22_26 = var20_24.q((Context)var6_6, (boolean)var18_22, (Integer)var22_26);
                    var7_11.setOnClickPendingIntent(var27_31, (PendingIntent)var22_26);
                    var27_31 = R$id.widget_root;
                    var22_26 = Boxing.d(var3_3);
                    var22_26 = var20_24.m((Context)var6_6, (boolean)var18_22, (Integer)var22_26);
                    var7_11.setOnClickPendingIntent(var27_31, (PendingIntent)var22_26);
                    try {
                        var8_12 = Result.Companion;
                        var10_14.L$0 = var6_6;
                        var10_14.L$1 = var7_11;
                        var8_12 = var4_4;
                        var10_14.L$2 = var4_4;
                        var10_14.I$0 = var3_3;
                        var10_14.label = var18_22;
                        var20_24 = var20_24.p((Continuation)var10_14);
                        if (var20_24 == var14_18) {
                            return var14_18;
                        }
                        var22_26 = var6_6;
                        var19_23 = var3_3;
lbl106:
                        // 2 sources

                        var20_24 = (VideoDetailPlayBean)var20_24;
                        if (var20_24 == null) {
                            var20_24 = WidgetDataManager.a;
                            var20_24 = var20_24.j();
                        }
                        var23_27 = WidgetDataManager.a;
                        var24_28 = var20_24.getSubjectId();
                        var10_14.L$0 = var22_26;
                        var10_14.L$1 = var7_11;
                        var10_14.L$2 = var20_24;
                        var10_14.I$0 = var19_23;
                        var10_14.label = var17_21;
                        if ((var8_12 = var23_27.u((String)var24_28, (String)var8_12, (Continuation)var10_14)) == var14_18) {
                            return var14_18;
                        }
lbl119:
                        // 3 sources

                        var8_12 = (List)var8_12;
                        var8_12 = (Iterable)var8_12;
                        var8_12 = var8_12.iterator();
                        break block31;
                    }
                    catch (Throwable var6_10) {}
                    catch (Throwable var6_8) {
                        var7_11 = var24_28;
                    }
                }
                var8_12 = Result.Companion;
                var6_6 = Result.constructor-impl(ResultKt.a((Throwable)var6_6));
                break block36;
            }
            while (true) {
                block37: {
                    var28_32 = var8_12.hasNext();
                    var24_28 = null;
                    if (var28_32 == 0) break;
                    var23_27 = var8_12.next();
                    var29_33 = (var23_27 = (b)var23_27).a();
                    if (var29_33 > var17_21) break block37;
                    var25_29 = var23_27.b();
                    var28_32 = var23_27.a();
                    var30_34 = HotSubjectWidgetProvider.d();
                    var30_34 = var30_34.get(var28_32);
                    var30_34 = (Number)var30_34;
                    var31_35 = var30_34.intValue();
                    var32_36 = var25_29.getTitle();
                    var7_11.setTextViewText(var31_35, (CharSequence)var32_36);
                    var32_36 = HotSubjectWidgetProvider.c();
                    var32_36 = var32_36.get(var28_32);
                    var32_36 = (Number)var32_36;
                    var17_21 = var32_36.intValue();
                    var30_34 = var25_29.getCorner();
                    var7_11.setTextViewText(var17_21, (CharSequence)var30_34);
                    var32_36 = HotSubjectWidgetProvider.c();
                    var32_36 = var32_36.get(var28_32);
                    var32_36 = (Number)var32_36;
                    var17_21 = var32_36.intValue();
                    var30_34 = var25_29.getCorner();
                    if (var30_34 != null && (var31_35 = var30_34.length()) != 0) {
                        var31_35 = 0;
                        var30_34 = null;
                    } else {
                        var31_35 = 8;
                    }
                    var7_11.setViewVisibility(var17_21, var31_35);
                    var32_36 = HotSubjectWidgetProvider.a;
                    var30_34 = var25_29.getCover();
                    if (var30_34 != null) {
                        var24_28 = var30_34.getUrl();
                    }
                    var10_14.L$0 = var22_26;
                    var10_14.L$1 = var7_11;
                    var10_14.L$2 = var20_24;
                    var10_14.L$3 = var8_12;
                    var10_14.L$4 = var25_29;
                    var10_14.I$0 = var19_23;
                    var10_14.I$1 = var28_32;
                    var10_14.label = var16_20;
                    if ((var32_36 = super.d((String)var24_28, var28_32, (Continuation)var10_14)) == var14_18) {
                        return var14_18;
                    }
                    var24_28 = var7_11;
                    var21_25 = var19_23;
                    var19_23 = var28_32;
                    var23_27 = var20_24;
                    var20_24 = var25_29;
                    var25_29 = var22_26;
                    var22_26 = var8_12;
                    var8_12 = var32_36;
lbl-1000:
                    // 2 sources

                    {
                        var8_12 = (Bitmap)var8_12;
                        var32_36 = HotSubjectWidgetProvider.a();
                        var32_36 = var32_36.get(var19_23);
                        var32_36 = (Number)var32_36;
                        var17_21 = var32_36.intValue();
                        var24_28.setImageViewBitmap(var17_21, (Bitmap)var8_12);
                        var8_12 = HotSubjectWidgetProvider.b();
                        var6_6 = var8_12.get(var19_23);
                        var6_6 = (Number)var6_6;
                        var19_23 = var6_6.intValue();
                        var8_12 = WidgetDataManager.a;
                        var32_36 = Boxing.d(var21_25);
                        var30_34 = var20_24.getSubjectId();
                        var8_12 = var8_12.v((Context)var25_29, (boolean)var18_22, (Integer)var32_36, (String)var30_34);
                        var24_28.setOnClickPendingIntent(var19_23, (PendingIntent)var8_12);
                        var6_6 = a.a;
                        var8_12 = "subject";
                        var32_36 = var20_24.getSubjectId();
                        var20_24 = var20_24.getOps();
                        var6_6.i((String)var8_12, (String)var32_36, (String)var20_24);
                        var19_23 = var21_25;
                        var8_12 = var22_26;
                        var20_24 = var23_27;
                        var7_11 = var24_28;
                        var22_26 = var25_29;
                    }
                }
                var17_21 = 2;
            }
            {
                var27_31 = R$id.work_title4;
                var33_37 = var20_24.getTitle();
                var7_11.setTextViewText(var27_31, var33_37);
                var8_12 = HotSubjectWidgetProvider.a;
                var33_37 = var20_24.getCoverUrl();
                var10_14.L$0 = var22_26;
                var10_14.L$1 = var7_11;
                var10_14.L$2 = var20_24;
                var10_14.L$3 = null;
                var10_14.L$4 = null;
                var10_14.I$0 = var19_23;
                var10_14.label = var15_19;
                var15_19 = 11;
                var8_12 = super.d(var33_37, var15_19, (Continuation)var10_14);
                if (var8_12 == var14_18) {
                    return var14_18;
                }
                var10_14 = var22_26;
            }
lbl-1000:
            // 2 sources

            {
                var8_12 = (Bitmap)var8_12;
                var12_16 = R$id.work_img4;
                var7_11.setImageViewBitmap(var12_16, (Bitmap)var8_12);
                var22_26 = a.a;
                var23_27 = "subject";
                var24_28 = var20_24.getSubjectId();
                var31_35 = 4;
                var29_33 = 0;
                var25_29 = null;
                a.j((a)var22_26, (String)var23_27, (String)var24_28, null, var31_35, null);
                var27_31 = R$id.work_root4;
                var14_18 = WidgetDataManager.a;
                var6_6 = Boxing.d(var19_23);
                var20_24 = var20_24.getSubjectId();
                var6_6 = var14_18.v((Context)var10_14, (boolean)var18_22, (Integer)var6_6, (String)var20_24);
                var7_11.setOnClickPendingIntent(var27_31, (PendingIntent)var6_6);
                var6_6 = Unit.a;
                var6_6 = Result.constructor-impl(var6_6);
            }
        }
        var6_6 = Result.exceptionOrNull-impl(var6_6);
        if (var6_6 != null) {
            var8_12 = lg.a.a;
            var10_14 = new StringBuilder();
            var14_18 = "hot- error:";
            var10_14.append((String)var14_18);
            var10_14.append(var6_6);
            var6_6 = var10_14.toString();
            var10_14 = "DeskWidget_";
            var8_12.c((String)var10_14, (String)var6_6, (boolean)var18_22);
        }
        var19_23 = R$id.widget_search_tv;
        var8_12 = WidgetDataManager.a.t();
        var7_11.setTextViewText(var19_23, (CharSequence)var8_12);
        var6_6 = a.a;
        var17_21 = 6;
        var14_18 = var6_6;
        a.j((a)var6_6, "search", null, null, var17_21, null);
        a.j((a)var6_6, "root", null, null, var17_21, null);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    private final Object d(String var1_1, int var2_2, Continuation var3_3) {
        var4_4 = var3_3 instanceof HotSubjectWidgetProvider$Companion$getCoverBitmap$1;
        if (var4_4 == 0) ** GOTO lbl-1000
        var5_5 = var3_3;
        var5_5 = (HotSubjectWidgetProvider$Companion$getCoverBitmap$1)var3_3;
        var6_6 = var5_5.label;
        var7_7 = -1 << -1;
        var8_8 = var6_6 & var7_7;
        if (var8_8 != 0) {
            var5_5.label = var6_6 -= var7_7;
        } else lbl-1000:
        // 2 sources

        {
            var5_5 = new HotSubjectWidgetProvider$Companion$getCoverBitmap$1(this, (Continuation)var3_3);
        }
        var3_3 = var5_5.result;
        var9_9 = IntrinsicsKt.f();
        var7_7 = var5_5.label;
        var8_8 = 68;
        var10_10 = 1;
        if (var7_7 == 0) ** GOTO lbl24
        if (var7_7 == var10_10) {
            var2_2 = var5_5.I$0;
            ResultKt.b(var3_3);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl24:
            // 1 sources

            ResultKt.b(var3_3);
            var3_3 = WidgetDataManager.a;
            var7_7 = dk.a.b(var8_8);
            var5_5.I$0 = var2_2;
            var5_5.label = var10_10;
            var3_3 = var3_3.k((String)var1_1, var7_7, (Continuation)var5_5);
            if (var3_3 == var9_9) {
                return var9_9;
            }
        }
        var3_3 = (Bitmap)var3_3;
        var1_1 = lg.a.a;
        if (var3_3 != null) {
            var4_4 = var3_3.getByteCount();
            var5_5 = Boxing.d(var4_4);
        } else {
            var4_4 = 0;
            var5_5 = null;
        }
        var9_9 = new StringBuilder();
        var11_11 = "bindList, i:";
        var9_9.append(var11_11);
        var9_9.append(var2_2);
        var9_9.append(", bitmap:");
        var9_9.append(var5_5);
        var12_12 = var9_9.toString();
        var5_5 = "DeskWidget_";
        var1_1.c((String)var5_5, var12_12, (boolean)var10_10);
        if (var3_3 == null || (var13_13 = var3_3.getByteCount()) == 0) {
            var1_1 = BitmapUtils.a;
            var3_3 = var1_1.c();
        }
        if ((var1_1 = kg.a.a(var14_14 = Utils.a(), (Bitmap)var3_3, var15_15 = dk.a.b(var8_8), var16_16 = dk.a.b(95), false, var17_17 = dk.a.b(var13_13 = 5))) != null) {
            var3_3 = var1_1;
        }
        return var3_3;
    }

    public static /* synthetic */ void f(HotSubjectWidgetProvider$Companion hotSubjectWidgetProvider$Companion, Context context, AppWidgetManager appWidgetManager, int n8, String string2, int n9, Object object) {
        if ((n9 &= 8) != 0) {
            string2 = null;
        }
        hotSubjectWidgetProvider$Companion.e(context, appWidgetManager, n8, string2);
    }

    public final void e(Context context, AppWidgetManager appWidgetManager, int n8, String string2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(appWidgetManager, "appWidgetManager");
        n0 n02 = o0.a(y0.b());
        HotSubjectWidgetProvider$Companion$updateWidget$1 hotSubjectWidgetProvider$Companion$updateWidget$1 = new HotSubjectWidgetProvider$Companion$updateWidget$1(n8, string2, context, appWidgetManager, null);
        i.d(n02, null, null, hotSubjectWidgetProvider$Companion$updateWidget$1, 3, null);
    }
}

