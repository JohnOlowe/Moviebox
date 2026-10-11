/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.hatnea;

import java.util.Arrays;
import java.util.List;

public class ehatna {
    public String a;
    public byte[] b;
    public int c;
    public List d;
    public String e;
    public String f;

    private ehatna(String string2, byte[] byArray, int n8, List list2, String string3, String string4) {
        this.a = string2;
        this.b = byArray;
        this.c = n8;
        this.d = list2;
        this.e = string3;
        this.f = string4;
    }

    public static ehatna a(String string2, byte[] byArray, int n8, List list2, String string3, String string4) {
        ehatna ehatna2 = new ehatna(string2, byArray, n8, list2, string3, string4);
        return ehatna2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UploadEventsRequest{host='");
        String string2 = this.a;
        stringBuilder.append(string2);
        char c9 = '\'';
        stringBuilder.append(c9);
        stringBuilder.append(", data=");
        Object object = Arrays.toString(this.b);
        stringBuilder.append((String)object);
        stringBuilder.append(", lineNumber=");
        int n8 = this.c;
        stringBuilder.append(n8);
        stringBuilder.append(", appidList=");
        object = this.d;
        stringBuilder.append(object);
        stringBuilder.append(", packetUid='");
        object = this.e;
        stringBuilder.append((String)object);
        stringBuilder.append(c9);
        stringBuilder.append(", dupid='");
        object = this.f;
        stringBuilder.append((String)object);
        stringBuilder.append(c9);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

