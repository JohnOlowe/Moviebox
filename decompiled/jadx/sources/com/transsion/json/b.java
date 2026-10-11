package com.transsion.json;

/* compiled from: source */
public class b {
    public static Object a(String str, Class cls) {
        if (str != null) {
            try {
                return new i().b(str, cls);
            } catch (Exception unused) {
                throw new Exception("error json:" + str);
            }
        } else {
            throw new Exception("The Json is Null: ");
        }
    }

    public static String b(Object obj) {
        return c(obj, false);
    }

    public static String c(Object obj, boolean z10) {
        if (obj != null) {
            return new j().b("*.class").a(z10).c(obj);
        }
        throw new IllegalStateException("The Object is Null: ");
    }
}
