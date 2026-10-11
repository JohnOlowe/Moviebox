/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.io.Serializable;

public final class ProfileNewMessage
implements Serializable {
    private final int commentCnt;
    private final int interactiveCnt;
    private final int likeCnt;
    private final int systemCnt;

    public ProfileNewMessage(int n8, int n9, int n10, int n11) {
        this.interactiveCnt = n8;
        this.systemCnt = n9;
        this.likeCnt = n10;
        this.commentCnt = n11;
    }

    public static /* synthetic */ ProfileNewMessage copy$default(ProfileNewMessage profileNewMessage, int n8, int n9, int n10, int n11, int n12, Object object) {
        int n13 = n12 & 1;
        if (n13 != 0) {
            n8 = profileNewMessage.interactiveCnt;
        }
        if ((n13 = n12 & 2) != 0) {
            n9 = profileNewMessage.systemCnt;
        }
        if ((n13 = n12 & 4) != 0) {
            n10 = profileNewMessage.likeCnt;
        }
        if ((n12 &= 8) != 0) {
            n11 = profileNewMessage.commentCnt;
        }
        return profileNewMessage.copy(n8, n9, n10, n11);
    }

    public final int component1() {
        return this.interactiveCnt;
    }

    public final int component2() {
        return this.systemCnt;
    }

    public final int component3() {
        return this.likeCnt;
    }

    public final int component4() {
        return this.commentCnt;
    }

    public final ProfileNewMessage copy(int n8, int n9, int n10, int n11) {
        ProfileNewMessage profileNewMessage = new ProfileNewMessage(n8, n9, n10, n11);
        return profileNewMessage;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ProfileNewMessage;
        if (n8 == 0) {
            return false;
        }
        object = (ProfileNewMessage)object;
        n8 = this.interactiveCnt;
        int n9 = ((ProfileNewMessage)object).interactiveCnt;
        if (n8 != n9) {
            return false;
        }
        n8 = this.systemCnt;
        n9 = ((ProfileNewMessage)object).systemCnt;
        if (n8 != n9) {
            return false;
        }
        n8 = this.likeCnt;
        n9 = ((ProfileNewMessage)object).likeCnt;
        if (n8 != n9) {
            return false;
        }
        n8 = this.commentCnt;
        int n10 = ((ProfileNewMessage)object).commentCnt;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getCommentCnt() {
        return this.commentCnt;
    }

    public final int getInteractiveCnt() {
        return this.interactiveCnt;
    }

    public final int getLikeCnt() {
        return this.likeCnt;
    }

    public final int getSystemCnt() {
        return this.systemCnt;
    }

    public int hashCode() {
        int n8 = this.interactiveCnt * 31;
        int n9 = this.systemCnt;
        n8 = (n8 + n9) * 31;
        n9 = this.likeCnt;
        n8 = (n8 + n9) * 31;
        n9 = this.commentCnt;
        return n8 + n9;
    }

    public String toString() {
        int n8 = this.interactiveCnt;
        int n9 = this.systemCnt;
        int n10 = this.likeCnt;
        int n11 = this.commentCnt;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ProfileNewMessage(interactiveCnt=");
        stringBuilder.append(n8);
        stringBuilder.append(", systemCnt=");
        stringBuilder.append(n9);
        stringBuilder.append(", likeCnt=");
        stringBuilder.append(n10);
        stringBuilder.append(", commentCnt=");
        stringBuilder.append(n11);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

