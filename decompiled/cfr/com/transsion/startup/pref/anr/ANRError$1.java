/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.anr;

import java.util.Comparator;

class ANRError$1
implements Comparator {
    final /* synthetic */ Thread val$mainThread;

    ANRError$1(Thread thread) {
        this.val$mainThread = thread;
    }

    public int compare(Thread object, Thread object2) {
        if (object == object2) {
            return 0;
        }
        Thread thread = this.val$mainThread;
        if (object == thread) {
            return 1;
        }
        if (object2 == thread) {
            return -1;
        }
        object2 = ((Thread)object2).getName();
        object = ((Thread)object).getName();
        return ((String)object2).compareTo((String)object);
    }
}

