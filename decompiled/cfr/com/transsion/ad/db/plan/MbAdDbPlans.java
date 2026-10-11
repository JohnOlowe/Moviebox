/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.plan;

import androidx.compose.foundation.e;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MbAdDbPlans
implements Serializable {
    private String adMaterialList;
    private String adPlanCreateTime;
    private String adPlanUpdateTime;
    private String adShowLevel;
    private String adSource;
    private String advertiserAvatar;
    private String advertiserAvatarPath;
    private String advertiserName;
    private String appSizeDesc;
    private String appStarDesc;
    private Double bidEcpmCent;
    private List brand;
    private List country;
    private final String countryCode;
    private String ctxAttributeConfig;
    private String ctxDisableExpr;
    private String ctxEnableExpr;
    private List denyBrand;
    private List denyModel;
    private String dispatchTimeEnd;
    private String dispatchTimeStart;
    private Integer displayTimes;
    private Long ecpmCent;
    private String endTime;
    private String extAdSlot;
    private String extImage;
    private String extraConfig;
    private String filterClientVersion;
    private final boolean h5LinkOpenByCct;
    private final boolean h5LinkPreload;
    private String id;
    private boolean isValid;
    private List model;
    private String name;
    private List scenes;
    private String showDate;
    private Integer showedTimes;
    private Integer sort;
    private String startTime;
    private String version;

    public MbAdDbPlans(String string2, String string3, String string4, String string5, String string6, String string7, Integer n8, Integer n9, String string8, String string9, String string10, String string11, List list2, List list3, List list4, List list5, List list6, List list7, String string12, String string13, String string14, String string15, Integer n10, String string16, String string17, String string18, String string19, String string20, String string21, String string22, String string23, String string24, String string25, String string26, Double d9, Long l8, boolean bl, boolean bl2, boolean bl3, String string27) {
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
        this.brand = list2;
        this.denyBrand = list3;
        this.model = list4;
        this.denyModel = list5;
        this.country = list6;
        this.scenes = list7;
        this.adSource = string12;
        this.extAdSlot = string13;
        this.adMaterialList = string14;
        this.adPlanUpdateTime = string15;
        this.sort = n10;
        this.adShowLevel = string16;
        this.filterClientVersion = string17;
        this.adPlanCreateTime = string18;
        this.appStarDesc = string19;
        this.appSizeDesc = string20;
        this.ctxEnableExpr = string21;
        this.ctxDisableExpr = string22;
        this.ctxAttributeConfig = string23;
        this.dispatchTimeStart = string24;
        this.dispatchTimeEnd = string25;
        this.extImage = string26;
        this.bidEcpmCent = d9;
        this.ecpmCent = l8;
        this.isValid = bl;
        this.h5LinkPreload = bl2;
        this.h5LinkOpenByCct = bl3;
        this.countryCode = string27;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ MbAdDbPlans(String string2, String object, String string3, String string4, String string5, String string6, Integer object2, Integer object3, String object4, String object5, String string7, String string8, List object6, List object7, List list2, List list3, List list4, List list5, String object8, String object9, String string9, String string10, Integer object10, String string11, String object11, String string12, String string13, String string14, String string15, String string16, String string17, String string18, String string19, String string20, Double object12, Long object13, boolean bl, boolean bl2, boolean bl3, String string21, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        void var117_124;
        void var115_119;
        String string22;
        Object object14;
        Object object15;
        String string23;
        String string24;
        String string25;
        String string26;
        String string27;
        String string28;
        String string29;
        String string30;
        String string31;
        Object object16;
        String string32;
        Object object17;
        String string33;
        String string34;
        Object object18;
        Object object19;
        List list6;
        List list7;
        List list8;
        List list9;
        Object object20;
        Object object21;
        String string35;
        String string36;
        Object object22;
        Object object23;
        Object object24;
        Object object25;
        String string37;
        String string38;
        String string39;
        String string40;
        Object object26;
        void var42_43;
        int n10 = n8;
        int n11 = var42_43;
        int n12 = n8 & 2;
        if (n12 != 0) {
            n12 = 0;
            object26 = null;
        } else {
            object26 = object;
        }
        int n13 = n10 & 4;
        if (n13 != 0) {
            n13 = 0;
            string40 = null;
        } else {
            string40 = string3;
        }
        int n14 = n10 & 8;
        if (n14 != 0) {
            n14 = 0;
            string39 = null;
        } else {
            string39 = string4;
        }
        int n15 = n10 & 0x10;
        if (n15 != 0) {
            n15 = 0;
            string38 = null;
        } else {
            string38 = string5;
        }
        int n16 = n10 & 0x20;
        if (n16 != 0) {
            n16 = 0;
            string37 = null;
        } else {
            string37 = string6;
        }
        int n17 = n10 & 0x40;
        if (n17 != 0) {
            n17 = 0;
            object25 = null;
        } else {
            object25 = object2;
        }
        int n18 = n10 & 0x80;
        if (n18 != 0) {
            n18 = 0;
            object24 = null;
        } else {
            object24 = object3;
        }
        int n19 = n10 & 0x100;
        if (n19 != 0) {
            n19 = 0;
            object23 = null;
        } else {
            object23 = object4;
        }
        int n20 = n10 & 0x200;
        if (n20 != 0) {
            n20 = 0;
            object22 = null;
        } else {
            object22 = object5;
        }
        int n21 = n10 & 0x400;
        if (n21 != 0) {
            n21 = 0;
            string36 = null;
        } else {
            string36 = string7;
        }
        int n22 = n10 & 0x800;
        if (n22 != 0) {
            n22 = 0;
            string35 = null;
        } else {
            string35 = string8;
        }
        int n23 = n10 & 0x1000;
        if (n23 != 0) {
            n23 = 0;
            object21 = null;
        } else {
            object21 = object6;
        }
        int n24 = n10 & 0x2000;
        if (n24 != 0) {
            n24 = 0;
            object20 = null;
        } else {
            object20 = object7;
        }
        int n25 = n10 & 0x4000;
        if (n25 != 0) {
            n25 = 0;
            list9 = null;
        } else {
            list9 = list2;
        }
        int n26 = n10 & 0x8000;
        if (n26 != 0) {
            n26 = 0;
            list8 = null;
        } else {
            list8 = list3;
        }
        int n27 = n10 & 0x10000;
        if (n27 != 0) {
            n27 = 0;
            list7 = null;
        } else {
            list7 = list4;
        }
        int n28 = n10 & 0x20000;
        if (n28 != 0) {
            n28 = 0;
            list6 = null;
        } else {
            list6 = list5;
        }
        int n29 = n10 & 0x40000;
        if (n29 != 0) {
            n29 = 0;
            object19 = null;
        } else {
            object19 = object8;
        }
        int n30 = n10 & 0x80000;
        if (n30 != 0) {
            n30 = 0;
            object18 = null;
        } else {
            object18 = object9;
        }
        int n31 = n10 & 0x100000;
        if (n31 != 0) {
            n31 = 0;
            string34 = null;
        } else {
            string34 = string9;
        }
        int n32 = n10 & 0x200000;
        if (n32 != 0) {
            n32 = 0;
            string33 = null;
        } else {
            string33 = string10;
        }
        int n33 = n10 & 0x400000;
        if (n33 != 0) {
            n33 = -1 >>> 1;
            object17 = n33;
        } else {
            object17 = object10;
        }
        int n34 = n10 & 0x800000;
        if (n34 != 0) {
            n34 = 0;
            string32 = null;
        } else {
            string32 = string11;
        }
        int n35 = n10 & 0x1000000;
        if (n35 != 0) {
            n35 = 0;
            object16 = null;
        } else {
            object16 = object11;
        }
        int n36 = n10 & 0x2000000;
        if (n36 != 0) {
            n36 = 0;
            string31 = null;
        } else {
            string31 = string12;
        }
        int n37 = n10 & 0x4000000;
        if (n37 != 0) {
            n37 = 0;
            string30 = null;
        } else {
            string30 = string13;
        }
        int n38 = n10 & 0x8000000;
        if (n38 != 0) {
            n38 = 0;
            string29 = null;
        } else {
            string29 = string14;
        }
        int n39 = n10 & 0x10000000;
        if (n39 != 0) {
            n39 = 0;
            string28 = null;
        } else {
            string28 = string15;
        }
        int n40 = n10 & 0x20000000;
        if (n40 != 0) {
            n40 = 0;
            string27 = null;
        } else {
            string27 = string16;
        }
        int n41 = n10 & 0x40000000;
        if (n41 != 0) {
            n41 = 0;
            string26 = null;
        } else {
            string26 = string17;
        }
        int n42 = -1 << -1;
        if ((n10 &= n42) != 0) {
            n10 = 0;
            string25 = null;
        } else {
            string25 = string18;
        }
        n42 = n11 & 1;
        if (n42 != 0) {
            n42 = 0;
            string24 = null;
        } else {
            string24 = string19;
        }
        int n43 = n11 & 2;
        if (n43 != 0) {
            n43 = 0;
            string23 = null;
        } else {
            string23 = string20;
        }
        int n44 = n11 & 4;
        if (n44 != 0) {
            n44 = 0;
            object15 = null;
        } else {
            object15 = object12;
        }
        int n45 = n11 & 8;
        if (n45 != 0) {
            n45 = 0;
            object14 = null;
        } else {
            object14 = object13;
        }
        int n46 = n11 & 0x10;
        boolean bl4 = false;
        if (n46 != 0) {
            boolean bl5 = false;
        } else {
            boolean bl6 = bl;
        }
        int n47 = n11 & 0x20;
        if (n47 != 0) {
            boolean bl7 = false;
        } else {
            boolean bl8 = bl2;
        }
        int n48 = n11 & 0x40;
        if (n48 == 0) {
            bl4 = bl3;
        }
        if ((n11 &= 0x80) != 0) {
            n11 = 0;
            string22 = null;
        } else {
            string22 = string21;
        }
        object = this;
        string3 = string2;
        string4 = object26;
        string5 = string40;
        string6 = string39;
        object2 = string38;
        object3 = string37;
        object4 = object25;
        object5 = object24;
        string7 = object23;
        string8 = object22;
        object6 = string36;
        object7 = string35;
        list2 = object21;
        list3 = object20;
        list4 = list9;
        list5 = list8;
        object8 = list7;
        object9 = list6;
        string9 = object19;
        string10 = object18;
        object10 = string34;
        string11 = string33;
        object11 = object17;
        string12 = string32;
        string13 = object16;
        string14 = string31;
        string15 = string30;
        string16 = string29;
        string17 = string28;
        string18 = string27;
        string19 = string26;
        string20 = string25;
        object12 = string24;
        object13 = string23;
        bl3 = var115_119;
        boolean bl9 = bl4;
        this(string2, (String)object26, string40, string39, string38, string37, (Integer)object25, (Integer)object24, (String)object23, (String)object22, string36, string35, (List)object21, (List)object20, list9, list8, list7, list6, (String)object19, (String)object18, string34, string33, (Integer)object17, string32, (String)object16, string31, string30, string29, string28, string27, string26, string25, string24, string23, (Double)object15, (Long)object14, (boolean)var115_119, (boolean)var117_124, bl4, string22);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ MbAdDbPlans copy$default(MbAdDbPlans mbAdDbPlans, String string2, String string3, String string4, String string5, String string6, String string7, Integer n8, Integer n9, String string8, String string9, String string10, String string11, List list2, List list3, List list4, List list5, List list6, List list7, String object, String object2, String object3, String object4, Integer object5, String object6, String object7, String object8, String object9, String object10, String object11, String object12, String object13, String string12, String string13, String string14, Double object14, Long object15, boolean bl, boolean bl2, boolean bl3, String string15, int n10, int n11, Object object16) {
        String string16;
        void var39_41;
        void var38_39;
        void var42_45;
        void var41_44;
        MbAdDbPlans mbAdDbPlans2 = mbAdDbPlans;
        int bl4 = var41_44;
        int n12 = var42_45;
        int n13 = var41_44 & 1;
        String string17 = n13 != 0 ? mbAdDbPlans.id : string2;
        int n14 = bl4 & 2;
        String string18 = n14 != 0 ? mbAdDbPlans2.version : string3;
        int n15 = bl4 & 4;
        String string19 = n15 != 0 ? mbAdDbPlans2.name : string4;
        int n16 = bl4 & 8;
        String string20 = n16 != 0 ? mbAdDbPlans2.startTime : string5;
        int n17 = bl4 & 0x10;
        String string21 = n17 != 0 ? mbAdDbPlans2.endTime : string6;
        int n18 = bl4 & 0x20;
        String string22 = n18 != 0 ? mbAdDbPlans2.extraConfig : string7;
        int n19 = bl4 & 0x40;
        Integer n20 = n19 != 0 ? mbAdDbPlans2.displayTimes : n8;
        int n21 = bl4 & 0x80;
        Integer n22 = n21 != 0 ? mbAdDbPlans2.showedTimes : n9;
        int n23 = bl4 & 0x100;
        String string23 = n23 != 0 ? mbAdDbPlans2.showDate : string8;
        int n24 = bl4 & 0x200;
        String string24 = n24 != 0 ? mbAdDbPlans2.advertiserName : string9;
        int n25 = bl4 & 0x400;
        String string25 = n25 != 0 ? mbAdDbPlans2.advertiserAvatar : string10;
        int n26 = bl4 & 0x800;
        String string26 = n26 != 0 ? mbAdDbPlans2.advertiserAvatarPath : string11;
        int n27 = bl4 & 0x1000;
        Object object17 = n27 != 0 ? mbAdDbPlans2.brand : list2;
        list2 = object17;
        n27 = bl4 & 0x2000;
        object17 = n27 != 0 ? mbAdDbPlans2.denyBrand : list3;
        list3 = object17;
        n27 = bl4 & 0x4000;
        object17 = n27 != 0 ? mbAdDbPlans2.model : list4;
        int n28 = bl4 & 0x8000;
        list4 = object17;
        object17 = n28 != 0 ? mbAdDbPlans2.denyModel : list5;
        n28 = bl4 & 0x10000;
        list5 = object17;
        object17 = n28 != 0 ? mbAdDbPlans2.country : list6;
        n28 = bl4 & 0x20000;
        list6 = object17;
        object17 = n28 != 0 ? mbAdDbPlans2.scenes : list7;
        n28 = bl4 & 0x40000;
        list7 = object17;
        object17 = n28 != 0 ? mbAdDbPlans2.adSource : object;
        n28 = bl4 & 0x80000;
        object = object17;
        object17 = n28 != 0 ? mbAdDbPlans2.extAdSlot : object2;
        n28 = bl4 & 0x100000;
        object2 = object17;
        object17 = n28 != 0 ? mbAdDbPlans2.adMaterialList : object3;
        n28 = bl4 & 0x200000;
        object3 = object17;
        object17 = n28 != 0 ? mbAdDbPlans2.adPlanUpdateTime : object4;
        n28 = bl4 & 0x400000;
        object4 = object17;
        object17 = n28 != 0 ? mbAdDbPlans2.sort : object5;
        n28 = bl4 & 0x800000;
        object5 = object17;
        object17 = n28 != 0 ? mbAdDbPlans2.adShowLevel : object6;
        n28 = bl4 & 0x1000000;
        object6 = object17;
        object17 = n28 != 0 ? mbAdDbPlans2.filterClientVersion : object7;
        n28 = bl4 & 0x2000000;
        object7 = object17;
        object17 = n28 != 0 ? mbAdDbPlans2.adPlanCreateTime : object8;
        n28 = bl4 & 0x4000000;
        object8 = object17;
        object17 = n28 != 0 ? mbAdDbPlans2.appStarDesc : object9;
        n28 = bl4 & 0x8000000;
        object9 = object17;
        object17 = n28 != 0 ? mbAdDbPlans2.appSizeDesc : object10;
        n28 = bl4 & 0x10000000;
        object10 = object17;
        object17 = n28 != 0 ? mbAdDbPlans2.ctxEnableExpr : object11;
        n28 = bl4 & 0x20000000;
        object11 = object17;
        object17 = n28 != 0 ? mbAdDbPlans2.ctxDisableExpr : object12;
        n28 = bl4 & 0x40000000;
        object12 = object17;
        object17 = n28 != 0 ? mbAdDbPlans2.ctxAttributeConfig : object13;
        n28 = -1 << -1;
        Object object18 = (bl4 &= n28) ? mbAdDbPlans2.dispatchTimeStart : string12;
        n28 = n12 & 1;
        string12 = object18;
        object18 = n28 != 0 ? mbAdDbPlans2.dispatchTimeEnd : string13;
        n28 = n12 & 2;
        string13 = object18;
        object18 = n28 != 0 ? mbAdDbPlans2.extImage : string14;
        n28 = n12 & 4;
        string14 = object18;
        object18 = n28 != 0 ? mbAdDbPlans2.bidEcpmCent : object14;
        n28 = n12 & 8;
        object14 = object18;
        object18 = n28 != 0 ? mbAdDbPlans2.ecpmCent : object15;
        n28 = n12 & 0x10;
        object15 = object18;
        bl4 = n28 != 0 ? (int)mbAdDbPlans2.isValid : (int)bl;
        n28 = n12 & 0x20;
        int bl5 = bl4;
        bl4 = n28 != 0 ? (int)mbAdDbPlans2.h5LinkPreload : var38_39;
        n28 = n12 & 0x40;
        int bl6 = bl4;
        bl4 = n28 != 0 ? (int)mbAdDbPlans2.h5LinkOpenByCct : var39_41;
        String string27 = (n12 &= 0x80) != 0 ? mbAdDbPlans2.countryCode : string16;
        string2 = string17;
        string3 = string18;
        string4 = string19;
        string5 = string20;
        string6 = string21;
        string7 = string22;
        n8 = n20;
        n9 = n22;
        string8 = string23;
        string9 = string24;
        string10 = string25;
        string11 = string26;
        object13 = object17;
        int bl7 = bl4;
        string16 = string27;
        return mbAdDbPlans.copy(string17, string18, string19, string20, string21, string22, n20, n22, string23, string24, string25, string26, list2, list3, list4, list5, list6, list7, (String)object, (String)object2, (String)object3, (String)object4, (Integer)object5, (String)object6, (String)object7, (String)object8, (String)object9, (String)object10, (String)object11, (String)object12, (String)object17, string12, string13, string14, (Double)object14, (Long)object15, (boolean)bl5, (boolean)bl6, (boolean)bl4, string27);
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

    public final List component13() {
        return this.brand;
    }

    public final List component14() {
        return this.denyBrand;
    }

    public final List component15() {
        return this.model;
    }

    public final List component16() {
        return this.denyModel;
    }

    public final List component17() {
        return this.country;
    }

    public final List component18() {
        return this.scenes;
    }

    public final String component19() {
        return this.adSource;
    }

    public final String component2() {
        return this.version;
    }

    public final String component20() {
        return this.extAdSlot;
    }

    public final String component21() {
        return this.adMaterialList;
    }

    public final String component22() {
        return this.adPlanUpdateTime;
    }

    public final Integer component23() {
        return this.sort;
    }

    public final String component24() {
        return this.adShowLevel;
    }

    public final String component25() {
        return this.filterClientVersion;
    }

    public final String component26() {
        return this.adPlanCreateTime;
    }

    public final String component27() {
        return this.appStarDesc;
    }

    public final String component28() {
        return this.appSizeDesc;
    }

    public final String component29() {
        return this.ctxEnableExpr;
    }

    public final String component3() {
        return this.name;
    }

    public final String component30() {
        return this.ctxDisableExpr;
    }

    public final String component31() {
        return this.ctxAttributeConfig;
    }

    public final String component32() {
        return this.dispatchTimeStart;
    }

    public final String component33() {
        return this.dispatchTimeEnd;
    }

    public final String component34() {
        return this.extImage;
    }

    public final Double component35() {
        return this.bidEcpmCent;
    }

    public final Long component36() {
        return this.ecpmCent;
    }

    public final boolean component37() {
        return this.isValid;
    }

    public final boolean component38() {
        return this.h5LinkPreload;
    }

    public final boolean component39() {
        return this.h5LinkOpenByCct;
    }

    public final String component4() {
        return this.startTime;
    }

    public final String component40() {
        return this.countryCode;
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

    public final MbAdDbPlans copy(String string2, String string3, String string4, String string5, String string6, String string7, Integer n8, Integer n9, String string8, String string9, String string10, String string11, List list2, List list3, List list4, List list5, List list6, List list7, String string12, String string13, String string14, String string15, Integer n10, String string16, String string17, String string18, String string19, String string20, String string21, String string22, String string23, String string24, String string25, String string26, Double d9, Long l8, boolean bl, boolean bl2, boolean bl3, String string27) {
        Intrinsics.h(string2, "id");
        MbAdDbPlans mbAdDbPlans = new MbAdDbPlans(string2, string3, string4, string5, string6, string7, n8, n9, string8, string9, string10, string11, list2, list3, list4, list5, list6, list7, string12, string13, string14, string15, n10, string16, string17, string18, string19, string20, string21, string22, string23, string24, string25, string26, d9, l8, bl, bl2, bl3, string27);
        return mbAdDbPlans;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MbAdDbPlans;
        if (!bl2) {
            return false;
        }
        object = (MbAdDbPlans)object;
        Object object2 = this.id;
        Object object3 = ((MbAdDbPlans)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.version;
        object3 = ((MbAdDbPlans)object).version;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((MbAdDbPlans)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.startTime;
        object3 = ((MbAdDbPlans)object).startTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.endTime;
        object3 = ((MbAdDbPlans)object).endTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.extraConfig;
        object3 = ((MbAdDbPlans)object).extraConfig;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.displayTimes;
        object3 = ((MbAdDbPlans)object).displayTimes;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.showedTimes;
        object3 = ((MbAdDbPlans)object).showedTimes;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.showDate;
        object3 = ((MbAdDbPlans)object).showDate;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.advertiserName;
        object3 = ((MbAdDbPlans)object).advertiserName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.advertiserAvatar;
        object3 = ((MbAdDbPlans)object).advertiserAvatar;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.advertiserAvatarPath;
        object3 = ((MbAdDbPlans)object).advertiserAvatarPath;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.brand;
        object3 = ((MbAdDbPlans)object).brand;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.denyBrand;
        object3 = ((MbAdDbPlans)object).denyBrand;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.model;
        object3 = ((MbAdDbPlans)object).model;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.denyModel;
        object3 = ((MbAdDbPlans)object).denyModel;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.country;
        object3 = ((MbAdDbPlans)object).country;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.scenes;
        object3 = ((MbAdDbPlans)object).scenes;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adSource;
        object3 = ((MbAdDbPlans)object).adSource;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.extAdSlot;
        object3 = ((MbAdDbPlans)object).extAdSlot;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adMaterialList;
        object3 = ((MbAdDbPlans)object).adMaterialList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adPlanUpdateTime;
        object3 = ((MbAdDbPlans)object).adPlanUpdateTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.sort;
        object3 = ((MbAdDbPlans)object).sort;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adShowLevel;
        object3 = ((MbAdDbPlans)object).adShowLevel;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.filterClientVersion;
        object3 = ((MbAdDbPlans)object).filterClientVersion;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adPlanCreateTime;
        object3 = ((MbAdDbPlans)object).adPlanCreateTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.appStarDesc;
        object3 = ((MbAdDbPlans)object).appStarDesc;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.appSizeDesc;
        object3 = ((MbAdDbPlans)object).appSizeDesc;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ctxEnableExpr;
        object3 = ((MbAdDbPlans)object).ctxEnableExpr;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ctxDisableExpr;
        object3 = ((MbAdDbPlans)object).ctxDisableExpr;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ctxAttributeConfig;
        object3 = ((MbAdDbPlans)object).ctxAttributeConfig;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.dispatchTimeStart;
        object3 = ((MbAdDbPlans)object).dispatchTimeStart;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.dispatchTimeEnd;
        object3 = ((MbAdDbPlans)object).dispatchTimeEnd;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.extImage;
        object3 = ((MbAdDbPlans)object).extImage;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.bidEcpmCent;
        object3 = ((MbAdDbPlans)object).bidEcpmCent;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ecpmCent;
        object3 = ((MbAdDbPlans)object).ecpmCent;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.isValid;
        boolean bl3 = ((MbAdDbPlans)object).isValid;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.h5LinkPreload;
        bl3 = ((MbAdDbPlans)object).h5LinkPreload;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.h5LinkOpenByCct;
        bl3 = ((MbAdDbPlans)object).h5LinkOpenByCct;
        if (bl2 != bl3) {
            return false;
        }
        object2 = this.countryCode;
        object = ((MbAdDbPlans)object).countryCode;
        boolean bl4 = Intrinsics.c(object2, object);
        if (!bl4) {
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

    public final String getAdSource() {
        return this.adSource;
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

    public final Double getBidEcpmCent() {
        return this.bidEcpmCent;
    }

    public final List getBrand() {
        return this.brand;
    }

    public final List getCountry() {
        return this.country;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCtxAttributeConfig() {
        return this.ctxAttributeConfig;
    }

    public final String getCtxDisableExpr() {
        return this.ctxDisableExpr;
    }

    public final String getCtxEnableExpr() {
        return this.ctxEnableExpr;
    }

    public final List getDenyBrand() {
        return this.denyBrand;
    }

    public final List getDenyModel() {
        return this.denyModel;
    }

    public final String getDispatchTimeEnd() {
        return this.dispatchTimeEnd;
    }

    public final String getDispatchTimeStart() {
        return this.dispatchTimeStart;
    }

    public final Integer getDisplayTimes() {
        return this.displayTimes;
    }

    public final Long getEcpmCent() {
        return this.ecpmCent;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getExtAdSlot() {
        return this.extAdSlot;
    }

    public final String getExtImage() {
        return this.extImage;
    }

    public final String getExtraConfig() {
        return this.extraConfig;
    }

    public final String getFilterClientVersion() {
        return this.filterClientVersion;
    }

    public final boolean getH5LinkOpenByCct() {
        return this.h5LinkOpenByCct;
    }

    public final boolean getH5LinkPreload() {
        return this.h5LinkPreload;
    }

    public final String getId() {
        return this.id;
    }

    public final List getModel() {
        return this.model;
    }

    public final String getName() {
        return this.name;
    }

    public final List getScenes() {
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
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.denyBrand;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.model;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.denyModel;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.country;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.scenes;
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
        object = this.extAdSlot;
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
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ctxEnableExpr;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ctxDisableExpr;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ctxAttributeConfig;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.dispatchTimeStart;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.dispatchTimeEnd;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.extImage;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.bidEcpmCent;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ecpmCent;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.isValid);
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.h5LinkPreload);
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.h5LinkOpenByCct);
        n9 = (n9 + n8) * 31;
        object = this.countryCode;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final boolean isValid() {
        return this.isValid;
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

    public final void setAdSource(String string2) {
        this.adSource = string2;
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

    public final void setBidEcpmCent(Double d9) {
        this.bidEcpmCent = d9;
    }

    public final void setBrand(List list2) {
        this.brand = list2;
    }

    public final void setCountry(List list2) {
        this.country = list2;
    }

    public final void setCtxAttributeConfig(String string2) {
        this.ctxAttributeConfig = string2;
    }

    public final void setCtxDisableExpr(String string2) {
        this.ctxDisableExpr = string2;
    }

    public final void setCtxEnableExpr(String string2) {
        this.ctxEnableExpr = string2;
    }

    public final void setDenyBrand(List list2) {
        this.denyBrand = list2;
    }

    public final void setDenyModel(List list2) {
        this.denyModel = list2;
    }

    public final void setDispatchTimeEnd(String string2) {
        this.dispatchTimeEnd = string2;
    }

    public final void setDispatchTimeStart(String string2) {
        this.dispatchTimeStart = string2;
    }

    public final void setDisplayTimes(Integer n8) {
        this.displayTimes = n8;
    }

    public final void setEcpmCent(Long l8) {
        this.ecpmCent = l8;
    }

    public final void setEndTime(String string2) {
        this.endTime = string2;
    }

    public final void setExtAdSlot(String string2) {
        this.extAdSlot = string2;
    }

    public final void setExtImage(String string2) {
        this.extImage = string2;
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

    public final void setModel(List list2) {
        this.model = list2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setScenes(List list2) {
        this.scenes = list2;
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

    public final void setValid(boolean bl) {
        this.isValid = bl;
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
        List list2 = this.brand;
        List list3 = this.denyBrand;
        List list4 = this.model;
        List list5 = this.denyModel;
        List list6 = this.country;
        List list7 = this.scenes;
        String string11 = this.adSource;
        String string12 = this.extAdSlot;
        String string13 = this.adMaterialList;
        String string14 = this.adPlanUpdateTime;
        Integer n10 = this.sort;
        String string15 = this.adShowLevel;
        String string16 = this.filterClientVersion;
        String string17 = this.adPlanCreateTime;
        String string18 = this.appStarDesc;
        String string19 = this.appSizeDesc;
        String string20 = this.ctxEnableExpr;
        String string21 = this.ctxDisableExpr;
        String string22 = this.ctxAttributeConfig;
        String string23 = this.dispatchTimeStart;
        String string24 = this.dispatchTimeEnd;
        String string25 = this.extImage;
        Double d9 = this.bidEcpmCent;
        Long l8 = this.ecpmCent;
        boolean bl = this.isValid;
        boolean bl2 = this.h5LinkPreload;
        boolean bl3 = this.h5LinkOpenByCct;
        String string26 = this.countryCode;
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("MbAdDbPlans(id=");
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
        ((StringBuilder)serializable).append(list2);
        ((StringBuilder)serializable).append(", denyBrand=");
        ((StringBuilder)serializable).append(list3);
        ((StringBuilder)serializable).append(", model=");
        object = list4;
        ((StringBuilder)serializable).append(list4);
        ((StringBuilder)serializable).append(", denyModel=");
        object = list5;
        ((StringBuilder)serializable).append(list5);
        ((StringBuilder)serializable).append(", country=");
        object = list6;
        ((StringBuilder)serializable).append(list6);
        ((StringBuilder)serializable).append(", scenes=");
        object = list7;
        ((StringBuilder)serializable).append(list7);
        ((StringBuilder)serializable).append(", adSource=");
        object = string11;
        ((StringBuilder)serializable).append(string11);
        ((StringBuilder)serializable).append(", extAdSlot=");
        object = string12;
        ((StringBuilder)serializable).append(string12);
        ((StringBuilder)serializable).append(", adMaterialList=");
        object = string13;
        ((StringBuilder)serializable).append(string13);
        ((StringBuilder)serializable).append(", adPlanUpdateTime=");
        object = string14;
        ((StringBuilder)serializable).append(string14);
        ((StringBuilder)serializable).append(", sort=");
        object = n10;
        ((StringBuilder)serializable).append(n10);
        ((StringBuilder)serializable).append(", adShowLevel=");
        object = string15;
        ((StringBuilder)serializable).append(string15);
        ((StringBuilder)serializable).append(", filterClientVersion=");
        object = string16;
        ((StringBuilder)serializable).append(string16);
        ((StringBuilder)serializable).append(", adPlanCreateTime=");
        object = string17;
        ((StringBuilder)serializable).append(string17);
        ((StringBuilder)serializable).append(", appStarDesc=");
        object = string18;
        ((StringBuilder)serializable).append(string18);
        ((StringBuilder)serializable).append(", appSizeDesc=");
        object = string19;
        ((StringBuilder)serializable).append(string19);
        ((StringBuilder)serializable).append(", ctxEnableExpr=");
        object = string20;
        ((StringBuilder)serializable).append(string20);
        ((StringBuilder)serializable).append(", ctxDisableExpr=");
        object = string21;
        ((StringBuilder)serializable).append(string21);
        ((StringBuilder)serializable).append(", ctxAttributeConfig=");
        object = string22;
        ((StringBuilder)serializable).append(string22);
        ((StringBuilder)serializable).append(", dispatchTimeStart=");
        object = string23;
        ((StringBuilder)serializable).append(string23);
        ((StringBuilder)serializable).append(", dispatchTimeEnd=");
        object = string24;
        ((StringBuilder)serializable).append(string24);
        ((StringBuilder)serializable).append(", extImage=");
        object = string25;
        ((StringBuilder)serializable).append(string25);
        ((StringBuilder)serializable).append(", bidEcpmCent=");
        object = d9;
        ((StringBuilder)serializable).append(d9);
        ((StringBuilder)serializable).append(", ecpmCent=");
        object = l8;
        ((StringBuilder)serializable).append(l8);
        ((StringBuilder)serializable).append(", isValid=");
        ((StringBuilder)serializable).append(bl);
        ((StringBuilder)serializable).append(", h5LinkPreload=");
        ((StringBuilder)serializable).append(bl2);
        ((StringBuilder)serializable).append(", h5LinkOpenByCct=");
        ((StringBuilder)serializable).append(bl3);
        ((StringBuilder)serializable).append(", countryCode=");
        object = string26;
        ((StringBuilder)serializable).append(string26);
        ((StringBuilder)serializable).append(")");
        return ((StringBuilder)serializable).toString();
    }
}

