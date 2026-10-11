/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import kotlin.jvm.internal.Intrinsics;

final class UGCHistoricalPlayRecordOpenHelper$a {
    private final String a;
    private final Integer b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;

    public UGCHistoricalPlayRecordOpenHelper$a(String string2, Integer n8, String string3, String string4, String string5, String string6, String string7, String string8) {
        this.a = string2;
        this.b = n8;
        this.c = string3;
        this.d = string4;
        this.e = string5;
        this.f = string6;
        this.g = string7;
        this.h = string8;
    }

    public final String a() {
        return this.a;
    }

    public final Integer b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.d;
    }

    public final String e() {
        return this.e;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCHistoricalPlayRecordOpenHelper$a;
        if (!bl2) {
            return false;
        }
        object = (UGCHistoricalPlayRecordOpenHelper$a)object;
        Object object2 = this.a;
        Object object3 = ((UGCHistoricalPlayRecordOpenHelper$a)object).a;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.b;
        object3 = ((UGCHistoricalPlayRecordOpenHelper$a)object).b;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.c;
        object3 = ((UGCHistoricalPlayRecordOpenHelper$a)object).c;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.d;
        object3 = ((UGCHistoricalPlayRecordOpenHelper$a)object).d;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.e;
        object3 = ((UGCHistoricalPlayRecordOpenHelper$a)object).e;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.f;
        object3 = ((UGCHistoricalPlayRecordOpenHelper$a)object).f;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.g;
        object3 = ((UGCHistoricalPlayRecordOpenHelper$a)object).g;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.h;
        object = ((UGCHistoricalPlayRecordOpenHelper$a)object).h;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String f() {
        return this.f;
    }

    public final String g() {
        return this.g;
    }

    public final String h() {
        return this.h;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.a;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.b;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.c;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.d;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.e;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.f;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.g;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.h;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.a;
        Integer n8 = this.b;
        String string3 = this.c;
        String string4 = this.d;
        String string5 = this.e;
        String string6 = this.f;
        String string7 = this.g;
        String string8 = this.h;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VideoParams(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", subjectType=");
        stringBuilder.append(n8);
        stringBuilder.append(", queryVideoId=");
        stringBuilder.append(string3);
        stringBuilder.append(", ugcVideoId=");
        stringBuilder.append(string4);
        stringBuilder.append(", collectionId=");
        stringBuilder.append(string5);
        stringBuilder.append(", ugcVideoType=");
        stringBuilder.append(string6);
        stringBuilder.append(", ops=");
        stringBuilder.append(string7);
        stringBuilder.append(", videoStyle=");
        stringBuilder.append(string8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

