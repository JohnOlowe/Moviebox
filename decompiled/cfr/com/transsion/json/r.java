/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

import com.transsion.json.q;
import java.util.Arrays;

public class r {
    final String[] a;
    boolean b;
    boolean c;

    public r(String string2, boolean bl) {
        boolean bl2;
        boolean bl3 = false;
        this.b = false;
        this.c = bl2 = true;
        String[] stringArray = string2.split("\\.");
        this.a = stringArray;
        int n8 = 42;
        int n9 = string2.indexOf(n8);
        if (n9 >= 0) {
            bl3 = bl2;
        }
        this.b = bl3;
        this.c = bl;
    }

    public boolean a() {
        return this.c;
    }

    /*
     * Enabled aggressive block sorting
     */
    public boolean b(q stringArray) {
        int n8;
        Object object;
        String string2;
        int n9;
        int n10 = 0;
        int n11 = 0;
        int n12 = 0;
        while (true) {
            Object object2;
            block7: {
                block6: {
                    boolean bl;
                    n9 = stringArray.c();
                    string2 = "*";
                    if (n11 >= n9) break;
                    object2 = (String)stringArray.b().get(n11);
                    object = this.a;
                    n8 = ((String[])object).length;
                    if (n12 < n8 && (bl = ((String)(object = object[n12])).equals(string2))) break block6;
                    object = this.a;
                    n8 = ((Object)object).length;
                    if (n12 >= n8 || (n9 = (int)(((String)(object = object[n12])).equals(object2) ? 1 : 0)) == 0) break block7;
                    ++n11;
                }
                ++n12;
                continue;
            }
            n9 = n12 + -1;
            if (n9 < 0) return false;
            object = this.a;
            object2 = object[n9];
            if ((n9 = (int)(((String)object2).equals(string2) ? 1 : 0)) == 0) return false;
            ++n11;
        }
        n9 = 1;
        if (n12 > 0) {
            object = this.a;
            n8 = n12 + -1;
            boolean bl = ((String)(object = object[n8])).equals(string2);
            if (bl) {
                int n13 = stringArray.c();
                if (n11 < n13) return n10 != 0;
                stringArray = this.a;
                n13 = stringArray.length;
                if (n12 < n13) return n10 != 0;
                return n9 != 0;
            }
        }
        if (n11 < (n12 = stringArray.c())) return n10 != 0;
        int n14 = stringArray.c();
        if (n14 <= 0) return n10 != 0;
        return n9 != 0;
    }

    public boolean c() {
        return this.b;
    }

    public boolean equals(Object objectArray) {
        Object[] objectArray2;
        Class<r> clazz;
        if (this == objectArray) {
            return true;
        }
        if (objectArray != null && (clazz = r.class) == (objectArray2 = objectArray.getClass())) {
            objectArray = (r)objectArray;
            objectArray2 = this.a;
            objectArray = objectArray.a;
            return Arrays.equals(objectArray2, objectArray);
        }
        return false;
    }

    public int hashCode() {
        int n8;
        Object[] objectArray = this.a;
        if (objectArray != null) {
            n8 = Arrays.hashCode(objectArray);
        } else {
            n8 = 0;
            objectArray = null;
        }
        return n8;
    }

    public String toString() {
        Object object;
        int n8;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        for (int i8 = 0; i8 < (n8 = ((String[])(object = this.a)).length); ++i8) {
            object = object[i8];
            stringBuilder.append((String)object);
            object = this.a;
            int n9 = ((String[])object).length + -1;
            if (i8 >= n9) continue;
            object = ",";
            stringBuilder.append((String)object);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

