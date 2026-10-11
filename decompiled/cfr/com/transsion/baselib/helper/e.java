/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.helper;

import android.content.Context;
import android.os.Build;
import androidx.core.content.b;
import kotlin.jvm.internal.ArrayIteratorKt;

public final class e {
    public static final e a;
    private static final String[] b;

    static {
        String[] stringArray = new e();
        a = stringArray;
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 33;
        int n10 = 1;
        if (n8 < n9) {
            String string2;
            n8 = 2;
            stringArray = new String[n8];
            stringArray[0] = "android.permission.WRITE_EXTERNAL_STORAGE";
            stringArray[n10] = string2 = "android.permission.READ_EXTERNAL_STORAGE";
        } else {
            String string3;
            stringArray = new String[n10];
            stringArray[0] = string3 = "android.permission.READ_MEDIA_VIDEO";
        }
        b = stringArray;
    }

    private e() {
    }

    public final String[] a() {
        return b;
    }

    public final boolean b(Context context, String[] object) {
        if (context != null && object != null) {
            int n8;
            object = ArrayIteratorKt.a((Object[])object);
            while ((n8 = object.hasNext()) != 0) {
                String string2 = (String)object.next();
                n8 = androidx.core.content.b.checkSelfPermission(context, string2);
                if (n8 == 0) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean c(Context context) {
        String[] stringArray = b;
        return this.b(context, stringArray);
    }
}

