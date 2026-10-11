/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.util.SizeF;
import android.widget.RemoteViews;
import com.transsion.mbwidget.R$id;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$a;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$b;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$bindMatch$1;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$loadTeamLogo$1;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$updateWidget$1;
import com.transsion.mbwidget.data.SportMatch;
import com.transsion.mbwidget.data.SportWidgetDataManager;
import com.transsion.mbwidget.data.WidgetDataManager;
import com.transsion.mbwidget.e;
import com.transsion.mbwidget.f;
import dk.a;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;

public final class SportSchedulePreviewWidgetProvider$Companion {
    private SportSchedulePreviewWidgetProvider$Companion() {
    }

    public /* synthetic */ SportSchedulePreviewWidgetProvider$Companion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final /* synthetic */ void a(SportSchedulePreviewWidgetProvider$Companion sportSchedulePreviewWidgetProvider$Companion, RemoteViews remoteViews, int n8, int n9) {
        sportSchedulePreviewWidgetProvider$Companion.e(remoteViews, n8, n9);
    }

    public static final /* synthetic */ Object b(SportSchedulePreviewWidgetProvider$Companion sportSchedulePreviewWidgetProvider$Companion, Context context, RemoteViews remoteViews, int n8, SportMatch sportMatch, Continuation continuation) {
        return sportSchedulePreviewWidgetProvider$Companion.f(context, remoteViews, n8, sportMatch, continuation);
    }

    public static final /* synthetic */ Object c(SportSchedulePreviewWidgetProvider$Companion sportSchedulePreviewWidgetProvider$Companion, RemoteViews remoteViews, int n8, String string2, int n9, Continuation continuation) {
        return sportSchedulePreviewWidgetProvider$Companion.m(remoteViews, n8, string2, n9, continuation);
    }

    public static final /* synthetic */ void d(SportSchedulePreviewWidgetProvider$Companion sportSchedulePreviewWidgetProvider$Companion, Context context, RemoteViews remoteViews, int n8) {
        sportSchedulePreviewWidgetProvider$Companion.p(context, remoteViews, n8);
    }

