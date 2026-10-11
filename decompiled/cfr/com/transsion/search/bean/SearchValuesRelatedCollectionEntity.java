/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.search.bean.VerticalRank;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class SearchValuesRelatedCollectionEntity
implements Serializable {
    private final Staff staff;
    private final String title;
    private final int type;
    private final VerticalRank verticalRank;

    public SearchValuesRelatedCollectionEntity(int n8, String string2, VerticalRank verticalRank, Staff staff) {
        Intrinsics.h(string2, "title");
        this.type = n8;
        this.title = string2;
        this.verticalRank = verticalRank;
        this.staff = staff;
    }

    public static /* synthetic */ SearchValuesRelatedCollectionEntity copy$default(SearchValuesRelatedCollectionEntity searchValuesRelatedCollectionEntity, int n8, String string2, VerticalRank verticalRank, Staff staff, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = searchValuesRelatedCollectionEntity.type;
        }
        if ((n10 = n9 & 2) != 0) {
            string2 = searchValuesRelatedCollectionEntity.title;
        }
        if ((n10 = n9 & 4) != 0) {
            verticalRank = searchValuesRelatedCollectionEntity.verticalRank;
        }
        if ((n9 &= 8) != 0) {
            staff = searchValuesRelatedCollectionEntity.staff;
        }
        return searchValuesRelatedCollectionEntity.copy(n8, string2, verticalRank, staff);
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

    public final SearchValuesRelatedCollectionEntity copy(int n8, String string2, VerticalRank verticalRank, Staff staff) {
        Intrinsics.h(string2, "title");
        SearchValuesRelatedCollectionEntity searchValuesRelatedCollectionEntity = new SearchValuesRelatedCollectionEntity(n8, string2, verticalRank, staff);
        return searchValuesRelatedCollectionEntity;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof SearchValuesRelatedCollectionEntity;
        if (n8 == 0) {
            return false;
        }
        object = (SearchValuesRelatedCollectionEntity)object;
        n8 = this.type;
        int n9 = ((SearchValuesRelatedCollectionEntity)object).type;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.title;
        Object object3 = ((SearchValuesRelatedCollectionEntity)object).title;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.verticalRank;
        object3 = ((SearchValuesRelatedCollectionEntity)object).verticalRank;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.staff;
        object = ((SearchValuesRelatedCollectionEntity)object).staff;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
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
        int n8 = this.type * 31;
        int n9 = this.title.hashCode();
        n8 = (n8 + n9) * 31;
        Serializable serializable = this.verticalRank;
        int n10 = 0;
        if (serializable == null) {
            n9 = 0;
            serializable = null;
        } else {
            n9 = ((VerticalRank)serializable).hashCode();
        }
        n8 = (n8 + n9) * 31;
        serializable = this.staff;
        if (serializable != null) {
            n10 = serializable.hashCode();
        }
        return n8 + n10;
    }

    public String toString() {
        int n8 = this.type;
        String string2 = this.title;
        VerticalRank verticalRank = this.verticalRank;
        Staff staff = this.staff;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SearchValuesRelatedCollectionEntity(type=");
        stringBuilder.append(n8);
        stringBuilder.append(", title=");
        stringBuilder.append(string2);
        stringBuilder.append(", verticalRank=");
        stringBuilder.append(verticalRank);
        stringBuilder.append(", staff=");
        stringBuilder.append(staff);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

