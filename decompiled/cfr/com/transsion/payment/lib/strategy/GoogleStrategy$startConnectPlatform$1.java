/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import android.os.SystemClock;
import com.android.billingclient.api.j;
import com.android.billingclient.api.n;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.b$a;
import com.transsion.payment.lib.d;
import com.transsion.payment.lib.strategy.GoogleStrategy;
import com.transsion.payment.lib.strategy.GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1;
import com.transsion.payment.lib.strategy.GoogleStrategy$startConnectPlatform$1$onBillingSetupFinished$1;
import java.io.Serializable;
import java.util.HashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public final class GoogleStrategy$startConnectPlatform$1
implements j {
    final /* synthetic */ GoogleStrategy a;
    final /* synthetic */ Function0 b;
    final /* synthetic */ Boolean c;
    final /* synthetic */ b d;

    GoogleStrategy$startConnectPlatform$1(GoogleStrategy googleStrategy, Function0 function0, Boolean bl, b b9) {
        this.a = googleStrategy;
        this.b = function0;
        this.c = bl;
        this.d = b9;
    }

    public void a(n n8) {
        GoogleStrategy$startConnectPlatform$1 googleStrategy$startConnectPlatform$1 = this;
        Object object = n8;
        Intrinsics.h(n8, "billingResult");
        Object object2 = this.a;
        int n9 = 0;
        Object object3 = null;
        GoogleStrategy.u((GoogleStrategy)object2, false);
        object2 = this.a;
        boolean bl = true;
        GoogleStrategy.s((GoogleStrategy)object2, bl);
        object2 = this.a;
        GoogleStrategy.v((GoogleStrategy)object2, 0);
        int n10 = n8.b();
        if (n10 == 0) {
            object2 = com.transsion.payment.lib.d.a;
            object = "content Billing response OK";
            ((d)object2).a((String)object);
            this.a.w();
            object2 = this.b;
            if (object2 != null) {
                object2.invoke();
            }
            object2 = googleStrategy$startConnectPlatform$1.a;
            ((GoogleStrategy)object2).C();
        } else {
            object2 = this.a.y();
            n10 = ((HashSet)object2).contains(object3 = Integer.valueOf(n9 = n8.b())) ? 1 : 0;
            if (n10 != 0) {
                object2 = com.transsion.payment.lib.d.a;
                n9 = n8.b();
                String string2 = n8.a();
                Serializable serializable = new StringBuilder();
                String string3 = "connect error code ";
                serializable.append(string3);
                serializable.append(n9);
                serializable.append(" msg ");
                serializable.append(string2);
                object3 = serializable.toString();
                ((d)object2).c((String)object3);
                long l8 = GoogleStrategy.j(this.a);
                long l9 = SystemClock.elapsedRealtime();
                long l10 = this.a.A();
                long l11 = l8 - (l9 -= l10);
                object2 = this.c;
                object3 = Boolean.TRUE;
                n10 = Intrinsics.c(object2, object3) ? 1 : 0;
                if (n10 != 0) {
                    object2 = this.a;
                    n10 = GoogleStrategy.o((GoogleStrategy)object2);
                    if (n10 > (n9 = GoogleStrategy.k((GoogleStrategy)(object3 = this.a)))) {
                        b b9 = this.d;
                        if (b9 != null) {
                            n10 = n8.b();
                            Integer n11 = n10;
                            String string4 = n8.a();
                            int n12 = 8;
                            b$a.a(b9, n11, string4, false, null, n12, null);
                        }
                    } else {
                        object2 = this.a;
                        object = GoogleStrategy.i((GoogleStrategy)object2);
                        GoogleStrategy googleStrategy = this.a;
                        Function0 function0 = this.b;
                        Object var21_22 = null;
                        serializable = new GoogleStrategy$startConnectPlatform$1$onBillingSetupFinished$1(googleStrategy, l11, function0, null);
                        int n13 = 3;
                        n9 = 0;
                        object3 = null;
                        bl = false;
                        string2 = null;
                        i.d((n0)object, null, null, (Function2)((Object)serializable), n13, null);
                    }
                } else {
                    b b10 = this.d;
                    if (b10 != null) {
                        n10 = n8.b();
                        Integer n14 = n10;
                        String string5 = n8.a();
                        int n15 = 8;
                        Object var20_20 = null;
                        Object var21_23 = null;
                        b$a.a(b10, n14, string5, false, null, n15, null);
                    }
                }
            } else {
                object2 = this.d;
                if (object2 != null) {
                    n9 = n8.b();
                    object3 = n9;
                    String string6 = n8.a();
                    int n16 = 8;
                    Object var24_28 = null;
                    object = object3;
                    object3 = string6;
                    bl = false;
                    string6 = null;
                    Object var10_12 = null;
                    b$a.a((b)object2, (Integer)object, (String)object3, false, null, n16, null);
                }
            }
        }
    }

    public void b() {
        GoogleStrategy.u(this.a, false);
        GoogleStrategy.s(this.a, false);
        com.transsion.payment.lib.d.a.c("content Service disconnected");
        long l8 = GoogleStrategy.j(this.a);
        long l9 = SystemClock.elapsedRealtime();
        long l10 = this.a.A();
        long l11 = l8 - (l9 -= l10);
        n0 n02 = GoogleStrategy.i(this.a);
        GoogleStrategy googleStrategy = this.a;
        Object object = this.b;
        GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1 googleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1 = new GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1(googleStrategy, l11, (Function0)object, null);
        object = n02;
        i.d(n02, null, null, googleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1, 3, null);
    }
}

