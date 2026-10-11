/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.tv.bean.ImageInfo;
import com.transsion.home.tv.bean.StreamItem;
import com.transsion.home.tv.bean.TvChannelItem$a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TvChannelItem
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String channelId;
    private String countryCode;
    private String countryFlag;
    private ImageInfo countryFlagImage;
    private String countryName;
    private String createTimeUnix;
    private transient boolean isSelected;
    private List languageCodes;
    private String nanoId;
    private Integer sort;
    private Integer status;
    private List streams;
    private String title;
    private String updateTimeUnix;

    static {
        TvChannelItem$a tvChannelItem$a = new TvChannelItem$a();
        CREATOR = tvChannelItem$a;
        $stable = 8;
    }

    public TvChannelItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    public TvChannelItem(String string2, Integer n8, String string3, String string4, String string5, ImageInfo imageInfo, List list2, Integer n9, String string6, String string7, String string8, String string9, List list3) {
        this.channelId = string2;
        this.status = n8;
        this.title = string3;
        this.countryCode = string4;
        this.countryFlag = string5;
        this.countryFlagImage = imageInfo;
        this.languageCodes = list2;
        this.sort = n9;
        this.nanoId = string6;
        this.createTimeUnix = string7;
        this.updateTimeUnix = string8;
        this.countryName = string9;
        this.streams = list3;
    }

    public /* synthetic */ TvChannelItem(String object, Integer object2, String object3, String string2, String string3, ImageInfo object4, List object5, Integer object6, String object7, String string4, String string5, String string6, List object8, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string7;
        String string8;
        String string9;
        String string10;
        Integer n9;
        List list2;
        ImageInfo imageInfo;
        String string11;
        String string12;
        String string13;
        Integer n10;
        String string14;
        int n11 = n8;
        int n12 = n8 & 1;
        List list3 = null;
        if (n12 != 0) {
            n12 = 0;
            string14 = null;
        } else {
            string14 = object;
        }
        int n13 = n11 & 2;
        if (n13 != 0) {
            n13 = 0;
            n10 = null;
        } else {
            n10 = object2;
        }
        int n14 = n11 & 4;
        if (n14 != 0) {
            n14 = 0;
            string13 = null;
        } else {
            string13 = object3;
        }
        int n15 = n11 & 8;
        if (n15 != 0) {
            n15 = 0;
            string12 = null;
        } else {
            string12 = string2;
        }
        int n16 = n11 & 0x10;
        if (n16 != 0) {
            n16 = 0;
            string11 = null;
        } else {
            string11 = string3;
        }
        int n17 = n11 & 0x20;
        if (n17 != 0) {
            n17 = 0;
            imageInfo = null;
        } else {
            imageInfo = object4;
        }
        int n18 = n11 & 0x40;
        if (n18 != 0) {
            n18 = 0;
            list2 = null;
        } else {
            list2 = object5;
        }
        int n19 = n11 & 0x80;
        if (n19 != 0) {
            n19 = 0;
            n9 = null;
        } else {
            n9 = object6;
        }
        int n20 = n11 & 0x100;
        if (n20 != 0) {
            n20 = 0;
            string10 = null;
        } else {
            string10 = object7;
        }
        int n21 = n11 & 0x200;
        if (n21 != 0) {
            n21 = 0;
            string9 = null;
        } else {
            string9 = string4;
        }
        int n22 = n11 & 0x400;
        if (n22 != 0) {
            n22 = 0;
            string8 = null;
        } else {
            string8 = string5;
        }
        int n23 = n11 & 0x800;
        if (n23 != 0) {
            n23 = 0;
            string7 = null;
        } else {
            string7 = string6;
        }
        if ((n11 &= 0x1000) == 0) {
            list3 = object8;
        }
        object = this;
        object2 = string14;
        object3 = n10;
        string2 = string13;
        string3 = string12;
        object4 = string11;
        object5 = imageInfo;
        object6 = list2;
        object7 = n9;
        string4 = string10;
        string5 = string9;
        string6 = string8;
        object8 = string7;
        this(string14, n10, string13, string12, string11, imageInfo, list2, n9, string10, string9, string8, string7, list3);
    }

    public static /* synthetic */ TvChannelItem copy$default(TvChannelItem tvChannelItem, String string2, Integer n8, String string3, String string4, String string5, ImageInfo imageInfo, List list2, Integer n9, String string6, String string7, String string8, String string9, List list3, int n10, Object object) {
        TvChannelItem tvChannelItem2 = tvChannelItem;
        int n11 = n10;
        int n12 = n10 & 1;
        String string10 = n12 != 0 ? tvChannelItem.channelId : string2;
        int n13 = n11 & 2;
        Integer n14 = n13 != 0 ? tvChannelItem2.status : n8;
        int n15 = n11 & 4;
        String string11 = n15 != 0 ? tvChannelItem2.title : string3;
        int n16 = n11 & 8;
        String string12 = n16 != 0 ? tvChannelItem2.countryCode : string4;
        int n17 = n11 & 0x10;
        String string13 = n17 != 0 ? tvChannelItem2.countryFlag : string5;
        int n18 = n11 & 0x20;
        ImageInfo imageInfo2 = n18 != 0 ? tvChannelItem2.countryFlagImage : imageInfo;
        int n19 = n11 & 0x40;
        List list4 = n19 != 0 ? tvChannelItem2.languageCodes : list2;
        int n20 = n11 & 0x80;
        Integer n21 = n20 != 0 ? tvChannelItem2.sort : n9;
        int n22 = n11 & 0x100;
        String string14 = n22 != 0 ? tvChannelItem2.nanoId : string6;
        int n23 = n11 & 0x200;
        String string15 = n23 != 0 ? tvChannelItem2.createTimeUnix : string7;
        int n24 = n11 & 0x400;
        String string16 = n24 != 0 ? tvChannelItem2.updateTimeUnix : string8;
        int n25 = n11 & 0x800;
        String string17 = n25 != 0 ? tvChannelItem2.countryName : string9;
        List list5 = (n11 &= 0x1000) != 0 ? tvChannelItem2.streams : list3;
        string2 = string10;
        n8 = n14;
        string3 = string11;
        string4 = string12;
        string5 = string13;
        imageInfo = imageInfo2;
        list2 = list4;
        n9 = n21;
        string6 = string14;
        string7 = string15;
        string8 = string16;
        string9 = string17;
        list3 = list5;
        return tvChannelItem.copy(string10, n14, string11, string12, string13, imageInfo2, list4, n21, string14, string15, string16, string17, list5);
    }

    public static /* synthetic */ void isSelected$annotations() {
    }

    public final String component1() {
        return this.channelId;
    }

    public final String component10() {
        return this.createTimeUnix;
    }

    public final String component11() {
        return this.updateTimeUnix;
    }

    public final String component12() {
        return this.countryName;
    }

    public final List component13() {
        return this.streams;
    }

    public final Integer component2() {
        return this.status;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.countryCode;
    }

    public final String component5() {
        return this.countryFlag;
    }

    public final ImageInfo component6() {
        return this.countryFlagImage;
    }

    public final List component7() {
        return this.languageCodes;
    }

    public final Integer component8() {
        return this.sort;
    }

    public final String component9() {
        return this.nanoId;
    }

    public final TvChannelItem copy(String string2, Integer n8, String string3, String string4, String string5, ImageInfo imageInfo, List list2, Integer n9, String string6, String string7, String string8, String string9, List list3) {
        TvChannelItem tvChannelItem = new TvChannelItem(string2, n8, string3, string4, string5, imageInfo, list2, n9, string6, string7, string8, string9, list3);
        return tvChannelItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TvChannelItem;
        if (!bl2) {
            return false;
        }
        object = (TvChannelItem)object;
        Object object2 = this.channelId;
        Object object3 = ((TvChannelItem)object).channelId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.status;
        object3 = ((TvChannelItem)object).status;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((TvChannelItem)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.countryCode;
        object3 = ((TvChannelItem)object).countryCode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.countryFlag;
        object3 = ((TvChannelItem)object).countryFlag;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.countryFlagImage;
        object3 = ((TvChannelItem)object).countryFlagImage;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.languageCodes;
        object3 = ((TvChannelItem)object).languageCodes;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.sort;
        object3 = ((TvChannelItem)object).sort;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.nanoId;
        object3 = ((TvChannelItem)object).nanoId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.createTimeUnix;
        object3 = ((TvChannelItem)object).createTimeUnix;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.updateTimeUnix;
        object3 = ((TvChannelItem)object).updateTimeUnix;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.countryName;
        object3 = ((TvChannelItem)object).countryName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.streams;
        object = ((TvChannelItem)object).streams;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCountryFlag() {
        return this.countryFlag;
    }

    public final ImageInfo getCountryFlagImage() {
        return this.countryFlagImage;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final String getCreateTimeUnix() {
        return this.createTimeUnix;
    }

    public final List getLanguageCodes() {
        return this.languageCodes;
    }

    public final String getNanoId() {
        return this.nanoId;
    }

    public final Integer getSort() {
        return this.sort;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final List getStreams() {
        return this.streams;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUpdateTimeUnix() {
        return this.updateTimeUnix;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.channelId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.status;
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
        object = this.countryCode;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.countryFlag;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.countryFlagImage;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((ImageInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.languageCodes;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.sort;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.nanoId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.createTimeUnix;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.updateTimeUnix;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.countryName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.streams;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setChannelId(String string2) {
        this.channelId = string2;
    }

    public final void setCountryCode(String string2) {
        this.countryCode = string2;
    }

    public final void setCountryFlag(String string2) {
        this.countryFlag = string2;
    }

    public final void setCountryFlagImage(ImageInfo imageInfo) {
        this.countryFlagImage = imageInfo;
    }

    public final void setCountryName(String string2) {
        this.countryName = string2;
    }

    public final void setCreateTimeUnix(String string2) {
        this.createTimeUnix = string2;
    }

    public final void setLanguageCodes(List list2) {
        this.languageCodes = list2;
    }

    public final void setNanoId(String string2) {
        this.nanoId = string2;
    }

    public final void setSelected(boolean bl) {
        this.isSelected = bl;
    }

    public final void setSort(Integer n8) {
        this.sort = n8;
    }

    public final void setStatus(Integer n8) {
        this.status = n8;
    }

    public final void setStreams(List list2) {
        this.streams = list2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setUpdateTimeUnix(String string2) {
        this.updateTimeUnix = string2;
    }

    public String toString() {
        String string2 = this.channelId;
        Integer n8 = this.status;
        String string3 = this.title;
        String string4 = this.countryCode;
        String string5 = this.countryFlag;
        ImageInfo imageInfo = this.countryFlagImage;
        List list2 = this.languageCodes;
        Integer n9 = this.sort;
        String string6 = this.nanoId;
        String string7 = this.createTimeUnix;
        String string8 = this.updateTimeUnix;
        String string9 = this.countryName;
        List list3 = this.streams;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TvChannelItem(channelId=");
        stringBuilder.append(string2);
        stringBuilder.append(", status=");
        stringBuilder.append(n8);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", countryCode=");
        stringBuilder.append(string4);
        stringBuilder.append(", countryFlag=");
        stringBuilder.append(string5);
        stringBuilder.append(", countryFlagImage=");
        stringBuilder.append(imageInfo);
        stringBuilder.append(", languageCodes=");
        stringBuilder.append(list2);
        stringBuilder.append(", sort=");
        stringBuilder.append(n9);
        stringBuilder.append(", nanoId=");
        stringBuilder.append(string6);
        stringBuilder.append(", createTimeUnix=");
        stringBuilder.append(string7);
        stringBuilder.append(", updateTimeUnix=");
        stringBuilder.append(string8);
        stringBuilder.append(", countryName=");
        stringBuilder.append(string9);
        stringBuilder.append(", streams=");
        stringBuilder.append(list3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        int n9;
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.channelId;
        parcel.writeString((String)((Object)iterator));
        iterator = this.status;
        int n10 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n9 = (Integer)((Object)iterator);
            parcel.writeInt(n9);
        }
        iterator = this.title;
        parcel.writeString((String)((Object)iterator));
        iterator = this.countryCode;
        parcel.writeString((String)((Object)iterator));
        iterator = this.countryFlag;
        parcel.writeString((String)((Object)iterator));
        iterator = this.countryFlagImage;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            ((ImageInfo)((Object)iterator)).writeToParcel(parcel, n8);
        }
        iterator = this.languageCodes;
        parcel.writeStringList((List<String>)((Object)iterator));
        iterator = this.sort;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n9 = (Integer)((Object)iterator);
            parcel.writeInt(n9);
        }
        iterator = this.nanoId;
        parcel.writeString((String)((Object)iterator));
        iterator = this.createTimeUnix;
        parcel.writeString((String)((Object)iterator));
        iterator = this.updateTimeUnix;
        parcel.writeString((String)((Object)iterator));
        iterator = this.countryName;
        parcel.writeString((String)((Object)iterator));
        iterator = this.streams;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n10 = iterator.size();
            parcel.writeInt(n10);
            iterator = iterator.iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                StreamItem streamItem = (StreamItem)iterator.next();
                streamItem.writeToParcel(parcel, n8);
            }
        }
    }
}

