/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.guide;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.transsion.core.utils.ToastUtil;
import com.transsion.mbwidget.R$string;
import com.transsion.mbwidget.guide.WidgetCallbackReceiver$a;
import com.transsion.mbwidget.guide.WidgetCallbackReceiver$onReceive$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.d1;
import kotlinx.coroutines.flow.x0;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class WidgetCallbackReceiver
extends BroadcastReceiver {
    public static final WidgetCallbackReceiver$a a;
    private static final x0 b;

    static {
        WidgetCallbackReceiver$a widgetCallbackReceiver$a;
        a = widgetCallbackReceiver$a = new WidgetCallbackReceiver$a(null);
        b = d1.b(0, 0, null, 7, null);
    }

    public static final /* synthetic */ x0 a() {
        return b;
    }

    public void onReceive(Context context, Intent intent) {
        Intrinsics.h(context, "context");
        Intrinsics.h(intent, "intent");
        ToastUtil.e(R$string.widget_succeeded);
        n0 n02 = o0.a(y0.b());
        WidgetCallbackReceiver$onReceive$1 widgetCallbackReceiver$onReceive$1 = new WidgetCallbackReceiver$onReceive$1(null);
        i.d(n02, null, null, widgetCallbackReceiver$onReceive$1, 3, null);
    }
}

