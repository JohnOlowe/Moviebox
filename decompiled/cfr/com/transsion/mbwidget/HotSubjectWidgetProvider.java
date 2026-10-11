/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.transsion.mbwidget.HotSubjectWidgetProvider$Companion;
import com.transsion.mbwidget.R$id;
import com.transsion.mbwidget.utils.a;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class HotSubjectWidgetProvider
extends AppWidgetProvider {
    public static final HotSubjectWidgetProvider$Companion a;
    private static final List b;
    private static final List c;
    private static final List d;
    private static final List e;

    static {
        Object object = new HotSubjectWidgetProvider$Companion(null);
        a = object;
        object = R$id.work_title1;
        Integer n8 = R$id.work_title2;
        Integer n9 = R$id.work_title3;
        int n10 = 3;
        Object object2 = new Integer[n10];
        object2[0] = object;
        int n11 = 1;
        object2[n11] = n8;
        int n12 = 2;
        object2[n12] = n9;
        b = CollectionsKt.o(object2);
        n9 = R$id.work_img1;
        object2 = R$id.work_img2;
        Integer n13 = R$id.work_img3;
        Object[] objectArray = new Integer[n10];
        objectArray[0] = n9;
        objectArray[n11] = object2;
        objectArray[n12] = n13;
        c = CollectionsKt.o(objectArray);
        n9 = R$id.work_root1;
        object2 = R$id.work_root2;
        n13 = R$id.work_root3;
        objectArray = new Integer[n10];
        objectArray[0] = n9;
        objectArray[n11] = object2;
        objectArray[n12] = n13;
        d = CollectionsKt.o(objectArray);
        n9 = R$id.work_tag1;
        object2 = R$id.work_tag2;
        n13 = R$id.work_tag3;
        Object[] objectArray2 = new Integer[n10];
        objectArray2[0] = n9;
        objectArray2[n11] = object2;
        objectArray2[n12] = n13;
        e = CollectionsKt.o(objectArray2);
    }

    public static final /* synthetic */ List a() {
        return c;
    }

    public static final /* synthetic */ List b() {
        return d;
    }

    public static final /* synthetic */ List c() {
        return e;
    }

    public static final /* synthetic */ List d() {
        return b;
    }

    private final void e(Context context, String string2, int n8) {
        Object object;
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        if (n8 == 0) {
            Object object2 = new ComponentName(context, HotSubjectWidgetProvider.class);
            object2 = appWidgetManager.getAppWidgetIds((ComponentName)object2);
            object = "getAppWidgetIds(...)";
            Intrinsics.g(object2, (String)object);
            object2 = ArraysKt.W((int[])object2);
            if (object2 != null) {
                n8 = (Integer)object2;
            } else {
                n8 = 0;
                object2 = null;
            }
        }
        object = a;
        Intrinsics.e(appWidgetManager);
        ((HotSubjectWidgetProvider$Companion)object).e(context, appWidgetManager, n8, string2);
    }

    public void onDeleted(Context object, int[] object2) {
        super.onDeleted((Context)object, (int[])object2);
        object = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HotSubjectWidgetProvider_onDeleted: ");
        stringBuilder.append(object2);
        object2 = stringBuilder.toString();
        ((a$a)object).c("DeskWidget_", (String)object2, true);
    }

    public void onDisabled(Context context) {
        super.onDisabled(context);
        lg.a.a.c("DeskWidget_", "HotSubjectWidgetProvider-onDisabled: Hot", true);
        com.transsion.mbwidget.utils.a.l(com.transsion.mbwidget.utils.a.a, "hot_desk_widget", false, null, 4, null);
    }

    public void onEnabled(Context context) {
        super.onEnabled(context);
        lg.a.a.c("DeskWidget_", "HotSubjectWidgetProvider-onEnabled: Hot", true);
        com.transsion.mbwidget.utils.a.l(com.transsion.mbwidget.utils.a.a, "hot_desk_widget", true, null, 4, null);
    }

    public void onReceive(Context context, Intent object) {
        Intrinsics.h(context, "context");
        Intrinsics.h(object, "intent");
        super.onReceive(context, (Intent)object);
        Object object2 = lg.a.a;
        String string2 = ((Intent)object).getAction();
        String string3 = ((Intent)object).getStringExtra("key_module_name");
        CharSequence charSequence = new StringBuilder();
        String string4 = "HotSubjectWidgetProvider onReceive:";
        charSequence.append(string4);
        charSequence.append(string2);
        charSequence.append(", moduleName:");
        charSequence.append(string3);
        string2 = charSequence.toString();
        charSequence = "DeskWidget_";
        ((a$a)object2).c((String)charSequence, string2, true);
        object2 = ((Intent)object).getAction();
        string2 = "appWidgetId";
        int n8 = ((Intent)object).getIntExtra(string2, 0);
        string3 = "com.transsion.mbwidget.hot.ACTION_CLICK";
        boolean bl = Intrinsics.c(string3, object2);
        if (bl) {
            object2 = ((Intent)object).getStringExtra("key_subject_id_widget");
            this.e(context, (String)object2, n8);
            com.transsion.mbwidget.utils.a.a.h((Intent)object);
            object = ((Intent)object).getStringExtra("key_deeplink_widget");
            string2 = "android.intent.action.VIEW";
            object2 = new Intent(string2);
            n8 = 0x10000000;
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
            Object object = Result.Companion;
            object = a;
            int n9 = 8;
            Object object2 = context;
            Object object3 = appWidgetManager;
            HotSubjectWidgetProvider$Companion.f((HotSubjectWidgetProvider$Companion)object, context, appWidgetManager, n8, null, n9, null);
            object = Unit.a;
            try {
                object = Result.constructor-impl(object);
            }
            catch (Throwable throwable) {
                object2 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable));
            }
            object = Result.exceptionOrNull-impl(object);
            if (object == null) continue;
            object2 = lg.a.a;
            object = ((Throwable)object).getMessage();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("HotSubjectWidgetProvider,error:");
            ((StringBuilder)object3).append((String)object);
            String string3 = ((StringBuilder)object3).toString();
            n9 = 4;
            object3 = "DeskWidget_";
            a$a.l((a$a)object2, (String)object3, string3, false, n9, null);
        }
    }
}

