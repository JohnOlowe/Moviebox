/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.taaneh;

import java.io.File;
import java.util.Comparator;

class anateh
implements Comparator {
    anateh() {
    }

    public int compare(Object object, Object object2) {
        int n8;
        long l8;
        object = (File)object;
        object2 = (File)object2;
        long l9 = ((File)object).lastModified();
        long l10 = l9 - (l8 = ((File)object2).lastModified());
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 < 0) {
            n8 = -1;
        } else {
            long l12;
            l9 = ((File)object).lastModified();
            long l13 = l9 - (l12 = ((File)object2).lastModified());
            n8 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
            if (n8 == 0) {
                n8 = 0;
                object = null;
            } else {
                n8 = 1;
            }
        }
        return n8;
    }
}

