/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.anr;

import com.transsion.startup.pref.anr.ANRError$$;
import com.transsion.startup.pref.anr.b;

class ANRError$$$_Thread
extends Throwable {
    final /* synthetic */ ANRError$$ this$0;

    private ANRError$$$_Thread(ANRError$$ object, ANRError$$$_Thread aNRError$$$_Thread) {
        this.this$0 = object;
        object = ANRError$$.a((ANRError$$)object);
        super((String)object, aNRError$$$_Thread);
    }

    /* synthetic */ ANRError$$$_Thread(ANRError$$ aNRError$$, ANRError$$$_Thread aNRError$$$_Thread, b b9) {
        this(aNRError$$, aNRError$$$_Thread);
    }

    public Throwable fillInStackTrace() {
        StackTraceElement[] stackTraceElementArray = ANRError$$.b(this.this$0);
        this.setStackTrace(stackTraceElementArray);
        return this;
    }
}

