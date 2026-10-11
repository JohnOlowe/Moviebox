/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.anr;

import com.transsion.startup.pref.anr.b;
import java.io.Serializable;

class ANRError$$
implements Serializable {
    private final String _name;
    private final StackTraceElement[] _stackTrace;

    private ANRError$$(String string2, StackTraceElement[] stackTraceElementArray) {
        this._name = string2;
        this._stackTrace = stackTraceElementArray;
    }

    /* synthetic */ ANRError$$(String string2, StackTraceElement[] stackTraceElementArray, b b9) {
        this(string2, stackTraceElementArray);
    }

    static /* bridge */ /* synthetic */ String a(ANRError$$ aNRError$$) {
        return aNRError$$._name;
    }

    static /* bridge */ /* synthetic */ StackTraceElement[] b(ANRError$$ aNRError$$) {
        return aNRError$$._stackTrace;
    }
}

