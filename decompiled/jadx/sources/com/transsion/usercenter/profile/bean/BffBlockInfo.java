package com.transsion.usercenter.profile.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/transsion/usercenter/profile/bean/BffBlockInfo;", "", "block", "", "blocked", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getBlock", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBlocked", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/transsion/usercenter/profile/bean/BffBlockInfo;", "equals", "other", "hashCode", "", "toString", "", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class BffBlockInfo {
    @SerializedName("block")
    private final Boolean block;
    @SerializedName("blocked")
    private final Boolean blocked;

    public BffBlockInfo(Boolean bool, Boolean bool2) {
        this.block = bool;
        this.blocked = bool2;
    }

    public static /* synthetic */ BffBlockInfo copy$default(BffBlockInfo bffBlockInfo, Boolean bool, Boolean bool2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = bffBlockInfo.block;
        }
        if ((i11 & 2) != 0) {
            bool2 = bffBlockInfo.blocked;
        }
        return bffBlockInfo.copy(bool, bool2);
    }

    public final Boolean component1() {
        return this.block;
    }

    public final Boolean component2() {
        return this.blocked;
    }

    public final BffBlockInfo copy(Boolean bool, Boolean bool2) {
        return new BffBlockInfo(bool, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BffBlockInfo)) {
            return false;
        }
        BffBlockInfo bffBlockInfo = (BffBlockInfo) obj;
        if (Intrinsics.c(this.block, bffBlockInfo.block) && Intrinsics.c(this.blocked, bffBlockInfo.blocked)) {
            return true;
        }
        return false;
    }

    public final Boolean getBlock() {
        return this.block;
    }

    public final Boolean getBlocked() {
        return this.blocked;
    }

    public int hashCode() {
        int i11;
        Boolean bool = this.block;
        int i12 = 0;
        if (bool == null) {
            i11 = 0;
        } else {
            i11 = bool.hashCode();
        }
        int i13 = i11 * 31;
        Boolean bool2 = this.blocked;
        if (bool2 != null) {
            i12 = bool2.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        Boolean bool = this.block;
        Boolean bool2 = this.blocked;
        return "BffBlockInfo(block=" + bool + ", blocked=" + bool2 + ")";
    }
}
