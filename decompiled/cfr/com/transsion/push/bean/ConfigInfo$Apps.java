/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

public class ConfigInfo$Apps {
    public String id;
    public String pkg;

    public boolean equals(Object object) {
        Object object2;
        Object object3;
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        if (object != null && (object3 = this.getClass()) == (object2 = object.getClass())) {
            boolean bl2;
            boolean bl3;
            object = (ConfigInfo$Apps)object;
            object3 = this.id;
            if (object3 != null && (object2 = this.pkg) != null && (bl3 = ((String)object3).equals(object2 = ((ConfigInfo$Apps)object).id)) && (bl2 = ((String)(object3 = this.pkg)).equals(object = ((ConfigInfo$Apps)object).pkg))) {
                return bl;
            }
        }
        return false;
    }

    public int hashCode() {
        int n8 = this.id.hashCode() * 19;
        int n9 = this.pkg.hashCode();
        return n8 + n9;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Apps{pkg='");
        String string2 = this.pkg;
        stringBuilder.append(string2);
        char c9 = '\'';
        stringBuilder.append(c9);
        stringBuilder.append(", id='");
        String string3 = this.id;
        stringBuilder.append(string3);
        stringBuilder.append(c9);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

