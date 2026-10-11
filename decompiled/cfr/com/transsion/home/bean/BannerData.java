/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.home.bean.BannerData$a;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Subject;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class BannerData
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private transient BiddingIntermediateMaterialBean biddingAdData;
    private boolean builtIn;
    private String content;
    private String deepLink;
    private Boolean hasResource;
    private Image image;
    private String objId;
    private String ops;
    private Integer seenStatus;
    private Subject subject;
    private String subjectId;
    private int subjectType;

    static {
        BannerData$a bannerData$a = new BannerData$a();
        CREATOR = bannerData$a;
        $stable = 8;
    }

    public BannerData() {
        this(null, null, null, false, null, null, null, null, 0, null, null, null, 4095, null);
    }

    public BannerData(String string2, String string3, Image image, boolean bl, Boolean bl2, Integer n8, String string4, String string5, int n9, Subject subject, String string6, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.content = string2;
        this.deepLink = string3;
        this.image = image;
        this.builtIn = bl;
        this.hasResource = bl2;
        this.seenStatus = n8;
        this.ops = string4;
        this.subjectId = string5;
        this.subjectType = n9;
        this.subject = subject;
        this.objId = string6;
        this.biddingAdData = biddingIntermediateMaterialBean;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ BannerData(String object, String string2, Image object2, boolean bl, Boolean bl2, Integer comparable, String object3, String string3, int n8, Subject subject, String object4, BiddingIntermediateMaterialBean object5, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        void var23_26;
        Object object6;
        Subject subject2;
        String string4;
        Object object7;
        Boolean bl3;
        Object image;
        String string7;
        Object string8;
        int n10 = n9;
        int n11 = n9 & 1;
        Object biddingIntermediateMaterialBean = null;
        if (n11 != 0) {
            n11 = 0;
            string8 = null;
        } else {
            string8 = object;
        }
        int n12 = n10 & 2;
        if (n12 != 0) {
            n12 = 0;
            string7 = null;
        } else {
            string7 = string2;
        }
        int n13 = n10 & 4;
        if (n13 != 0) {
            n13 = 0;
            image = null;
        } else {
            image = object2;
        }
        int bl4 = n10 & 8;
        int n14 = 0;
        if (bl4 != 0) {
            boolean bl5 = false;
        } else {
            boolean bl6 = bl;
        }
        int n15 = n10 & 0x10;
        if (n15 != 0) {
            n15 = 0;
            bl3 = null;
        } else {
            bl3 = bl2;
        }
        int n16 = n10 & 0x20;
        Comparable<Integer> comparable2 = n16 != 0 ? Integer.valueOf(0) : comparable;
        int n17 = n10 & 0x40;
        if (n17 != 0) {
            n17 = 0;
            object7 = null;
        } else {
            object7 = object3;
        }
        int n18 = n10 & 0x80;
        if (n18 != 0) {
            n18 = 0;
            string4 = null;
        } else {
            string4 = string3;
        }
        int n19 = n10 & 0x100;
        if (n19 == 0) {
            n14 = n8;
        }
        n19 = n10 & 0x200;
        if (n19 != 0) {
            n19 = 0;
            subject2 = null;
        } else {
            subject2 = subject;
        }
        int n20 = n10 & 0x400;
        if (n20 != 0) {
            n20 = 0;
            object6 = null;
        } else {
            object6 = object4;
        }
        if ((n10 &= 0x800) == 0) {
            biddingIntermediateMaterialBean = object5;
        }
        object = this;
        string2 = string8;
        object2 = string7;
        comparable = bl3;
        object3 = comparable2;
        string3 = object7;
        object4 = subject2;
        object5 = object6;
        this((String)string8, string7, (Image)image, (boolean)var23_26, bl3, (Integer)comparable2, (String)object7, string4, n14, subject2, (String)object6, (BiddingIntermediateMaterialBean)biddingIntermediateMaterialBean);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ BannerData copy$default(BannerData bannerData, String string2, String string3, Image image, boolean bl, Boolean bl2, Integer n8, String string4, String string5, int n9, Subject subject, String string6, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, int n10, Object object) {
        void var23_26;
        BannerData bannerData2 = bannerData;
        int n11 = n10;
        int n12 = n10 & 1;
        String string7 = n12 != 0 ? bannerData.content : string2;
        int n13 = n11 & 2;
        String string8 = n13 != 0 ? bannerData2.deepLink : string3;
        int n14 = n11 & 4;
        Image image2 = n14 != 0 ? bannerData2.image : image;
        int bl3 = n11 & 8;
        if (bl3 != 0) {
            boolean bl4 = bannerData2.builtIn;
        } else {
            boolean bl5 = bl;
        }
        int n15 = n11 & 0x10;
        Boolean bl6 = n15 != 0 ? bannerData2.hasResource : bl2;
        int n16 = n11 & 0x20;
        Integer n17 = n16 != 0 ? bannerData2.seenStatus : n8;
        int n18 = n11 & 0x40;
        String string9 = n18 != 0 ? bannerData2.ops : string4;
        int n19 = n11 & 0x80;
        String string10 = n19 != 0 ? bannerData2.subjectId : string5;
        int n20 = n11 & 0x100;
        n20 = n20 != 0 ? bannerData2.subjectType : n9;
        int n21 = n11 & 0x200;
        Subject subject2 = n21 != 0 ? bannerData2.subject : subject;
        int n22 = n11 & 0x400;
        String string11 = n22 != 0 ? bannerData2.objId : string6;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = (n11 &= 0x800) != 0 ? bannerData2.biddingAdData : biddingIntermediateMaterialBean;
        string2 = string7;
        string3 = string8;
        image = image2;
        bl = var23_26;
        bl2 = bl6;
        n8 = n17;
        string4 = string9;
        string5 = string10;
        n9 = n20;
        subject = subject2;
        string6 = string11;
        biddingIntermediateMaterialBean = biddingIntermediateMaterialBean2;
        return bannerData.copy(string7, string8, image2, (boolean)var23_26, bl6, n17, string9, string10, n20, subject2, string11, biddingIntermediateMaterialBean2);
    }

    public final String component1() {
        return this.content;
    }

    public final Subject component10() {
        return this.subject;
    }

    public final String component11() {
        return this.objId;
    }

    public final BiddingIntermediateMaterialBean component12() {
        return this.biddingAdData;
    }

    public final String component2() {
        return this.deepLink;
    }

    public final Image component3() {
        return this.image;
    }

    public final boolean component4() {
        return this.builtIn;
    }

    public final Boolean component5() {
        return this.hasResource;
    }

    public final Integer component6() {
        return this.seenStatus;
    }

    public final String component7() {
        return this.ops;
    }

    public final String component8() {
        return this.subjectId;
    }

    public final int component9() {
        return this.subjectType;
    }

    public final BannerData copy(String string2, String string3, Image image, boolean bl, Boolean bl2, Integer n8, String string4, String string5, int n9, Subject subject, String string6, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        BannerData bannerData = new BannerData(string2, string3, image, bl, bl2, n8, string4, string5, n9, subject, string6, biddingIntermediateMaterialBean);
        return bannerData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof BannerData;
        if (n8 == 0) {
            return false;
        }
        object = (BannerData)object;
        Object object2 = this.content;
        Object object3 = ((BannerData)object).content;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.deepLink;
        object3 = ((BannerData)object).deepLink;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.image;
        object3 = ((BannerData)object).image;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.builtIn;
        int n9 = ((BannerData)object).builtIn;
        if (n8 != n9) {
            return false;
        }
        object2 = this.hasResource;
        object3 = ((BannerData)object).hasResource;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.seenStatus;
        object3 = ((BannerData)object).seenStatus;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.ops;
        object3 = ((BannerData)object).ops;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.subjectId;
        object3 = ((BannerData)object).subjectId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.subjectType;
        n9 = ((BannerData)object).subjectType;
        if (n8 != n9) {
            return false;
        }
        object2 = this.subject;
        object3 = ((BannerData)object).subject;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.objId;
        object3 = ((BannerData)object).objId;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.biddingAdData;
        object = ((BannerData)object).biddingAdData;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final BiddingIntermediateMaterialBean getBiddingAdData() {
        return this.biddingAdData;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final Boolean getHasResource() {
        return this.hasResource;
    }

    public final Image getImage() {
        return this.image;
    }

    public final String getObjId() {
        return this.objId;
    }

    public final String getOps() {
        return this.ops;
    }

    public final Integer getSeenStatus() {
        return this.seenStatus;
    }

    public final Subject getSubject() {
        return this.subject;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final int getSubjectType() {
        return this.subjectType;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.content;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.deepLink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.image;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.builtIn);
        n9 = (n9 + n8) * 31;
        object = this.hasResource;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.seenStatus;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.subjectId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.subjectType;
        n9 = (n9 + n8) * 31;
        object = this.subject;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.objId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.biddingAdData;
        if (object != null) {
            n10 = ((BiddingIntermediateMaterialBean)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setBiddingAdData(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.biddingAdData = biddingIntermediateMaterialBean;
    }

    public final void setBuiltIn(boolean bl) {
        this.builtIn = bl;
    }

    public final void setContent(String string2) {
        this.content = string2;
    }

    public final void setDeepLink(String string2) {
        this.deepLink = string2;
    }

    public final void setHasResource(Boolean bl) {
        this.hasResource = bl;
    }

    public final void setImage(Image image) {
        this.image = image;
    }

    public final void setObjId(String string2) {
        this.objId = string2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setSeenStatus(Integer n8) {
        this.seenStatus = n8;
    }

    public final void setSubject(Subject subject) {
        this.subject = subject;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setSubjectType(int n8) {
        this.subjectType = n8;
    }

    public String toString() {
        String string2 = this.content;
        String string3 = this.deepLink;
        Image image = this.image;
        boolean bl = this.builtIn;
        Boolean bl2 = this.hasResource;
        Integer n8 = this.seenStatus;
        String string4 = this.ops;
        String string5 = this.subjectId;
        int n9 = this.subjectType;
        Subject subject = this.subject;
        String string6 = this.objId;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.biddingAdData;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BannerData(content=");
        stringBuilder.append(string2);
        stringBuilder.append(", deepLink=");
        stringBuilder.append(string3);
        stringBuilder.append(", image=");
        stringBuilder.append(image);
        stringBuilder.append(", builtIn=");
        stringBuilder.append(bl);
        stringBuilder.append(", hasResource=");
        stringBuilder.append(bl2);
        stringBuilder.append(", seenStatus=");
        stringBuilder.append(n8);
        stringBuilder.append(", ops=");
        stringBuilder.append(string4);
        stringBuilder.append(", subjectId=");
        stringBuilder.append(string5);
        stringBuilder.append(", subjectType=");
        stringBuilder.append(n9);
        stringBuilder.append(", subject=");
        stringBuilder.append(subject);
        stringBuilder.append(", objId=");
        stringBuilder.append(string6);
        stringBuilder.append(", biddingAdData=");
        stringBuilder.append(biddingIntermediateMaterialBean);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.content;
        parcel.writeString((String)object);
        object = this.deepLink;
        parcel.writeString((String)object);
        object = this.image;
        parcel.writeSerializable((Serializable)object);
        int n9 = this.builtIn;
        parcel.writeInt(n9);
        object = this.hasResource;
        int n10 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            int n11 = ((Boolean)object).booleanValue();
            parcel.writeInt(n11);
        }
        object = this.seenStatus;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            int n12 = (Integer)object;
            parcel.writeInt(n12);
        }
        object = this.ops;
        parcel.writeString((String)object);
        object = this.subjectId;
        parcel.writeString((String)object);
        int n13 = this.subjectType;
        parcel.writeInt(n13);
        object = this.subject;
        parcel.writeSerializable((Serializable)object);
        object = this.objId;
        parcel.writeString((String)object);
        object = this.biddingAdData;
        parcel.writeParcelable((Parcelable)object, n8);
    }
}

