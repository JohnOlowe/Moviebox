/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.tv.bean.StreamItem$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class StreamItem
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String channelId;
    private String createTimeUnix;
    private String name;
    private Integer sort;
    private Integer status;
    private String streamId;
    private Integer streamType;
    private String updateTimeUnix;
    private String url;
    private String urlType;

    static {
        StreamItem$a streamItem$a = new StreamItem$a();
        CREATOR = streamItem$a;
        $stable = 8;
    }

    public StreamItem() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public StreamItem(String string2, String string3, Integer n8, String string4, String string5, String string6, Integer n9, Integer n10, String string7, String string8) {
        this.streamId = string2;
        this.channelId = string3;
        this.status = n8;
        this.name = string4;
        this.url = string5;
        this.urlType = string6;
        this.streamType = n9;
        this.sort = n10;
        this.createTimeUnix = string7;
        this.updateTimeUnix = string8;
    }

    public /* synthetic */ StreamItem(String object, String string2, Integer object2, String object3, String string3, String string4, Integer object4, Integer n8, String object5, String string5, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        String string6;
        Integer n10;
        Integer n11;
        String string7;
        String string8;
        String string9;
        Integer n12;
        String string10;
        String string11;
        int n13 = n9;
        int n14 = n9 & 1;
        String string12 = null;
        if (n14 != 0) {
            n14 = 0;
            string11 = null;
        } else {
            string11 = object;
        }
        int n15 = n13 & 2;
        if (n15 != 0) {
            n15 = 0;
            string10 = null;
        } else {
            string10 = string2;
        }
        int n16 = n13 & 4;
        if (n16 != 0) {
            n16 = 0;
            n12 = null;
        } else {
            n12 = object2;
        }
        int n17 = n13 & 8;
        if (n17 != 0) {
            n17 = 0;
            string9 = null;
        } else {
            string9 = object3;
        }
        int n18 = n13 & 0x10;
        if (n18 != 0) {
            n18 = 0;
            string8 = null;
        } else {
            string8 = string3;
        }
        int n19 = n13 & 0x20;
        if (n19 != 0) {
            n19 = 0;
            string7 = null;
        } else {
            string7 = string4;
        }
        int n20 = n13 & 0x40;
        if (n20 != 0) {
            n20 = 0;
            n11 = null;
        } else {
            n11 = object4;
        }
        int n21 = n13 & 0x80;
        if (n21 != 0) {
            n21 = 0;
            n10 = null;
        } else {
            n10 = n8;
        }
        int n22 = n13 & 0x100;
        if (n22 != 0) {
            n22 = 0;
            string6 = null;
        } else {
            string6 = object5;
        }
        if ((n13 &= 0x200) == 0) {
            string12 = string5;
        }
        object = this;
        string2 = string11;
        object2 = string10;
        object3 = n12;
        string3 = string9;
        string4 = string8;
        object4 = string7;
        n8 = n11;
        object5 = n10;
        string5 = string6;
        this(string11, string10, n12, string9, string8, string7, n11, n10, string6, string12);
    }

    public static /* synthetic */ StreamItem copy$default(StreamItem streamItem, String string2, String string3, Integer n8, String string4, String string5, String string6, Integer n9, Integer n10, String string7, String string8, int n11, Object object) {
        StreamItem streamItem2 = streamItem;
        int n12 = n11;
        int n13 = n11 & 1;
        String string9 = n13 != 0 ? streamItem.streamId : string2;
        int n14 = n12 & 2;
        String string10 = n14 != 0 ? streamItem2.channelId : string3;
        int n15 = n12 & 4;
        Integer n16 = n15 != 0 ? streamItem2.status : n8;
        int n17 = n12 & 8;
        String string11 = n17 != 0 ? streamItem2.name : string4;
        int n18 = n12 & 0x10;
        String string12 = n18 != 0 ? streamItem2.url : string5;
        int n19 = n12 & 0x20;
        String string13 = n19 != 0 ? streamItem2.urlType : string6;
        int n20 = n12 & 0x40;
        Integer n21 = n20 != 0 ? streamItem2.streamType : n9;
        int n22 = n12 & 0x80;
        Integer n23 = n22 != 0 ? streamItem2.sort : n10;
        int n24 = n12 & 0x100;
        String string14 = n24 != 0 ? streamItem2.createTimeUnix : string7;
        String string15 = (n12 &= 0x200) != 0 ? streamItem2.updateTimeUnix : string8;
        string2 = string9;
        string3 = string10;
        n8 = n16;
        string4 = string11;
        string5 = string12;
        string6 = string13;
        n9 = n21;
        n10 = n23;
        string7 = string14;
        string8 = string15;
        return streamItem.copy(string9, string10, n16, string11, string12, string13, n21, n23, string14, string15);
    }

    public final String component1() {
        return this.streamId;
    }

    public final String component10() {
        return this.updateTimeUnix;
    }

    public final String component2() {
        return this.channelId;
    }

    public final Integer component3() {
        return this.status;
    }

    public final String component4() {
        return this.name;
    }

    public final String component5() {
        return this.url;
    }

    public final String component6() {
        return this.urlType;
    }

    public final Integer component7() {
        return this.streamType;
    }

    public final Integer component8() {
        return this.sort;
    }

    public final String component9() {
        return this.createTimeUnix;
    }

    public final StreamItem copy(String string2, String string3, Integer n8, String string4, String string5, String string6, Integer n9, Integer n10, String string7, String string8) {
        StreamItem streamItem = new StreamItem(string2, string3, n8, string4, string5, string6, n9, n10, string7, string8);
        return streamItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof StreamItem;
        if (!bl2) {
            return false;
        }
        object = (StreamItem)object;
        Object object2 = this.streamId;
        Object object3 = ((StreamItem)object).streamId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.channelId;
        object3 = ((StreamItem)object).channelId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.status;
        object3 = ((StreamItem)object).status;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((StreamItem)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object3 = ((StreamItem)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.urlType;
        object3 = ((StreamItem)object).urlType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.streamType;
        object3 = ((StreamItem)object).streamType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.sort;
        object3 = ((StreamItem)object).sort;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.createTimeUnix;
        object3 = ((StreamItem)object).createTimeUnix;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.updateTimeUnix;
        object = ((StreamItem)object).updateTimeUnix;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getCreateTimeUnix() {
        return this.createTimeUnix;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getSort() {
        return this.sort;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getStreamId() {
        return this.streamId;
    }

    public final Integer getStreamType() {
        return this.streamType;
    }

    public final String getUpdateTimeUnix() {
        return this.updateTimeUnix;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrlType() {
        return this.urlType;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.streamId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.channelId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.status;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.name;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.url;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.urlType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.streamType;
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
        object = this.createTimeUnix;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.updateTimeUnix;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setChannelId(String string2) {
        this.channelId = string2;
    }

    public final void setCreateTimeUnix(String string2) {
        this.createTimeUnix = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setSort(Integer n8) {
        this.sort = n8;
    }

    public final void setStatus(Integer n8) {
        this.status = n8;
    }

    public final void setStreamId(String string2) {
        this.streamId = string2;
    }

    public final void setStreamType(Integer n8) {
        this.streamType = n8;
    }

    public final void setUpdateTimeUnix(String string2) {
        this.updateTimeUnix = string2;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public final void setUrlType(String string2) {
        this.urlType = string2;
    }

    public String toString() {
        String string2 = this.streamId;
        String string3 = this.channelId;
        Integer n8 = this.status;
        String string4 = this.name;
        String string5 = this.url;
        String string6 = this.urlType;
        Integer n9 = this.streamType;
        Integer n10 = this.sort;
        String string7 = this.createTimeUnix;
        String string8 = this.updateTimeUnix;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("StreamItem(streamId=");
        stringBuilder.append(string2);
        stringBuilder.append(", channelId=");
        stringBuilder.append(string3);
        stringBuilder.append(", status=");
        stringBuilder.append(n8);
        stringBuilder.append(", name=");
        stringBuilder.append(string4);
        stringBuilder.append(", url=");
        stringBuilder.append(string5);
        stringBuilder.append(", urlType=");
        stringBuilder.append(string6);
        stringBuilder.append(", streamType=");
        stringBuilder.append(n9);
        stringBuilder.append(", sort=");
        stringBuilder.append(n10);
        stringBuilder.append(", createTimeUnix=");
        stringBuilder.append(string7);
        stringBuilder.append(", updateTimeUnix=");
        stringBuilder.append(string8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.streamId;
        parcel.writeString((String)object);
        object = this.channelId;
        parcel.writeString((String)object);
        object = this.status;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.name;
        parcel.writeString((String)object);
        object = this.url;
        parcel.writeString((String)object);
        object = this.urlType;
        parcel.writeString((String)object);
        object = this.streamType;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.sort;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.createTimeUnix;
        parcel.writeString((String)object);
        object = this.updateTimeUnix;
        parcel.writeString((String)object);
    }
}

