/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.s;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.ps.model.ItemDetail;
import com.transsion.ad.ps.model.PSAdTypeEnum;
import com.transsion.ad.ps.model.RecommendInfo$a;
import com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RecommendInfo
implements Parcelable,
Serializable {
    public static final Parcelable.Creator CREATOR;
    private String adSource;
    private Integer adType;
    private String attributionLink;
    private String buttonText;
    private String categoryCode;
    private String categoryName;
    private Integer clickMax;
    private String deepLink;
    private ItemDetail detail;
    private int downloadCount;
    private Boolean exists;
    private String gpAttributionLink;
    private String gpLink;
    private String iconUrl;
    private long id;
    private int isOffer;
    private String itemID;
    private String name;
    private String offerDesc;
    private String packageName;
    private transient PalmStoreDownLoadTaskInfo palmStoreDownLoadTaskInfo;
    private transient String placementId;
    private String planName;
    private transient String sceneId;
    private String showAttributionLink;
    private String showContent;
    private String showHours;
    private Integer showMax;
    private int showType;
    private String simpleDescription;
    private long size;
    private String star;
    private transient TAdNativeInfo tAdNativeInfo;
    private String verifyGoogle;
    private int versionCode;
    private String versionName;

    static {
        RecommendInfo$a recommendInfo$a = new RecommendInfo$a();
        CREATOR = recommendInfo$a;
    }

    public RecommendInfo() {
        this(null, null, null, 0, null, null, null, null, null, 0L, null, null, 0, null, 0L, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null);
    }

    public RecommendInfo(String string2, String string3, ItemDetail itemDetail, int n8, String string4, String string5, String string6, String string7, String string8, long l8, String string9, String string10, int n9, String string11, long l9, int n10, int n11, String string12, String string13, Boolean bl, String string14, String string15, String string16, String string17, Integer n12, String string18, String string19, String string20, String string21, Integer n13, Integer n14, String string22) {
        this.categoryCode = string2;
        this.categoryName = string3;
        this.detail = itemDetail;
        this.downloadCount = n8;
        this.iconUrl = string4;
        this.itemID = string5;
        this.offerDesc = string6;
        this.packageName = string7;
        this.simpleDescription = string8;
        this.size = l8;
        this.star = string9;
        this.verifyGoogle = string10;
        this.versionCode = n9;
        this.versionName = string11;
        this.id = l9;
        this.isOffer = n10;
        this.showType = n11;
        this.planName = string12;
        this.name = string13;
        this.exists = bl;
        this.adSource = string14;
        this.buttonText = string15;
        this.gpLink = string16;
        this.showContent = string17;
        this.adType = n12;
        this.deepLink = string18;
        this.attributionLink = string19;
        this.showAttributionLink = string20;
        this.gpAttributionLink = string21;
        this.showMax = n13;
        this.clickMax = n14;
        this.showHours = string22;
    }

    public /* synthetic */ RecommendInfo(String object, String string2, ItemDetail object2, int n8, String string3, String string4, String string5, String string6, String string7, long l8, String string8, String string9, int n9, String string10, long l9, int n10, int n11, String string11, String string12, Boolean object3, String object4, String string13, String string14, String string15, Integer object5, String object6, String string16, String string17, String string18, Integer object7, Integer n12, String object8, int n13, DefaultConstructorMarker defaultConstructorMarker) {
        String string19;
        Integer n14;
        Integer n15;
        String string20;
        String string21;
        String string22;
        String string23;
        Integer n16;
        String string24;
        String string25;
        String string26;
        String string27;
        Boolean bl;
        String string28;
        String string29;
        String string30;
        String string31;
        String string32;
        String string33;
        String string34;
        String string35;
        String string36;
        String string37;
        ItemDetail itemDetail;
        String string38;
        String string39;
        int n17 = n13;
        int n18 = n13 & 1;
        if (n18 != 0) {
            n18 = 0;
            string39 = null;
        } else {
            string39 = object;
        }
        int n19 = n17 & 2;
        if (n19 != 0) {
            n19 = 0;
            string38 = null;
        } else {
            string38 = string2;
        }
        int n20 = n17 & 4;
        if (n20 != 0) {
            n20 = 0;
            itemDetail = null;
        } else {
            itemDetail = object2;
        }
        int n21 = n17 & 8;
        n21 = n21 != 0 ? 0 : n8;
        int n22 = n17 & 0x10;
        if (n22 != 0) {
            n22 = 0;
            string37 = null;
        } else {
            string37 = string3;
        }
        int n23 = n17 & 0x20;
        if (n23 != 0) {
            n23 = 0;
            string36 = null;
        } else {
            string36 = string4;
        }
        int n24 = n17 & 0x40;
        if (n24 != 0) {
            n24 = 0;
            string35 = null;
        } else {
            string35 = string5;
        }
        int n25 = n17 & 0x80;
        if (n25 != 0) {
            n25 = 0;
            string34 = null;
        } else {
            string34 = string6;
        }
        int n26 = n17 & 0x100;
        if (n26 != 0) {
            n26 = 0;
            string33 = null;
        } else {
            string33 = string7;
        }
        int n27 = n17 & 0x200;
        long l10 = n27 != 0 ? 0L : l8;
        n27 = n17 & 0x400;
        if (n27 != 0) {
            n27 = 0;
            string32 = null;
        } else {
            string32 = string8;
        }
        int n28 = n17 & 0x800;
        if (n28 != 0) {
            n28 = 0;
            string31 = null;
        } else {
            string31 = string9;
        }
        int n29 = n17 & 0x1000;
        n29 = n29 != 0 ? 0 : n9;
        int n30 = n17 & 0x2000;
        if (n30 != 0) {
            n30 = 0;
            string30 = null;
        } else {
            string30 = string10;
        }
        int n31 = n17 & 0x4000;
        long l11 = n31 != 0 ? 0L : l9;
        n31 = 0x8000 & n17;
        n31 = n31 != 0 ? 0 : n10;
        int n32 = n17 & 0x10000;
        n32 = n32 != 0 ? 0 : n11;
        int n33 = n17 & 0x20000;
        if (n33 != 0) {
            n33 = 0;
            string29 = null;
        } else {
            string29 = string11;
        }
        int n34 = n17 & 0x40000;
        if (n34 != 0) {
            n34 = 0;
            string28 = null;
        } else {
            string28 = string12;
        }
        int n35 = n17 & 0x80000;
        if (n35 != 0) {
            n35 = 0;
            bl = null;
        } else {
            bl = object3;
        }
        int n36 = n17 & 0x100000;
        if (n36 != 0) {
            n36 = 0;
            string27 = null;
        } else {
            string27 = object4;
        }
        int n37 = n17 & 0x200000;
        if (n37 != 0) {
            n37 = 0;
            string26 = null;
        } else {
            string26 = string13;
        }
        int n38 = n17 & 0x400000;
        if (n38 != 0) {
            n38 = 0;
            string25 = null;
        } else {
            string25 = string14;
        }
        int n39 = n17 & 0x800000;
        if (n39 != 0) {
            n39 = 0;
            string24 = null;
        } else {
            string24 = string15;
        }
        int n40 = n17 & 0x1000000;
        if (n40 != 0) {
            n40 = 0;
            n16 = null;
        } else {
            n16 = object5;
        }
        int n41 = n17 & 0x2000000;
        if (n41 != 0) {
            n41 = 0;
            string23 = null;
        } else {
            string23 = object6;
        }
        int n42 = n17 & 0x4000000;
        if (n42 != 0) {
            n42 = 0;
            string22 = null;
        } else {
            string22 = string16;
        }
        int n43 = n17 & 0x8000000;
        if (n43 != 0) {
            n43 = 0;
            string21 = null;
        } else {
            string21 = string17;
        }
        int n44 = n17 & 0x10000000;
        if (n44 != 0) {
            n44 = 0;
            string20 = null;
        } else {
            string20 = string18;
        }
        int n45 = n17 & 0x20000000;
        if (n45 != 0) {
            n45 = 0;
            n15 = null;
        } else {
            n15 = object7;
        }
        int n46 = n17 & 0x40000000;
        if (n46 != 0) {
            n46 = 0;
            n14 = null;
        } else {
            n14 = n12;
        }
        int n47 = -1 << -1;
        if ((n17 &= n47) != 0) {
            n17 = 0;
            string19 = null;
        } else {
            string19 = object8;
        }
        object = this;
        string2 = string39;
        object2 = string38;
        string4 = string37;
        string5 = string36;
        string6 = string35;
        string7 = string34;
        string9 = string32;
        n11 = n31;
        string12 = string29;
        object3 = string28;
        object4 = bl;
        string13 = string27;
        string14 = string26;
        string15 = string25;
        object5 = string24;
        object6 = n16;
        string16 = string23;
        string17 = string22;
        string18 = string21;
        object7 = string20;
        n12 = n15;
        object8 = n14;
        this(string39, string38, itemDetail, n21, string37, string36, string35, string34, string33, l10, string32, string31, n29, string30, l11, n31, n32, string29, string28, bl, string27, string26, string25, string24, n16, string23, string22, string21, string20, n15, n14, string19);
    }

    public static /* synthetic */ RecommendInfo copy$default(RecommendInfo recommendInfo, String string2, String string3, ItemDetail itemDetail, int n8, String string4, String string5, String string6, String string7, String string8, long l8, String string9, String string10, int n9, String string11, long l9, int n10, int n11, String string12, String string13, Boolean object, String object2, String object3, String object4, String object5, Integer object6, String object7, String object8, String object9, String object10, Integer object11, Integer object12, String string14, int n12, Object object13) {
        RecommendInfo recommendInfo2 = recommendInfo;
        int n13 = n12;
        int n14 = n12 & 1;
        String string15 = n14 != 0 ? recommendInfo.categoryCode : string2;
        int n15 = n13 & 2;
        String string16 = n15 != 0 ? recommendInfo2.categoryName : string3;
        int n16 = n13 & 4;
        ItemDetail itemDetail2 = n16 != 0 ? recommendInfo2.detail : itemDetail;
        int n17 = n13 & 8;
        n17 = n17 != 0 ? recommendInfo2.downloadCount : n8;
        int n18 = n13 & 0x10;
        String string17 = n18 != 0 ? recommendInfo2.iconUrl : string4;
        int n19 = n13 & 0x20;
        String string18 = n19 != 0 ? recommendInfo2.itemID : string5;
        int n20 = n13 & 0x40;
        String string19 = n20 != 0 ? recommendInfo2.offerDesc : string6;
        int n21 = n13 & 0x80;
        String string20 = n21 != 0 ? recommendInfo2.packageName : string7;
        int n22 = n13 & 0x100;
        String string21 = n22 != 0 ? recommendInfo2.simpleDescription : string8;
        int n23 = n13 & 0x200;
        long l10 = n23 != 0 ? recommendInfo2.size : l8;
        int n24 = n13 & 0x400;
        String string22 = n24 != 0 ? recommendInfo2.star : string9;
        int n25 = n13 & 0x800;
        String string23 = n25 != 0 ? recommendInfo2.verifyGoogle : string10;
        int n26 = n13 & 0x1000;
        n26 = n26 != 0 ? recommendInfo2.versionCode : n9;
        n9 = n26;
        n26 = n13 & 0x2000;
        Object object14 = n26 != 0 ? recommendInfo2.versionName : string11;
        string11 = object14;
        n26 = n13 & 0x4000;
        string10 = string23;
        long l11 = n26 != 0 ? recommendInfo2.id : l9;
        int n27 = n13 & 0x8000;
        l9 = l11;
        n25 = n27 != 0 ? recommendInfo2.isOffer : n10;
        n26 = 0x10000 & n13;
        n26 = n26 != 0 ? recommendInfo2.showType : n11;
        n27 = n13 & 0x20000;
        n11 = n26;
        object14 = n27 != 0 ? recommendInfo2.planName : string12;
        n27 = n13 & 0x40000;
        string12 = object14;
        object14 = n27 != 0 ? recommendInfo2.name : string13;
        n27 = n13 & 0x80000;
        string13 = object14;
        object14 = n27 != 0 ? recommendInfo2.exists : object;
        n27 = n13 & 0x100000;
        object = object14;
        object14 = n27 != 0 ? recommendInfo2.adSource : object2;
        n27 = n13 & 0x200000;
        object2 = object14;
        object14 = n27 != 0 ? recommendInfo2.buttonText : object3;
        n27 = n13 & 0x400000;
        object3 = object14;
        object14 = n27 != 0 ? recommendInfo2.gpLink : object4;
        n27 = n13 & 0x800000;
        object4 = object14;
        object14 = n27 != 0 ? recommendInfo2.showContent : object5;
        n27 = n13 & 0x1000000;
        object5 = object14;
        object14 = n27 != 0 ? recommendInfo2.adType : object6;
        n27 = n13 & 0x2000000;
        object6 = object14;
        object14 = n27 != 0 ? recommendInfo2.deepLink : object7;
        n27 = n13 & 0x4000000;
        object7 = object14;
        object14 = n27 != 0 ? recommendInfo2.attributionLink : object8;
        n27 = n13 & 0x8000000;
        object8 = object14;
        object14 = n27 != 0 ? recommendInfo2.showAttributionLink : object9;
        n27 = n13 & 0x10000000;
        object9 = object14;
        object14 = n27 != 0 ? recommendInfo2.gpAttributionLink : object10;
        n27 = n13 & 0x20000000;
        object10 = object14;
        object14 = n27 != 0 ? recommendInfo2.showMax : object11;
        n27 = n13 & 0x40000000;
        object11 = object14;
        object14 = n27 != 0 ? recommendInfo2.clickMax : object12;
        n27 = -1 << -1;
        String string24 = (n13 &= n27) != 0 ? recommendInfo2.showHours : string14;
        string2 = string15;
        string3 = string16;
        itemDetail = itemDetail2;
        n8 = n17;
        string4 = string17;
        string5 = string18;
        string6 = string19;
        string7 = string20;
        string8 = string21;
        l8 = l10;
        string9 = string22;
        n10 = n25;
        object12 = object14;
        string14 = string24;
        return recommendInfo.copy(string15, string16, itemDetail2, n17, string17, string18, string19, string20, string21, l10, string22, string10, n9, string11, l9, n25, n11, string12, string13, (Boolean)object, (String)object2, (String)object3, (String)object4, (String)object5, (Integer)object6, (String)object7, (String)object8, (String)object9, (String)object10, (Integer)object11, (Integer)object14, string24);
    }

    public static /* synthetic */ void getPalmStoreDownLoadTaskInfo$annotations() {
    }

    public static /* synthetic */ void getPlacementId$annotations() {
    }

    public static /* synthetic */ void getSceneId$annotations() {
    }

    public static /* synthetic */ void getTAdNativeInfo$annotations() {
    }

    public final String component1() {
        return this.categoryCode;
    }

    public final long component10() {
        return this.size;
    }

    public final String component11() {
        return this.star;
    }

    public final String component12() {
        return this.verifyGoogle;
    }

    public final int component13() {
        return this.versionCode;
    }

    public final String component14() {
        return this.versionName;
    }

    public final long component15() {
        return this.id;
    }

    public final int component16() {
        return this.isOffer;
    }

    public final int component17() {
        return this.showType;
    }

    public final String component18() {
        return this.planName;
    }

    public final String component19() {
        return this.name;
    }

    public final String component2() {
        return this.categoryName;
    }

    public final Boolean component20() {
        return this.exists;
    }

    public final String component21() {
        return this.adSource;
    }

    public final String component22() {
        return this.buttonText;
    }

    public final String component23() {
        return this.gpLink;
    }

    public final String component24() {
        return this.showContent;
    }

    public final Integer component25() {
        return this.adType;
    }

    public final String component26() {
        return this.deepLink;
    }

    public final String component27() {
        return this.attributionLink;
    }

    public final String component28() {
        return this.showAttributionLink;
    }

    public final String component29() {
        return this.gpAttributionLink;
    }

    public final ItemDetail component3() {
        return this.detail;
    }

    public final Integer component30() {
        return this.showMax;
    }

    public final Integer component31() {
        return this.clickMax;
    }

    public final String component32() {
        return this.showHours;
    }

    public final int component4() {
        return this.downloadCount;
    }

    public final String component5() {
        return this.iconUrl;
    }

    public final String component6() {
        return this.itemID;
    }

    public final String component7() {
        return this.offerDesc;
    }

    public final String component8() {
        return this.packageName;
    }

    public final String component9() {
        return this.simpleDescription;
    }

    public final RecommendInfo copy(String string2, String string3, ItemDetail itemDetail, int n8, String string4, String string5, String string6, String string7, String string8, long l8, String string9, String string10, int n9, String string11, long l9, int n10, int n11, String string12, String string13, Boolean bl, String string14, String string15, String string16, String string17, Integer n12, String string18, String string19, String string20, String string21, Integer n13, Integer n14, String string22) {
        RecommendInfo recommendInfo = new RecommendInfo(string2, string3, itemDetail, n8, string4, string5, string6, string7, string8, l8, string9, string10, n9, string11, l9, n10, n11, string12, string13, bl, string14, string15, string16, string17, n12, string18, string19, string20, string21, n13, n14, string22);
        return recommendInfo;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof RecommendInfo;
        if (n8 == 0) {
            return false;
        }
        object = (RecommendInfo)object;
        Object object2 = this.categoryCode;
        Object object3 = ((RecommendInfo)object).categoryCode;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.categoryName;
        object3 = ((RecommendInfo)object).categoryName;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.detail;
        object3 = ((RecommendInfo)object).detail;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.downloadCount;
        int n9 = ((RecommendInfo)object).downloadCount;
        if (n8 != n9) {
            return false;
        }
        object2 = this.iconUrl;
        object3 = ((RecommendInfo)object).iconUrl;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.itemID;
        object3 = ((RecommendInfo)object).itemID;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.offerDesc;
        object3 = ((RecommendInfo)object).offerDesc;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.packageName;
        object3 = ((RecommendInfo)object).packageName;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.simpleDescription;
        object3 = ((RecommendInfo)object).simpleDescription;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        long l8 = this.size;
        long l9 = ((RecommendInfo)object).size;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        object2 = this.star;
        object3 = ((RecommendInfo)object).star;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.verifyGoogle;
        object3 = ((RecommendInfo)object).verifyGoogle;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.versionCode;
        n9 = ((RecommendInfo)object).versionCode;
        if (n8 != n9) {
            return false;
        }
        object2 = this.versionName;
        object3 = ((RecommendInfo)object).versionName;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        l8 = this.id;
        l9 = ((RecommendInfo)object).id;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        n8 = this.isOffer;
        n9 = ((RecommendInfo)object).isOffer;
        if (n8 != n9) {
            return false;
        }
        n8 = this.showType;
        n9 = ((RecommendInfo)object).showType;
        if (n8 != n9) {
            return false;
        }
        object2 = this.planName;
        object3 = ((RecommendInfo)object).planName;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.name;
        object3 = ((RecommendInfo)object).name;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.exists;
        object3 = ((RecommendInfo)object).exists;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.adSource;
        object3 = ((RecommendInfo)object).adSource;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.buttonText;
        object3 = ((RecommendInfo)object).buttonText;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.gpLink;
        object3 = ((RecommendInfo)object).gpLink;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.showContent;
        object3 = ((RecommendInfo)object).showContent;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.adType;
        object3 = ((RecommendInfo)object).adType;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.deepLink;
        object3 = ((RecommendInfo)object).deepLink;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.attributionLink;
        object3 = ((RecommendInfo)object).attributionLink;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.showAttributionLink;
        object3 = ((RecommendInfo)object).showAttributionLink;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.gpAttributionLink;
        object3 = ((RecommendInfo)object).gpAttributionLink;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.showMax;
        object3 = ((RecommendInfo)object).showMax;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.clickMax;
        object3 = ((RecommendInfo)object).clickMax;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.showHours;
        object = ((RecommendInfo)object).showHours;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getAdSource() {
        return this.adSource;
    }

    public final Integer getAdType() {
        return this.adType;
    }

    public final String getAdTypeTxt() {
        int n8;
        Object object = this.adType;
        PSAdTypeEnum pSAdTypeEnum = PSAdTypeEnum.PS_AD_TYPE_USER_ACQUISITION_0;
        int n9 = pSAdTypeEnum.getValue();
        if (object != null && (n8 = ((Integer)object).intValue()) == n9) {
            object = "\u62c9\u65b0";
        } else {
            int n10;
            pSAdTypeEnum = PSAdTypeEnum.PS_AD_TYPE_USER_RETENTION_1;
            n9 = pSAdTypeEnum.getValue();
            object = object != null && (n10 = ((Integer)object).intValue()) == n9 ? "\u62c9\u6d3b" : "\u672a\u77e5\u7c7b\u578b";
        }
        return object;
    }

    public final String getAttributionLink() {
        return this.attributionLink;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getCategoryCode() {
        return this.categoryCode;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final Integer getClickMax() {
        return this.clickMax;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final ItemDetail getDetail() {
        return this.detail;
    }

    public final int getDownloadCount() {
        return this.downloadCount;
    }

    public final Boolean getExists() {
        return this.exists;
    }

    public final String getGpAttributionLink() {
        return this.gpAttributionLink;
    }

    public final String getGpLink() {
        return this.gpLink;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final long getId() {
        return this.id;
    }

    public final String getItemID() {
        return this.itemID;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOfferDesc() {
        return this.offerDesc;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final PalmStoreDownLoadTaskInfo getPalmStoreDownLoadTaskInfo() {
        return this.palmStoreDownLoadTaskInfo;
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public final String getPlanName() {
        return this.planName;
    }

    public final String getSceneId() {
        return this.sceneId;
    }

    public final String getShowAttributionLink() {
        return this.showAttributionLink;
    }

    public final String getShowContent() {
        return this.showContent;
    }

    public final String getShowHours() {
        return this.showHours;
    }

    public final Integer getShowMax() {
        return this.showMax;
    }

    public final int getShowType() {
        return this.showType;
    }

    public final String getSimpleDescription() {
        return this.simpleDescription;
    }

    public final long getSize() {
        return this.size;
    }

    public final String getStar() {
        return this.star;
    }

    public final TAdNativeInfo getTAdNativeInfo() {
        return this.tAdNativeInfo;
    }

    public final String getVerifyGoogle() {
        return this.verifyGoogle;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.categoryCode;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.categoryName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.detail;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((ItemDetail)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.downloadCount;
        n9 = (n9 + n8) * 31;
        object = this.iconUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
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
        object = this.offerDesc;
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
        object = this.simpleDescription;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        long l8 = this.size;
        n8 = s.a(l8);
        n9 = (n9 + n8) * 31;
        object = this.star;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.verifyGoogle;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.versionCode;
        n9 = (n9 + n8) * 31;
        object = this.versionName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        l8 = this.id;
        n8 = s.a(l8);
        n9 = (n9 + n8) * 31;
        n8 = this.isOffer;
        n9 = (n9 + n8) * 31;
        n8 = this.showType;
        n9 = (n9 + n8) * 31;
        object = this.planName;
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
        object = this.exists;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.adSource;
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
        object = this.gpLink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.showContent;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.adType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.attributionLink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.showAttributionLink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.gpAttributionLink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.showMax;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.clickMax;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.showHours;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final int isOffer() {
        return this.isOffer;
    }

    public final void setAdSource(String string2) {
        this.adSource = string2;
    }

    public final void setAdType(Integer n8) {
        this.adType = n8;
    }

    public final void setAttributionLink(String string2) {
        this.attributionLink = string2;
    }

    public final void setButtonText(String string2) {
        this.buttonText = string2;
    }

    public final void setCategoryCode(String string2) {
        this.categoryCode = string2;
    }

    public final void setCategoryName(String string2) {
        this.categoryName = string2;
    }

    public final void setClickMax(Integer n8) {
        this.clickMax = n8;
    }

    public final void setDeepLink(String string2) {
        this.deepLink = string2;
    }

    public final void setDetail(ItemDetail itemDetail) {
        this.detail = itemDetail;
    }

    public final void setDownloadCount(int n8) {
        this.downloadCount = n8;
    }

    public final void setExists(Boolean bl) {
        this.exists = bl;
    }

    public final void setGpAttributionLink(String string2) {
        this.gpAttributionLink = string2;
    }

    public final void setGpLink(String string2) {
        this.gpLink = string2;
    }

    public final void setIconUrl(String string2) {
        this.iconUrl = string2;
    }

    public final void setId(long l8) {
        this.id = l8;
    }

    public final void setItemID(String string2) {
        this.itemID = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setOffer(int n8) {
        this.isOffer = n8;
    }

    public final void setOfferDesc(String string2) {
        this.offerDesc = string2;
    }

    public final void setPackageName(String string2) {
        this.packageName = string2;
    }

    public final void setPalmStoreDownLoadTaskInfo(PalmStoreDownLoadTaskInfo palmStoreDownLoadTaskInfo) {
        this.palmStoreDownLoadTaskInfo = palmStoreDownLoadTaskInfo;
    }

    public final void setPlacementId(String string2) {
        this.placementId = string2;
    }

    public final void setPlanName(String string2) {
        this.planName = string2;
    }

    public final void setSceneId(String string2) {
        this.sceneId = string2;
    }

    public final void setShowAttributionLink(String string2) {
        this.showAttributionLink = string2;
    }

    public final void setShowContent(String string2) {
        this.showContent = string2;
    }

    public final void setShowHours(String string2) {
        this.showHours = string2;
    }

    public final void setShowMax(Integer n8) {
        this.showMax = n8;
    }

    public final void setShowType(int n8) {
        this.showType = n8;
    }

    public final void setSimpleDescription(String string2) {
        this.simpleDescription = string2;
    }

    public final void setSize(long l8) {
        this.size = l8;
    }

    public final void setStar(String string2) {
        this.star = string2;
    }

    public final void setTAdNativeInfo(TAdNativeInfo tAdNativeInfo) {
        this.tAdNativeInfo = tAdNativeInfo;
    }

    public final void setVerifyGoogle(String string2) {
        this.verifyGoogle = string2;
    }

    public final void setVersionCode(int n8) {
        this.versionCode = n8;
    }

    public final void setVersionName(String string2) {
        this.versionName = string2;
    }

    public String toString() {
        Serializable serializable = this;
        Object object = this.categoryCode;
        String string2 = this.categoryName;
        ItemDetail itemDetail = this.detail;
        int n8 = this.downloadCount;
        String string3 = this.iconUrl;
        String string4 = this.itemID;
        String string5 = this.offerDesc;
        String string6 = this.packageName;
        String string7 = this.simpleDescription;
        long l8 = this.size;
        String string8 = this.star;
        String string9 = this.verifyGoogle;
        int n9 = this.versionCode;
        String string10 = this.versionName;
        int n10 = n9;
        String string11 = string10;
        long l9 = this.id;
        n9 = this.isOffer;
        int n11 = this.showType;
        String string12 = this.planName;
        String string13 = this.name;
        Boolean bl = this.exists;
        String string14 = this.adSource;
        String string15 = this.buttonText;
        String string16 = this.gpLink;
        String string17 = this.showContent;
        Integer n12 = this.adType;
        String string18 = this.deepLink;
        String string19 = this.attributionLink;
        String string20 = this.showAttributionLink;
        String string21 = this.gpAttributionLink;
        Integer n13 = this.showMax;
        Integer n14 = this.clickMax;
        string10 = this.showHours;
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("RecommendInfo(categoryCode=");
        ((StringBuilder)serializable).append((String)object);
        ((StringBuilder)serializable).append(", categoryName=");
        ((StringBuilder)serializable).append(string2);
        ((StringBuilder)serializable).append(", detail=");
        ((StringBuilder)serializable).append(itemDetail);
        ((StringBuilder)serializable).append(", downloadCount=");
        ((StringBuilder)serializable).append(n8);
        ((StringBuilder)serializable).append(", iconUrl=");
        ((StringBuilder)serializable).append(string3);
        ((StringBuilder)serializable).append(", itemID=");
        ((StringBuilder)serializable).append(string4);
        ((StringBuilder)serializable).append(", offerDesc=");
        ((StringBuilder)serializable).append(string5);
        ((StringBuilder)serializable).append(", packageName=");
        ((StringBuilder)serializable).append(string6);
        ((StringBuilder)serializable).append(", simpleDescription=");
        ((StringBuilder)serializable).append(string7);
        ((StringBuilder)serializable).append(", size=");
        ((StringBuilder)serializable).append(l8);
        ((StringBuilder)serializable).append(", star=");
        ((StringBuilder)serializable).append(string8);
        ((StringBuilder)serializable).append(", verifyGoogle=");
        ((StringBuilder)serializable).append(string9);
        ((StringBuilder)serializable).append(", versionCode=");
        ((StringBuilder)serializable).append(n10);
        ((StringBuilder)serializable).append(", versionName=");
        object = string11;
        ((StringBuilder)serializable).append(string11);
        ((StringBuilder)serializable).append(", id=");
        ((StringBuilder)serializable).append(l9);
        ((StringBuilder)serializable).append(", isOffer=");
        ((StringBuilder)serializable).append(n9);
        ((StringBuilder)serializable).append(", showType=");
        ((StringBuilder)serializable).append(n11);
        ((StringBuilder)serializable).append(", planName=");
        object = string12;
        ((StringBuilder)serializable).append(string12);
        ((StringBuilder)serializable).append(", name=");
        object = string13;
        ((StringBuilder)serializable).append(string13);
        ((StringBuilder)serializable).append(", exists=");
        object = bl;
        ((StringBuilder)serializable).append(bl);
        ((StringBuilder)serializable).append(", adSource=");
        object = string14;
        ((StringBuilder)serializable).append(string14);
        ((StringBuilder)serializable).append(", buttonText=");
        object = string15;
        ((StringBuilder)serializable).append(string15);
        ((StringBuilder)serializable).append(", gpLink=");
        object = string16;
        ((StringBuilder)serializable).append(string16);
        ((StringBuilder)serializable).append(", showContent=");
        object = string17;
        ((StringBuilder)serializable).append(string17);
        ((StringBuilder)serializable).append(", adType=");
        object = n12;
        ((StringBuilder)serializable).append(n12);
        ((StringBuilder)serializable).append(", deepLink=");
        object = string18;
        ((StringBuilder)serializable).append(string18);
        ((StringBuilder)serializable).append(", attributionLink=");
        object = string19;
        ((StringBuilder)serializable).append(string19);
        ((StringBuilder)serializable).append(", showAttributionLink=");
        object = string20;
        ((StringBuilder)serializable).append(string20);
        ((StringBuilder)serializable).append(", gpAttributionLink=");
        object = string21;
        ((StringBuilder)serializable).append(string21);
        ((StringBuilder)serializable).append(", showMax=");
        object = n13;
        ((StringBuilder)serializable).append(n13);
        ((StringBuilder)serializable).append(", clickMax=");
        object = n14;
        ((StringBuilder)serializable).append(n14);
        ((StringBuilder)serializable).append(", showHours=");
        object = string10;
        ((StringBuilder)serializable).append(string10);
        ((StringBuilder)serializable).append(")");
        return ((StringBuilder)serializable).toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.categoryCode;
        parcel.writeString((String)object);
        object = this.categoryName;
        parcel.writeString((String)object);
        object = this.detail;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((ItemDetail)object).writeToParcel(parcel, n8);
        }
        n8 = this.downloadCount;
        parcel.writeInt(n8);
        Object object2 = this.iconUrl;
        parcel.writeString((String)object2);
        object2 = this.itemID;
        parcel.writeString((String)object2);
        object2 = this.offerDesc;
        parcel.writeString((String)object2);
        object2 = this.packageName;
        parcel.writeString((String)object2);
        object2 = this.simpleDescription;
        parcel.writeString((String)object2);
        long l8 = this.size;
        parcel.writeLong(l8);
        object2 = this.star;
        parcel.writeString((String)object2);
        object2 = this.verifyGoogle;
        parcel.writeString((String)object2);
        n8 = this.versionCode;
        parcel.writeInt(n8);
        object2 = this.versionName;
        parcel.writeString((String)object2);
        l8 = this.id;
        parcel.writeLong(l8);
        n8 = this.isOffer;
        parcel.writeInt(n8);
        n8 = this.showType;
        parcel.writeInt(n8);
        object2 = this.planName;
        parcel.writeString((String)object2);
        object2 = this.name;
        parcel.writeString((String)object2);
        object2 = this.exists;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object2).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        object2 = this.adSource;
        parcel.writeString((String)object2);
        object2 = this.buttonText;
        parcel.writeString((String)object2);
        object2 = this.gpLink;
        parcel.writeString((String)object2);
        object2 = this.showContent;
        parcel.writeString((String)object2);
        object2 = this.adType;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object2;
            parcel.writeInt(n8);
        }
        object2 = this.deepLink;
        parcel.writeString((String)object2);
        object2 = this.attributionLink;
        parcel.writeString((String)object2);
        object2 = this.showAttributionLink;
        parcel.writeString((String)object2);
        object2 = this.gpAttributionLink;
        parcel.writeString((String)object2);
        object2 = this.showMax;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object2;
            parcel.writeInt(n8);
        }
        object2 = this.clickMax;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object2;
            parcel.writeInt(n8);
        }
        object2 = this.showHours;
        parcel.writeString((String)object2);
    }
}

