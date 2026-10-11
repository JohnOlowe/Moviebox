/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import com.transsion.gslb.GslbSdk;
import com.transsion.mbwidget.HotSubjectWidgetProvider;
import com.transsion.mbwidget.HotSubjectWidgetProvider$Companion;
import com.transsion.mbwidget.PlayWidgetProvider;
import com.transsion.mbwidget.PlayWidgetProvider$Companion;
import com.transsion.mbwidget.data.WidgetDataManager;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class WidgetRefreshWorker$a {
    private WidgetRefreshWorker$a() {
    }

    public /* synthetic */ WidgetRefreshWorker$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a() {
        Throwable throwable2;
        block10: {
            Object object;
            Context context;
            int n8;
            Object object2;
            Object object3;
            int n9;
            String string2;
            Object object4;
            Object object5;
            int n10;
            block9: {
                n10 = 1;
                try {
                    object5 = Result.Companion;
                    object5 = GslbSdk.context;
                    object5 = AppWidgetManager.getInstance((Context)object5);
                    object4 = WidgetDataManager.a;
                    int n11 = ((WidgetDataManager)object4).y();
                    string2 = "context";
                    n9 = 0;
                    if (n11 == 0) break block9;
                    object3 = GslbSdk.context;
                    object2 = HotSubjectWidgetProvider.class;
                    object4 = new ComponentName((Context)object3, (Class<?>)object2);
                    int[] nArray = ((AppWidgetManager)object5).getAppWidgetIds((ComponentName)object4);
                    Intrinsics.e(nArray);
                    n11 = nArray.length;
                    if (n11 == 0) {
                        n11 = n10;
                    } else {
                        n11 = 0;
                        object4 = null;
                    }
                    if (n11 != 0) break block9;
                    int n12 = nArray.length;
                    for (int i8 = 0; i8 < n12; i8 += n10) {
                        n8 = nArray[i8];
                        object4 = HotSubjectWidgetProvider.a;
                        object3 = GslbSdk.context;
                        Intrinsics.g(object3, string2);
                        Intrinsics.e(object5);
                        int n13 = 8;
                        context = null;
                        object2 = object5;
                        HotSubjectWidgetProvider$Companion.f((HotSubjectWidgetProvider$Companion)object4, (Context)object3, (AppWidgetManager)object5, n8, null, n13, null);
                    }
                }
                catch (Throwable throwable2) {
                    break block10;
                }
            }
            object3 = GslbSdk.context;
            object2 = PlayWidgetProvider.class;
            object4 = new ComponentName((Context)object3, (Class<?>)object2);
            object4 = ((AppWidgetManager)object5).getAppWidgetIds((ComponentName)object4);
            Intrinsics.e(object4);
            int n14 = ((Object)object4).length;
            if (n14 == 0) {
                n14 = n10;
            } else {
                n14 = 0;
                object3 = null;
            }
            if (n14 == 0) {
                n14 = ((Object)object4).length;
                while (n9 < n14) {
                    object = object4[n9];
                    PlayWidgetProvider$Companion playWidgetProvider$Companion = PlayWidgetProvider.a;
                    context = GslbSdk.context;
                    Intrinsics.g(context, string2);
                    Intrinsics.e(object5);
                    playWidgetProvider$Companion.c(context, (AppWidgetManager)object5, (int)object);
                    n9 += n10;
                }
            }
            object5 = a.a;
            object4 = "DeskWidget_";
            object3 = "doWork, refresh completed";
            n8 = 4;
            context = null;
            object = false;
            object2 = null;
            a$a.f((a$a)object5, (String)object4, (String)object3, false, n8, null);
            Unit unit = Unit.a;
            Result.constructor-impl(unit);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
    }
}

