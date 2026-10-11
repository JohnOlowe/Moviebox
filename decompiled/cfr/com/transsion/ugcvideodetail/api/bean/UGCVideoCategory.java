/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoCategory
implements Serializable {
    private Integer id;

    public UGCVideoCategory() {
        this(null, 1, null);
    }

    public UGCVideoCategory(Integer n8) {
        this.id = n8;
    }

    public /* synthetic */ UGCVideoCategory(Integer n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = null;
        }
        this(n8);
    }

    public static /* synthetic */ UGCVideoCategory copy$default(UGCVideoCategory uGCVideoCategory, Integer n8, int n9, Object object) {
        if ((n9 &= 1) != 0) {
            n8 = uGCVideoCategory.id;
        }
        return uGCVideoCategory.copy(n8);
    }

    public final Integer component1() {
        return this.id;
    }

    public final UGCVideoCategory copy(Integer n8) {
        UGCVideoCategory uGCVideoCategory = new UGCVideoCategory(n8);
        return uGCVideoCategory;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoCategory;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoCategory)object;
        Integer n8 = this.id;
        object = ((UGCVideoCategory)object).id;
        boolean bl3 = Intrinsics.c(n8, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getId() {
        return this.id;
    }

    public int hashCode() {
        int n8;
        Integer n9 = this.id;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            n8 = ((Object)n9).hashCode();
        }
        return n8;
    }

    public final void setId(Integer n8) {
        this.id = n8;
    }

    public String toString() {
        Integer n8 = this.id;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoCategory(id=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

