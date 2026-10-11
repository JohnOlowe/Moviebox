/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoDetailViewModel$b {
    private final List a;
    private final String b;

    public UGCVideoDetailViewModel$b(List list2, String string2) {
        Intrinsics.h(list2, "videos");
        this.a = list2;
        this.b = string2;
    }

    public final String a() {
        return this.b;
    }

    public final List b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoDetailViewModel$b;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoDetailViewModel$b)object;
        Object object2 = this.a;
        List list2 = ((UGCVideoDetailViewModel$b)object).a;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.b;
        object = ((UGCVideoDetailViewModel$b)object).b;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8;
        List list2 = this.a;
        int n9 = ((Object)list2).hashCode() * 31;
        String string2 = this.b;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        return n9 + n8;
    }

    public String toString() {
        List list2 = this.a;
        String string2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ReplacePlayListData(videos=");
        stringBuilder.append(list2);
        stringBuilder.append(", clickedVideoId=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

