package com.transsion.usercenter.profile.bean;

import java.io.Serializable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/transsion/usercenter/profile/bean/ProfileNewMessage;", "Ljava/io/Serializable;", "interactiveCnt", "", "systemCnt", "likeCnt", "commentCnt", "<init>", "(IIII)V", "getInteractiveCnt", "()I", "getSystemCnt", "getLikeCnt", "getCommentCnt", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ProfileNewMessage implements Serializable {
    private final int commentCnt;
    private final int interactiveCnt;
    private final int likeCnt;
    private final int systemCnt;

    public ProfileNewMessage(int i11, int i12, int i13, int i14) {
        this.interactiveCnt = i11;
        this.systemCnt = i12;
        this.likeCnt = i13;
        this.commentCnt = i14;
    }

    public static /* synthetic */ ProfileNewMessage copy$default(ProfileNewMessage profileNewMessage, int i11, int i12, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i11 = profileNewMessage.interactiveCnt;
        }
        if ((i15 & 2) != 0) {
            i12 = profileNewMessage.systemCnt;
        }
        if ((i15 & 4) != 0) {
            i13 = profileNewMessage.likeCnt;
        }
        if ((i15 & 8) != 0) {
            i14 = profileNewMessage.commentCnt;
        }
        return profileNewMessage.copy(i11, i12, i13, i14);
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

    public final ProfileNewMessage copy(int i11, int i12, int i13, int i14) {
        return new ProfileNewMessage(i11, i12, i13, i14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNewMessage)) {
            return false;
        }
        ProfileNewMessage profileNewMessage = (ProfileNewMessage) obj;
        if (this.interactiveCnt == profileNewMessage.interactiveCnt && this.systemCnt == profileNewMessage.systemCnt && this.likeCnt == profileNewMessage.likeCnt && this.commentCnt == profileNewMessage.commentCnt) {
            return true;
        }
        return false;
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
        return (((((this.interactiveCnt * 31) + this.systemCnt) * 31) + this.likeCnt) * 31) + this.commentCnt;
    }

    public String toString() {
        int i11 = this.interactiveCnt;
        int i12 = this.systemCnt;
        int i13 = this.likeCnt;
        int i14 = this.commentCnt;
        return "ProfileNewMessage(interactiveCnt=" + i11 + ", systemCnt=" + i12 + ", likeCnt=" + i13 + ", commentCnt=" + i14 + ")";
    }
}
