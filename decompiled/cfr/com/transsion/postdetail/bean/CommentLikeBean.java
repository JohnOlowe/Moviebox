/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class CommentLikeBean
implements Serializable {
    private Boolean isAffected;
    private Integer likes;

    public CommentLikeBean(Boolean bl, Integer n8) {
        this.isAffected = bl;
        this.likes = n8;
    }

    public static /* synthetic */ CommentLikeBean copy$default(CommentLikeBean commentLikeBean, Boolean bl, Integer n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            bl = commentLikeBean.isAffected;
        }
        if ((n9 &= 2) != 0) {
            n8 = commentLikeBean.likes;
        }
        return commentLikeBean.copy(bl, n8);
    }

    public final Boolean component1() {
        return this.isAffected;
    }

    public final Integer component2() {
        return this.likes;
    }

    public final CommentLikeBean copy(Boolean bl, Integer n8) {
        CommentLikeBean commentLikeBean = new CommentLikeBean(bl, n8);
        return commentLikeBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CommentLikeBean;
        if (!bl2) {
            return false;
        }
        object = (CommentLikeBean)object;
        Comparable<Boolean> comparable = this.isAffected;
        Boolean bl3 = ((CommentLikeBean)object).isAffected;
        bl2 = Intrinsics.c(comparable, bl3);
        if (!bl2) {
            return false;
        }
        comparable = this.likes;
        object = ((CommentLikeBean)object).likes;
        boolean bl4 = Intrinsics.c(comparable, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final Integer getLikes() {
        return this.likes;
    }

    public int hashCode() {
        int n8;
        Boolean bl = this.isAffected;
        int n9 = 0;
        if (bl == null) {
            n8 = 0;
            bl = null;
        } else {
            n8 = ((Object)bl).hashCode();
        }
        n8 *= 31;
        Integer n10 = this.likes;
        if (n10 != null) {
            n9 = ((Object)n10).hashCode();
        }
        return n8 + n9;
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

    public String toString() {
        Boolean bl = this.isAffected;
        Integer n8 = this.likes;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CommentLikeBean(isAffected=");
        stringBuilder.append(bl);
        stringBuilder.append(", likes=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

