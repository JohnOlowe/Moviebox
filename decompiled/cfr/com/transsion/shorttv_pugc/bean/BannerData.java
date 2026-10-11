/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.compose.foundation.e;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.shorttv_pugc.bean.BannerData$a;
import com.transsion.shorttv_pugc.bean.Image;
import com.transsion.shorttv_pugc.bean.Subject;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class BannerData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private AdPlans adData;
    private transient View adview;
    private boolean builtIn;
    private String content;
    private String deepLink;
    private Boolean hasResource;
    private Image image;
    private String ops;
    private Integer seenStatus;
    private Subject subject;
    private String subjectId;
    private int subjectType;
    private int type;

    static {
        BannerData$a bannerData$a = new BannerData$a();
        CREATOR = bannerData$a;
    }

    public BannerData() {
        this(null, null, null, 0, false, null, 0, null, null, null, null, null, 4095, null);
    }

    public BannerData(String string2, String string3, Image image, int n8, boolean bl, String string4, int n9, Boolean bl2, Integer n10, String string5, Subject subject, AdPlans adPlans2) {
        this.content = string2;
        this.deepLink = string3;
        this.image = image;
        this.type = n8;
        this.builtIn = bl;
        this.subjectId = string4;
        this.subjectType = n9;
        this.hasResource = bl2;
        this.seenStatus = n10;
        this.ops = string5;
        this.subject = subject;
        this.adData = adPlans2;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ BannerData(String object, String string2, Image object2, int n8, boolean bl, String string3, int n9, Boolean bl2, Integer comparable, String object3, Subject object4, AdPlans object5, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        void var25_29;
        Subject subject;
        String string4;
        Subject subject2;
        Integer n11;
        String string5;
        Boolean bl3;
        Boolean bl4;
        void var7_8;
        String string6;
        Object object6;
        String string7;
        Object object7;
        void var13_14;
        int n12 = var13_14;
        int n13 = var13_14 & 1;
        AdPlans adPlans2 = null;
        if (n13 != 0) {
            n13 = 0;
            object7 = null;
        } else {
            object7 = object;
        }
        int n14 = n12 & 2;
        if (n14 != 0) {
            n14 = 0;
            string7 = null;
        } else {
            string7 = string2;
        }
        int n15 = n12 & 4;
        if (n15 != 0) {
            n15 = 0;
            object6 = null;
        } else {
            object6 = object2;
        }
        int n16 = n12 & 8;
        Comparable<Integer> comparable2 = null;
        n16 = n16 != 0 ? 0 : n8;
        int n17 = n12 & 0x10;
        if (n17 != 0) {
            boolean bl5 = false;
        } else {
            boolean bl6 = bl;
        }
        int n18 = n12 & 0x20;
        if (n18 != 0) {
            n18 = 0;
            string6 = null;
        } else {
            void var6_7;
            string6 = var6_7;
        }
        int n19 = n12 & 0x40;
        n19 = n19 != 0 ? 0 : var7_8;
        int n20 = n12 & 0x80;
        if (n20 != 0) {
            n20 = 0;
            bl4 = null;
        } else {
            void var8_9;
            bl4 = var8_9;
        }
        int n21 = n12 & 0x100;
        comparable2 = n21 != 0 ? (Comparable<Integer>)Integer.valueOf(0) : (Comparable<Integer>)bl3;
        n21 = n12 & 0x200;
        if (n21 != 0) {
            n21 = 0;
            string5 = null;
        } else {
            string5 = n11;
        }
        int n22 = n12 & 0x400;
        if (n22 != 0) {
            n22 = 0;
            subject2 = null;
        } else {
            subject2 = string4;
        }
        if ((n12 &= 0x800) == 0) {
            adPlans2 = subject;
        }
        object = this;
        string2 = object7;
        object2 = string7;
        int n23 = n16;
        bl3 = bl4;
        n11 = comparable2;
        string4 = string5;
        subject = subject2;
        this((String)object7, string7, (Image)object6, n16, (boolean)var25_29, string6, n19, bl4, (Integer)comparable2, string5, subject2, adPlans2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ BannerData copy$default(BannerData bannerData, String string2, String string3, Image image, int n8, boolean bl, String string4, int n9, Boolean bl2, Integer n10, String string5, Subject subject, AdPlans adPlans2, int n11, Object object) {
        void var24_27;
        BannerData bannerData2 = bannerData;
        int n12 = n11;
        int n13 = n11 & 1;
        String string6 = n13 != 0 ? bannerData.content : string2;
        int n14 = n12 & 2;
        String string7 = n14 != 0 ? bannerData2.deepLink : string3;
        int n15 = n12 & 4;
        Image image2 = n15 != 0 ? bannerData2.image : image;
        int n16 = n12 & 8;
        n16 = n16 != 0 ? bannerData2.type : n8;
        int bl3 = n12 & 0x10;
        if (bl3 != 0) {
            boolean bl4 = bannerData2.builtIn;
        } else {
            boolean bl5 = bl;
        }
        int n17 = n12 & 0x20;
        String string8 = n17 != 0 ? bannerData2.subjectId : string4;
        int n18 = n12 & 0x40;
        n18 = n18 != 0 ? bannerData2.subjectType : n9;
        int n19 = n12 & 0x80;
        Boolean bl6 = n19 != 0 ? bannerData2.hasResource : bl2;
        int n20 = n12 & 0x100;
        Integer n21 = n20 != 0 ? bannerData2.seenStatus : n10;
        int n22 = n12 & 0x200;
        String string9 = n22 != 0 ? bannerData2.ops : string5;
        int n23 = n12 & 0x400;
        Subject subject2 = n23 != 0 ? bannerData2.subject : subject;
        AdPlans adPlans3 = (n12 &= 0x800) != 0 ? bannerData2.adData : adPlans2;
        string2 = string6;
        string3 = string7;
        image = image2;
        n8 = n16;
        bl = var24_27;
        string4 = string8;
        n9 = n18;
        bl2 = bl6;
        n10 = n21;
        string5 = string9;
        subject = subject2;
        adPlans2 = adPlans3;
        return bannerData.copy(string6, string7, image2, n16, (boolean)var24_27, string8, n18, bl6, n21, string9, subject2, adPlans3);
    }

    public final String component1() {
        return this.content;
    }

    public final String component10() {
        return this.ops;
    }

    public final Subject component11() {
        return this.subject;
    }

    public final AdPlans component12() {
        return this.adData;
    }

    public final String component2() {
        return this.deepLink;
    }

    public final Image component3() {
        return this.image;
    }

    public final int component4() {
        return this.type;
    }

    public final boolean component5() {
        return this.builtIn;
    }

    public final String component6() {
        return this.subjectId;
    }

    public final int component7() {
        return this.subjectType;
    }

    public final Boolean component8() {
        return this.hasResource;
    }

    public final Integer component9() {
        return this.seenStatus;
    }

    public final BannerData copy(String string2, String string3, Image image, int n8, boolean bl, String string4, int n9, Boolean bl2, Integer n10, String string5, Subject subject, AdPlans adPlans2) {
        BannerData bannerData = new BannerData(string2, string3, image, n8, bl, string4, n9, bl2, n10, string5, subject, adPlans2);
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
        n8 = this.type;
        int n9 = ((BannerData)object).type;
        if (n8 != n9) {
            return false;
        }
        n8 = this.builtIn ? 1 : 0;
        n9 = ((BannerData)object).builtIn ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        object2 = this.subjectId;
        object3 = ((BannerData)object).subjectId;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.subjectType;
        n9 = ((BannerData)object).subjectType;
        if (n8 != n9) {
            return false;
        }
        object2 = this.hasResource;
        object3 = ((BannerData)object).hasResource;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.seenStatus;
        object3 = ((BannerData)object).seenStatus;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.ops;
        object3 = ((BannerData)object).ops;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.subject;
        object3 = ((BannerData)object).subject;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.adData;
        object = ((BannerData)object).adData;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final AdPlans getAdData() {
        return this.adData;
    }

    public final View getAdview() {
        return this.adview;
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

    public final int getType() {
        return this.type;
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
        n8 = this.type;
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.builtIn);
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
        object = this.subject;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.adData;
        if (object != null) {
            n10 = ((AdPlans)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setAdData(AdPlans adPlans2) {
        this.adData = adPlans2;
    }

    public final void setAdview(View view) {
        this.adview = view;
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

    public final void setType(int n8) {
        this.type = n8;
    }

    public String toString() {
        String string2 = this.content;
        String string3 = this.deepLink;
        Image image = this.image;
        int n8 = this.type;
        boolean bl = this.builtIn;
        String string4 = this.subjectId;
        int n9 = this.subjectType;
        Boolean bl2 = this.hasResource;
        Integer n10 = this.seenStatus;
        String string5 = this.ops;
        Subject subject = this.subject;
        AdPlans adPlans2 = this.adData;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BannerData(content=");
        stringBuilder.append(string2);
        stringBuilder.append(", deepLink=");
        stringBuilder.append(string3);
        stringBuilder.append(", image=");
        stringBuilder.append(image);
        stringBuilder.append(", type=");
        stringBuilder.append(n8);
        stringBuilder.append(", builtIn=");
        stringBuilder.append(bl);
        stringBuilder.append(", subjectId=");
        stringBuilder.append(string4);
        stringBuilder.append(", subjectType=");
        stringBuilder.append(n9);
        stringBuilder.append(", hasResource=");
        stringBuilder.append(bl2);
        stringBuilder.append(", seenStatus=");
        stringBuilder.append(n10);
        stringBuilder.append(", ops=");
        stringBuilder.append(string5);
        stringBuilder.append(", subject=");
        stringBuilder.append(subject);
        stringBuilder.append(", adData=");
        stringBuilder.append(adPlans2);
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
        int n9 = this.type;
        parcel.writeInt(n9);
        n9 = this.builtIn ? 1 : 0;
        parcel.writeInt(n9);
        object = this.subjectId;
        parcel.writeString((String)object);
        n9 = this.subjectType;
        parcel.writeInt(n9);
        object = this.hasResource;
        int n10 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n9 = ((Boolean)object).booleanValue() ? 1 : 0;
            parcel.writeInt(n9);
        }
        object = this.seenStatus;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n9 = (Integer)object;
            parcel.writeInt(n9);
        }
        object = this.ops;
        parcel.writeString((String)object);
        object = this.subject;
        parcel.writeSerializable((Serializable)object);
        object = this.adData;
        parcel.writeParcelable((Parcelable)object, n8);
    }
}

