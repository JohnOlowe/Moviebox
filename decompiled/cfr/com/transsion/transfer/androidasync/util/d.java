/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.util;

import java.io.Closeable;

public class d {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Closeable ... closeableArray) {
        if (closeableArray == null) {
            return;
        }
        int n8 = closeableArray.length;
        int n9 = 0;
        while (n9 < n8) {
            Closeable closeable = closeableArray[n9];
            if (closeable != null) {
                try {
                    closeable.close();
                }
                catch (Exception exception) {}
            }
            ++n9;
        }
        return;
    }
}

