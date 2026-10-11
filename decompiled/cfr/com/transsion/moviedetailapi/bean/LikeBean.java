/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class LikeBean
implements Serializable {
    private Boolean isAffected;
    private Integer likes;
    private String postId;

    public LikeBean(Boolean bl, Integer n8, String string2) {
        this.isAffected = bl;
        this.likes = n8;
        this.postId = string2;
    }

    public static /* synthetic */ LikeBean copy$default(LikeBean likeBean, Boolean bl, Integer n8, String string2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            bl = likeBean.isAffected;
        }
        if ((n10 = n9 & 2) != 0) {
            n8 = likeBean.likes;
        }
        if ((n9 &= 4) != 0) {
            string2 = likeBean.postId;
        }
        return likeBean.copy(bl, n8, string2);
    }

    public final Boolean component1() {
        return this.isAffected;
    }

    public final Integer component2() {
        return this.likes;
    }

    public final String component3() {
        return this.postId;
    }

    public final LikeBean copy(Boolean bl, Integer n8, String string2) {
        LikeBean likeBean = new LikeBean(bl, n8, string2);
        return likeBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LikeBean;
        if (!bl2) {
            return false;
        }
        object = (LikeBean)object;
        Object object2 = this.isAffected;
        Comparable<Boolean> comparable = ((LikeBean)object).isAffected;
        bl2 = Intrinsics.c(object2, comparable);
        if (!bl2) {
            return false;
        }
        object2 = this.likes;
        comparable = ((LikeBean)object).likes;
        bl2 = Intrinsics.c(object2, comparable);
        if (!bl2) {
            return false;
        }
        object2 = this.postId;
        object = ((LikeBean)object).postId;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getLikes() {
        return this.likes;
    }

    public final String getPostId() {
        return this.postId;
    }

    public int hashCode() {
        int n8;
        int n9;
        Boolean bl = this.isAffected;
        int n10 = 0;
        if (bl == null) {
            n9 = 0;
            bl = null;
        } else {
            n9 = ((Object)bl).hashCode();
        }
        n9 *= 31;
        Object object = this.likes;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.postId;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final Boolean isAffected() {
        return this.isAffected;
    }

    public final void setAffected(Boolean bl) {
        this.isAffected = bl;
    }

    public final void setLikes(Integer n8) {
        this.likes = n8;
    }

    public final void setPostId(String string2) {
        this.postId = string2;
    }

    public String toString() {
        Boolean bl = this.isAffected;
        Integer n8 = this.likes;
        String string2 = this.postId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LikeBean(isAffected=");
        stringBuilder.append(bl);
        stringBuilder.append(", likes=");
        stringBuilder.append(n8);
        stringBuilder.append(", postId=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

