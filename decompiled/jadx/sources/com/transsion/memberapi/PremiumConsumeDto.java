package com.transsion.memberapi;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/transsion/memberapi/PremiumConsumeDto;", "", "success", "", "remaining", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRemaining", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/transsion/memberapi/PremiumConsumeDto;", "equals", "other", "hashCode", "toString", "", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PremiumConsumeDto {
    private final Integer remaining;
    private final Boolean success;

    public PremiumConsumeDto() {
        this((Boolean) null, (Integer) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ PremiumConsumeDto copy$default(PremiumConsumeDto premiumConsumeDto, Boolean bool, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = premiumConsumeDto.success;
        }
        if ((i11 & 2) != 0) {
            num = premiumConsumeDto.remaining;
        }
        return premiumConsumeDto.copy(bool, num);
    }

    public final Boolean component1() {
        return this.success;
    }

    public final Integer component2() {
        return this.remaining;
    }

    public final PremiumConsumeDto copy(Boolean bool, Integer num) {
        return new PremiumConsumeDto(bool, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PremiumConsumeDto)) {
            return false;
        }
        PremiumConsumeDto premiumConsumeDto = (PremiumConsumeDto) obj;
        if (Intrinsics.c(this.success, premiumConsumeDto.success) && Intrinsics.c(this.remaining, premiumConsumeDto.remaining)) {
            return true;
        }
        return false;
    }

    public final Integer getRemaining() {
        return this.remaining;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int i11;
        Boolean bool = this.success;
        int i12 = 0;
        if (bool == null) {
            i11 = 0;
        } else {
            i11 = bool.hashCode();
        }
        int i13 = i11 * 31;
        Integer num = this.remaining;
        if (num != null) {
            i12 = num.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        Boolean bool = this.success;
        Integer num = this.remaining;
        return "PremiumConsumeDto(success=" + bool + ", remaining=" + num + ")";
    }

    public PremiumConsumeDto(Boolean bool, Integer num) {
        this.success = bool;
        this.remaining = num;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PremiumConsumeDto(Boolean bool, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? null : num);
    }
}