    private final void e(RemoteViews remoteViews, int n8, int n9) {
        int n10 = Build.VERSION.SDK_INT;
        int n11 = 31;
        if (n10 < n11) {
            return;
        }
        n10 = R$id.widget_upcoming_container;
        float f9 = n8;
        n11 = 1;
        e.a(remoteViews, n10, f9, n11);
        n10 = R$id.widget_upcoming_container;
        float f10 = n9;
        f.a(remoteViews, n10, f10, n11);
        n10 = R$id.widget_default_container;
        e.a(remoteViews, n10, f9, n11);
        n8 = R$id.widget_default_container;
        f.a(remoteViews, n8, f10, n11);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object f(Context var1_1, RemoteViews var2_2, int var3_3, SportMatch var4_4, Continuation var5_5) {
        block17: {
            block18: {
                block19: {
                    block14: {
                        block15: {
                            block16: {
                                var6_6 = this;
                                var7_7 = var2_2;
                                var8_8 = var4_4;
                                var9_9 = var5_5;
                                var10_10 = var5_5 instanceof SportSchedulePreviewWidgetProvider$Companion$bindMatch$1;
                                if (var10_10 != 0) {
                                    var11_11 = var5_5;
                                    var11_11 = (SportSchedulePreviewWidgetProvider$Companion$bindMatch$1)var5_5;
                                    var12_12 = var11_11.label;
                                    var13_13 = -1 << -1;
                                    var14_14 = var12_12 & var13_13;
                                    if (var14_14 != 0) {
                                        var11_11.label = var12_12 -= var13_13;
lbl14:
                                        // 2 sources

                                        while (true) {
                                            continue;
                                            break;
                                        }
                                    }
                                }
                                var11_11 = new SportSchedulePreviewWidgetProvider$Companion$bindMatch$1(var6_6, (Continuation)var9_9);
                                ** while (true)
                                var15_15 = var11_11;
                                var9_9 = var11_11.result;
                                var16_16 = IntrinsicsKt.f();
                                var10_10 = var11_11.label;
                                var17_17 = 28;
                                var18_18 = 2;
                                var19_19 = 1;
                                if (var10_10 == 0) break block14;
                                if (var10_10 == var19_19) break block15;
                                if (var10_10 != var18_18) break block16;
                                var10_10 = var11_11.I$0;
                                var20_20 = (SportMatch)var11_11.L$2;
                                var21_21 = (RemoteViews)var11_11.L$1;
                                var22_22 = (Context)var11_11.L$0;
                                ResultKt.b(var9_9);
                                var23_23 = var10_10;
                                var7_7 = var21_21;
                                var11_11 = var22_22;
                                break block17;
                            }
                            var9_9 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var9_9;
                        }
                        var10_10 = var11_11.I$0;
                        var20_20 = (SportMatch)var11_11.L$2;
                        var21_21 = (RemoteViews)var11_11.L$1;
                        var22_22 = (Context)var11_11.L$0;
                        ResultKt.b(var9_9);
                        var23_23 = var10_10;
                        var8_8 = var20_20;
                        var7_7 = var21_21;
                        var24_24 = var22_22;
                        break block18;
                    }
                    ResultKt.b(var9_9);
                    if (var8_8 == null) {
                        this.p(var1_1, var2_2, var3_3);
                        return Unit.a;
                    }
                    var24_24 = lg.a.a;
                    var9_9 = var4_4.getMatchId();
                    var11_11 = new StringBuilder();
                    var11_11.append("The match data is ");
                    var11_11.append(var8_8);
                    var11_11.append(", ");
                    var11_11.append((String)var9_9);
                    var25_25 = var11_11.toString();
                    var26_26 = 4;
                    var27_27 = "SportWidget_";
                    a$a.f((a$a)var24_24, var27_27, var25_25, false, var26_26, null);
                    var9_9 = SportWidgetDataManager.a;
                    var10_10 = (int)var9_9.m(var8_8);
                    var28_28 /* !! */  = (int)var9_9.l(var8_8);
                    var12_12 = 0;
                    var20_20 = null;
                    if (var10_10 == 0 && var28_28 /* !! */  == 0) {
                        var28_28 /* !! */  = var19_19;
                    } else {
                        var28_28 /* !! */  = 0;
                        var9_9 = null;
                    }
                    var10_10 = R$id.widget_upcoming_container;
                    var7_7.setViewVisibility(var10_10, 0);
                    var10_10 = R$id.widget_default_container;
                    var13_13 = 8;
                    var7_7.setViewVisibility(var10_10, var13_13);
                    var10_10 = R$id.widget_upcoming_label;
                    if (var28_28 /* !! */  == 0) {
                        var12_12 = var13_13;
                    }
                    var7_7.setViewVisibility(var10_10, var12_12);
                    var9_9 = var4_4.getSportType();
                    var11_11 = SportSchedulePreviewWidgetProvider$Companion$b.a;
                    var28_28 /* !! */  = var9_9.ordinal();
                    var28_28 /* !! */  = (int)var11_11[var28_28 /* !! */ ];
                    if (var28_28 /* !! */  == var19_19) break block19;
                    if (var28_28 /* !! */  != var18_18) {
                        var10_10 = 3;
                        if (var28_28 /* !! */  == var10_10) {
                            var9_9 = "cricket";
lbl99:
                            // 3 sources

                            while (true) {
                                continue;
                                break;
                            }
                        }
                        var9_9 = new NoWhenBranchMatchedException();
                        throw var9_9;
                    }
                    var9_9 = "basketball";
                    ** GOTO lbl99
                }
                var9_9 = "football";
                ** while (true)
                var29_29 = var9_9;
                var13_13 = R$id.widget_upcoming_container;
                var14_14 = R$id.widget_bg_layer2;
                var9_9 = this;
                var11_11 = var1_1;
                var20_20 = var2_2;
                this.n(var1_1, var2_2, var13_13, var14_14, (String)var29_29);
                var28_28 /* !! */  = R$id.widget_match_time;
                var30_30 = var4_4.getMatchTime();
                var11_11 = var6_6.g(var30_30);
                var7_7.setTextViewText(var28_28 /* !! */ , (CharSequence)var11_11);
                var28_28 /* !! */  = R$id.widget_team1_name;
                var11_11 = var4_4.getTeam1Name();
                var7_7.setTextViewText(var28_28 /* !! */ , (CharSequence)var11_11);
                var28_28 /* !! */  = R$id.widget_team2_name;
                var11_11 = var4_4.getTeam2Name();
                var7_7.setTextViewText(var28_28 /* !! */ , (CharSequence)var11_11);
                var12_12 = R$id.widget_team1_logo;
                var21_21 = var4_4.getTeam1Logo();
                var14_14 = a.b(var17_17);
                var24_24 = var1_1;
                var15_15.L$0 = var1_1;
                var15_15.L$1 = var7_7;
                var15_15.L$2 = var8_8;
                var23_23 = var3_3;
                var15_15.I$0 = var3_3;
                var15_15.label = var19_19;
                var11_11 = var2_2;
                var29_29 = var15_15;
                var9_9 = this.m(var2_2, var12_12, (String)var21_21, var14_14, var15_15);
                if (var9_9 == var16_16) {
                    return var16_16;
                }
            }
            var12_12 = R$id.widget_team2_logo;
            var21_21 = var8_8.getTeam2Logo();
            var14_14 = a.b(var17_17);
            var15_15.L$0 = var24_24;
            var15_15.L$1 = var7_7;
            var15_15.L$2 = var8_8;
            var15_15.I$0 = var23_23;
            var15_15.label = var18_18;
            var9_9 = this;
            var11_11 = var7_7;
            var29_29 = var15_15;
            var9_9 = this.m(var7_7, var12_12, (String)var21_21, var14_14, var15_15);
            if (var9_9 == var16_16) {
                return var16_16;
            }
            var20_20 = var8_8;
            var11_11 = var24_24;
        }
        var21_21 = var20_20.getDeeplink();
        var22_22 = var20_20.getMatchId();
        if (var21_21 != null && (var28_28 /* !! */  = var21_21.length()) != 0) {
            var29_29 = "match";
            var9_9 = this;
            var12_12 = var23_23;
            var9_9 = this.j((Context)var11_11, var23_23, (String)var21_21, (String)var22_22, (String)var29_29);
            var10_10 = R$id.widget_root;
            var7_7.setOnClickPendingIntent(var10_10, (PendingIntent)var9_9);
        } else {
            var28_28 /* !! */  = R$id.widget_root;
            var11_11 = var6_6.i((Context)var11_11, var23_23);
            var7_7.setOnClickPendingIntent(var28_28 /* !! */ , (PendingIntent)var11_11);
        }
        return Unit.a;
    }

    private final String g(long l8) {
        long l9 = System.currentTimeMillis();
        Date date = new Date(l8);
        Object object = Calendar.getInstance();
        ((Calendar)object).setTime(date);
        int n8 = 6;
        int n9 = ((Calendar)object).get(n8);
        Date date2 = new Date(l9);
        ((Calendar)object).setTime(date2);
        int n10 = ((Calendar)object).get(n8);
        if (n9 == n10) {
            String string2 = "HH:mm";
            Locale locale = Locale.ENGLISH;
            object = new SimpleDateFormat(string2, locale);
            object = ((DateFormat)object).format(date);
            Intrinsics.e(object);
        } else {
            String string3 = "MM/dd HH:mm";
            Locale locale = Locale.ENGLISH;
            object = new SimpleDateFormat(string3, locale);
            object = ((DateFormat)object).format(date);
            Intrinsics.e(object);
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final Pair h(Bundle object) {
        int n8;
        int n9;
        Object object2;
        block13: {
            float f9;
            int n10;
            int n11;
            block12: {
                float f10;
                int n12;
                float f11;
                object2 = "appWidgetMinWidth";
                SizeF sizeF = null;
                n9 = ((BaseBundle)object).getInt((String)object2, 0);
                Object object3 = "appWidgetMinHeight";
                n11 = ((BaseBundle)object).getInt((String)object3, 0);
                String string2 = "appWidgetMaxHeight";
                n8 = ((BaseBundle)object).getInt(string2, 0);
                if (n9 <= 0) {
                    n9 = 138;
                    f11 = 1.93E-43f;
                }
                n10 = 145;
                f9 = 2.03E-43f;
                if (n11 > 0) {
                    n12 = n11;
                } else {
                    n12 = n10;
                    f10 = f9;
                }
                int n13 = Build.VERSION.SDK_INT;
                int n14 = 31;
                if (n13 < n14) break block12;
                object3 = "appWidgetSizes";
                if ((object = ((Bundle)object).getParcelableArrayList((String)object3)) != null && (n11 = (int)(object.isEmpty() ? 1 : 0)) == 0) {
                    n8 = (object = object.iterator()).hasNext() ? 1 : 0;
                    if (n8 == 0) {
                        object = new NoSuchElementException();
                        throw object;
                    }
                    sizeF = (SizeF)object.next();
                    n11 = object.hasNext() ? 1 : 0;
                    if (n11 != 0) {
                        object3 = sizeF;
                        object3 = sizeF;
                        float f12 = ((SizeF)object3).getWidth();
                        f11 = n9;
                        f12 = Math.abs(f12 - f11);
                        do {
                            Object e9 = object.next();
                            Object object4 = e9;
                            object4 = (SizeF)e9;
                            f10 = Math.abs(((SizeF)object4).getWidth() - f11);
                            n13 = Float.compare(f12, f10);
                            if (n13 <= 0) continue;
                            sizeF = e9;
                            f12 = f10;
                        } while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0);
                    }
                    sizeF = sizeF;
                    n9 = (int)sizeF.getWidth();
                    float f13 = sizeF.getHeight();
                    n8 = (int)f13;
                    break block13;
                } else if (n8 <= 0) {
                    n8 = n12;
                }
                break block13;
            }
            if (n8 > 0) {
                n11 = n8;
            } else if (n11 <= 0) {
                n11 = n10;
                float f14 = f9;
            }
            n8 = n11;
        }
        object = n9;
        object2 = n8;
        return TuplesKt.a(object, object2);
    }

    private final PendingIntent i(Context context, int n8) {
        return this.j(context, n8, "", null, "root");
    }

    private final PendingIntent j(Context object, int n8, String string2, String string3, String string4) {
        int n9;
        Intent intent = new Intent((Context)object, SportSchedulePreviewWidgetProvider.class);
        intent.setAction("com.transsion.mbwidget.sport.ACTION_CLICK");
        String string5 = "appWidgetId";
        intent.putExtra(string5, n8);
        intent.putExtra("key_deeplink_widget", string2);
        String string6 = "key_module_name";
        intent.putExtra(string6, string4);
        if (string3 != null && (n8 = string3.length()) != 0) {
            string6 = "key_match_id_widget";
            intent.putExtra(string6, string3);
        }
        n8 = (n8 = Build.VERSION.SDK_INT) >= (n9 = 31) ? 0xC000000 : 0x8000000;
        n9 = (int)System.currentTimeMillis();
        object = PendingIntent.getBroadcast((Context)object, n9, intent, n8);
        Intrinsics.g(object, "getBroadcast(...)");
        return object;
    }

    private final int k(Context object, String string2, String string3) {
        Resources resources = ((Context)object).getResources();
        object = ((Context)object).getPackageName();
        return resources.getIdentifier(string2, string3, (String)object);
    }

    static /* synthetic */ int l(SportSchedulePreviewWidgetProvider$Companion sportSchedulePreviewWidgetProvider$Companion, Context context, String string2, String string3, int n8, Object object) {
        if ((n8 &= 4) != 0) {
            string3 = "mipmap";
        }
        return sportSchedulePreviewWidgetProvider$Companion.k(context, string2, string3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object m(RemoteViews var1_1, int var2_4, String var3_5, int var4_6, Continuation var5_7) {
        block8: {
            block9: {
                var6_8 = var5_7 instanceof SportSchedulePreviewWidgetProvider$Companion$loadTeamLogo$1;
                if (!var6_8) ** GOTO lbl-1000
                var7_9 = var5_7;
                var7_9 = (SportSchedulePreviewWidgetProvider$Companion$loadTeamLogo$1)var5_7;
                var8_10 = var7_9.label;
                var9_11 = -1 << -1;
                var10_12 = var8_10 & var9_11;
                if (var10_12 != 0) {
                    var7_9.label = var8_10 -= var9_11;
                } else lbl-1000:
                // 2 sources

                {
                    var7_9 = new SportSchedulePreviewWidgetProvider$Companion$loadTeamLogo$1(this, (Continuation)var5_7);
                }
                var5_7 = var7_9.result;
                var11_13 = IntrinsicsKt.f();
                var9_11 = var7_9.label;
                var10_12 = 1;
                if (var9_11 == 0) break block9;
                if (var9_11 != var10_12) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                var2_4 = var7_9.I$0;
                var3_5 = var1_1 = var7_9.L$1;
                var3_5 = (String)var1_1;
                var1_1 = (RemoteViews)var7_9.L$0;
                try {
                    ResultKt.b(var5_7);
                    ** GOTO lbl-1000
                }
                catch (Exception var1_2) {
                    var12_14 = var1_2;
                    break block8;
                }
            }
            ResultKt.b(var5_7);
            if (var3_5 == null) return Unit.a;
            var13_16 = var3_5.length();
            if (var13_16 != 0) ** GOTO lbl-1000
            return Unit.a;
lbl-1000:
            // 1 sources

            {
                var5_7 = WidgetDataManager.a;
                var7_9.L$0 = var1_1;
                var7_9.L$1 = var3_5;
                var7_9.I$0 = var2_4;
                var7_9.label = var10_12;
                if ((var5_7 = var5_7.k((String)var3_5, var4_6, (Continuation)var7_9)) != var11_13) ** GOTO lbl-1000
                return var11_13;
            }
lbl-1000:
            // 2 sources

            {
                var5_7 = (Bitmap)var5_7;
                if (var5_7 != null && (var4_6 = (int)var5_7.isRecycled()) == 0) {
                    var1_1.setImageViewBitmap(var2_4, (Bitmap)var5_7);
                    return Unit.a;
                }
                var7_9 = lg.a.a;
                var11_13 = "SportWidget_";
                var1_1 = new StringBuilder();
                var14_17 = "Failed to load team logo: ";
                var1_1.append(var14_17);
                var1_1.append((String)var3_5);
                var15_19 = var1_1.toString();
                var16_21 = 4;
                var17_23 = false;
                var10_12 = 0;
                var12_15 = null;
                a$a.l((a$a)var7_9, (String)var11_13, var15_19, false, var16_21, null);
                return Unit.a;
            }
        }
        var7_9 = lg.a.a;
        var1_3 = var1_2.getMessage();
        var14_18 = new StringBuilder();
        var18_25 = "Error loading team logo (";
        var14_18.append(var18_25);
        var14_18.append((String)var3_5);
        var3_5 = "): ";
        var14_18.append((String)var3_5);
        var14_18.append(var1_3);
        var15_20 = var14_18.toString();
        var17_24 = 8;
        var11_13 = "SportWidget_";
        var16_22 = false;
        a$a.k((a$a)var7_9, (String)var11_13, var15_20, var12_14, false, var17_24, null);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void n(Context context, RemoteViews object, int n8, int n9, String string2) {
        Exception exception;
        Exception exception22;
        Object object2;
        block3: {
            Object object3;
            Object object4;
            Object object5;
            block2: {
                object2 = "bg_";
                try {
                    object5 = new StringBuilder();
                    ((StringBuilder)object5).append((String)object2);
                    ((StringBuilder)object5).append(string2);
                    object4 = "_layer1";
                    ((StringBuilder)object5).append((String)object4);
                    String string3 = ((StringBuilder)object5).toString();
                    int n10 = 4;
                    object3 = this;
                    int n11 = SportSchedulePreviewWidgetProvider$Companion.l(this, context, string3, null, n10, null);
                    if (n11 == 0) break block2;
                    object4 = "setBackgroundResource";
                    ((RemoteViews)object).setInt(n8, (String)object4, n11);
                }
                catch (Exception exception22) {
                    exception = exception22;
                    break block3;
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append(string2);
            object2 = "_layer2";
            stringBuilder.append((String)object2);
            object3 = stringBuilder.toString();
            int n12 = 4;
            object5 = this;
            object4 = context;
            int n13 = SportSchedulePreviewWidgetProvider$Companion.l(this, context, (String)object3, null, n12, null);
            if (n13 == 0) return;
            ((RemoteViews)object).setImageViewResource(n9, n13);
            return;
        }
        object2 = lg.a.a;
        String string4 = exception22.getMessage();
        object = new StringBuilder();
        ((StringBuilder)object).append("Error in dual layer rendering (");
        ((StringBuilder)object).append(string2);
        String string5 = "): ";
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(string4);
        String string6 = ((StringBuilder)object).toString();
        int n14 = 8;
        String string7 = "SportWidget_";
        a$a.k((a$a)object2, string7, string6, exception, false, n14, null);
    }

    private final SportSchedulePreviewWidgetProvider$Companion$a o(int n8, int n9) {
        int n10;
        int n11 = 145;
        int n12 = 138;
        Iterator iterator = new Iterator("4x6", n12, n11);
        Object object = new SportSchedulePreviewWidgetProvider$Companion$a("4x7", n12, 139);
        SportSchedulePreviewWidgetProvider$Companion$a sportSchedulePreviewWidgetProvider$Companion$a = new SportSchedulePreviewWidgetProvider$Companion$a("5x6", 114, n12);
        String string2 = "5x9";
        SportSchedulePreviewWidgetProvider$Companion$a sportSchedulePreviewWidgetProvider$Companion$a2 = new SportSchedulePreviewWidgetProvider$Companion$a(string2, 176, 174);
        int n13 = 4;
        Object object2 = new SportSchedulePreviewWidgetProvider$Companion$a[n13];
        int n14 = 0;
        object2[0] = iterator;
        object2[1] = object;
        object2[2] = sportSchedulePreviewWidgetProvider$Companion$a;
        int n15 = 3;
        object2[n15] = sportSchedulePreviewWidgetProvider$Companion$a2;
        iterator = CollectionsKt.o((Object[])object2);
        object = (SportSchedulePreviewWidgetProvider$Companion$a)CollectionsKt.i0((List)((Object)iterator));
        iterator = iterator.iterator();
        n12 = n10 = -1 >>> 1;
        while ((n13 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            object2 = (SportSchedulePreviewWidgetProvider$Companion$a)iterator.next();
            n14 = Math.abs(((SportSchedulePreviewWidgetProvider$Companion$a)object2).c() - n8);
            int n16 = Math.abs(((SportSchedulePreviewWidgetProvider$Companion$a)object2).a() - n9);
            if (n14 >= n10 && (n14 != n10 || n16 >= n12)) continue;
            object = object2;
            n10 = n14;
            n12 = n16;
        }
        return object;
    }

    private final void p(Context object, RemoteViews remoteViews, int n8) {
        int n9 = R$id.widget_upcoming_container;
        remoteViews.setViewVisibility(n9, 8);
        n9 = R$id.widget_default_container;
        remoteViews.setViewVisibility(n9, 0);
        int n10 = R$id.widget_default_container;
        int n11 = R$id.widget_fallback_layer2;
        this.n((Context)object, remoteViews, n10, n11, "default");
        object = this.i((Context)object, n8);
        n8 = R$id.widget_watch_now_btn;
        remoteViews.setOnClickPendingIntent(n8, (PendingIntent)object);
        n8 = R$id.widget_root;
        remoteViews.setOnClickPendingIntent(n8, (PendingIntent)object);
    }

    public static /* synthetic */ void r(SportSchedulePreviewWidgetProvider$Companion sportSchedulePreviewWidgetProvider$Companion, Context context, AppWidgetManager appWidgetManager, int n8, boolean bl, int n9, Object object) {
        if ((n9 &= 8) != 0) {
            bl = true;
        }
        sportSchedulePreviewWidgetProvider$Companion.q(context, appWidgetManager, n8, bl);
    }

    public final void q(Context context, AppWidgetManager appWidgetManager, int n8, boolean n9) {
        SportSchedulePreviewWidgetProvider$Companion sportSchedulePreviewWidgetProvider$Companion = this;
        Intrinsics.h(context, "context");
        Intrinsics.h(appWidgetManager, "appWidgetManager");
        Object object = appWidgetManager.getAppWidgetOptions(n8);
        Object object2 = lg.a.a;
        int n10 = 4;
        int n11 = 0;
        Object object3 = object2;
        a$a.f((a$a)object2, "SportWidget_", "=== Widget Size Debug ===", false, n10, null);
        Object object4 = null;
        int n12 = ((BaseBundle)object).getInt("appWidgetMinWidth", 0);
        int n13 = ((BaseBundle)object).getInt("appWidgetMinHeight", 0);
        Object object5 = new StringBuilder();
        ((StringBuilder)object5).append("Raw size from system: ");
        ((StringBuilder)object5).append(n12);
        String string2 = "dp x ";
        ((StringBuilder)object5).append(string2);
        ((StringBuilder)object5).append(n13);
        String string3 = "dp";
        ((StringBuilder)object5).append(string3);
        object5 = ((StringBuilder)object5).toString();
        String string4 = "SportWidget_";
        ((a$a)object2).c(string4, (String)object5, true);
        a$a.f((a$a)object2, "SportWidget_", "Design table standard (4x6): 138dp x 145dp", false, n10, null);
        object5 = "appWidgetMaxWidth";
        int n14 = ((BaseBundle)object).getInt((String)object5, 0);
        int n15 = ((BaseBundle)object).getInt("appWidgetMaxHeight", 0);
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("Max size from system: ");
        ((StringBuilder)object3).append(n14);
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(n15);
        ((StringBuilder)object3).append(string3);
        Object object6 = ((StringBuilder)object3).toString();
        int n16 = 0;
        Object object7 = "SportWidget_";
        object3 = object2;
        a$a.f((a$a)object2, (String)object7, (String)object6, false, n10, null);
        n15 = Build.VERSION.SDK_INT;
        n14 = 31;
        if (n15 >= n14) {
            object4 = ((Bundle)object).getParcelableArrayList("appWidgetSizes");
            object5 = new StringBuilder();
            ((StringBuilder)object5).append("SizeF options: ");
            ((StringBuilder)object5).append(object4);
            object6 = ((StringBuilder)object5).toString();
            n10 = 4;
            n16 = 0;
            object7 = "SportWidget_";
            n11 = 0;
            a$a.f((a$a)object2, (String)object7, (String)object6, false, n10, null);
        }
        Intrinsics.e(object);
        object = sportSchedulePreviewWidgetProvider$Companion.h((Bundle)object);
        n15 = ((Number)((Pair)object).component1()).intValue();
        int n17 = ((Number)((Pair)object).component2()).intValue();
        object5 = sportSchedulePreviewWidgetProvider$Companion.o(n15, n17);
        int n18 = ((SportSchedulePreviewWidgetProvider$Companion$a)object5).c();
        n16 = Math.min(n15, n18);
        n10 = (int)((float)((SportSchedulePreviewWidgetProvider$Companion$a)object5).a() * 0.75f);
        n18 = ((SportSchedulePreviewWidgetProvider$Companion$a)object5).a();
        n11 = RangesKt.m(n17, n10, n18);
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("Base size: ");
        ((StringBuilder)object3).append(n15);
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(n17);
        ((StringBuilder)object3).append(string3);
        object6 = ((StringBuilder)object3).toString();
        object3 = object2;
        n13 = n10;
        n10 = 4;
        n17 = n16;
        a$a.f((a$a)object2, "SportWidget_", (String)object6, false, n10, null);
        object4 = ((SportSchedulePreviewWidgetProvider$Companion$a)object5).b();
        n18 = ((SportSchedulePreviewWidgetProvider$Companion$a)object5).c();
        n14 = ((SportSchedulePreviewWidgetProvider$Companion$a)object5).a();
        object7 = new StringBuilder();
        ((StringBuilder)object7).append("Reference size: ");
        ((StringBuilder)object7).append((String)object4);
        ((StringBuilder)object7).append(" (");
        ((StringBuilder)object7).append(n18);
        ((StringBuilder)object7).append(string2);
        ((StringBuilder)object7).append(n14);
        ((StringBuilder)object7).append("dp)");
        object4 = ((StringBuilder)object7).toString();
        n14 = 1;
        ((a$a)object2).c(string4, (String)object4, n14 != 0);
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("Applied size: ");
        ((StringBuilder)object4).append(n16);
        ((StringBuilder)object4).append(string2);
        n12 = n11;
        ((StringBuilder)object4).append(n11);
        ((StringBuilder)object4).append("dp (minContentHeight=");
        ((StringBuilder)object4).append(n13);
        ((StringBuilder)object4).append(")");
        object4 = ((StringBuilder)object4).toString();
        ((a$a)object2).c(string4, (String)object4, n14 != 0);
        a$a.f((a$a)object2, "SportWidget_", "========================", false, 4, null);
        object7 = o0.a(y0.b());
        object2 = object6;
        n15 = n11;
        n12 = n16;
        n13 = n8;
        n14 = n9;
        object6 = new SportSchedulePreviewWidgetProvider$Companion$updateWidget$1(context, n16, n11, n8, n9 != 0, appWidgetManager, null);
        object4 = object7;
        i.d((n0)object7, null, null, (Function2)object6, 3, null);
    }
}

