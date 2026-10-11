/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.taaneh;

import java.io.File;
import java.util.Comparator;

class ehanat
implements Comparator {
    ehanat() {
    }

    public int compare(Object object, Object object2) {
        object = (File)object;
        object2 = (File)object2;
        object = ((File)object).getName();
        object2 = ((File)object2).getName();
        return ((String)object).compareTo((String)object2);
    }
}

