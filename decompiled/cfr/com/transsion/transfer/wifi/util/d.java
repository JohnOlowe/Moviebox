/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.util;

import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.Intrinsics;

public final class d {
    public static final d a;

    static {
        d d9;
        a = d9 = new d();
    }

    private d() {
    }

    public final String a(int n8) {
        StringBuffer stringBuffer = new StringBuffer("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ");
        StringBuffer stringBuffer2 = new StringBuffer();
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        int n9 = stringBuffer.length();
        for (int i8 = 0; i8 < n8; ++i8) {
            char c9 = threadLocalRandom.nextInt(n9);
            c9 = stringBuffer.charAt(c9);
            stringBuffer2.append(c9);
        }
        String string2 = stringBuffer2.toString();
        Intrinsics.g(string2, "toString(...)");
        return string2;
    }
}

