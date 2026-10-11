/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib;

import com.tn.tranpay.logger.LogLevel;
import com.tn.tranpay.logger.LoggerPlugin;
import com.transsion.payment.lib.PayLoggerPlugin$a;
import com.transsion.payment.lib.d;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class PayLoggerPlugin
implements LoggerPlugin {
    /*
     * Enabled aggressive block sorting
     */
    public void log(LogLevel object, String string2, String string3) {
        Intrinsics.h(object, "level");
        Intrinsics.h(string2, "tag");
        Intrinsics.h(string3, "message");
        int[] nArray = PayLoggerPlugin$a.a;
        int n8 = ((Enum)object).ordinal();
        n8 = nArray[n8];
        int n9 = 1;
        if (n8 == n9) {
            a$a a$a = a.a;
            int n10 = 4;
            a$a.f(a$a, string2, string3, false, n10, null);
            return;
        }
        int n11 = 2;
        if (n8 == n11) {
            object = d.a;
            ((d)object).a(string3);
            return;
        }
        n11 = 3;
        if (n8 == n11) {
            object = d.a;
            ((d)object).c(string3);
            return;
        }
        n11 = 4;
        if (n8 == n11) {
            object = d.a;
            ((d)object).b(string3);
            return;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }
}

