/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.moviedetailapi.bean.PlayListIcon;
import com.transsion.moviedetailapi.bean.PlayListItem$a;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PlayListItem
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private boolean builtIn;
    private String category;
    private String deepLink;
    private String genreTopId;
    private PlayListIcon icon;
    private String id;
    private String label;
    private String ops;
    private String recType;
    private Boolean showRank;
    private List staffs;
    private String title;

    static {
        PlayListItem$a playListItem$a = new PlayListItem$a();
        CREATOR = playListItem$a;
    }

    public PlayListItem(String string2, String string3, String string4, String string5, PlayListIcon playListIcon, String string6, String string7, String string8, List list2, String string9, Boolean bl, boolean bl2) {
        this.id = string2;
        this.genreTopId = string3;
        this.category = string4;
        this.deepLink = string5;
        this.icon = playListIcon;
        this.label = string6;
        this.ops = string7;
        this.recType = string8;
        this.staffs = list2;
        this.title = string9;
        this.showRank = bl;
        this.builtIn = bl2;
    }

    public /* synthetic */ PlayListItem(String string2, String string3, String string4, String string5, PlayListIcon playListIcon, String string6, String string7, String string8, List list2, String string9, Boolean bl, boolean bl2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        boolean bl3;
        int n9 = n8;
        n9 = n8 & 0x800;
        if (n9 != 0) {
            n9 = 0;
            bl3 = false;
        } else {
            bl3 = bl2;
        }
        this(string2, string3, string4, string5, playListIcon, string6, string7, string8, list2, string9, bl, bl3);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ PlayListItem copy$default(PlayListItem playListItem, String string2, String string3, String string4, String string5, PlayListIcon playListIcon, String string6, String string7, String string8, List list2, String string9, Boolean bl, boolean bl2, int n8, Object object) {
        void var13_14;
        PlayListItem playListItem2 = playListItem;
        int bl3 = var13_14;
        int n9 = var13_14 & 1;
        String string10 = n9 != 0 ? playListItem.id : string2;
        int n10 = bl3 & 2;
        String string11 = n10 != 0 ? playListItem2.genreTopId : string3;
        int n11 = bl3 & 4;
        String string12 = n11 != 0 ? playListItem2.category : string4;
        int n12 = bl3 & 8;
        String string13 = n12 != 0 ? playListItem2.deepLink : string5;
        int n13 = bl3 & 0x10;
        PlayListIcon playListIcon2 = n13 != 0 ? playListItem2.icon : playListIcon;
        int n14 = bl3 & 0x20;
        String string14 = n14 != 0 ? playListItem2.label : string6;
        int n15 = bl3 & 0x40;
        String string15 = n15 != 0 ? playListItem2.ops : string7;
        int n16 = bl3 & 0x80;
        String string16 = n16 != 0 ? playListItem2.recType : string8;
        int n17 = bl3 & 0x100;
        List list3 = n17 != 0 ? playListItem2.staffs : list2;
        int n18 = bl3 & 0x200;
        String string17 = n18 != 0 ? playListItem2.title : string9;
        int n19 = bl3 & 0x400;
        Boolean bl4 = n19 != 0 ? playListItem2.showRank : bl;
        bl3 = (bl3 &= 0x800) ? (int)playListItem2.builtIn : (int)bl2;
        string2 = string10;
        string3 = string11;
        string4 = string12;
        string5 = string13;
        playListIcon = playListIcon2;
        string6 = string14;
        string7 = string15;
        string8 = string16;
        list2 = list3;
        string9 = string17;
        bl = bl4;
        int bl5 = bl3;
        return playListItem.copy(string10, string11, string12, string13, playListIcon2, string14, string15, string16, list3, string17, bl4, (boolean)bl3);
    }

    public final String component1() {
        return this.id;
    }

    public final String component10() {
        return this.title;
    }

    public final Boolean component11() {
        return this.showRank;
    }

    public final boolean component12() {
        return this.builtIn;
    }

    public final String component2() {
        return this.genreTopId;
    }

    public final String component3() {
        return this.category;
    }

    public final String component4() {
        return this.deepLink;
    }

    public final PlayListIcon component5() {
        return this.icon;
    }

    public final String component6() {
        return this.label;
    }

    public final String component7() {
        return this.ops;
    }

    public final String component8() {
        return this.recType;
    }

    public final List component9() {
        return this.staffs;
    }

    public final PlayListItem copy(String string2, String string3, String string4, String string5, PlayListIcon playListIcon, String string6, String string7, String string8, List list2, String string9, Boolean bl, boolean bl2) {
        PlayListItem playListItem = new PlayListItem(string2, string3, string4, string5, playListIcon, string6, string7, string8, list2, string9, bl, bl2);
        return playListItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PlayListItem;
        if (!bl2) {
            return false;
        }
        object = (PlayListItem)object;
        Object object2 = this.id;
        Object object3 = ((PlayListItem)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.genreTopId;
        object3 = ((PlayListItem)object).genreTopId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.category;
        object3 = ((PlayListItem)object).category;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.deepLink;
        object3 = ((PlayListItem)object).deepLink;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.icon;
        object3 = ((PlayListItem)object).icon;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.label;
        object3 = ((PlayListItem)object).label;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object3 = ((PlayListItem)object).ops;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.recType;
        object3 = ((PlayListItem)object).recType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.staffs;
        object3 = ((PlayListItem)object).staffs;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((PlayListItem)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.showRank;
        object3 = ((PlayListItem)object).showRank;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.builtIn;
        boolean bl3 = ((PlayListItem)object).builtIn;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getGenreTopId() {
        return this.genreTopId;
    }

    public final PlayListIcon getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getRecType() {
        return this.recType;
    }

    public final Boolean getShowRank() {
        return this.showRank;
    }

    public final List getStaffs() {
        return this.staffs;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.id;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.genreTopId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.category;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.deepLink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.icon;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((PlayListIcon)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.label;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ops;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.recType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.staffs;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.showRank;
        if (object != null) {
            n10 = object.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n10 = e.a(this.builtIn);
        return n9 + n10;
    }

    public final void setBuiltIn(boolean bl) {
        this.builtIn = bl;
    }

    public final void setCategory(String string2) {
        this.category = string2;
    }

    public final void setDeepLink(String string2) {
        this.deepLink = string2;
    }

    public final void setGenreTopId(String string2) {
        this.genreTopId = string2;
    }

    public final void setIcon(PlayListIcon playListIcon) {
        this.icon = playListIcon;
    }

    public final void setId(String string2) {
        this.id = string2;
    }

    public final void setLabel(String string2) {
        this.label = string2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setRecType(String string2) {
        this.recType = string2;
    }

    public final void setShowRank(Boolean bl) {
        this.showRank = bl;
    }

    public final void setStaffs(List list2) {
        this.staffs = list2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.genreTopId;
        String string4 = this.category;
        String string5 = this.deepLink;
        PlayListIcon playListIcon = this.icon;
        String string6 = this.label;
        String string7 = this.ops;
        String string8 = this.recType;
        List list2 = this.staffs;
        String string9 = this.title;
        Boolean bl = this.showRank;
        boolean bl2 = this.builtIn;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlayListItem(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", genreTopId=");
        stringBuilder.append(string3);
        stringBuilder.append(", category=");
        stringBuilder.append(string4);
        stringBuilder.append(", deepLink=");
        stringBuilder.append(string5);
        stringBuilder.append(", icon=");
        stringBuilder.append(playListIcon);
        stringBuilder.append(", label=");
        stringBuilder.append(string6);
        stringBuilder.append(", ops=");
        stringBuilder.append(string7);
        stringBuilder.append(", recType=");
        stringBuilder.append(string8);
        stringBuilder.append(", staffs=");
        stringBuilder.append(list2);
        stringBuilder.append(", title=");
        stringBuilder.append(string9);
        stringBuilder.append(", showRank=");
        stringBuilder.append(bl);
        stringBuilder.append(", builtIn=");
        stringBuilder.append(bl2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.id;
        parcel.writeString((String)object);
        object = this.genreTopId;
        parcel.writeString((String)object);
        object = this.category;
        parcel.writeString((String)object);
        object = this.deepLink;
        parcel.writeString((String)object);
        object = this.icon;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((PlayListIcon)object).writeToParcel(parcel, n8);
        }
        Object object2 = this.label;
        parcel.writeString((String)object2);
        object2 = this.ops;
        parcel.writeString((String)object2);
        object2 = this.recType;
        parcel.writeString((String)object2);
        object2 = this.staffs;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = object2.size();
            parcel.writeInt(n10);
            object2 = object2.iterator();
            while ((n10 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object = (Serializable)object2.next();
                parcel.writeSerializable((Serializable)object);
            }
        }
        object2 = this.title;
        parcel.writeString((String)object2);
        object2 = this.showRank;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object2).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        n8 = this.builtIn ? 1 : 0;
        parcel.writeInt(n8);
    }
}

