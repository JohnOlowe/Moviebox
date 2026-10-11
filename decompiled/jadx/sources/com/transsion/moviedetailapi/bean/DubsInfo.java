package com.transsion.moviedetailapi.bean;

import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000f\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0012¨\u0006 "}, d2 = {"Lcom/transsion/moviedetailapi/bean/DubsInfo;", "Ljava/io/Serializable;", "subjectId", "", "lanName", "lanCode", "original", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getSubjectId", "()Ljava/lang/String;", "getLanName", "getLanCode", "getOriginal", "()Z", "isSelected", "setSelected", "(Z)V", "isSubtitle", "setSubtitle", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class DubsInfo implements Serializable {
    private transient boolean isSelected;
    private transient boolean isSubtitle;
    private final String lanCode;
    private final String lanName;
    private final boolean original;
    private final String subjectId;

    public DubsInfo() {
        this((String) null, (String) null, (String) null, false, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ DubsInfo copy$default(DubsInfo dubsInfo, String str, String str2, String str3, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = dubsInfo.subjectId;
        }
        if ((i11 & 2) != 0) {
            str2 = dubsInfo.lanName;
        }
        if ((i11 & 4) != 0) {
            str3 = dubsInfo.lanCode;
        }
        if ((i11 & 8) != 0) {
            z10 = dubsInfo.original;
        }
        return dubsInfo.copy(str, str2, str3, z10);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final String component2() {
        return this.lanName;
    }

    public final String component3() {
        return this.lanCode;
    }

    public final boolean component4() {
        return this.original;
    }

    public final DubsInfo copy(String str, String str2, String str3, boolean z10) {
        return new DubsInfo(str, str2, str3, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DubsInfo)) {
            return false;
        }
        DubsInfo dubsInfo = (DubsInfo) obj;
        if (Intrinsics.c(this.subjectId, dubsInfo.subjectId) && Intrinsics.c(this.lanName, dubsInfo.lanName) && Intrinsics.c(this.lanCode, dubsInfo.lanCode) && this.original == dubsInfo.original) {
            return true;
        }
        return false;
    }

    public final String getLanCode() {
        return this.lanCode;
    }

    public final String getLanName() {
        return this.lanName;
    }

    public final boolean getOriginal() {
        return this.original;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public int hashCode() {
        int i11;
        int i12;
        String str = this.subjectId;
        int i13 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i14 = i11 * 31;
        String str2 = this.lanName;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        String str3 = this.lanCode;
        if (str3 != null) {
            i13 = str3.hashCode();
        }
        return ((i15 + i13) * 31) + e.a(this.original);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final boolean isSubtitle() {
        return this.isSubtitle;
    }

    public final void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public final void setSubtitle(boolean z10) {
        this.isSubtitle = z10;
    }

    public String toString() {
        String str = this.subjectId;
        String str2 = this.lanName;
        String str3 = this.lanCode;
        boolean z10 = this.original;
        return "DubsInfo(subjectId=" + str + ", lanName=" + str2 + ", lanCode=" + str3 + ", original=" + z10 + ")";
    }

    public DubsInfo(String str, String str2, String str3, boolean z10) {
        this.subjectId = str;
        this.lanName = str2;
        this.lanCode = str3;
        this.original = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DubsInfo(String str, String str2, String str3, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? false : z10);
    }
}
