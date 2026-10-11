package com.transsion.usercenter.profile.bean;

import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/transsion/usercenter/profile/bean/ToggleSubscriptionResult;", "", "isSubscribed", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ToggleSubscriptionResult {
    @SerializedName("isSubscribed")
    private final boolean isSubscribed;

    public ToggleSubscriptionResult() {
        this(false, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ToggleSubscriptionResult copy$default(ToggleSubscriptionResult toggleSubscriptionResult, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = toggleSubscriptionResult.isSubscribed;
        }
        return toggleSubscriptionResult.copy(z10);
    }

    public final boolean component1() {
        return this.isSubscribed;
    }

    public final ToggleSubscriptionResult copy(boolean z10) {
        return new ToggleSubscriptionResult(z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ToggleSubscriptionResult) && this.isSubscribed == ((ToggleSubscriptionResult) obj).isSubscribed) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return e.a(this.isSubscribed);
    }

    public final boolean isSubscribed() {
        return this.isSubscribed;
    }

    public String toString() {
        boolean z10 = this.isSubscribed;
        return "ToggleSubscriptionResult(isSubscribed=" + z10 + ")";
    }

    public ToggleSubscriptionResult(boolean z10) {
        this.isSubscribed = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ToggleSubscriptionResult(boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10);
    }
}
