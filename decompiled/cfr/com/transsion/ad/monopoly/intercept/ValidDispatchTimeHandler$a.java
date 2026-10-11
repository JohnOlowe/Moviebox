/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import java.text.SimpleDateFormat;
import java.util.Locale;

public final class ValidDispatchTimeHandler$a
extends ThreadLocal {
    ValidDispatchTimeHandler$a() {
    }

    protected SimpleDateFormat a() {
        Locale locale = Locale.getDefault();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss", locale);
        return simpleDateFormat;
    }
}

