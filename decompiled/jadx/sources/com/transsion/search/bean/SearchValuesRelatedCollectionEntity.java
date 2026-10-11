package com.transsion.search.bean;

import androidx.annotation.Keep;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.moviedetailapi.bean.Staff;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/transsion/search/bean/SearchValuesRelatedCollectionEntity;", "Ljava/io/Serializable;", "type", "", "title", "", "verticalRank", "Lcom/transsion/search/bean/VerticalRank;", "staff", "Lcom/transsion/moviedetailapi/bean/Staff;", "<init>", "(ILjava/lang/String;Lcom/transsion/search/bean/VerticalRank;Lcom/transsion/moviedetailapi/bean/Staff;)V", "getType", "()I", "getTitle", "()Ljava/lang/String;", "getVerticalRank", "()Lcom/transsion/search/bean/VerticalRank;", "getStaff", "()Lcom/transsion/moviedetailapi/bean/Staff;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SearchValuesRelatedCollectionEntity implements Serializable {
    private final Staff staff;
    private final String title;
    private final int type;
    private final VerticalRank verticalRank;

    public SearchValuesRelatedCollectionEntity(int i11, String str, VerticalRank verticalRank2, Staff staff2) {
        Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
        this.type = i11;
        this.title = str;
        this.verticalRank = verticalRank2;
        this.staff = staff2;
    }

    public static /* synthetic */ SearchValuesRelatedCollectionEntity copy$default(SearchValuesRelatedCollectionEntity searchValuesRelatedCollectionEntity, int i11, String str, VerticalRank verticalRank2, Staff staff2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = searchValuesRelatedCollectionEntity.type;
        }
        if ((i12 & 2) != 0) {
            str = searchValuesRelatedCollectionEntity.title;
        }
        if ((i12 & 4) != 0) {
            verticalRank2 = searchValuesRelatedCollectionEntity.verticalRank;
        }
        if ((i12 & 8) != 0) {
            staff2 = searchValuesRelatedCollectionEntity.staff;
        }
        return searchValuesRelatedCollectionEntity.copy(i11, str, verticalRank2, staff2);
    }

    public final int component1() {
        return this.type;
    }

    public final String component2() {
        return this.title;
    }

    public final VerticalRank component3() {
        return this.verticalRank;
    }

    public final Staff component4() {
        return this.staff;
    }

    public final SearchValuesRelatedCollectionEntity copy(int i11, String str, VerticalRank verticalRank2, Staff staff2) {
        Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
        return new SearchValuesRelatedCollectionEntity(i11, str, verticalRank2, staff2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchValuesRelatedCollectionEntity)) {
            return false;
        }
        SearchValuesRelatedCollectionEntity searchValuesRelatedCollectionEntity = (SearchValuesRelatedCollectionEntity) obj;
        if (this.type == searchValuesRelatedCollectionEntity.type && Intrinsics.c(this.title, searchValuesRelatedCollectionEntity.title) && Intrinsics.c(this.verticalRank, searchValuesRelatedCollectionEntity.verticalRank) && Intrinsics.c(this.staff, searchValuesRelatedCollectionEntity.staff)) {
            return true;
        }
        return false;
    }

    public final Staff getStaff() {
        return this.staff;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public final VerticalRank getVerticalRank() {
        return this.verticalRank;
    }

    public int hashCode() {
        int i11;
        int hashCode = ((this.type * 31) + this.title.hashCode()) * 31;
        VerticalRank verticalRank2 = this.verticalRank;
        int i12 = 0;
        if (verticalRank2 == null) {
            i11 = 0;
        } else {
            i11 = verticalRank2.hashCode();
        }
        int i13 = (hashCode + i11) * 31;
        Staff staff2 = this.staff;
        if (staff2 != null) {
            i12 = staff2.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        int i11 = this.type;
        String str = this.title;
        VerticalRank verticalRank2 = this.verticalRank;
        Staff staff2 = this.staff;
        return "SearchValuesRelatedCollectionEntity(type=" + i11 + ", title=" + str + ", verticalRank=" + verticalRank2 + ", staff=" + staff2 + ")";
    }
}
