/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.monopoly.model.MbAdVideo$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MbAdVideo
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final Integer bitrate;
    private final String bucket;
    private final Integer definition;
    private final Long duration;
    private final Integer fps;
    private final Integer height;
    private final String id;
    private String path;
    private final Integer size;
    private final Integer type;
    private final String url;
    private final Integer width;

    static {
        MbAdVideo$a mbAdVideo$a = new MbAdVideo$a();
        CREATOR = mbAdVideo$a;
    }

    public MbAdVideo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public MbAdVideo(String string2, Integer n8, Integer n9, String string3, Long l8, Integer n10, Integer n11, Integer n12, Integer n13, Integer n14, String string4, String string5) {
        this.id = string2;
        this.type = n8;
        this.definition = n9;
        this.url = string3;
        this.duration = l8;
        this.width = n10;
        this.height = n11;
        this.size = n12;
        this.fps = n13;
        this.bitrate = n14;
        this.bucket = string4;
        this.path = string5;
    }

    public /* synthetic */ MbAdVideo(String object, Integer object2, Integer n8, String object3, Long object4, Integer number, Integer n9, Integer n10, Integer n11, Integer n12, String object5, String string2, int n13, DefaultConstructorMarker defaultConstructorMarker) {
        String string3;
        Integer n14;
        Integer n15;
        Integer n16;
        Integer n17;
        Integer n18;
        Long l8;
        String string4;
        Integer n19;
        Integer n20;
        String string5;
        int n21 = n13;
        int n22 = n13 & 1;
        String string6 = null;
        if (n22 != 0) {
            n22 = 0;
            string5 = null;
        } else {
            string5 = object;
        }
        int n23 = n21 & 2;
        if (n23 != 0) {
            n23 = 0;
            n20 = null;
        } else {
            n20 = object2;
        }
        int n24 = n21 & 4;
        if (n24 != 0) {
            n24 = 0;
            n19 = null;
        } else {
            n19 = n8;
        }
        int n25 = n21 & 8;
        if (n25 != 0) {
            n25 = 0;
            string4 = null;
        } else {
            string4 = object3;
        }
        int n26 = n21 & 0x10;
        if (n26 != 0) {
            n26 = 0;
            l8 = null;
        } else {
            l8 = object4;
        }
        int n27 = n21 & 0x20;
        if (n27 != 0) {
            n27 = 0;
            n18 = null;
        } else {
            n18 = number;
        }
        int n28 = n21 & 0x40;
        if (n28 != 0) {
            n28 = 0;
            n17 = null;
        } else {
            n17 = n9;
        }
        int n29 = n21 & 0x80;
        if (n29 != 0) {
            n29 = 0;
            n16 = null;
        } else {
            n16 = n10;
        }
        int n30 = n21 & 0x100;
        if (n30 != 0) {
            n30 = 0;
            n15 = null;
        } else {
            n15 = n11;
        }
        int n31 = n21 & 0x200;
        if (n31 != 0) {
            n31 = 0;
            n14 = null;
        } else {
            n14 = n12;
        }
        int n32 = n21 & 0x400;
        if (n32 != 0) {
            n32 = 0;
            string3 = null;
        } else {
            string3 = object5;
        }
        if ((n21 &= 0x800) == 0) {
            string6 = string2;
        }
        object = this;
        object2 = string5;
        n8 = n20;
        object3 = n19;
        object4 = string4;
        number = l8;
        n9 = n18;
        n10 = n17;
        n11 = n16;
        n12 = n15;
        object5 = n14;
        string2 = string3;
        this(string5, n20, n19, string4, l8, n18, n17, n16, n15, n14, string3, string6);
    }

    public static /* synthetic */ MbAdVideo copy$default(MbAdVideo mbAdVideo, String string2, Integer n8, Integer n9, String string3, Long l8, Integer n10, Integer n11, Integer n12, Integer n13, Integer n14, String string4, String string5, int n15, Object object) {
        MbAdVideo mbAdVideo2 = mbAdVideo;
        int n16 = n15;
        int n17 = n15 & 1;
        String string6 = n17 != 0 ? mbAdVideo.id : string2;
        int n18 = n16 & 2;
        Integer n19 = n18 != 0 ? mbAdVideo2.type : n8;
        int n20 = n16 & 4;
        Integer n21 = n20 != 0 ? mbAdVideo2.definition : n9;
        int n22 = n16 & 8;
        String string7 = n22 != 0 ? mbAdVideo2.url : string3;
        int n23 = n16 & 0x10;
        Long l9 = n23 != 0 ? mbAdVideo2.duration : l8;
        int n24 = n16 & 0x20;
        Integer n25 = n24 != 0 ? mbAdVideo2.width : n10;
        int n26 = n16 & 0x40;
        Integer n27 = n26 != 0 ? mbAdVideo2.height : n11;
        int n28 = n16 & 0x80;
        Integer n29 = n28 != 0 ? mbAdVideo2.size : n12;
        int n30 = n16 & 0x100;
        Integer n31 = n30 != 0 ? mbAdVideo2.fps : n13;
        int n32 = n16 & 0x200;
        Integer n33 = n32 != 0 ? mbAdVideo2.bitrate : n14;
        int n34 = n16 & 0x400;
        String string8 = n34 != 0 ? mbAdVideo2.bucket : string4;
        String string9 = (n16 &= 0x800) != 0 ? mbAdVideo2.path : string5;
        string2 = string6;
        n8 = n19;
        n9 = n21;
        string3 = string7;
        l8 = l9;
        n10 = n25;
        n11 = n27;
        n12 = n29;
        n13 = n31;
        n14 = n33;
        string4 = string8;
        string5 = string9;
        return mbAdVideo.copy(string6, n19, n21, string7, l9, n25, n27, n29, n31, n33, string8, string9);
    }

    public final String component1() {
        return this.id;
    }

    public final Integer component10() {
        return this.bitrate;
    }

    public final String component11() {
        return this.bucket;
    }

    public final String component12() {
        return this.path;
    }

    public final Integer component2() {
        return this.type;
    }

    public final Integer component3() {
        return this.definition;
    }

    public final String component4() {
        return this.url;
    }

    public final Long component5() {
        return this.duration;
    }

    public final Integer component6() {
        return this.width;
    }

    public final Integer component7() {
        return this.height;
    }

    public final Integer component8() {
        return this.size;
    }

    public final Integer component9() {
        return this.fps;
    }

    public final MbAdVideo copy(String string2, Integer n8, Integer n9, String string3, Long l8, Integer n10, Integer n11, Integer n12, Integer n13, Integer n14, String string4, String string5) {
        MbAdVideo mbAdVideo = new MbAdVideo(string2, n8, n9, string3, l8, n10, n11, n12, n13, n14, string4, string5);
        return mbAdVideo;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MbAdVideo;
        if (!bl2) {
            return false;
        }
        object = (MbAdVideo)object;
        Object object2 = this.id;
        Object object3 = ((MbAdVideo)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.type;
        object3 = ((MbAdVideo)object).type;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.definition;
        object3 = ((MbAdVideo)object).definition;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object3 = ((MbAdVideo)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.duration;
        object3 = ((MbAdVideo)object).duration;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.width;
        object3 = ((MbAdVideo)object).width;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.height;
        object3 = ((MbAdVideo)object).height;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.size;
        object3 = ((MbAdVideo)object).size;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.fps;
        object3 = ((MbAdVideo)object).fps;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.bitrate;
        object3 = ((MbAdVideo)object).bitrate;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.bucket;
        object3 = ((MbAdVideo)object).bucket;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.path;
        object = ((MbAdVideo)object).path;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getBitrate() {
        return this.bitrate;
    }

    public final String getBucket() {
        return this.bucket;
    }

    public final Integer getDefinition() {
        return this.definition;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final Integer getFps() {
        return this.fps;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPath() {
        return this.path;
    }

    public final Integer getSize() {
        return this.size;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Integer getWidth() {
        return this.width;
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
        Object object = this.type;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.definition;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.duration;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.width;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.height;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.size;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.fps;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.bitrate;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.bucket;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.path;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setPath(String string2) {
        this.path = string2;
    }

    public String toString() {
        String string2 = this.id;
        Integer n8 = this.type;
        Integer n9 = this.definition;
        String string3 = this.url;
        Long l8 = this.duration;
        Integer n10 = this.width;
        Integer n11 = this.height;
        Integer n12 = this.size;
        Integer n13 = this.fps;
        Integer n14 = this.bitrate;
        String string4 = this.bucket;
        String string5 = this.path;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MbAdVideo(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", type=");
        stringBuilder.append(n8);
        stringBuilder.append(", definition=");
        stringBuilder.append(n9);
        stringBuilder.append(", url=");
        stringBuilder.append(string3);
        stringBuilder.append(", duration=");
        stringBuilder.append(l8);
        stringBuilder.append(", width=");
        stringBuilder.append(n10);
        stringBuilder.append(", height=");
        stringBuilder.append(n11);
        stringBuilder.append(", size=");
        stringBuilder.append(n12);
        stringBuilder.append(", fps=");
        stringBuilder.append(n13);
        stringBuilder.append(", bitrate=");
        stringBuilder.append(n14);
        stringBuilder.append(", bucket=");
        stringBuilder.append(string4);
        stringBuilder.append(", path=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.id;
        parcel.writeString((String)object);
        object = this.type;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.definition;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.url;
        parcel.writeString((String)object);
        object = this.duration;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            long l8 = (Long)object;
            parcel.writeLong(l8);
        }
        object = this.width;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.height;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.size;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.fps;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.bitrate;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.bucket;
        parcel.writeString((String)object);
        object = this.path;
        parcel.writeString((String)object);
    }
}

