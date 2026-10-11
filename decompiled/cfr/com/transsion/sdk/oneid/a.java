/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid;

import android.os.Environment;

public abstract class a {
    public static String a() {
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = Environment.getExternalStorageDirectory().getAbsolutePath();
        stringBuilder.append(string2);
        string2 = "/";
        stringBuilder.append(string2);
        String string3 = Environment.DIRECTORY_DOCUMENTS;
        stringBuilder.append(string3);
        stringBuilder.append(string2);
        stringBuilder.append(".sys_id.dat");
        return stringBuilder.toString();
    }
}

