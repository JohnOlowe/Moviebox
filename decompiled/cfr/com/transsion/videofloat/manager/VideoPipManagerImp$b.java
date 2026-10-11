/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.transsion.videofloat.manager.VideoPipManagerImp;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

final class VideoPipManagerImp$b
extends BroadcastReceiver {
    private final Function1 a;
    private boolean b;
    final /* synthetic */ VideoPipManagerImp c;

    public VideoPipManagerImp$b(VideoPipManagerImp videoPipManagerImp, Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.c = videoPipManagerImp;
        this.a = function1;
    }

    public void onReceive(Context object, Intent object2) {
        Object object3 = "context";
        Intrinsics.h(object, (String)object3);
        Intrinsics.h(object2, "intent");
        object = ((Intent)object2).getAction();
        if (object != null) {
            int n8;
            int n9 = ((String)object).hashCode();
            if (n9 != (n8 = -2128145023)) {
                boolean bl;
                n8 = 823795052;
                if (n9 == n8 && (bl = ((String)object).equals(object2 = "android.intent.action.USER_PRESENT"))) {
                    bl = false;
                    this.b = false;
                    object = this.a;
                    object2 = Boolean.FALSE;
                    object.invoke(object2);
                    object3 = lg.a.a;
                    int n10 = 4;
                    String string2 = "CommonInfo";
                    String string3 = "User present";
                    a$a.f((a$a)object3, string2, string3, false, n10, null);
                }
            } else {
                object2 = "android.intent.action.SCREEN_OFF";
                boolean bl = ((String)object).equals(object2);
                if (bl) {
                    this.b = bl = true;
                    object = this.a;
                    object2 = Boolean.TRUE;
                    object.invoke(object2);
                    object3 = lg.a.a;
                    int n11 = 4;
                    String string4 = "CommonInfo";
                    String string5 = "Screen off";
                    a$a.f((a$a)object3, string4, string5, false, n11, null);
                }
            }
        }
    }
}

