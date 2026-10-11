/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import com.transsion.mbwidget.data.WidgetRequestBody;
import com.transsion.mbwidget.data.a;
import kotlin.coroutines.Continuation;

public abstract class a$a {
    public static /* synthetic */ Object a(a object, Integer n8, String string2, Continuation continuation, int n9, Object object2) {
        if (object2 == null) {
            int n10 = n9 & 1;
            if (n10 != 0) {
                n8 = null;
            }
            if ((n9 &= 2) != 0) {
                string2 = vg.a.a.a();
            }
            return object.a(n8, string2, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSubUpcomingMatch");
        throw object;
    }

    public static /* synthetic */ Object b(a object, WidgetRequestBody widgetRequestBody, String string2, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                string2 = vg.a.a.a();
            }
            return object.b(widgetRequestBody, string2, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWidgetData");
        throw object;
    }
}

