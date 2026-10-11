/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList$a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ResourcesSeasonList
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final List seasons;
    private Integer subjectType;

    static {
        ResourcesSeasonList$a resourcesSeasonList$a = new ResourcesSeasonList$a();
        CREATOR = resourcesSeasonList$a;
    }

    public ResourcesSeasonList(Integer n8, List list2) {
        this.subjectType = n8;
        this.seasons = list2;
    }

    public /* synthetic */ ResourcesSeasonList(Integer n8, List list2, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = 1;
        if ((n9 &= n10) != 0) {
            n8 = n10;
        }
        this(n8, list2);
    }

    public static /* synthetic */ ResourcesSeasonList copy$default(ResourcesSeasonList resourcesSeasonList, Integer n8, List list2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = resourcesSeasonList.subjectType;
        }
        if ((n9 &= 2) != 0) {
            list2 = resourcesSeasonList.seasons;
        }
        return resourcesSeasonList.copy(n8, list2);
    }

    public final Integer component1() {
        return this.subjectType;
    }

    public final List component2() {
        return this.seasons;
    }

    public final ResourcesSeasonList copy(Integer n8, List list2) {
        ResourcesSeasonList resourcesSeasonList = new ResourcesSeasonList(n8, list2);
        return resourcesSeasonList;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ResourcesSeasonList;
        if (!bl2) {
            return false;
        }
        object = (ResourcesSeasonList)object;
        Object object2 = this.subjectType;
        Integer n8 = ((ResourcesSeasonList)object).subjectType;
        bl2 = Intrinsics.c(object2, n8);
        if (!bl2) {
            return false;
        }
        object2 = this.seasons;
        object = ((ResourcesSeasonList)object).seasons;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getSeasons() {
        return this.seasons;
    }

    public final Integer getSubjectType() {
        return this.subjectType;
    }

    public int hashCode() {
        int n8;
        Integer n9 = this.subjectType;
        int n10 = 0;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            n8 = ((Object)n9).hashCode();
        }
        n8 *= 31;
        List list2 = this.seasons;
        if (list2 != null) {
            n10 = ((Object)list2).hashCode();
        }
        return n8 + n10;
    }

    public final boolean isMovie() {
        int n8;
        int n9;
        int n10;
        Object object = this.seasons;
        int n11 = 0;
        if (object != null && (n10 = object.size()) == (n9 = 1) && (n10 = ((ResourcesSeason)(object = (ResourcesSeason)object.get(0))).getSe()) == 0 && (n8 = ((ResourcesSeason)object).getMaxEp()) == 0) {
            n11 = n9;
        }
        return n11 != 0;
    }

    public final boolean isNoSource() {
        boolean bl;
        Collection collection = this.seasons;
        if (collection != null && !(bl = collection.isEmpty())) {
            bl = false;
            collection = null;
        } else {
            bl = true;
        }
        return bl;
    }

    public final boolean isSeries() {
        int n8;
        Object object = this.subjectType;
        Object object2 = SubjectType.MOVIE;
        int n9 = ((SubjectType)((Object)object2)).getValue();
        boolean bl = true;
        boolean bl2 = false;
        if (object != null && (n8 = ((Integer)object).intValue()) == n9) {
            object = this.seasons;
            if (object != null) {
                object2 = object;
                object2 = (Collection)object;
                n9 = object2.isEmpty() ? 1 : 0;
                if (n9 != 0 || (n8 = ((ResourcesSeason)(object = (ResourcesSeason)object.get(0))).getMaxEp()) <= 0) {
                    bl = false;
                }
                bl2 = bl;
            }
            return bl2;
        }
        object = this.seasons;
        if (object != null) {
            object = ((Iterable)object).iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                object2 = (ResourcesSeason)object.next();
                int n10 = ((ResourcesSeason)object2).getSe();
                if (n10 <= 0 || (n9 = ((ResourcesSeason)object2).getMaxEp()) <= 0) continue;
                return bl;
            }
        }
        return false;
    }

    public final void setSubjectType(Integer n8) {
        this.subjectType = n8;
    }

    public String toString() {
        Integer n8 = this.subjectType;
        List list2 = this.seasons;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ResourcesSeasonList(subjectType=");
        stringBuilder.append(n8);
        stringBuilder.append(", seasons=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.subjectType;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = (Integer)((Object)iterator);
            parcel.writeInt(n10);
        }
        iterator = this.seasons;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                ResourcesSeason resourcesSeason = (ResourcesSeason)iterator.next();
                resourcesSeason.writeToParcel(parcel, n8);
            }
        }
    }
}

