package com.transsion.usercenter.profile.bean;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/transsion/usercenter/profile/bean/SubscribeInfo;", "Ljava/io/Serializable;", "subscribeCount", "", "followerCount", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getSubscribeCount", "()Ljava/lang/Integer;", "setSubscribeCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getFollowerCount", "setFollowerCount", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/transsion/usercenter/profile/bean/SubscribeInfo;", "equals", "", "other", "", "hashCode", "toString", "", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SubscribeInfo implements Serializable {
    private Integer followerCount;
    private Integer subscribeCount;

    public SubscribeInfo() {
        this((Integer) null, (Integer) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SubscribeInfo copy$default(SubscribeInfo subscribeInfo, Integer num, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = subscribeInfo.subscribeCount;
        }
        if ((i11 & 2) != 0) {
            num2 = subscribeInfo.followerCount;
        }
        return subscribeInfo.copy(num, num2);
    }

    public final Integer component1() {
        return this.subscribeCount;
    }

    public final Integer component2() {
        return this.followerCount;
    }

    public final SubscribeInfo copy(Integer num, Integer num2) {
        return new SubscribeInfo(num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscribeInfo)) {
            return false;
        }
        SubscribeInfo subscribeInfo = (SubscribeInfo) obj;
        if (Intrinsics.c(this.subscribeCount, subscribeInfo.subscribeCount) && Intrinsics.c(this.followerCount, subscribeInfo.followerCount)) {
            return true;
        }
        return false;
    }

    public final Integer getFollowerCount() {
        return this.followerCount;
    }

    public final Integer getSubscribeCount() {
        return this.subscribeCount;
    }

    public int hashCode() {
        int i11;
        Integer num = this.subscribeCount;
        int i12 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i13 = i11 * 31;
        Integer num2 = this.followerCount;
        if (num2 != null) {
            i12 = num2.hashCode();
        }
        return i13 + i12;
    }

    public final void setFollowerCount(Integer num) {
        this.followerCount = num;
    }

    public final void setSubscribeCount(Integer num) {
        this.subscribeCount = num;
    }

    public String toString() {
        Integer num = this.subscribeCount;
        Integer num2 = this.followerCount;
        return "SubscribeInfo(subscribeCount=" + num + ", followerCount=" + num2 + ")";
    }

    public SubscribeInfo(Integer num, Integer num2) {
        this.subscribeCount = num;
        this.followerCount = num2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SubscribeInfo(Integer num, Integer num2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : num, (i11 & 2) != 0 ? 0 : num2);
    }
}
