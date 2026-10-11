/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.util;

import java.util.ArrayList;

public class TaggedList
extends ArrayList {
    private Object tag;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Object tag() {
        synchronized (this) {
            return this.tag;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void tag(Object object) {
        synchronized (this) {
            this.tag = object;
            return;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void tagNull(Object object) {
        synchronized (this) {
            Throwable throwable2;
            block5: {
                block4: {
                    try {
                        Object object2 = this.tag;
                        if (object2 != null) break block4;
                        this.tag = object;
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                return;
            }
            throw throwable2;
        }
    }
}

