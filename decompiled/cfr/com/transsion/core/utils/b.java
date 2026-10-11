/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.utils;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

public class b {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static File a(Context context) {
        boolean bl = true;
        Object object = Environment.class;
        Object object2 = "sUserRequired";
        try {
            object = ((Class)object).getDeclaredField((String)object2);
            ((AccessibleObject)object).setAccessible(bl);
            object2 = new Environment();
            bl = ((Field)object).getBoolean(object2);
        }
        catch (Exception exception) {}
        object = null;
        if (bl) return object;
        try {
            return context.getExternalCacheDir();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return object;
    }
}

