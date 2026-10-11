/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion;
import com.transsion.mbwidget.data.SportWidgetDataManager;
import com.transsion.mbwidget.utils.a;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class SportSchedulePreviewWidgetProvider
extends AppWidgetProvider {
    public static final SportSchedulePreviewWidgetProvider$Companion a;

    static {
        SportSchedulePreviewWidgetProvider$Companion sportSchedulePreviewWidgetProvider$Companion;
        a = sportSchedulePreviewWidgetProvider$Companion = new SportSchedulePreviewWidgetProvider$Companion(null);
    }

    public void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int n8, Bundle bundle) {
        Intrinsics.h(context, "context");
        Intrinsics.h(appWidgetManager, "appWidgetManager");
        Intrinsics.h(bundle, "newOptions");
        super.onAppWidgetOptionsChanged(context, appWidgetManager, n8, bundle);
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SportWidgetProvider onAppWidgetOptionsChanged: appWidgetId=");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "SportWidget_", string2, false, 4, null);
        SportSchedulePreviewWidgetProvider$Companion.r(a, context, appWidgetManager, n8, false, 8, null);
    }

    public void onDisabled(Context context) {
        super.onDisabled(context);
        com.transsion.mbwidget.utils.a.l(com.transsion.mbwidget.utils.a.a, "sport_desk_widget", false, null, 4, null);
        SportWidgetDataManager.a.o();
    }

    public void onEnabled(Context context) {
        super.onEnabled(context);
        com.transsion.mbwidget.utils.a.l(com.transsion.mbwidget.utils.a.a, "sport_desk_widget", true, null, 4, null);
    }

    public void onReceive(Context context, Intent object) {
        Intrinsics.h(context, "context");
        Intrinsics.h(object, "intent");
        super.onReceive(context, (Intent)object);
        Object object2 = ((Intent)object).getAction();
        Object object3 = "android.intent.action.LOCALE_CHANGED";
        int n8 = Intrinsics.c(object3, object2);
        if (n8 != 0) {
            object3 = lg.a.a;
            int n9 = 4;
            boolean n10 = false;
            a$a.f((a$a)object3, "SportWidget_", "Locale changed, refresh all sport widgets", false, n9, null);
            object = AppWidgetManager.getInstance(context);
            object3 = SportSchedulePreviewWidgetProvider.class;
            object2 = new ComponentName(context, (Class<?>)object3);
            object2 = ((AppWidgetManager)object).getAppWidgetIds((ComponentName)object2);
            Intrinsics.e(object2);
            int n12 = ((Object)object2).length;
            Object string2 = null;
            for (int bl2 = 0; bl2 < n12; ++bl2) {
                Object n13 = object2[bl2];
                SportSchedulePreviewWidgetProvider$Companion sportSchedulePreviewWidgetProvider$Companion = a;
                Intrinsics.e(object);
                sportSchedulePreviewWidgetProvider$Companion.q(context, (AppWidgetManager)object, (int)n13, false);
            }
            return;
        }
        object2 = "com.transsion.mbwidget.sport.ACTION_CLICK";
        object3 = ((Intent)object).getAction();
        n8 = Intrinsics.c(object2, object3);
        if (n8 != 0) {
            int n9;
            com.transsion.mbwidget.utils.a.a.f((Intent)object);
            SportWidgetDataManager.a.p();
            object = ((Intent)object).getStringExtra("key_deeplink_widget");
            object2 = lg.a.a;
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("Sport widget clicked, deeplink: ");
            ((StringBuilder)object3).append((String)object);
            String string2 = ((StringBuilder)object3).toString();
            int n10 = 4;
            boolean bl = false;
            Object var11_18 = null;
            object3 = "SportWidget_";
            boolean bl2 = false;
            a$a.f((a$a)object2, (String)object3, string2, false, n10, null);
            n8 = 0x10000000;
            if (object != null && (n9 = object.length()) != 0) {
                string2 = "android.intent.action.VIEW";
                object3 = new Intent(string2);
                ((Intent)object3).setFlags(n8);
                object = Uri.parse((String)object);
                ((Intent)object3).setData((Uri)object);
                context.startActivity((Intent)object3);
            } else {
                object = context.getPackageManager();
                object3 = context.getPackageName();
                if ((object = ((PackageManager)object).getLaunchIntentForPackage((String)object3)) == null) {
                    return;
                }
                ((Intent)object).addFlags(n8);
                context.startActivity((Intent)object);
            }
        }
    }

    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] object) {
        int n8;
        Intrinsics.h(context, "context");
        Intrinsics.h(appWidgetManager, "appWidgetManager");
        Intrinsics.h(object, "appWidgetIds");
        Object object2 = SportSchedulePreviewWidgetProvider.class;
        Object object3 = new ComponentName(context, (Class<?>)object2);
        object3 = appWidgetManager.getAppWidgetIds((ComponentName)object3);
        Intrinsics.e(object3);
        int n9 = ((Object)object3).length;
        if (n9 == 0) {
            return;
        }
        n9 = (object = (Object)ArraysKt.P0((int[])object)).size();
        if (n9 == (n8 = 1)) {
            object2 = SportWidgetDataManager.a;
            ((SportWidgetDataManager)object2).e();
        }
        for (Object object4 : object3) {
            Integer n10 = (int)object4;
            boolean bl = object.contains(n10);
            Object object5 = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("SportWidgetProvider onUpdate: appWidgetId=");
            charSequence.append((int)object4);
            charSequence.append(" reportExposure=");
            charSequence.append(bl);
            String string2 = charSequence.toString();
            int n11 = 4;
            charSequence = "SportWidget_";
            a$a.f((a$a)object5, (String)charSequence, string2, false, n11, null);
            object5 = a;
            ((SportSchedulePreviewWidgetProvider$Companion)object5).q(context, appWidgetManager, (int)object4, bl);
        }
    }
}

