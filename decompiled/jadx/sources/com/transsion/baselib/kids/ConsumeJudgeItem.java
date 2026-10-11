package com.transsion.baselib.kids;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0004\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/transsion/baselib/kids/ConsumeJudgeItem;", "", "consumeType", "", "isConsume", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getConsumeType", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/transsion/baselib/kids/ConsumeJudgeItem;", "equals", "other", "hashCode", "", "toString", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ConsumeJudgeItem {
    @SerializedName("consumeType")
    private final String consumeType;
    @SerializedName("isConsume")
    private final Boolean isConsume;

    public ConsumeJudgeItem() {
        this((String) null, (Boolean) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ConsumeJudgeItem copy$default(ConsumeJudgeItem consumeJudgeItem, String str, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = consumeJudgeItem.consumeType;
        }
        if ((i11 & 2) != 0) {
            bool = consumeJudgeItem.isConsume;
        }
        return consumeJudgeItem.copy(str, bool);
    }

    public final String component1() {
        return this.consumeType;
    }

    public final Boolean component2() {
        return this.isConsume;
    }

    public final ConsumeJudgeItem copy(String str, Boolean bool) {
        return new ConsumeJudgeItem(str, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConsumeJudgeItem)) {
            return false;
        }
        ConsumeJudgeItem consumeJudgeItem = (ConsumeJudgeItem) obj;
        if (Intrinsics.c(this.consumeType, consumeJudgeItem.consumeType) && Intrinsics.c(this.isConsume, consumeJudgeItem.isConsume)) {
            return true;
        }
        return false;
    }

    public final String getConsumeType() {
        return this.consumeType;
    }

    public int hashCode() {
        int i11;
        String str = this.consumeType;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i13 = i11 * 31;
        Boolean bool = this.isConsume;
        if (bool != null) {
            i12 = bool.hashCode();
        }
        return i13 + i12;
    }

    public final Boolean isConsume() {
        return this.isConsume;
    }

    public String toString() {
        String str = this.consumeType;
        Boolean bool = this.isConsume;
        return "ConsumeJudgeItem(consumeType=" + str + ", isConsume=" + bool + ")";
    }

    public ConsumeJudgeItem(String str, Boolean bool) {
        this.consumeType = str;
        this.isConsume = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ConsumeJudgeItem(String str, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : bool);
    }
}
