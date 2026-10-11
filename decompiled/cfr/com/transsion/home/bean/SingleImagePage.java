/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.SingleImagePage$a;
import com.transsion.moviedetailapi.bean.Image;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SingleImagePage
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String content;
    private String deepLink;
    private Image image;
    private String opItemId;

    static {
        SingleImagePage$a singleImagePage$a = new SingleImagePage$a();
        CREATOR = singleImagePage$a;
        $stable = 8;
    }

    public SingleImagePage() {
        this(null, null, null, null, 15, null);
    }

    public SingleImagePage(Image image, String string2, String string3, String string4) {
        this.image = image;
        this.content = string2;
        this.opItemId = string3;
        this.deepLink = string4;
    }

    public /* synthetic */ SingleImagePage(Image image, String string2, String string3, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            image = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            string3 = null;
        }
        if ((n8 &= 8) != 0) {
            string4 = null;
        }
        this(image, string2, string3, string4);
    }

    public static /* synthetic */ SingleImagePage copy$default(SingleImagePage singleImagePage, Image image, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            image = singleImagePage.image;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = singleImagePage.content;
        }
        if ((n9 = n8 & 4) != 0) {
            string3 = singleImagePage.opItemId;
        }
        if ((n8 &= 8) != 0) {
            string4 = singleImagePage.deepLink;
        }
        return singleImagePage.copy(image, string2, string3, string4);
    }

    public final Image component1() {
        return this.image;
    }

    public final String component2() {
        return this.content;
    }

    public final String component3() {
        return this.opItemId;
    }

    public final String component4() {
        return this.deepLink;
    }

    public final SingleImagePage copy(Image image, String string2, String string3, String string4) {
        SingleImagePage singleImagePage = new SingleImagePage(image, string2, string3, string4);
        return singleImagePage;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SingleImagePage;
        if (!bl2) {
            return false;
        }
        object = (SingleImagePage)object;
        Object object2 = this.image;
        Object object3 = ((SingleImagePage)object).image;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.content;
        object3 = ((SingleImagePage)object).content;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.opItemId;
        object3 = ((SingleImagePage)object).opItemId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.deepLink;
        object = ((SingleImagePage)object).deepLink;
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

    public final Image getImage() {
        return this.image;
    }

    public final String getOpItemId() {
        return this.opItemId;
    }

    public int hashCode() {
        int n8;
        int n9;
        Image image = this.image;
        int n10 = 0;
        if (image == null) {
            n9 = 0;
            image = null;
        } else {
            n9 = image.hashCode();
        }
        n9 *= 31;
        String string2 = this.content;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.opItemId;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.deepLink;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        return n9 + n10;
    }

    public final void setContent(String string2) {
        this.content = string2;
    }

    public final void setDeepLink(String string2) {
        this.deepLink = string2;
    }

    public final void setImage(Image image) {
        this.image = image;
    }

    public final void setOpItemId(String string2) {
        this.opItemId = string2;
    }

    public String toString() {
        Image image = this.image;
        String string2 = this.content;
        String string3 = this.opItemId;
        String string4 = this.deepLink;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SingleImagePage(image=");
        stringBuilder.append(image);
        stringBuilder.append(", content=");
        stringBuilder.append(string2);
        stringBuilder.append(", opItemId=");
        stringBuilder.append(string3);
        stringBuilder.append(", deepLink=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.image;
        parcel.writeSerializable((Serializable)object);
        object = this.content;
        parcel.writeString((String)object);
        object = this.opItemId;
        parcel.writeString((String)object);
        object = this.deepLink;
        parcel.writeString((String)object);
    }
}

