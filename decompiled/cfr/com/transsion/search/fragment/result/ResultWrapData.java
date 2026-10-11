/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.bean.VerticalRank;
import com.transsion.search.fragment.result.ResultType;
import com.transsion.search.fragment.result.ResultWrapData$a;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ResultWrapData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final Group groups;
    private final String moreTabId;
    private final Staff staff;
    private final Subject subject;
    private final String title;
    private final ResultType type;
    private final VerticalRank verticalRank;

    static {
        ResultWrapData$a resultWrapData$a = new ResultWrapData$a();
        CREATOR = resultWrapData$a;
    }

    public ResultWrapData(ResultType resultType, Subject subject, Staff staff, Group group, VerticalRank verticalRank, String string2, String string3) {
        Intrinsics.h((Object)resultType, "type");
        this.type = resultType;
        this.subject = subject;
        this.staff = staff;
        this.groups = group;
        this.verticalRank = verticalRank;
        this.title = string2;
        this.moreTabId = string3;
    }

    public /* synthetic */ ResultWrapData(ResultType resultType, Subject object, Staff object2, Group serializable, VerticalRank serializable2, String object3, String object4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string2;
        VerticalRank verticalRank;
        Group group;
        Staff staff;
        Subject subject;
        int n9 = n8 & 2;
        String string3 = null;
        if (n9 != 0) {
            n9 = 0;
            subject = null;
        } else {
            subject = object;
        }
        int n10 = n8 & 4;
        if (n10 != 0) {
            n10 = 0;
            staff = null;
        } else {
            staff = object2;
        }
        int n11 = n8 & 8;
        if (n11 != 0) {
            n11 = 0;
            group = null;
        } else {
            group = serializable;
        }
        int n12 = n8 & 0x10;
        if (n12 != 0) {
            n12 = 0;
            verticalRank = null;
        } else {
            verticalRank = serializable2;
        }
        int n13 = n8 & 0x20;
        if (n13 != 0) {
            n13 = 0;
            string2 = null;
        } else {
            string2 = object3;
        }
        int n14 = n8 & 0x40;
        if (n14 == 0) {
            string3 = object4;
        }
        object = this;
        object2 = resultType;
        serializable = subject;
        serializable2 = staff;
        object3 = group;
        object4 = verticalRank;
        this(resultType, subject, staff, group, verticalRank, string2, string3);
    }

    public static /* synthetic */ ResultWrapData copy$default(ResultWrapData resultWrapData, ResultType resultType, Subject object, Staff object2, Group object3, VerticalRank serializable, String object4, String object5, int n8, Object object6) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            resultType = resultWrapData.type;
        }
        if ((n9 = n8 & 2) != 0) {
            object = resultWrapData.subject;
        }
        object6 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = resultWrapData.staff;
        }
        Staff staff = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = resultWrapData.groups;
        }
        Group group = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            serializable = resultWrapData.verticalRank;
        }
        VerticalRank verticalRank = serializable;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object4 = resultWrapData.title;
        }
        String string2 = object4;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            object5 = resultWrapData.moreTabId;
        }
        String string3 = object5;
        object = resultWrapData;
        object2 = resultType;
        object3 = object6;
        serializable = staff;
        object4 = group;
        object5 = verticalRank;
        object6 = string3;
        return resultWrapData.copy(resultType, (Subject)object3, staff, group, verticalRank, string2, string3);
    }

    public final ResultType component1() {
        return this.type;
    }

    public final Subject component2() {
        return this.subject;
    }

    public final Staff component3() {
        return this.staff;
    }

    public final Group component4() {
        return this.groups;
    }

    public final VerticalRank component5() {
        return this.verticalRank;
    }

    public final String component6() {
        return this.title;
    }

    public final String component7() {
        return this.moreTabId;
    }

    public final ResultWrapData copy(ResultType resultType, Subject subject, Staff staff, Group group, VerticalRank verticalRank, String string2, String string3) {
        Intrinsics.h((Object)resultType, "type");
        ResultWrapData resultWrapData = new ResultWrapData(resultType, subject, staff, group, verticalRank, string2, string3);
        return resultWrapData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ResultWrapData;
        if (!bl2) {
            return false;
        }
        object = (ResultWrapData)object;
        Object object2 = this.type;
        Object object3 = ((ResultWrapData)object).type;
        if (object2 != object3) {
            return false;
        }
        object2 = this.subject;
        object3 = ((ResultWrapData)object).subject;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.staff;
        object3 = ((ResultWrapData)object).staff;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.groups;
        object3 = ((ResultWrapData)object).groups;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.verticalRank;
        object3 = ((ResultWrapData)object).verticalRank;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((ResultWrapData)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.moreTabId;
        object = ((ResultWrapData)object).moreTabId;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Group getGroups() {
        return this.groups;
    }

    public final String getMoreTabId() {
        return this.moreTabId;
    }

    public final Staff getStaff() {
        return this.staff;
    }

    public final Subject getSubject() {
        return this.subject;
    }

    public final String getTitle() {
        return this.title;
    }

    public final ResultType getType() {
        return this.type;
    }

    public final VerticalRank getVerticalRank() {
        return this.verticalRank;
    }

    public int hashCode() {
        int n8;
        ResultType resultType = this.type;
        int n9 = ((Object)((Object)resultType)).hashCode() * 31;
        Object object = this.subject;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.staff;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.groups;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Group)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.verticalRank;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((VerticalRank)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.moreTabId;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        ResultType resultType = this.type;
        Subject subject = this.subject;
        Staff staff = this.staff;
        Group group = this.groups;
        VerticalRank verticalRank = this.verticalRank;
        String string2 = this.title;
        String string3 = this.moreTabId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ResultWrapData(type=");
        stringBuilder.append((Object)resultType);
        stringBuilder.append(", subject=");
        stringBuilder.append(subject);
        stringBuilder.append(", staff=");
        stringBuilder.append(staff);
        stringBuilder.append(", groups=");
        stringBuilder.append(group);
        stringBuilder.append(", verticalRank=");
        stringBuilder.append(verticalRank);
        stringBuilder.append(", title=");
        stringBuilder.append(string2);
        stringBuilder.append(", moreTabId=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        String string2;
        Intrinsics.h(parcel, "dest");
        Object object = this.type.name();
        parcel.writeString((String)object);
        object = this.subject;
        parcel.writeSerializable((Serializable)object);
        object = this.staff;
        parcel.writeSerializable((Serializable)object);
        object = this.groups;
        parcel.writeSerializable((Serializable)object);
        object = this.verticalRank;
        if (object == null) {
            n8 = 0;
            string2 = null;
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            ((VerticalRank)object).writeToParcel(parcel, n8);
        }
        string2 = this.title;
        parcel.writeString(string2);
        string2 = this.moreTabId;
        parcel.writeString(string2);
    }
}

