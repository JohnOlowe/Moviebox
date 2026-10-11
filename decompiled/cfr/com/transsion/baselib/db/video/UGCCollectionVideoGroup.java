/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCCollectionVideoGroup {
    private final String collectionId;
    private final ArrayList ugcVideoIds;

    public UGCCollectionVideoGroup(String string2, ArrayList arrayList) {
        Intrinsics.h(string2, "collectionId");
        Intrinsics.h(arrayList, "ugcVideoIds");
        this.collectionId = string2;
        this.ugcVideoIds = arrayList;
    }

    public /* synthetic */ UGCCollectionVideoGroup(String string2, ArrayList arrayList, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            arrayList = new ArrayList();
        }
        this(string2, arrayList);
    }

    public static /* synthetic */ UGCCollectionVideoGroup copy$default(UGCCollectionVideoGroup uGCCollectionVideoGroup, String string2, ArrayList arrayList, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = uGCCollectionVideoGroup.collectionId;
        }
        if ((n8 &= 2) != 0) {
            arrayList = uGCCollectionVideoGroup.ugcVideoIds;
        }
        return uGCCollectionVideoGroup.copy(string2, arrayList);
    }

    public final String component1() {
        return this.collectionId;
    }

    public final ArrayList component2() {
        return this.ugcVideoIds;
    }

    public final UGCCollectionVideoGroup copy(String string2, ArrayList arrayList) {
        Intrinsics.h(string2, "collectionId");
        Intrinsics.h(arrayList, "ugcVideoIds");
        UGCCollectionVideoGroup uGCCollectionVideoGroup = new UGCCollectionVideoGroup(string2, arrayList);
        return uGCCollectionVideoGroup;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCCollectionVideoGroup;
        if (!bl2) {
            return false;
        }
        object = (UGCCollectionVideoGroup)object;
        Object object2 = this.collectionId;
        String string2 = ((UGCCollectionVideoGroup)object).collectionId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.ugcVideoIds;
        object = ((UGCCollectionVideoGroup)object).ugcVideoIds;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCollectionId() {
        return this.collectionId;
    }

    public final ArrayList getUgcVideoIds() {
        return this.ugcVideoIds;
    }

    public int hashCode() {
        int n8 = this.collectionId.hashCode() * 31;
        int n9 = this.ugcVideoIds.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.collectionId;
        ArrayList arrayList = this.ugcVideoIds;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCCollectionVideoGroup(collectionId=");
        stringBuilder.append(string2);
        stringBuilder.append(", ugcVideoIds=");
        stringBuilder.append(arrayList);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

