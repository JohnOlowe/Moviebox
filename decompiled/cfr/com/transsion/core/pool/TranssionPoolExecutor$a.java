/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.pool;

import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

final class TranssionPoolExecutor$a
implements FilenameFilter {
    final /* synthetic */ Pattern a;

    TranssionPoolExecutor$a(Pattern pattern) {
        this.a = pattern;
    }

    public boolean accept(File file, String string2) {
        return this.a.matcher(string2).matches();
    }
}

