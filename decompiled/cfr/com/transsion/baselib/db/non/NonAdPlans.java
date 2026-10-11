/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.non;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class NonAdPlans
implements Serializable {
    private String adMaterialList;
    private String adPlanCreateTime;
    private String adPlanUpdateTime;
    private String adShowLevel;
    private String advertiserAvatar;
    private String advertiserAvatarPath;
    private String advertiserName;
    private String appSizeDesc;
    private String appStarDesc;
    private String brand;
    private String country;
    private String denyBrand;
    private String denyModel;
    private Integer displayTimes;
    private String endTime;
    private String extraConfig;
    private String filterClientVersion;
    private String id;
    private String model;
    private String name;
    private String scenes;
    private String showDate;
    private Integer showedTimes;
    private Integer sort;
    private String startTime;
    private String version;

    public NonAdPlans(String string2, String string3, String string4, String string5, String string6, String string7, Integer n8, Integer n9, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, String string16, String string17, String string18, String string19, Integer n10, String string20, String string21, String string22, String string23, String string24) {
        Intrinsics.h(string2, "id");
        this.id = string2;
        this.version = string3;
        this.name = string4;
        this.startTime = string5;
        this.endTime = string6;
        this.extraConfig = string7;
        this.displayTimes = n8;
        this.showedTimes = n9;
        this.showDate = string8;
        this.advertiserName = string9;
        this.advertiserAvatar = string10;
        this.advertiserAvatarPath = string11;
        this.brand = string12;
        this.denyBrand = string13;
        this.model = string14;
        this.denyModel = string15;
        this.country = string16;
        this.scenes = string17;
        this.adMaterialList = string18;
        this.adPlanUpdateTime = string19;
        this.sort = n10;
        this.adShowLevel = string20;
        this.filterClientVersion = string21;
        this.adPlanCreateTime = string22;
        this.appStarDesc = string23;
        this.appSizeDesc = string24;
    }

    public /* synthetic */ NonAdPlans(String string2, String object, String string3, String string4, String string5, String string6, Integer object2, Integer object3, String object4, String object5, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, String string16, Integer object6, String string17, String object7, String string18, String string19, String string20, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string21;
        String string22;
        String string23;
        String string24;
        Integer n9;
        String string25;
        String string26;
        String string27;
        String string28;
        String string29;
        String string30;
        String string31;
        String string32;
        String string33;
        String string34;
        String string35;
        String string36;
        Integer n10;
        Integer n11;
        String string37;
        String string38;
        String string39;
        String string40;
        String string41;
        int n12 = n8;
        int n13 = n8 & 2;
        String string42 = null;
        if (n13 != 0) {
            n13 = 0;
            string41 = null;
        } else {
            string41 = object;
        }
        int n14 = n12 & 4;
        if (n14 != 0) {
            n14 = 0;
            string40 = null;
        } else {
            string40 = string3;
        }
        int n15 = n12 & 8;
        if (n15 != 0) {
            n15 = 0;
            string39 = null;
        } else {
            string39 = string4;
        }
        int n16 = n12 & 0x10;
        if (n16 != 0) {
            n16 = 0;
            string38 = null;
        } else {
            string38 = string5;
        }
        int n17 = n12 & 0x20;
        if (n17 != 0) {
            n17 = 0;
            string37 = null;
        } else {
            string37 = string6;
        }
        int n18 = n12 & 0x40;
        if (n18 != 0) {
            n18 = 0;
            n11 = null;
        } else {
            n11 = object2;
        }
        int n19 = n12 & 0x80;
        if (n19 != 0) {
            n19 = 0;
            n10 = null;
        } else {
            n10 = object3;
        }
        int n20 = n12 & 0x100;
        if (n20 != 0) {
            n20 = 0;
            string36 = null;
        } else {
            string36 = object4;
        }
        int n21 = n12 & 0x200;
        if (n21 != 0) {
            n21 = 0;
            string35 = null;
        } else {
            string35 = object5;
        }
        int n22 = n12 & 0x400;
        if (n22 != 0) {
            n22 = 0;
            string34 = null;
        } else {
            string34 = string7;
        }
        int n23 = n12 & 0x800;
        if (n23 != 0) {
            n23 = 0;
            string33 = null;
        } else {
            string33 = string8;
        }
        int n24 = n12 & 0x1000;
        if (n24 != 0) {
            n24 = 0;
            string32 = null;
        } else {
            string32 = string9;
        }
        int n25 = n12 & 0x2000;
        if (n25 != 0) {
            n25 = 0;
            string31 = null;
        } else {
            string31 = string10;
        }
        int n26 = n12 & 0x4000;
        if (n26 != 0) {
            n26 = 0;
            string30 = null;
        } else {
            string30 = string11;
        }
        int n27 = n12 & 0x8000;
        if (n27 != 0) {
            n27 = 0;
            string29 = null;
        } else {
            string29 = string12;
        }
        int n28 = n12 & 0x10000;
        if (n28 != 0) {
            n28 = 0;
            string28 = null;
        } else {
            string28 = string13;
        }
        int n29 = n12 & 0x20000;
        if (n29 != 0) {
            n29 = 0;
            string27 = null;
        } else {
            string27 = string14;
        }
        int n30 = n12 & 0x40000;
        if (n30 != 0) {
            n30 = 0;
            string26 = null;
        } else {
            string26 = string15;
        }
        int n31 = n12 & 0x80000;
        if (n31 != 0) {
            n31 = 0;
            string25 = null;
        } else {
            string25 = string16;
        }
        int n32 = n12 & 0x100000;
        if (n32 != 0) {
            n32 = -1 >>> 1;
            n9 = n32;
        } else {
            n9 = object6;
        }
        int n33 = n12 & 0x200000;
        if (n33 != 0) {
            n33 = 0;
            string24 = null;
        } else {
            string24 = string17;
        }
        int n34 = n12 & 0x400000;
        if (n34 != 0) {
            n34 = 0;
            string23 = null;
        } else {
            string23 = object7;
        }
        int n35 = n12 & 0x800000;
        if (n35 != 0) {
            n35 = 0;
            string22 = null;
        } else {
            string22 = string18;
        }
        int n36 = n12 & 0x1000000;
        if (n36 != 0) {
            n36 = 0;
            string21 = null;
        } else {
            string21 = string19;
        }
        int n37 = 0x2000000;
        if ((n12 &= n37) == 0) {
            string42 = string20;
        }
        object = this;
        string3 = string2;
        string4 = string41;
        string5 = string40;
        string6 = string39;
        object2 = string38;
        object3 = string37;
        object4 = n11;
        object5 = n10;
        string7 = string36;
        string8 = string35;
        string9 = string34;
        string10 = string33;
        string11 = string32;
        string12 = string31;
        string13 = string30;
        string14 = string29;
        string15 = string28;
        string16 = string27;
        object6 = string26;
        string17 = string25;
        object7 = n9;
        string18 = string24;
        string19 = string23;
        string20 = string22;
        this(string2, string41, string40, string39, string38, string37, n11, n10, string36, string35, string34, string33, string32, string31, string30, string29, string28, string27, string26, string25, n9, string24, string23, string22, string21, string42);
    }

    public static /* synthetic */ NonAdPlans copy$default(NonAdPlans nonAdPlans, String string2, String string3, String string4, String string5, String string6, String string7, Integer n8, Integer n9, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, String string16, String string17, String string18, String string19, Integer object, String object2, String object3, String object4, String object5, String string20, int n10, Object object6) {
        NonAdPlans nonAdPlans2 = nonAdPlans;
        int n11 = n10;
        int n12 = n10 & 1;
        String string21 = n12 != 0 ? nonAdPlans.id : string2;
        int n13 = n11 & 2;
        String string22 = n13 != 0 ? nonAdPlans2.version : string3;
        int n14 = n11 & 4;
        String string23 = n14 != 0 ? nonAdPlans2.name : string4;
        int n15 = n11 & 8;
        String string24 = n15 != 0 ? nonAdPlans2.startTime : string5;
        int n16 = n11 & 0x10;
        String string25 = n16 != 0 ? nonAdPlans2.endTime : string6;
        int n17 = n11 & 0x20;
        String string26 = n17 != 0 ? nonAdPlans2.extraConfig : string7;
        int n18 = n11 & 0x40;
        Integer n19 = n18 != 0 ? nonAdPlans2.displayTimes : n8;
        int n20 = n11 & 0x80;
        Integer n21 = n20 != 0 ? nonAdPlans2.showedTimes : n9;
        int n22 = n11 & 0x100;
        String string27 = n22 != 0 ? nonAdPlans2.showDate : string8;
        int n23 = n11 & 0x200;
        String string28 = n23 != 0 ? nonAdPlans2.advertiserName : string9;
        int n24 = n11 & 0x400;
        String string29 = n24 != 0 ? nonAdPlans2.advertiserAvatar : string10;
        int n25 = n11 & 0x800;
        String string30 = n25 != 0 ? nonAdPlans2.advertiserAvatarPath : string11;
        int n26 = n11 & 0x1000;
        String string31 = n26 != 0 ? nonAdPlans2.brand : string12;
        int n27 = n11 & 0x2000;
        Object object7 = n27 != 0 ? nonAdPlans2.denyBrand : string13;
        string13 = object7;
        n27 = n11 & 0x4000;
        object7 = n27 != 0 ? nonAdPlans2.model : string14;
        int n28 = n11 & 0x8000;
        string14 = object7;
        object7 = n28 != 0 ? nonAdPlans2.denyModel : string15;
        n28 = n11 & 0x10000;
        string15 = object7;
        object7 = n28 != 0 ? nonAdPlans2.country : string16;
        n28 = n11 & 0x20000;
        string16 = object7;
        object7 = n28 != 0 ? nonAdPlans2.scenes : string17;
        n28 = n11 & 0x40000;
        string17 = object7;
        object7 = n28 != 0 ? nonAdPlans2.adMaterialList : string18;
        n28 = n11 & 0x80000;
        string18 = object7;
        object7 = n28 != 0 ? nonAdPlans2.adPlanUpdateTime : string19;
        n28 = n11 & 0x100000;
        string19 = object7;
        object7 = n28 != 0 ? nonAdPlans2.sort : object;
        n28 = n11 & 0x200000;
        object = object7;
        object7 = n28 != 0 ? nonAdPlans2.adShowLevel : object2;
        n28 = n11 & 0x400000;
        object2 = object7;
        object7 = n28 != 0 ? nonAdPlans2.filterClientVersion : object3;
        n28 = n11 & 0x800000;
        object3 = object7;
        object7 = n28 != 0 ? nonAdPlans2.adPlanCreateTime : object4;
        n28 = n11 & 0x1000000;
        object4 = object7;
        object7 = n28 != 0 ? nonAdPlans2.appStarDesc : object5;
        n28 = 0x2000000;
        String string32 = (n11 &= n28) != 0 ? nonAdPlans2.appSizeDesc : string20;
        string2 = string21;
        string3 = string22;
        string4 = string23;
        string5 = string24;
        string6 = string25;
        string7 = string26;
        n8 = n19;
        n9 = n21;
        string8 = string27;
        string9 = string28;
        string10 = string29;
        string11 = string30;
        string12 = string31;
        object5 = object7;
        string20 = string32;
        return nonAdPlans.copy(string21, string22, string23, string24, string25, string26, n19, n21, string27, string28, string29, string30, string31, string13, string14, string15, string16, string17, string18, string19, (Integer)object, (String)object2, (String)object3, (String)object4, (String)object7, string32);
    }

    public final String component1() {
        return this.id;
    }

    public final String component10() {
        return this.advertiserName;
    }

    public final String component11() {
        return this.advertiserAvatar;
    }

    public final String component12() {
        return this.advertiserAvatarPath;
    }

    public final String component13() {
        return this.brand;
    }

    public final String component14() {
        return this.denyBrand;
    }

    public final String component15() {
        return this.model;
    }

    public final String component16() {
        return this.denyModel;
    }

    public final String component17() {
        return this.country;
    }

    public final String component18() {
        return this.scenes;
    }

    public final String component19() {
        return this.adMaterialList;
    }

    public final String component2() {
        return this.version;
    }

    public final String component20() {
        return this.adPlanUpdateTime;
    }

    public final Integer component21() {
        return this.sort;
    }

    public final String component22() {
        return this.adShowLevel;
    }

    public final String component23() {
        return this.filterClientVersion;
    }

    public final String component24() {
        return this.adPlanCreateTime;
    }

    public final String component25() {
        return this.appStarDesc;
    }

    public final String component26() {
        return this.appSizeDesc;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.startTime;
    }

    public final String component5() {
        return this.endTime;
    }

    public final String component6() {
        return this.extraConfig;
    }

    public final Integer component7() {
        return this.displayTimes;
    }

    public final Integer component8() {
        return this.showedTimes;
    }

    public final String component9() {
        return this.showDate;
    }

    public final NonAdPlans copy(String string2, String string3, String string4, String string5, String string6, String string7, Integer n8, Integer n9, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, String string16, String string17, String string18, String string19, Integer n10, String string20, String string21, String string22, String string23, String string24) {
        Intrinsics.h(string2, "id");
        NonAdPlans nonAdPlans = new NonAdPlans(string2, string3, string4, string5, string6, string7, n8, n9, string8, string9, string10, string11, string12, string13, string14, string15, string16, string17, string18, string19, n10, string20, string21, string22, string23, string24);
        return nonAdPlans;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof NonAdPlans;
        if (!bl2) {
            return false;
        }
        object = (NonAdPlans)object;
        Object object2 = this.id;
        Object object3 = ((NonAdPlans)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.version;
        object3 = ((NonAdPlans)object).version;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((NonAdPlans)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.startTime;
        object3 = ((NonAdPlans)object).startTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.endTime;
        object3 = ((NonAdPlans)object).endTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.extraConfig;
        object3 = ((NonAdPlans)object).extraConfig;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.displayTimes;
        object3 = ((NonAdPlans)object).displayTimes;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.showedTimes;
        object3 = ((NonAdPlans)object).showedTimes;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.showDate;
        object3 = ((NonAdPlans)object).showDate;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.advertiserName;
        object3 = ((NonAdPlans)object).advertiserName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.advertiserAvatar;
        object3 = ((NonAdPlans)object).advertiserAvatar;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.advertiserAvatarPath;
        object3 = ((NonAdPlans)object).advertiserAvatarPath;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.brand;
        object3 = ((NonAdPlans)object).brand;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.denyBrand;
        object3 = ((NonAdPlans)object).denyBrand;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.model;
        object3 = ((NonAdPlans)object).model;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.denyModel;
        object3 = ((NonAdPlans)object).denyModel;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.country;
        object3 = ((NonAdPlans)object).country;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.scenes;
        object3 = ((NonAdPlans)object).scenes;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adMaterialList;
        object3 = ((NonAdPlans)object).adMaterialList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adPlanUpdateTime;
        object3 = ((NonAdPlans)object).adPlanUpdateTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.sort;
        object3 = ((NonAdPlans)object).sort;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adShowLevel;
        object3 = ((NonAdPlans)object).adShowLevel;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.filterClientVersion;
        object3 = ((NonAdPlans)object).filterClientVersion;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adPlanCreateTime;
        object3 = ((NonAdPlans)object).adPlanCreateTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.appStarDesc;
        object3 = ((NonAdPlans)object).appStarDesc;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.appSizeDesc;
        object = ((NonAdPlans)object).appSizeDesc;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAdMaterialList() {
        return this.adMaterialList;
    }

    public final String getAdPlanCreateTime() {
        return this.adPlanCreateTime;
    }

    public final String getAdPlanUpdateTime() {
        return this.adPlanUpdateTime;
    }

    public final String getAdShowLevel() {
        return this.adShowLevel;
    }

    public final String getAdvertiserAvatar() {
        return this.advertiserAvatar;
    }

    public final String getAdvertiserAvatarPath() {
        return this.advertiserAvatarPath;
    }

    public final String getAdvertiserName() {
        return this.advertiserName;
    }

    public final String getAppSizeDesc() {
        return this.appSizeDesc;
    }

    public final String getAppStarDesc() {
        return this.appStarDesc;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getDenyBrand() {
        return this.denyBrand;
    }

    public final String getDenyModel() {
        return this.denyModel;
    }

    public final Integer getDisplayTimes() {
        return this.displayTimes;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getExtraConfig() {
        return this.extraConfig;
    }

    public final String getFilterClientVersion() {
        return this.filterClientVersion;
    }

    public final String getId() {
        return this.id;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getName() {
        return this.name;
    }

    public final String getScenes() {
        return this.scenes;
    }

    public final String getShowDate() {
        return this.showDate;
    }

    public final Integer getShowedTimes() {
        return this.showedTimes;
    }

    public final Integer getSort() {
        return this.sort;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int n8;
        String string2 = this.id;
        int n9 = string2.hashCode() * 31;
        Object object = this.version;
        int n10 = 0;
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
        object = this.startTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.endTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.extraConfig;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.displayTimes;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.showedTimes;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.showDate;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.advertiserName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.advertiserAvatar;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.advertiserAvatarPath;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.brand;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.denyBrand;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.model;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.denyModel;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.country;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.scenes;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.adMaterialList;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.adPlanUpdateTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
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
        object = this.adShowLevel;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.filterClientVersion;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.adPlanCreateTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.appStarDesc;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.appSizeDesc;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setAdMaterialList(String string2) {
        this.adMaterialList = string2;
    }

    public final void setAdPlanCreateTime(String string2) {
        this.adPlanCreateTime = string2;
    }

    public final void setAdPlanUpdateTime(String string2) {
        this.adPlanUpdateTime = string2;
    }

    public final void setAdShowLevel(String string2) {
        this.adShowLevel = string2;
    }

    public final void setAdvertiserAvatar(String string2) {
        this.advertiserAvatar = string2;
    }

    public final void setAdvertiserAvatarPath(String string2) {
        this.advertiserAvatarPath = string2;
    }

    public final void setAdvertiserName(String string2) {
        this.advertiserName = string2;
    }

    public final void setAppSizeDesc(String string2) {
        this.appSizeDesc = string2;
    }

    public final void setAppStarDesc(String string2) {
        this.appStarDesc = string2;
    }

    public final void setBrand(String string2) {
        this.brand = string2;
    }

    public final void setCountry(String string2) {
        this.country = string2;
    }

    public final void setDenyBrand(String string2) {
        this.denyBrand = string2;
    }

    public final void setDenyModel(String string2) {
        this.denyModel = string2;
    }

    public final void setDisplayTimes(Integer n8) {
        this.displayTimes = n8;
    }

    public final void setEndTime(String string2) {
        this.endTime = string2;
    }

    public final void setExtraConfig(String string2) {
        this.extraConfig = string2;
    }

    public final void setFilterClientVersion(String string2) {
        this.filterClientVersion = string2;
    }

    public final void setId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.id = string2;
    }

    public final void setModel(String string2) {
        this.model = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setScenes(String string2) {
        this.scenes = string2;
    }

    public final void setShowDate(String string2) {
        this.showDate = string2;
    }

    public final void setShowedTimes(Integer n8) {
        this.showedTimes = n8;
    }

    public final void setSort(Integer n8) {
        this.sort = n8;
    }

    public final void setStartTime(String string2) {
        this.startTime = string2;
    }

    public final void setVersion(String string2) {
        this.version = string2;
    }

    public String toString() {
        Serializable serializable = this;
        Object object = this.id;
        String string2 = this.version;
        String string3 = this.name;
        String string4 = this.startTime;
        String string5 = this.endTime;
        String string6 = this.extraConfig;
        Integer n8 = this.displayTimes;
        Integer n9 = this.showedTimes;
        String string7 = this.showDate;
        String string8 = this.advertiserName;
        String string9 = this.advertiserAvatar;
        String string10 = this.advertiserAvatarPath;
        String string11 = this.brand;
        String string12 = this.denyBrand;
        String string13 = this.model;
        String string14 = this.denyModel;
        String string15 = this.country;
        String string16 = this.scenes;
        String string17 = this.adMaterialList;
        String string18 = this.adPlanUpdateTime;
        Integer n10 = this.sort;
        String string19 = this.adShowLevel;
        String string20 = this.filterClientVersion;
        String string21 = this.adPlanCreateTime;
        String string22 = this.appStarDesc;
        String string23 = this.appSizeDesc;
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("NonAdPlans(id=");
        ((StringBuilder)serializable).append((String)object);
        ((StringBuilder)serializable).append(", version=");
        ((StringBuilder)serializable).append(string2);
        ((StringBuilder)serializable).append(", name=");
        ((StringBuilder)serializable).append(string3);
        ((StringBuilder)serializable).append(", startTime=");
        ((StringBuilder)serializable).append(string4);
        ((StringBuilder)serializable).append(", endTime=");
        ((StringBuilder)serializable).append(string5);
        ((StringBuilder)serializable).append(", extraConfig=");
        ((StringBuilder)serializable).append(string6);
        ((StringBuilder)serializable).append(", displayTimes=");
        ((StringBuilder)serializable).append(n8);
        ((StringBuilder)serializable).append(", showedTimes=");
        ((StringBuilder)serializable).append(n9);
        ((StringBuilder)serializable).append(", showDate=");
        ((StringBuilder)serializable).append(string7);
        ((StringBuilder)serializable).append(", advertiserName=");
        ((StringBuilder)serializable).append(string8);
        ((StringBuilder)serializable).append(", advertiserAvatar=");
        ((StringBuilder)serializable).append(string9);
        ((StringBuilder)serializable).append(", advertiserAvatarPath=");
        ((StringBuilder)serializable).append(string10);
        ((StringBuilder)serializable).append(", brand=");
        ((StringBuilder)serializable).append(string11);
        ((StringBuilder)serializable).append(", denyBrand=");
        ((StringBuilder)serializable).append(string12);
        ((StringBuilder)serializable).append(", model=");
        object = string13;
        ((StringBuilder)serializable).append(string13);
        ((StringBuilder)serializable).append(", denyModel=");
        object = string14;
        ((StringBuilder)serializable).append(string14);
        ((StringBuilder)serializable).append(", country=");
        object = string15;
        ((StringBuilder)serializable).append(string15);
        ((StringBuilder)serializable).append(", scenes=");
        object = string16;
        ((StringBuilder)serializable).append(string16);
        ((StringBuilder)serializable).append(", adMaterialList=");
        object = string17;
        ((StringBuilder)serializable).append(string17);
        ((StringBuilder)serializable).append(", adPlanUpdateTime=");
        object = string18;
        ((StringBuilder)serializable).append(string18);
        ((StringBuilder)serializable).append(", sort=");
        object = n10;
        ((StringBuilder)serializable).append(n10);
        ((StringBuilder)serializable).append(", adShowLevel=");
        object = string19;
        ((StringBuilder)serializable).append(string19);
        ((StringBuilder)serializable).append(", filterClientVersion=");
        object = string20;
        ((StringBuilder)serializable).append(string20);
        ((StringBuilder)serializable).append(", adPlanCreateTime=");
        object = string21;
        ((StringBuilder)serializable).append(string21);
        ((StringBuilder)serializable).append(", appStarDesc=");
        object = string22;
        ((StringBuilder)serializable).append(string22);
        ((StringBuilder)serializable).append(", appSizeDesc=");
        object = string23;
        ((StringBuilder)serializable).append(string23);
        ((StringBuilder)serializable).append(")");
        return ((StringBuilder)serializable).toString();
    }
}

