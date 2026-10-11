/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoDetailParams
implements Serializable {
    private String category;
    private String collectionId;
    private String ops;
    private String subjectId;
    private String ugcVideoId;

    public UGCVideoDetailParams() {
        this(null, null, null, null, null, 31, null);
    }

    public UGCVideoDetailParams(String string2, String string3, String string4, String string5, String string6) {
        this.ops = string2;
        this.ugcVideoId = string3;
        this.collectionId = string4;
        this.subjectId = string5;
        this.category = string6;
    }

    public /* synthetic */ UGCVideoDetailParams(String object, String object2, String string2, String string3, String string4, int n8, DefaultConstructorMarker object3) {
        String string5;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object3 = null;
        } else {
            object3 = object;
        }
        int n10 = n8 & 2;
        Object object4 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        String string6 = n10 != 0 ? null : string2;
        n10 = n8 & 8;
        String string7 = n10 != 0 ? null : string3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            n8 = 0;
            string5 = null;
        } else {
            string5 = string4;
        }
        object = this;
        object2 = object3;
        string2 = object4;
        string3 = string6;
        string4 = string7;
        this((String)object3, (String)object4, string6, string7, string5);
    }

    public static /* synthetic */ UGCVideoDetailParams copy$default(UGCVideoDetailParams uGCVideoDetailParams, String string2, String object, String string3, String object2, String string4, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = uGCVideoDetailParams.ops;
        }
        if ((n9 = n8 & 2) != 0) {
            object = uGCVideoDetailParams.ugcVideoId;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = uGCVideoDetailParams.collectionId;
        }
        String string5 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = uGCVideoDetailParams.subjectId;
        }
        String string6 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = uGCVideoDetailParams.category;
        }
        String string7 = string4;
        object = uGCVideoDetailParams;
        string3 = string2;
        object2 = object3;
        string4 = string5;
        object3 = string7;
        return uGCVideoDetailParams.copy(string2, (String)object2, string5, string6, string7);
    }

    public final String component1() {
        return this.ops;
    }

    public final String component2() {
        return this.ugcVideoId;
    }

    public final String component3() {
        return this.collectionId;
    }

    public final String component4() {
        return this.subjectId;
    }

    public final String component5() {
        return this.category;
    }

    public final UGCVideoDetailParams copy(String string2, String string3, String string4, String string5, String string6) {
        UGCVideoDetailParams uGCVideoDetailParams = new UGCVideoDetailParams(string2, string3, string4, string5, string6);
        return uGCVideoDetailParams;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoDetailParams;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoDetailParams)object;
        String string2 = this.ops;
        String string3 = ((UGCVideoDetailParams)object).ops;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.ugcVideoId;
        string3 = ((UGCVideoDetailParams)object).ugcVideoId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.collectionId;
        string3 = ((UGCVideoDetailParams)object).collectionId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.subjectId;
        string3 = ((UGCVideoDetailParams)object).subjectId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.category;
        object = ((UGCVideoDetailParams)object).category;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getCollectionId() {
        return this.collectionId;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.ops;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.ugcVideoId;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.collectionId;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.subjectId;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.category;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setCategory(String string2) {
        this.category = string2;
    }

    public final void setCollectionId(String string2) {
        this.collectionId = string2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setUgcVideoId(String string2) {
        this.ugcVideoId = string2;
    }

    public String toString() {
        String string2 = this.ops;
        String string3 = this.ugcVideoId;
        String string4 = this.collectionId;
        String string5 = this.subjectId;
        String string6 = this.category;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoDetailParams(ops=");
        stringBuilder.append(string2);
        stringBuilder.append(", ugcVideoId=");
        stringBuilder.append(string3);
        stringBuilder.append(", collectionId=");
        stringBuilder.append(string4);
        stringBuilder.append(", subjectId=");
        stringBuilder.append(string5);
        stringBuilder.append(", category=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

