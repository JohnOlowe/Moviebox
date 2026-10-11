/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.ad.db.pslink.PsLinkAdPlan;
import com.transsion.ad.monopoly.model.AdMaterialList$a;
import com.transsion.ad.monopoly.model.AdMaterialList$b;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.monopoly.model.MbAdVideo;
import com.transsion.ad.ps.model.RecommendInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AdMaterialList
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final AdMaterialList$a Companion;
    public static final String NON_AD_TYPE_TEXT = "TextAdMaterial";
    public static final String NON_AD_TYPE_VIDEO = "VideoAdMaterial";
    private String buttonText;
    private final String deeplink;
    private String desc;
    private boolean downloadMaterialSuccess;
    private final String h5Link;
    private final String id;
    private MbAdImage image;
    private String psLink;
    private PsLinkAdPlan psLinkAdPlan;
    private RecommendInfo psRecommendInfo;
    private String title;
    private String type;
    private final MbAdVideo video;

    static {
        Object object = new AdMaterialList$a(null);
        Companion = object;
        CREATOR = object = new AdMaterialList$b();
    }

    public AdMaterialList() {
        this(null, null, null, null, null, null, null, null, null, false, null, null, null, 8191, null);
    }

    public AdMaterialList(String string2, String string3, String string4, String string5, String string6, String string7, String string8, MbAdImage mbAdImage, MbAdVideo mbAdVideo, boolean bl, RecommendInfo recommendInfo, PsLinkAdPlan psLinkAdPlan, String string9) {
        this.id = string2;
        this.type = string3;
        this.title = string4;
        this.desc = string5;
        this.buttonText = string6;
        this.h5Link = string7;
        this.deeplink = string8;
        this.image = mbAdImage;
        this.video = mbAdVideo;
        this.downloadMaterialSuccess = bl;
        this.psRecommendInfo = recommendInfo;
        this.psLinkAdPlan = psLinkAdPlan;
        this.psLink = string9;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ AdMaterialList(String object, String string2, String string3, String string4, String string5, String string6, String string7, MbAdImage object2, MbAdVideo parcelable, boolean bl, RecommendInfo recommendInfo, PsLinkAdPlan parcelable2, String object3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        void var36_39;
        Parcelable parcelable3;
        RecommendInfo recommendInfo2;
        Parcelable mbAdVideo;
        Object mbAdImage;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        Object string14;
        int n9 = n8;
        int n10 = n8 & 1;
        Object string15 = null;
        if (n10 != 0) {
            n10 = 0;
            string14 = null;
        } else {
            string14 = object;
        }
        int n11 = n9 & 2;
        if (n11 != 0) {
            n11 = 0;
            string13 = null;
        } else {
            string13 = string2;
        }
        int n12 = n9 & 4;
        if (n12 != 0) {
            n12 = 0;
            string12 = null;
        } else {
            string12 = string3;
        }
        int n13 = n9 & 8;
        if (n13 != 0) {
            n13 = 0;
            string11 = null;
        } else {
            string11 = string4;
        }
        int n14 = n9 & 0x10;
        if (n14 != 0) {
            n14 = 0;
            string10 = null;
        } else {
            string10 = string5;
        }
        int n15 = n9 & 0x20;
        if (n15 != 0) {
            n15 = 0;
            string9 = null;
        } else {
            string9 = string6;
        }
        int n16 = n9 & 0x40;
        if (n16 != 0) {
            n16 = 0;
            string8 = null;
        } else {
            string8 = string7;
        }
        int n17 = n9 & 0x80;
        if (n17 != 0) {
            n17 = 0;
            mbAdImage = null;
        } else {
            mbAdImage = object2;
        }
        int n18 = n9 & 0x100;
        if (n18 != 0) {
            n18 = 0;
            mbAdVideo = null;
        } else {
            mbAdVideo = parcelable;
        }
        int bl2 = n9 & 0x200;
        if (bl2 != 0) {
            boolean bl3 = false;
        } else {
            boolean bl4 = bl;
        }
        int n19 = n9 & 0x400;
        if (n19 != 0) {
            n19 = 0;
            recommendInfo2 = null;
        } else {
            recommendInfo2 = recommendInfo;
        }
        int n20 = n9 & 0x800;
        if (n20 != 0) {
            n20 = 0;
            parcelable3 = null;
        } else {
            parcelable3 = parcelable2;
        }
        if ((n9 &= 0x1000) == 0) {
            string15 = object3;
        }
        object = this;
        string2 = string14;
        string3 = string13;
        string4 = string12;
        string5 = string11;
        string6 = string10;
        string7 = string9;
        object2 = string8;
        parcelable = mbAdImage;
        parcelable2 = recommendInfo2;
        object3 = parcelable3;
        this((String)string14, string13, string12, string11, string10, string9, string8, (MbAdImage)mbAdImage, (MbAdVideo)mbAdVideo, (boolean)var36_39, recommendInfo2, (PsLinkAdPlan)parcelable3, (String)string15);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ AdMaterialList copy$default(AdMaterialList adMaterialList2, String string2, String string3, String string4, String string5, String string6, String string7, String string8, MbAdImage mbAdImage, MbAdVideo mbAdVideo, boolean bl, RecommendInfo recommendInfo, PsLinkAdPlan psLinkAdPlan, String string9, int n8, Object object) {
        void var36_39;
        AdMaterialList adMaterialList3 = adMaterialList2;
        int n9 = n8;
        int n10 = n8 & 1;
        String string10 = n10 != 0 ? adMaterialList2.id : string2;
        int n11 = n9 & 2;
        String string11 = n11 != 0 ? adMaterialList3.type : string3;
        int n12 = n9 & 4;
        String string12 = n12 != 0 ? adMaterialList3.title : string4;
        int n13 = n9 & 8;
        String string13 = n13 != 0 ? adMaterialList3.desc : string5;
        int n14 = n9 & 0x10;
        String string14 = n14 != 0 ? adMaterialList3.buttonText : string6;
        int n15 = n9 & 0x20;
        String string15 = n15 != 0 ? adMaterialList3.h5Link : string7;
        int n16 = n9 & 0x40;
        String string16 = n16 != 0 ? adMaterialList3.deeplink : string8;
        int n17 = n9 & 0x80;
        MbAdImage mbAdImage2 = n17 != 0 ? adMaterialList3.image : mbAdImage;
        int n18 = n9 & 0x100;
        MbAdVideo mbAdVideo2 = n18 != 0 ? adMaterialList3.video : mbAdVideo;
        int bl2 = n9 & 0x200;
        if (bl2 != 0) {
            boolean bl3 = adMaterialList3.downloadMaterialSuccess;
        } else {
            boolean bl4 = bl;
        }
        int n19 = n9 & 0x400;
        RecommendInfo recommendInfo2 = n19 != 0 ? adMaterialList3.psRecommendInfo : recommendInfo;
        int n20 = n9 & 0x800;
        PsLinkAdPlan psLinkAdPlan2 = n20 != 0 ? adMaterialList3.psLinkAdPlan : psLinkAdPlan;
        String string17 = (n9 &= 0x1000) != 0 ? adMaterialList3.psLink : string9;
        string2 = string10;
        string3 = string11;
        string4 = string12;
        string5 = string13;
        string6 = string14;
        string7 = string15;
        string8 = string16;
        mbAdImage = mbAdImage2;
        mbAdVideo = mbAdVideo2;
        bl = var36_39;
        recommendInfo = recommendInfo2;
        psLinkAdPlan = psLinkAdPlan2;
        string9 = string17;
        return adMaterialList2.copy(string10, string11, string12, string13, string14, string15, string16, mbAdImage2, mbAdVideo2, (boolean)var36_39, recommendInfo2, psLinkAdPlan2, string17);
    }

    public final String component1() {
        return this.id;
    }

    public final boolean component10() {
        return this.downloadMaterialSuccess;
    }

    public final RecommendInfo component11() {
        return this.psRecommendInfo;
    }

    public final PsLinkAdPlan component12() {
        return this.psLinkAdPlan;
    }

    public final String component13() {
        return this.psLink;
    }

    public final String component2() {
        return this.type;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.desc;
    }

    public final String component5() {
        return this.buttonText;
    }

    public final String component6() {
        return this.h5Link;
    }

    public final String component7() {
        return this.deeplink;
    }

    public final MbAdImage component8() {
        return this.image;
    }

    public final MbAdVideo component9() {
        return this.video;
    }

    public final AdMaterialList copy(String string2, String string3, String string4, String string5, String string6, String string7, String string8, MbAdImage mbAdImage, MbAdVideo mbAdVideo, boolean bl, RecommendInfo recommendInfo, PsLinkAdPlan psLinkAdPlan, String string9) {
        AdMaterialList adMaterialList2 = new AdMaterialList(string2, string3, string4, string5, string6, string7, string8, mbAdImage, mbAdVideo, bl, recommendInfo, psLinkAdPlan, string9);
        return adMaterialList2;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AdMaterialList;
        if (!bl2) {
            return false;
        }
        object = (AdMaterialList)object;
        Object object2 = this.id;
        Object object3 = ((AdMaterialList)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.type;
        object3 = ((AdMaterialList)object).type;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((AdMaterialList)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.desc;
        object3 = ((AdMaterialList)object).desc;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.buttonText;
        object3 = ((AdMaterialList)object).buttonText;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.h5Link;
        object3 = ((AdMaterialList)object).h5Link;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.deeplink;
        object3 = ((AdMaterialList)object).deeplink;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.image;
        object3 = ((AdMaterialList)object).image;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.video;
        object3 = ((AdMaterialList)object).video;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.downloadMaterialSuccess;
        boolean bl3 = ((AdMaterialList)object).downloadMaterialSuccess;
        if (bl2 != bl3) {
            return false;
        }
        object2 = this.psRecommendInfo;
        object3 = ((AdMaterialList)object).psRecommendInfo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.psLinkAdPlan;
        object3 = ((AdMaterialList)object).psLinkAdPlan;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.psLink;
        object = ((AdMaterialList)object).psLink;
        boolean bl4 = Intrinsics.c(object2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final boolean getDownloadMaterialSuccess() {
        return this.downloadMaterialSuccess;
    }

    public final String getH5Link() {
        return this.h5Link;
    }

    public final String getId() {
        return this.id;
    }

    public final MbAdImage getImage() {
        return this.image;
    }

    public final String getPsLink() {
        return this.psLink;
    }

    public final PsLinkAdPlan getPsLinkAdPlan() {
        return this.psLinkAdPlan;
    }

    public final RecommendInfo getPsRecommendInfo() {
        return this.psRecommendInfo;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public final MbAdVideo getVideo() {
        return this.video;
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
            n8 = ((String)object).hashCode();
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
        object = this.desc;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.buttonText;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.h5Link;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.deeplink;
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
            n8 = ((MbAdImage)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.video;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((MbAdVideo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.downloadMaterialSuccess);
        n9 = (n9 + n8) * 31;
        object = this.psRecommendInfo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((RecommendInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.psLinkAdPlan;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((PsLinkAdPlan)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.psLink;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setButtonText(String string2) {
        this.buttonText = string2;
    }

    public final void setDesc(String string2) {
        this.desc = string2;
    }

    public final void setDownloadMaterialSuccess(boolean bl) {
        this.downloadMaterialSuccess = bl;
    }

    public final void setImage(MbAdImage mbAdImage) {
        this.image = mbAdImage;
    }

    public final void setPsLink(String string2) {
        this.psLink = string2;
    }

    public final void setPsLinkAdPlan(PsLinkAdPlan psLinkAdPlan) {
        this.psLinkAdPlan = psLinkAdPlan;
    }

    public final void setPsRecommendInfo(RecommendInfo recommendInfo) {
        this.psRecommendInfo = recommendInfo;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setType(String string2) {
        this.type = string2;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.type;
        String string4 = this.title;
        String string5 = this.desc;
        String string6 = this.buttonText;
        String string7 = this.h5Link;
        String string8 = this.deeplink;
        MbAdImage mbAdImage = this.image;
        MbAdVideo mbAdVideo = this.video;
        boolean bl = this.downloadMaterialSuccess;
        RecommendInfo recommendInfo = this.psRecommendInfo;
        PsLinkAdPlan psLinkAdPlan = this.psLinkAdPlan;
        String string9 = this.psLink;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AdMaterialList(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", type=");
        stringBuilder.append(string3);
        stringBuilder.append(", title=");
        stringBuilder.append(string4);
        stringBuilder.append(", desc=");
        stringBuilder.append(string5);
        stringBuilder.append(", buttonText=");
        stringBuilder.append(string6);
        stringBuilder.append(", h5Link=");
        stringBuilder.append(string7);
        stringBuilder.append(", deeplink=");
        stringBuilder.append(string8);
        stringBuilder.append(", image=");
        stringBuilder.append(mbAdImage);
        stringBuilder.append(", video=");
        stringBuilder.append(mbAdVideo);
        stringBuilder.append(", downloadMaterialSuccess=");
        stringBuilder.append(bl);
        stringBuilder.append(", psRecommendInfo=");
        stringBuilder.append(recommendInfo);
        stringBuilder.append(", psLinkAdPlan=");
        stringBuilder.append(psLinkAdPlan);
        stringBuilder.append(", psLink=");
        stringBuilder.append(string9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.id;
        parcel.writeString((String)object);
        object = this.type;
        parcel.writeString((String)object);
        object = this.title;
        parcel.writeString((String)object);
        object = this.desc;
        parcel.writeString((String)object);
        object = this.buttonText;
        parcel.writeString((String)object);
        object = this.h5Link;
        parcel.writeString((String)object);
        object = this.deeplink;
        parcel.writeString((String)object);
        object = this.image;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((MbAdImage)object).writeToParcel(parcel, n8);
        }
        object = this.video;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((MbAdVideo)object).writeToParcel(parcel, n8);
        }
        int n10 = this.downloadMaterialSuccess;
        parcel.writeInt(n10);
        object = this.psRecommendInfo;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((RecommendInfo)object).writeToParcel(parcel, n8);
        }
        object = this.psLinkAdPlan;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((PsLinkAdPlan)object).writeToParcel(parcel, n8);
        }
        String string2 = this.psLink;
        parcel.writeString(string2);
    }
}

