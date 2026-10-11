/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetailapi.bean.ResolutionItem;
import com.transsion.moviedetailapi.bean.ResourcesSeason$a;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ResourcesSeason
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String allEp;
    private transient boolean isSelected;
    private final int maxEp;
    private final List resolutions;
    private final int se;
    private final VipInfo vipInfo;

    static {
        ResourcesSeason$a resourcesSeason$a = new ResourcesSeason$a();
        CREATOR = resourcesSeason$a;
    }

    public ResourcesSeason(int n8, int n9, String string2, List list2, boolean bl, VipInfo vipInfo) {
        this.se = n8;
        this.maxEp = n9;
        this.allEp = string2;
        this.resolutions = list2;
        this.isSelected = bl;
        this.vipInfo = vipInfo;
    }

    public /* synthetic */ ResourcesSeason(int n8, int n9, String string2, List list2, boolean bl, VipInfo vipInfo, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11;
        int n12 = n10 & 8;
        if (n12 != 0) {
            n11 = 0;
            list2 = null;
        }
        List list3 = list2;
        n11 = n10 & 0x10;
        if (n11 != 0) {
            bl = false;
        }
        this(n8, n9, string2, list3, bl, vipInfo);
    }

    public static /* synthetic */ ResourcesSeason copy$default(ResourcesSeason resourcesSeason, int n8, int n9, String string2, List list2, boolean bl, VipInfo object, int n10, Object object2) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = resourcesSeason.se;
        }
        if ((n11 = n10 & 2) != 0) {
            n9 = resourcesSeason.maxEp;
        }
        n11 = n9;
        n9 = n10 & 4;
        if (n9 != 0) {
            string2 = resourcesSeason.allEp;
        }
        String string3 = string2;
        n9 = n10 & 8;
        if (n9 != 0) {
            list2 = resourcesSeason.resolutions;
        }
        List list3 = list2;
        n9 = n10 & 0x10;
        if (n9 != 0) {
            bl = resourcesSeason.isSelected;
        }
        boolean bl2 = bl;
        n9 = n10 & 0x20;
        if (n9 != 0) {
            object = resourcesSeason.vipInfo;
        }
        VipInfo vipInfo = object;
        object = list3;
        n10 = bl2 ? 1 : 0;
        return resourcesSeason.copy(n8, n11, string3, list3, bl2, vipInfo);
    }

    public final int component1() {
        return this.se;
    }

    public final int component2() {
        return this.maxEp;
    }

    public final String component3() {
        return this.allEp;
    }

    public final List component4() {
        return this.resolutions;
    }

    public final boolean component5() {
        return this.isSelected;
    }

    public final VipInfo component6() {
        return this.vipInfo;
    }

    public final ResourcesSeason copy(int n8, int n9, String string2, List list2, boolean bl, VipInfo vipInfo) {
        ResourcesSeason resourcesSeason = new ResourcesSeason(n8, n9, string2, list2, bl, vipInfo);
        return resourcesSeason;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ResourcesSeason;
        if (n8 == 0) {
            return false;
        }
        object = (ResourcesSeason)object;
        n8 = this.se;
        int n9 = ((ResourcesSeason)object).se;
        if (n8 != n9) {
            return false;
        }
        n8 = this.maxEp;
        n9 = ((ResourcesSeason)object).maxEp;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.allEp;
        Object object3 = ((ResourcesSeason)object).allEp;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.resolutions;
        object3 = ((ResourcesSeason)object).resolutions;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.isSelected ? 1 : 0;
        n9 = ((ResourcesSeason)object).isSelected ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        object2 = this.vipInfo;
        object = ((ResourcesSeason)object).vipInfo;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getAllEp() {
        return this.allEp;
    }

    public final int getMaxEp() {
        return this.maxEp;
    }

    public final List getResolutions() {
        return this.resolutions;
    }

    public final int getSe() {
        return this.se;
    }

    public final VipInfo getVipInfo() {
        return this.vipInfo;
    }

    public int hashCode() {
        int n8 = this.se * 31;
        int n9 = this.maxEp;
        n8 = (n8 + n9) * 31;
        Object object = this.allEp;
        int n10 = 0;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.resolutions;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.isSelected);
        n8 = (n8 + n9) * 31;
        object = this.vipInfo;
        if (object != null) {
            n10 = ((VipInfo)object).hashCode();
        }
        return n8 + n10;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean bl) {
        this.isSelected = bl;
    }

    public String toString() {
        int n8 = this.se;
        int n9 = this.maxEp;
        String string2 = this.allEp;
        List list2 = this.resolutions;
        boolean bl = this.isSelected;
        VipInfo vipInfo = this.vipInfo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ResourcesSeason(se=");
        stringBuilder.append(n8);
        stringBuilder.append(", maxEp=");
        stringBuilder.append(n9);
        stringBuilder.append(", allEp=");
        stringBuilder.append(string2);
        stringBuilder.append(", resolutions=");
        stringBuilder.append(list2);
        stringBuilder.append(", isSelected=");
        stringBuilder.append(bl);
        stringBuilder.append(", vipInfo=");
        stringBuilder.append(vipInfo);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        int n9 = this.se;
        parcel.writeInt(n9);
        n9 = this.maxEp;
        parcel.writeInt(n9);
        Object object = this.allEp;
        parcel.writeString((String)object);
        object = this.resolutions;
        if (object == null) {
            n9 = 0;
            object = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n10 = object.size();
            parcel.writeInt(n10);
            object = object.iterator();
            while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                ResolutionItem resolutionItem = (ResolutionItem)object.next();
                resolutionItem.writeToParcel(parcel, n8);
            }
        }
        n9 = this.isSelected ? 1 : 0;
        parcel.writeInt(n9);
        object = this.vipInfo;
        parcel.writeParcelable((Parcelable)object, n8);
    }
}

