/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.transsion.mbwidget.PlayWidgetProvider$Companion;
import com.transsion.mbwidget.utils.a;
import kotlin.jvm.internal.Intrinsics;

public final class PlayWidgetProvider
extends AppWidgetProvider {
    public static final PlayWidgetProvider$Companion a;

    static {
        PlayWidgetProvider$Companion playWidgetProvider$Companion;
        a = playWidgetProvider$Companion = new PlayWidgetProvider$Companion(null);
    }

    public void onDisabled(Context context) {
        super.onDisabled(context);
        com.transsion.mbwidget.utils.a.l(com.transsion.mbwidget.utils.a.a, "history_desk_widget", false, null, 4, null);
    }

    public void onEnabled(Context context) {
        super.onEnabled(context);
        com.transsion.mbwidget.utils.a.l(com.transsion.mbwidget.utils.a.a, "history_desk_widget", true, null, 4, null);
    }

    public void onReceive(Context context, Intent object) {
        Intrinsics.h(context, "context");
        Intrinsics.h(object, "intent");
        super.onReceive(context, (Intent)object);
        Object object2 = ((Intent)object).getAction();
        Object object3 = ((Intent)object).getExtras();
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "Play onReceive:";
        stringBuilder.append(string2);
        stringBuilder.append((String)object2);
        stringBuilder.append(", ");
        stringBuilder.append(object3);
        object2 = "com.transsion.mbwidget.play.ACTION_CLICK";
        object3 = ((Intent)object).getAction();
        boolean bl = Intrinsics.c(object2, object3);
        if (bl) {
            com.transsion.mbwidget.utils.a.a.c((Intent)object);
            object = ((Intent)object).getStringExtra("key_deeplink_widget");
            object3 = "android.intent.action.VIEW";
            object2 = new Intent((String)object3);
            int n8 = 0x10000000;
            ((Intent)object2).setFlags(n8);
            object = Uri.parse((String)object);
            ((Intent)object2).setData((Uri)object);
            context.startActivity((Intent)object2);
        }
    }

    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] nArray) {
        Intrinsics.h(context, "context");
        Intrinsics.h(appWidgetManager, "appWidgetManager");
        String string2 = "appWidgetIds";
        Intrinsics.h(nArray, string2);
        for (int n8 : nArray) {
            Object object = new StringBuilder();
            String string3 = "appWidgetId:";
            ((StringBuilder)object).append(string3);
            ((StringBuilder)object).append(n8);
            object = a;
            ((PlayWidgetProvider$Companion)object).c(context, appWidgetManager, n8);
        }
    }
}

