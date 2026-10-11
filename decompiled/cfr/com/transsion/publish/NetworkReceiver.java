/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.transsion.publish.PublishManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;

public final class NetworkReceiver
extends BroadcastReceiver {
    private int a = -3;
    private final String b;
    private final int c;
    private final int d;
    private final int e;

    public NetworkReceiver() {
        this.b = "TNPublish";
        this.c = -1;
        this.e = 1;
    }

    private final int a(Context object) {
        int n8;
        int n9;
        String string2;
        if (object != null) {
            string2 = "connectivity";
            object = ((Context)object).getSystemService(string2);
        } else {
            n9 = 0;
            object = null;
        }
        string2 = "null cannot be cast to non-null type android.net.ConnectivityManager";
        Intrinsics.f(object, string2);
        object = ((ConnectivityManager)object).getActiveNetworkInfo();
        if (object != null && (n8 = ((NetworkInfo)object).isConnected()) != 0) {
            int n10;
            n8 = ((NetworkInfo)object).getType();
            if (n8 == (n10 = 1)) {
                return this.d;
            }
            n9 = ((NetworkInfo)object).getType();
            if (n9 == 0) {
                return this.e;
            }
            return this.c;
        }
        return this.c;
    }

    public void onReceive(Context object, Intent object2) {
        Intrinsics.e(object2);
        object2 = ((Intent)object2).getAction();
        String string2 = "android.net.conn.CONNECTIVITY_CHANGE";
        a$a a$a = null;
        int n8 = 2;
        String string3 = null;
        int n9 = StringsKt.I((String)object2, string2, false, n8, null);
        if (n9 != 0) {
            int n10 = this.a((Context)object);
            if (n10 == 0 && (n9 = this.a) != 0) {
                this.a = n10;
                object = PublishManager.Companion.a();
                ((PublishManager)object).onConnected(null);
            } else {
                int n11;
                n9 = 1;
                if (n10 == n9 && (n11 = this.a) != n9) {
                    this.a = n10;
                    a$a a$a2 = lg.a.a;
                    String string4 = this.b;
                    int n12 = 4;
                    String string5 = "\u6570\u636e\u7f51\u7edc";
                    a$a.f(a$a2, string4, string5, false, n12, null);
                    object = PublishManager.Companion.a();
                    ((PublishManager)object).onConnected(null);
                } else {
                    n9 = -1;
                    if (n10 == n9 && (n11 = this.a) != n9) {
                        this.a = n10;
                        a$a = lg.a.a;
                        String string6 = this.b;
                        int n13 = 4;
                        Object var13_15 = null;
                        string3 = "\u65e0\u7f51\u7edc";
                        Object var10_11 = null;
                        a$a.f(a$a, string6, string3, false, n13, null);
                        object = PublishManager.Companion.a();
                        ((PublishManager)object).onDisconnected();
                    }
                }
            }
        }
    }
}

