/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoCreator
implements Serializable {
    private String avatar;
    private Boolean hasSubscribe;
    private String nickname;
    private String uid;

    public UGCVideoCreator() {
        this(null, null, null, null, 15, null);
    }

    public UGCVideoCreator(String string2, String string3, String string4, Boolean bl) {
        this.uid = string2;
        this.nickname = string3;
        this.avatar = string4;
        this.hasSubscribe = bl;
    }

    public /* synthetic */ UGCVideoCreator(String string2, String string3, String string4, Boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = null;
        }
        if ((n8 &= 8) != 0) {
            bl = Boolean.FALSE;
        }
        this(string2, string3, string4, bl);
    }

    public static /* synthetic */ UGCVideoCreator copy$default(UGCVideoCreator uGCVideoCreator, String string2, String string3, String string4, Boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = uGCVideoCreator.uid;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = uGCVideoCreator.nickname;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = uGCVideoCreator.avatar;
        }
        if ((n8 &= 8) != 0) {
            bl = uGCVideoCreator.hasSubscribe;
        }
        return uGCVideoCreator.copy(string2, string3, string4, bl);
    }

    public final String component1() {
        return this.uid;
    }

    public final String component2() {
        return this.nickname;
    }

    public final String component3() {
        return this.avatar;
    }

    public final Boolean component4() {
        return this.hasSubscribe;
    }

    public final UGCVideoCreator copy(String string2, String string3, String string4, Boolean bl) {
        UGCVideoCreator uGCVideoCreator = new UGCVideoCreator(string2, string3, string4, bl);
        return uGCVideoCreator;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoCreator;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoCreator)object;
        Object object2 = this.uid;
        String string2 = ((UGCVideoCreator)object).uid;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.nickname;
        string2 = ((UGCVideoCreator)object).nickname;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.avatar;
        string2 = ((UGCVideoCreator)object).avatar;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.hasSubscribe;
        object = ((UGCVideoCreator)object).hasSubscribe;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final Boolean getHasSubscribe() {
        return this.hasSubscribe;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.uid;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.nickname;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.avatar;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.hasSubscribe;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setAvatar(String string2) {
        this.avatar = string2;
    }

    public final void setHasSubscribe(Boolean bl) {
        this.hasSubscribe = bl;
    }

    public final void setNickname(String string2) {
        this.nickname = string2;
    }

    public final void setUid(String string2) {
        this.uid = string2;
    }

    public String toString() {
        String string2 = this.uid;
        String string3 = this.nickname;
        String string4 = this.avatar;
        Boolean bl = this.hasSubscribe;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoCreator(uid=");
        stringBuilder.append(string2);
        stringBuilder.append(", nickname=");
        stringBuilder.append(string3);
        stringBuilder.append(", avatar=");
        stringBuilder.append(string4);
        stringBuilder.append(", hasSubscribe=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

