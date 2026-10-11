/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.taaneh;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.athena.taaneh.aethna;
import java.lang.reflect.Method;

public class hatnea {
    private static String a = "";
    private static String b = "";

    public static String a() {
        block19: {
            int n8 = 1;
            int n9 = 2;
            String string2 = "";
            Object object = a;
            boolean bl = TextUtils.isEmpty((CharSequence)object);
            if (bl) {
                object = "android.os.SystemProperties";
                object = Class.forName((String)object);
                Object object2 = "get";
                Object object3 = new Class[n9];
                Class<String> clazz = String.class;
                object3[0] = clazz;
                object3[n8] = clazz;
                object = ((Class)object).getMethod((String)object2, (Class<?>)object3);
                object2 = new Object[n9];
                object3 = "ro.tranos.version";
                object2[0] = object3;
                object2[n8] = string2;
                object3 = null;
                object2 = ((Method)object).invoke(null, object2);
                object2 = (String)object2;
                a = object2;
                boolean bl2 = TextUtils.isEmpty((CharSequence)object2);
                if (!bl2) break block19;
                Object[] objectArray = new Object[n9];
                object2 = "ro.os_product.version";
                objectArray[0] = object2;
                objectArray[n8] = string2;
                Object object4 = ((Method)object).invoke(null, objectArray);
                object4 = (String)object4;
                try {
                    a = object4;
                }
                catch (Exception exception) {
                    object4 = exception.getMessage();
                    aethna.b((String)object4);
                }
            }
        }
        return a;
    }

    public static String a(Context object) {
        String string2 = b;
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl) {
            return b;
        }
        try {
            object = ((Context)object).getContentResolver();
            string2 = "os_small_version";
        }
        catch (Exception exception) {
            aethna.b(Log.getStackTraceString(exception));
            return "";
        }
        object = Settings.Global.getString((ContentResolver)object, string2);
        b = object;
        return object;
    }
}

