package com.transsion.memberapi;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/transsion/memberapi/MemberRemindData;", "Ljava/io/Serializable;", "type", "", "remindValue", "", "remindUnit", "maxDaily", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "getType", "()Ljava/lang/String;", "getRemindValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRemindUnit", "getMaxDaily", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)Lcom/transsion/memberapi/MemberRemindData;", "equals", "", "other", "", "hashCode", "toString", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MemberRemindData implements Serializable {
    private final Integer maxDaily;
    private final String remindUnit;
    private final Integer remindValue;
    @SerializedName("type")
    private final String type;

    public MemberRemindData() {
        this((String) null, (Integer) null, (String) null, (Integer) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MemberRemindData copy$default(MemberRemindData memberRemindData, String str, Integer num, String str2, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = memberRemindData.type;
        }
        if ((i11 & 2) != 0) {
            num = memberRemindData.remindValue;
        }
        if ((i11 & 4) != 0) {
            str2 = memberRemindData.remindUnit;
        }
        if ((i11 & 8) != 0) {
            num2 = memberRemindData.maxDaily;
        }
        return memberRemindData.copy(str, num, str2, num2);
    }

    public final String component1() {
        return this.type;
    }

    public final Integer component2() {
        return this.remindValue;
    }

    public final String component3() {
        return this.remindUnit;
    }

    public final Integer component4() {
        return this.maxDaily;
    }

    public final MemberRemindData copy(String str, Integer num, String str2, Integer num2) {
        return new MemberRemindData(str, num, str2, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberRemindData)) {
            return false;
        }
        MemberRemindData memberRemindData = (MemberRemindData) obj;
        if (Intrinsics.c(this.type, memberRemindData.type) && Intrinsics.c(this.remindValue, memberRemindData.remindValue) && Intrinsics.c(this.remindUnit, memberRemindData.remindUnit) && Intrinsics.c(this.maxDaily, memberRemindData.maxDaily)) {
            return true;
        }
        return false;
    }

    public final Integer getMaxDaily() {
        return this.maxDaily;
    }

    public final String getRemindUnit() {
        return this.remindUnit;
    }

    public final Integer getRemindValue() {
        return this.remindValue;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        String str = this.type;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = i11 * 31;
        Integer num = this.remindValue;
        if (num == null) {
            i12 = 0;
        } else {
            i12 = num.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        String str2 = this.remindUnit;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        Integer num2 = this.maxDaily;
        if (num2 != null) {
            i14 = num2.hashCode();
        }
        return i17 + i14;
    }

    public String toString() {
        String str = this.type;
        Integer num = this.remindValue;
        String str2 = this.remindUnit;
        Integer num2 = this.maxDaily;
        return "MemberRemindData(type=" + str + ", remindValue=" + num + ", remindUnit=" + str2 + ", maxDaily=" + num2 + ")";
    }

    public MemberRemindData(String str, Integer num, String str2, Integer num2) {
        this.type = str;
        this.remindValue = num;
        this.remindUnit = str2;
        this.maxDaily = num2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MemberRemindData(String str, Integer num, String str2, Integer num2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : num2);
    }
}
