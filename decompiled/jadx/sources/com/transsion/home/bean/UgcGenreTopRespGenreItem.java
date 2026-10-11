package com.transsion.home.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/transsion/home/bean/UgcGenreTopRespGenreItem;", "", "ugcContent", "Lcom/transsion/ugcvideodetail/api/bean/UGCContent;", "number", "", "stationSource", "", "<init>", "(Lcom/transsion/ugcvideodetail/api/bean/UGCContent;Ljava/lang/Integer;Ljava/lang/String;)V", "getUgcContent", "()Lcom/transsion/ugcvideodetail/api/bean/UGCContent;", "getNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStationSource", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Lcom/transsion/ugcvideodetail/api/bean/UGCContent;Ljava/lang/Integer;Ljava/lang/String;)Lcom/transsion/home/bean/UgcGenreTopRespGenreItem;", "equals", "", "other", "hashCode", "toString", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UgcGenreTopRespGenreItem {
    public static final int $stable = 8;
    @SerializedName("number")
    private final Integer number;
    @SerializedName("stationSource")
    private final String stationSource;
    @SerializedName("info")
    private final UGCContent ugcContent;

    public UgcGenreTopRespGenreItem() {
        this((UGCContent) null, (Integer) null, (String) null, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UgcGenreTopRespGenreItem copy$default(UgcGenreTopRespGenreItem ugcGenreTopRespGenreItem, UGCContent uGCContent, Integer num, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            uGCContent = ugcGenreTopRespGenreItem.ugcContent;
        }
        if ((i11 & 2) != 0) {
            num = ugcGenreTopRespGenreItem.number;
        }
        if ((i11 & 4) != 0) {
            str = ugcGenreTopRespGenreItem.stationSource;
        }
        return ugcGenreTopRespGenreItem.copy(uGCContent, num, str);
    }

    public final UGCContent component1() {
        return this.ugcContent;
    }

    public final Integer component2() {
        return this.number;
    }

    public final String component3() {
        return this.stationSource;
    }

    public final UgcGenreTopRespGenreItem copy(UGCContent uGCContent, Integer num, String str) {
        return new UgcGenreTopRespGenreItem(uGCContent, num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UgcGenreTopRespGenreItem)) {
            return false;
        }
        UgcGenreTopRespGenreItem ugcGenreTopRespGenreItem = (UgcGenreTopRespGenreItem) obj;
        if (Intrinsics.c(this.ugcContent, ugcGenreTopRespGenreItem.ugcContent) && Intrinsics.c(this.number, ugcGenreTopRespGenreItem.number) && Intrinsics.c(this.stationSource, ugcGenreTopRespGenreItem.stationSource)) {
            return true;
        }
        return false;
    }

    public final Integer getNumber() {
        return this.number;
    }

    public final String getStationSource() {
        return this.stationSource;
    }

    public final UGCContent getUgcContent() {
        return this.ugcContent;
    }

    public int hashCode() {
        int i11;
        int i12;
        UGCContent uGCContent = this.ugcContent;
        int i13 = 0;
        if (uGCContent == null) {
            i11 = 0;
        } else {
            i11 = uGCContent.hashCode();
        }
        int i14 = i11 * 31;
        Integer num = this.number;
        if (num == null) {
            i12 = 0;
        } else {
            i12 = num.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        String str = this.stationSource;
        if (str != null) {
            i13 = str.hashCode();
        }
        return i15 + i13;
    }

    public String toString() {
        UGCContent uGCContent = this.ugcContent;
        Integer num = this.number;
        String str = this.stationSource;
        return "UgcGenreTopRespGenreItem(ugcContent=" + uGCContent + ", number=" + num + ", stationSource=" + str + ")";
    }

    public UgcGenreTopRespGenreItem(UGCContent uGCContent, Integer num, String str) {
        this.ugcContent = uGCContent;
        this.number = num;
        this.stationSource = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UgcGenreTopRespGenreItem(UGCContent uGCContent, Integer num, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : uGCContent, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : str);
    }
}
