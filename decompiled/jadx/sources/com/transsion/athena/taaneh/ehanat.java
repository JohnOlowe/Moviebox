package com.transsion.athena.taaneh;

import java.io.File;
import java.util.Comparator;

/* compiled from: source */
class ehanat implements Comparator<File> {
    ehanat() {
    }

    public int compare(Object obj, Object obj2) {
        return ((File) obj).getName().compareTo(((File) obj2).getName());
    }
}
