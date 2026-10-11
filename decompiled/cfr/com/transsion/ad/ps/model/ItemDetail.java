/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.ps.model.ItemDetail$a;
import com.transsion.ad.ps.model.SafeTag;
import com.transsion.ad.ps.model.Tag;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ItemDetail
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String downloadCount;
    private String iconUrl;
    private String img0;
    private String img1;
    private String img2;
    private String img3;
    private String img4;
    private Integer isOffer;
    private String itemID;
    private String lan;
    private String name;
    private String packageName;
    private List safeTagList;
    private Integer safetyStyle;
    private String score;
    private List screenshotMode;
    private String simpleDescription;
    private String sourceSize;
    private String star;
    private List tagList;
    private String versionCode;

    static {
        ItemDetail$a itemDetail$a = new ItemDetail$a();
        CREATOR = itemDetail$a;
    }

    public ItemDetail(String string2, String string3, String string4, String string5, String string6, String string7, String string8, Integer n8, String string9, String string10, String string11, String string12, List list2, List list3, Integer n9, String string13, List list4, String string14, String string15, String string16, String string17) {
        this.downloadCount = string2;
        this.iconUrl = string3;
        this.img0 = string4;
        this.img1 = string5;
        this.img2 = string6;
        this.img3 = string7;
        this.img4 = string8;
        this.isOffer = n8;
        this.itemID = string9;
        this.lan = string10;
        this.name = string11;
        this.packageName = string12;
        this.safeTagList = list2;
        this.tagList = list3;
        this.safetyStyle = n9;
        this.score = string13;
        this.screenshotMode = list4;
        this.simpleDescription = string14;
        this.sourceSize = string15;
        this.star = string16;
        this.versionCode = string17;
    }

    public static /* synthetic */ ItemDetail copy$default(ItemDetail itemDetail, String string2, String string3, String string4, String string5, String string6, String string7, String string8, Integer n8, String string9, String string10, String string11, String string12, List list2, List list3, Integer object, String object2, List object3, String object4, String object5, String object6, String string13, int n9, Object object7) {
        ItemDetail itemDetail2 = itemDetail;
        int n10 = n9;
        int n11 = n9 & 1;
        String string14 = n11 != 0 ? itemDetail.downloadCount : string2;
        int n12 = n10 & 2;
        String string15 = n12 != 0 ? itemDetail2.iconUrl : string3;
        int n13 = n10 & 4;
        String string16 = n13 != 0 ? itemDetail2.img0 : string4;
        int n14 = n10 & 8;
        String string17 = n14 != 0 ? itemDetail2.img1 : string5;
        int n15 = n10 & 0x10;
        String string18 = n15 != 0 ? itemDetail2.img2 : string6;
        int n16 = n10 & 0x20;
        String string19 = n16 != 0 ? itemDetail2.img3 : string7;
        int n17 = n10 & 0x40;
        String string20 = n17 != 0 ? itemDetail2.img4 : string8;
        int n18 = n10 & 0x80;
        Integer n19 = n18 != 0 ? itemDetail2.isOffer : n8;
        int n20 = n10 & 0x100;
        String string21 = n20 != 0 ? itemDetail2.itemID : string9;
        int n21 = n10 & 0x200;
        String string22 = n21 != 0 ? itemDetail2.lan : string10;
        int n22 = n10 & 0x400;
        String string23 = n22 != 0 ? itemDetail2.name : string11;
        int n23 = n10 & 0x800;
        String string24 = n23 != 0 ? itemDetail2.packageName : string12;
        int n24 = n10 & 0x1000;
        List list4 = n24 != 0 ? itemDetail2.safeTagList : list2;
        int n25 = n10 & 0x2000;
        Object object8 = n25 != 0 ? itemDetail2.tagList : list3;
        list3 = object8;
        n25 = n10 & 0x4000;
        object8 = n25 != 0 ? itemDetail2.safetyStyle : object;
        int n26 = n10 & 0x8000;
        object = object8;
        object8 = n26 != 0 ? itemDetail2.score : object2;
        n26 = n10 & 0x10000;
        object2 = object8;
        object8 = n26 != 0 ? itemDetail2.screenshotMode : object3;
        n26 = n10 & 0x20000;
        object3 = object8;
        object8 = n26 != 0 ? itemDetail2.simpleDescription : object4;
        n26 = n10 & 0x40000;
        object4 = object8;
        object8 = n26 != 0 ? itemDetail2.sourceSize : object5;
        n26 = n10 & 0x80000;
        object5 = object8;
        object8 = n26 != 0 ? itemDetail2.star : object6;
        n26 = 0x100000;
        String string25 = (n10 &= n26) != 0 ? itemDetail2.versionCode : string13;
        string2 = string14;
        string3 = string15;
        string4 = string16;
        string5 = string17;
        string6 = string18;
        string7 = string19;
        string8 = string20;
        n8 = n19;
        string9 = string21;
        string10 = string22;
        string11 = string23;
        string12 = string24;
        list2 = list4;
        object6 = object8;
        string13 = string25;
        return itemDetail.copy(string14, string15, string16, string17, string18, string19, string20, n19, string21, string22, string23, string24, list4, list3, (Integer)object, (String)object2, (List)object3, (String)object4, (String)object5, (String)object8, string25);
    }

    public final String component1() {
        return this.downloadCount;
    }

    public final String component10() {
        return this.lan;
    }

    public final String component11() {
        return this.name;
    }

    public final String component12() {
        return this.packageName;
    }

    public final List component13() {
        return this.safeTagList;
    }

    public final List component14() {
        return this.tagList;
    }

    public final Integer component15() {
        return this.safetyStyle;
    }

    public final String component16() {
        return this.score;
    }

    public final List component17() {
        return this.screenshotMode;
    }

    public final String component18() {
        return this.simpleDescription;
    }

    public final String component19() {
        return this.sourceSize;
    }

    public final String component2() {
        return this.iconUrl;
    }

    public final String component20() {
        return this.star;
    }

    public final String component21() {
        return this.versionCode;
    }

    public final String component3() {
        return this.img0;
    }

    public final String component4() {
        return this.img1;
    }

    public final String component5() {
        return this.img2;
    }

    public final String component6() {
        return this.img3;
    }

    public final String component7() {
        return this.img4;
    }

    public final Integer component8() {
        return this.isOffer;
    }

    public final String component9() {
        return this.itemID;
    }

    public final ItemDetail copy(String string2, String string3, String string4, String string5, String string6, String string7, String string8, Integer n8, String string9, String string10, String string11, String string12, List list2, List list3, Integer n9, String string13, List list4, String string14, String string15, String string16, String string17) {
        ItemDetail itemDetail = new ItemDetail(string2, string3, string4, string5, string6, string7, string8, n8, string9, string10, string11, string12, list2, list3, n9, string13, list4, string14, string15, string16, string17);
        return itemDetail;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ItemDetail;
        if (!bl2) {
            return false;
        }
        object = (ItemDetail)object;
        Object object2 = this.downloadCount;
        Object object3 = ((ItemDetail)object).downloadCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.iconUrl;
        object3 = ((ItemDetail)object).iconUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.img0;
        object3 = ((ItemDetail)object).img0;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.img1;
        object3 = ((ItemDetail)object).img1;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.img2;
        object3 = ((ItemDetail)object).img2;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.img3;
        object3 = ((ItemDetail)object).img3;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.img4;
        object3 = ((ItemDetail)object).img4;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.isOffer;
        object3 = ((ItemDetail)object).isOffer;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.itemID;
        object3 = ((ItemDetail)object).itemID;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.lan;
        object3 = ((ItemDetail)object).lan;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((ItemDetail)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.packageName;
        object3 = ((ItemDetail)object).packageName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.safeTagList;
        object3 = ((ItemDetail)object).safeTagList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.tagList;
        object3 = ((ItemDetail)object).tagList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.safetyStyle;
        object3 = ((ItemDetail)object).safetyStyle;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.score;
        object3 = ((ItemDetail)object).score;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.screenshotMode;
        object3 = ((ItemDetail)object).screenshotMode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.simpleDescription;
        object3 = ((ItemDetail)object).simpleDescription;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.sourceSize;
        object3 = ((ItemDetail)object).sourceSize;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.star;
        object3 = ((ItemDetail)object).star;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.versionCode;
        object = ((ItemDetail)object).versionCode;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDownloadCount() {
        return this.downloadCount;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getImg0() {
        return this.img0;
    }

    public final String getImg1() {
        return this.img1;
    }

    public final String getImg2() {
        return this.img2;
    }

    public final String getImg3() {
        return this.img3;
    }

    public final String getImg4() {
        return this.img4;
    }

    public final String getItemID() {
        return this.itemID;
    }

    public final String getLan() {
        return this.lan;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final List getSafeTagList() {
        return this.safeTagList;
    }

    public final Integer getSafetyStyle() {
        return this.safetyStyle;
    }

    public final String getScore() {
        return this.score;
    }

    public final List getScreenshotMode() {
        return this.screenshotMode;
    }

    public final String getSimpleDescription() {
        return this.simpleDescription;
    }

    public final String getSourceSize() {
        return this.sourceSize;
    }

    public final String getStar() {
        return this.star;
    }

    public final List getTagList() {
        return this.tagList;
    }

    public final String getVersionCode() {
        return this.versionCode;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.downloadCount;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.iconUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.img0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.img1;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.img2;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.img3;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.img4;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.isOffer;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.itemID;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.lan;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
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
        object = this.packageName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.safeTagList;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.tagList;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.safetyStyle;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.score;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.screenshotMode;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.simpleDescription;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.sourceSize;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.star;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.versionCode;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final Integer isOffer() {
        return this.isOffer;
    }

    public final void setDownloadCount(String string2) {
        this.downloadCount = string2;
    }

    public final void setIconUrl(String string2) {
        this.iconUrl = string2;
    }

    public final void setImg0(String string2) {
        this.img0 = string2;
    }

    public final void setImg1(String string2) {
        this.img1 = string2;
    }

    public final void setImg2(String string2) {
        this.img2 = string2;
    }

    public final void setImg3(String string2) {
        this.img3 = string2;
    }

    public final void setImg4(String string2) {
        this.img4 = string2;
    }

    public final void setItemID(String string2) {
        this.itemID = string2;
    }

    public final void setLan(String string2) {
        this.lan = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setOffer(Integer n8) {
        this.isOffer = n8;
    }

    public final void setPackageName(String string2) {
        this.packageName = string2;
    }

    public final void setSafeTagList(List list2) {
        this.safeTagList = list2;
    }

    public final void setSafetyStyle(Integer n8) {
        this.safetyStyle = n8;
    }

    public final void setScore(String string2) {
        this.score = string2;
    }

    public final void setScreenshotMode(List list2) {
        this.screenshotMode = list2;
    }

    public final void setSimpleDescription(String string2) {
        this.simpleDescription = string2;
    }

    public final void setSourceSize(String string2) {
        this.sourceSize = string2;
    }

    public final void setStar(String string2) {
        this.star = string2;
    }

    public final void setTagList(List list2) {
        this.tagList = list2;
    }

    public final void setVersionCode(String string2) {
        this.versionCode = string2;
    }

    public String toString() {
        Object object = this;
        Object object2 = this.downloadCount;
        String string2 = this.iconUrl;
        String string3 = this.img0;
        String string4 = this.img1;
        String string5 = this.img2;
        String string6 = this.img3;
        String string7 = this.img4;
        Integer n8 = this.isOffer;
        String string8 = this.itemID;
        String string9 = this.lan;
        String string10 = this.name;
        String string11 = this.packageName;
        List list2 = this.safeTagList;
        List list3 = this.tagList;
        Integer n9 = this.safetyStyle;
        String string12 = this.score;
        List list4 = this.screenshotMode;
        String string13 = this.simpleDescription;
        String string14 = this.sourceSize;
        String string15 = this.star;
        String string16 = this.versionCode;
        object = new StringBuilder();
        ((StringBuilder)object).append("ItemDetail(downloadCount=");
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(", iconUrl=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", img0=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", img1=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", img2=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", img3=");
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", img4=");
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", isOffer=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", itemID=");
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", lan=");
        ((StringBuilder)object).append(string9);
        ((StringBuilder)object).append(", name=");
        ((StringBuilder)object).append(string10);
        ((StringBuilder)object).append(", packageName=");
        ((StringBuilder)object).append(string11);
        ((StringBuilder)object).append(", safeTagList=");
        ((StringBuilder)object).append(list2);
        ((StringBuilder)object).append(", tagList=");
        ((StringBuilder)object).append(list3);
        ((StringBuilder)object).append(", safetyStyle=");
        object2 = n9;
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", score=");
        object2 = string12;
        ((StringBuilder)object).append(string12);
        ((StringBuilder)object).append(", screenshotMode=");
        object2 = list4;
        ((StringBuilder)object).append(list4);
        ((StringBuilder)object).append(", simpleDescription=");
        object2 = string13;
        ((StringBuilder)object).append(string13);
        ((StringBuilder)object).append(", sourceSize=");
        object2 = string14;
        ((StringBuilder)object).append(string14);
        ((StringBuilder)object).append(", star=");
        object2 = string15;
        ((StringBuilder)object).append(string15);
        ((StringBuilder)object).append(", versionCode=");
        object2 = string16;
        ((StringBuilder)object).append(string16);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Parcelable parcelable;
        int n9;
        int n10;
        Intrinsics.h(parcel, "dest");
        Object object = this.downloadCount;
        parcel.writeString((String)object);
        object = this.iconUrl;
        parcel.writeString((String)object);
        object = this.img0;
        parcel.writeString((String)object);
        object = this.img1;
        parcel.writeString((String)object);
        object = this.img2;
        parcel.writeString((String)object);
        object = this.img3;
        parcel.writeString((String)object);
        object = this.img4;
        parcel.writeString((String)object);
        object = this.isOffer;
        int n11 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            n10 = (Integer)object;
            parcel.writeInt(n10);
        }
        object = this.itemID;
        parcel.writeString((String)object);
        object = this.lan;
        parcel.writeString((String)object);
        object = this.name;
        parcel.writeString((String)object);
        object = this.packageName;
        parcel.writeString((String)object);
        object = this.safeTagList;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            n9 = object.size();
            parcel.writeInt(n9);
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                parcelable = (SafeTag)object.next();
                if (parcelable == null) {
                    parcel.writeInt(0);
                    continue;
                }
                parcel.writeInt(n11);
                ((SafeTag)parcelable).writeToParcel(parcel, n8);
            }
        }
        object = this.tagList;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            n9 = object.size();
            parcel.writeInt(n9);
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                parcelable = (Tag)object.next();
                if (parcelable == null) {
                    parcel.writeInt(0);
                    continue;
                }
                parcel.writeInt(n11);
                ((Tag)parcelable).writeToParcel(parcel, n8);
            }
        }
        Object object2 = this.safetyStyle;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            n8 = (Integer)object2;
            parcel.writeInt(n8);
        }
        object2 = this.score;
        parcel.writeString((String)object2);
        object2 = this.screenshotMode;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            n10 = object2.size();
            parcel.writeInt(n10);
            object2 = object2.iterator();
            while ((n10 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object = (Integer)object2.next();
                if (object == null) {
                    parcel.writeInt(0);
                    continue;
                }
                parcel.writeInt(n11);
                n10 = (Integer)object;
                parcel.writeInt(n10);
            }
        }
        object2 = this.simpleDescription;
        parcel.writeString((String)object2);
        object2 = this.sourceSize;
        parcel.writeString((String)object2);
        object2 = this.star;
        parcel.writeString((String)object2);
        object2 = this.versionCode;
        parcel.writeString((String)object2);
    }
}

