/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import com.transsion.push.utils.b$a;
import java.util.Calendar;

public final class b {
    public static final b$a a;

    static {
        b$a b$a;
        a = b$a = new b$a(null);
    }

    public final String a() {
        int n8;
        Object object = Calendar.getInstance();
        int n9 = ((Calendar)object).get(n8 = 5) % 2;
        object = n9 == 0 ? "push/2/notification.json" : "push/1/notification.json";
        return object;
    }
}

