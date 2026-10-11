/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class CommentLikeBody
implements Serializable {
    private String commentId;
    private Integer reqType;

    public CommentLikeBody(String string2, Integer n8) {
        this.commentId = string2;
        this.reqType = n8;
    }

    public static /* synthetic */ CommentLikeBody copy$default(CommentLikeBody commentLikeBody, String string2, Integer n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = commentLikeBody.commentId;
        }
        if ((n9 &= 2) != 0) {
            n8 = commentLikeBody.reqType;
        }
        return commentLikeBody.copy(string2, n8);
    }

    public final String component1() {
        return this.commentId;
    }

    public final Integer component2() {
        return this.reqType;
    }

    public final CommentLikeBody copy(String string2, Integer n8) {
        CommentLikeBody commentLikeBody = new CommentLikeBody(string2, n8);
        return commentLikeBody;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CommentLikeBody;
        if (!bl2) {
            return false;
        }
        object = (CommentLikeBody)object;
        Object object2 = this.commentId;
        String string2 = ((CommentLikeBody)object).commentId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.reqType;
        object = ((CommentLikeBody)object).reqType;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final Integer getReqType() {
        return this.reqType;
    }

    public int hashCode() {
        int n8;
        String string2 = this.commentId;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        Integer n10 = this.reqType;
        if (n10 != null) {
            n9 = ((Object)n10).hashCode();
        }
        return n8 + n9;
    }

    public final void setCommentId(String string2) {
        this.commentId = string2;
    }

    public final void setReqType(Integer n8) {
        this.reqType = n8;
    }

    public String toString() {
        String string2 = this.commentId;
        Integer n8 = this.reqType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CommentLikeBody(commentId=");
        stringBuilder.append(string2);
        stringBuilder.append(", reqType=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

