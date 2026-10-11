/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.BffCommonOpData$a;
import com.transsion.home.bean.BffCommonOpData$b;
import com.transsion.moviedetailapi.bean.Cover;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class BffCommonOpData
implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator CREATOR;
    public static final BffCommonOpData$a Companion;
    public static final int POST_TYPE_AUDIO = 2;
    public static final int POST_TYPE_IMAGE = 1;
    public static final int POST_TYPE_TEXT = 0;
    public static final int POST_TYPE_VIDEO = 4;
    private String content;
    private String deepLink;
    private String id;
    private Cover image;
    private String opItemId;
    private String ops;
    private Integer postType;

    static {
        Object object = new BffCommonOpData$a(null);
        Companion = object;
        CREATOR = object = new BffCommonOpData$b();
        $stable = 8;
    }

    public BffCommonOpData() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public BffCommonOpData(String string2, Cover cover, String string3, String string4, String string5, Integer n8, String string6) {
        this.id = string2;
        this.image = cover;
        this.content = string3;
        this.deepLink = string4;
        this.opItemId = string5;
        this.postType = n8;
        this.ops = string6;
    }

    public /* synthetic */ BffCommonOpData(String object, Cover object2, String object3, String string2, String string3, Integer object4, String object5, int n8, DefaultConstructorMarker object6) {
        String string4;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object6 = null;
        } else {
            object6 = object;
        }
        int n10 = n8 & 2;
        Object object7 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        Object object8 = n10 != 0 ? null : object3;
        n10 = n8 & 8;
        String string5 = n10 != 0 ? null : string2;
        n10 = n8 & 0x10;
        String string6 = n10 != 0 ? null : string3;
        n10 = n8 & 0x20;
        Object object9 = n10 != 0 ? null : object4;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            n8 = 0;
            string4 = null;
        } else {
            string4 = object5;
        }
        object = this;
        object2 = object6;
        object3 = object7;
        string2 = object8;
        string3 = string5;
        object4 = string6;
        object5 = object9;
        this((String)object6, (Cover)object7, (String)object8, string5, string6, (Integer)object9, string4);
    }

    public static /* synthetic */ BffCommonOpData copy$default(BffCommonOpData bffCommonOpData, String string2, Cover object, String string3, String object2, String string4, Integer object3, String string5, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = bffCommonOpData.id;
        }
        if ((n9 = n8 & 2) != 0) {
            object = bffCommonOpData.image;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = bffCommonOpData.content;
        }
        String string6 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = bffCommonOpData.deepLink;
        }
        String string7 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = bffCommonOpData.opItemId;
        }
        String string8 = string4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object3 = bffCommonOpData.postType;
        }
        Integer n11 = object3;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            string5 = bffCommonOpData.ops;
        }
        String string9 = string5;
        object = bffCommonOpData;
        string3 = string2;
        object2 = object4;
        string4 = string6;
        object3 = string7;
        string5 = string8;
        object4 = string9;
        return bffCommonOpData.copy(string2, (Cover)object2, string6, string7, string8, n11, string9);
    }

    public final String component1() {
        return this.id;
    }

    public final Cover component2() {
        return this.image;
    }

    public final String component3() {
        return this.content;
    }

    public final String component4() {
        return this.deepLink;
    }

    public final String component5() {
        return this.opItemId;
    }

    public final Integer component6() {
        return this.postType;
    }

    public final String component7() {
        return this.ops;
    }

    public final BffCommonOpData copy(String string2, Cover cover, String string3, String string4, String string5, Integer n8, String string6) {
        BffCommonOpData bffCommonOpData = new BffCommonOpData(string2, cover, string3, string4, string5, n8, string6);
        return bffCommonOpData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BffCommonOpData;
        if (!bl2) {
            return false;
        }
        object = (BffCommonOpData)object;
        Object object2 = this.id;
        Object object3 = ((BffCommonOpData)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.image;
        object3 = ((BffCommonOpData)object).image;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.content;
        object3 = ((BffCommonOpData)object).content;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.deepLink;
        object3 = ((BffCommonOpData)object).deepLink;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.opItemId;
        object3 = ((BffCommonOpData)object).opItemId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.postType;
        object3 = ((BffCommonOpData)object).postType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object = ((BffCommonOpData)object).ops;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getId() {
        return this.id;
    }

    public final Cover getImage() {
        return this.image;
    }

    public final String getOpItemId() {
        return this.opItemId;
    }

    public final String getOps() {
        return this.ops;
    }

    public final Integer getPostType() {
        return this.postType;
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
        Object object = this.image;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Cover)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.content;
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
        object = this.opItemId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.postType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ops;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setContent(String string2) {
        this.content = string2;
    }

    public final void setDeepLink(String string2) {
        this.deepLink = string2;
    }

    public final void setId(String string2) {
        this.id = string2;
    }

    public final void setImage(Cover cover) {
        this.image = cover;
    }

    public final void setOpItemId(String string2) {
        this.opItemId = string2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPostType(Integer n8) {
        this.postType = n8;
    }

    public String toString() {
        String string2 = this.id;
        Cover cover = this.image;
        String string3 = this.content;
        String string4 = this.deepLink;
        String string5 = this.opItemId;
        Integer n8 = this.postType;
        String string6 = this.ops;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BffCommonOpData(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", image=");
        stringBuilder.append(cover);
        stringBuilder.append(", content=");
        stringBuilder.append(string3);
        stringBuilder.append(", deepLink=");
        stringBuilder.append(string4);
        stringBuilder.append(", opItemId=");
        stringBuilder.append(string5);
        stringBuilder.append(", postType=");
        stringBuilder.append(n8);
        stringBuilder.append(", ops=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.id;
        parcel.writeString((String)object);
        object = this.image;
        parcel.writeSerializable((Serializable)object);
        object = this.content;
        parcel.writeString((String)object);
        object = this.deepLink;
        parcel.writeString((String)object);
        object = this.opItemId;
        parcel.writeString((String)object);
        object = this.postType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            n8 = (Integer)object;
        }
        parcel.writeInt(n8);
        object = this.ops;
        parcel.writeString((String)object);
    }
}

