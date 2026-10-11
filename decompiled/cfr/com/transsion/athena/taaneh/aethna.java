/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.taaneh;

import android.util.Log;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.core.log.ObjectLogUtils$a;

public class aethna {
    public static final ObjectLogUtils a;

    static {
        ObjectLogUtils$a objectLogUtils$a = new ObjectLogUtils$a();
        a = objectLogUtils$a.p("Athena").q(true).n(false).m();
    }

    public static void a(Exception exception) {
        aethna.b(Log.getStackTraceString(exception));
    }

    public static void a(String object) {
        int n8;
        int n9 = 1;
        String string2 = "%s";
        if (object != null && (n8 = ((String)object).length()) != 0) {
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            string2 = String.format(string2, objectArray);
        }
        object = a;
        ((ObjectLogUtils)object).x(n9);
        ((ObjectLogUtils)object).g(string2);
    }

    public static void a(String string2, Object ... object) {
        int n8 = ((Object[])object).length;
        if (n8 != 0) {
            string2 = String.format(string2, (Object[])object);
        }
        object = a;
        ((ObjectLogUtils)object).x(1);
        ((ObjectLogUtils)object).g(string2);
    }

    public static void b(String object) {
        int n8;
        int n9 = 1;
        String string2 = "%s";
        if (object != null && (n8 = ((String)object).length()) != 0) {
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            string2 = String.format(string2, objectArray);
        }
        object = a;
        ((ObjectLogUtils)object).x(n9);
        ((ObjectLogUtils)object).i(string2);
    }

    public static void b(String string2, Object ... object) {
        int n8 = ((Object[])object).length;
        if (n8 != 0) {
            string2 = String.format(string2, (Object[])object);
        }
        object = a;
        ((ObjectLogUtils)object).x(1);
        ((ObjectLogUtils)object).i(string2);
    }

    public static void c(String object) {
        int n8;
        int n9 = 1;
        String string2 = "%s";
        if (object != null && (n8 = ((String)object).length()) != 0) {
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            string2 = String.format(string2, objectArray);
        }
        object = a;
        ((ObjectLogUtils)object).x(n9);
        ((ObjectLogUtils)object).n(string2);
    }

    public static void c(String string2, Object ... object) {
        int n8 = ((Object[])object).length;
        if (n8 != 0) {
            string2 = String.format(string2, (Object[])object);
        }
        object = a;
        ((ObjectLogUtils)object).x(1);
        ((ObjectLogUtils)object).n(string2);
    }
}

