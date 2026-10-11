/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

import com.transsion.json.i;
import com.transsion.json.j;

public class b {
    public static Object a(String object, Class serializable) {
        if (object != null) {
            Object object2;
            try {
                object2 = new i();
            }
            catch (Exception exception) {
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("error json:");
                ((StringBuilder)object2).append((String)object);
                object = ((StringBuilder)object2).toString();
                serializable = new Exception((String)object);
                throw serializable;
            }
            return ((i)object2).b((String)object, (Class)serializable);
        }
        object = new Exception("The Json is Null: ");
        throw object;
    }

    public static String b(Object object) {
        return b.c(object, false);
    }

    public static String c(Object object, boolean bl) {
        if (object != null) {
            j j8 = new j();
            String[] stringArray = new String[]{"*.class"};
            return j8.b(stringArray).a(bl).c(object);
        }
        object = new IllegalStateException("The Object is Null: ");
        throw object;
    }
}

