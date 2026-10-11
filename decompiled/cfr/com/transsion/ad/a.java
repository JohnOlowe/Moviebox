/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import java.io.File;

public final class a {
    public static final a a;
    private static final String b;
    private static final String c;

    static {
        Object object = new a();
        a = object;
        object = ((Context)Utils.a()).getExternalFilesDir("mb");
        String string2 = null;
        object = object != null ? ((File)object).getAbsolutePath() : null;
        char c9 = File.separatorChar;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(c9);
        object = "non_ad";
        ((StringBuilder)object2).append((String)object);
        b = ((StringBuilder)object2).toString();
        object2 = Utils.a();
        String string3 = "ps";
        object2 = ((Context)object2).getExternalFilesDir(string3);
        if (object2 != null) {
            string2 = ((File)object2).getAbsolutePath();
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(c9);
        ((StringBuilder)object2).append((String)object);
        c = ((StringBuilder)object2).toString();
    }

    private a() {
    }

    public final String a() {
        return c;
    }

    public final String b() {
        return b;
    }
}

