/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans$a;
import com.transsion.ad.monopoly.model.CtxAttributeConfig;
import com.transsion.ad.monopoly.model.MbAdImage;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AdPlans
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List adMaterialList;
    private final String adPlanCreateTime;
    private final String adPlanUpdateTime;
    private final String adShowLevel;
    private String adSource;
    private String advertiserAvatar;
    private String advertiserAvatarPath;
    private String advertiserName;
    private final String appSizeDesc;
    private final String appStarDesc;
    private Double bidEcpmCent;
    private final List brand;
    private final List country;
    private String countryCode;
    private CtxAttributeConfig ctxAttributeConfig;
    private final String ctxDisableExpr;
    private final String ctxEnableExpr;
    private final List denyBrand;
    private final List denyModel;
    private String dispatchTimeEnd;
    private String dispatchTimeStart;
    private final Integer displayTimes;
    private Long ecpmCent;
    private final String endTime;
    private String extAdSlot;
    private MbAdImage extImage;
    private final String extraConfig;
    private final String filterClientVersion;
    private final boolean h5LinkOpenByCct;
    private final boolean h5LinkPreload;
    private final String id;
    private boolean isValid;
    private final List model;
    private final String name;
    private final List scenes;
    private String showDate;
    private Integer showedTimes;
    private final Integer sort;
    private final String startTime;
    private String version;

    static {
        AdPlans$a adPlans$a = new AdPlans$a();
        CREATOR = adPlans$a;
    }

    public AdPlans() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, -1, 255, null);
    }

    public AdPlans(String string2, String string3, Integer n8, String string4, String string5, String string6, Integer n9, String string7, List list2, Integer n10, List list3, List list4, List list5, List list6, List list7, String string8, String string9, String string10, String string11, List list8, String string12, String string13, String string14, String string15, String string16, String string17, String string18, CtxAttributeConfig ctxAttributeConfig, String string19, String string20, String string21, String string22, MbAdImage mbAdImage, String string23, Double d9, Long l8, boolean bl, boolean bl2, boolean bl3, String string24) {
        this.id = string2;
        this.name = string3;
        this.sort = n8;
        this.advertiserName = string4;
        this.advertiserAvatar = string5;
        this.advertiserAvatarPath = string6;
        this.showedTimes = n9;
        this.showDate = string7;
        this.scenes = list2;
        this.displayTimes = n10;
        this.country = list3;
        this.brand = list4;
        this.denyBrand = list5;
        this.model = list6;
        this.denyModel = list7;
        this.filterClientVersion = string8;
        this.startTime = string9;
        this.endTime = string10;
        this.extraConfig = string11;
        this.adMaterialList = list8;
        this.adPlanCreateTime = string12;
        this.adPlanUpdateTime = string13;
        this.adShowLevel = string14;
        this.appStarDesc = string15;
        this.appSizeDesc = string16;
        this.ctxEnableExpr = string17;
        this.ctxDisableExpr = string18;
        this.ctxAttributeConfig = ctxAttributeConfig;
        this.dispatchTimeStart = string19;
        this.dispatchTimeEnd = string20;
        this.adSource = string21;
        this.extAdSlot = string22;
        this.extImage = mbAdImage;
        this.version = string23;
        this.bidEcpmCent = d9;
        this.ecpmCent = l8;
        this.isValid = bl;
        this.h5LinkPreload = bl2;
        this.h5LinkOpenByCct = bl3;
        this.countryCode = string24;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ AdPlans(String object, String string2, Integer object2, String object3, String string3, String string4, Integer object4, String object5, List object6, Integer object7, List object8, List list2, List list3, List list4, List list5, String object9, String string5, String string6, String string7, List object10, String object11, String string8, String string9, String string10, String string11, String string12, String string13, CtxAttributeConfig object12, String object13, String string14, String string15, String string16, MbAdImage object14, String object15, Double object16, Long number, boolean bl, boolean bl2, boolean bl3, String string17, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        void var118_124;
        void var116_119;
        String string18;
        Number l8;
        Object d9;
        Object string19;
        Object mbAdImage;
        String string20;
        String string21;
        String string22;
        Object string23;
        Object ctxAttributeConfig;
        String string24;
        String string25;
        String string26;
        String string27;
        String string28;
        String string29;
        Object string30;
        Object list6;
        String string31;
        String string32;
        String string33;
        Object string34;
        List list7;
        List list8;
        List list9;
        Object list10;
        Object n10;
        Object list11;
        Object string35;
        Object n11;
        String string36;
        String string37;
        Object string38;
        Object n12;
        String string39;
        Object string40;
        int n13 = n8;
        int n14 = n9;
        int n15 = n8 & 1;
        if (n15 != 0) {
            n15 = 0;
            string40 = null;
        } else {
            string40 = object;
        }
        int n16 = n13 & 2;
        if (n16 != 0) {
            n16 = 0;
            string39 = null;
        } else {
            string39 = string2;
        }
        int n17 = n13 & 4;
        if (n17 != 0) {
            n17 = -1 >>> 1;
            n12 = n17;
        } else {
            n12 = object2;
        }
        int n18 = n13 & 8;
        if (n18 != 0) {
            n18 = 0;
            string38 = null;
        } else {
            string38 = object3;
        }
        int n19 = n13 & 0x10;
        if (n19 != 0) {
            n19 = 0;
            string37 = null;
        } else {
            string37 = string3;
        }
        int n20 = n13 & 0x20;
        if (n20 != 0) {
            n20 = 0;
            string36 = null;
        } else {
            string36 = string4;
        }
        int n21 = n13 & 0x40;
        if (n21 != 0) {
            n21 = 0;
            n11 = null;
        } else {
            n11 = object4;
        }
        int n22 = n13 & 0x80;
        if (n22 != 0) {
            n22 = 0;
            string35 = null;
        } else {
            string35 = object5;
        }
        int n23 = n13 & 0x100;
        if (n23 != 0) {
            n23 = 0;
            list11 = null;
        } else {
            list11 = object6;
        }
        int n24 = n13 & 0x200;
        if (n24 != 0) {
            n24 = 0;
            n10 = null;
        } else {
            n10 = object7;
        }
        int n25 = n13 & 0x400;
        if (n25 != 0) {
            n25 = 0;
            list10 = null;
        } else {
            list10 = object8;
        }
        int n26 = n13 & 0x800;
        if (n26 != 0) {
            n26 = 0;
            list9 = null;
        } else {
            list9 = list2;
        }
        int n27 = n13 & 0x1000;
        if (n27 != 0) {
            n27 = 0;
            list8 = null;
        } else {
            list8 = list3;
        }
        int n28 = n13 & 0x2000;
        if (n28 != 0) {
            n28 = 0;
            list7 = null;
        } else {
            list7 = list4;
        }
        List list12 = list7;
        n28 = n13 & 0x4000;
        if (n28 != 0) {
            n28 = 0;
            list7 = null;
        } else {
            list7 = list5;
        }
        int n29 = n13 & 0x8000;
        if (n29 != 0) {
            n29 = 0;
            string34 = null;
        } else {
            string34 = object9;
        }
        int n30 = n13 & 0x10000;
        if (n30 != 0) {
            n30 = 0;
            string33 = null;
        } else {
            string33 = string5;
        }
        int n31 = n13 & 0x20000;
        if (n31 != 0) {
            n31 = 0;
            string32 = null;
        } else {
            string32 = string6;
        }
        int n32 = n13 & 0x40000;
        if (n32 != 0) {
            n32 = 0;
            string31 = null;
        } else {
            string31 = string7;
        }
        int n33 = n13 & 0x80000;
        if (n33 != 0) {
            n33 = 0;
            list6 = null;
        } else {
            list6 = object10;
        }
        int n34 = n13 & 0x100000;
        if (n34 != 0) {
            n34 = 0;
            string30 = null;
        } else {
            string30 = object11;
        }
        int n35 = n13 & 0x200000;
        if (n35 != 0) {
            n35 = 0;
            string29 = null;
        } else {
            string29 = string8;
        }
        int n36 = n13 & 0x400000;
        if (n36 != 0) {
            n36 = 0;
            string28 = null;
        } else {
            string28 = string9;
        }
        int n37 = n13 & 0x800000;
        if (n37 != 0) {
            n37 = 0;
            string27 = null;
        } else {
            string27 = string10;
        }
        int n38 = n13 & 0x1000000;
        if (n38 != 0) {
            n38 = 0;
            string26 = null;
        } else {
            string26 = string11;
        }
        int n39 = n13 & 0x2000000;
        if (n39 != 0) {
            n39 = 0;
            string25 = null;
        } else {
            string25 = string12;
        }
        int n40 = n13 & 0x4000000;
        if (n40 != 0) {
            n40 = 0;
            string24 = null;
        } else {
            string24 = string13;
        }
        int n41 = n13 & 0x8000000;
        if (n41 != 0) {
            n41 = 0;
            ctxAttributeConfig = null;
        } else {
            ctxAttributeConfig = object12;
        }
        int n42 = n13 & 0x10000000;
        if (n42 != 0) {
            n42 = 0;
            string23 = null;
        } else {
            string23 = object13;
        }
        int n43 = n13 & 0x20000000;
        if (n43 != 0) {
            n43 = 0;
            string22 = null;
        } else {
            string22 = string14;
        }
        int n44 = n13 & 0x40000000;
        if (n44 != 0) {
            n44 = 0;
            string21 = null;
        } else {
            string21 = string15;
        }
        int n45 = -1 << -1;
        if ((n13 &= n45) != 0) {
            n13 = 0;
            string20 = null;
        } else {
            string20 = string16;
        }
        n45 = n14 & 1;
        if (n45 != 0) {
            n45 = 0;
            mbAdImage = null;
        } else {
            mbAdImage = object14;
        }
        int n46 = n14 & 2;
        if (n46 != 0) {
            n46 = 0;
            string19 = null;
        } else {
            string19 = object15;
        }
        int n47 = n14 & 4;
        if (n47 != 0) {
            n47 = 0;
            d9 = null;
        } else {
            d9 = object16;
        }
        int n48 = n14 & 8;
        if (n48 != 0) {
            n48 = 0;
            l8 = null;
        } else {
            l8 = number;
        }
        int bl4 = n14 & 0x10;
        boolean bl5 = false;
        if (bl4 != 0) {
            boolean bl6 = false;
        } else {
            boolean bl7 = bl;
        }
        int n49 = n14 & 0x20;
        if (n49 != 0) {
            boolean bl8 = false;
        } else {
            boolean bl9 = bl2;
        }
        int n50 = n14 & 0x40;
        if (n50 == 0) {
            bl5 = bl3;
        }
        if ((n14 &= 0x80) != 0) {
            n14 = 0;
            string18 = null;
        } else {
            string18 = string17;
        }
        object = this;
        string2 = string40;
        object2 = string39;
        object3 = n12;
        string3 = string38;
        string4 = string37;
        object4 = string36;
        object5 = n11;
        object6 = string35;
        object7 = list11;
        object8 = n10;
        list2 = list10;
        list3 = list9;
        list4 = list8;
        list5 = list12;
        object9 = list7;
        string5 = string34;
        string6 = string33;
        string7 = string32;
        object10 = string31;
        object11 = list6;
        string8 = string30;
        string9 = string29;
        string10 = string28;
        string11 = string27;
        string12 = string26;
        string13 = string25;
        object12 = string24;
        object13 = ctxAttributeConfig;
        string14 = string23;
        string15 = string22;
        string16 = string21;
        object14 = string20;
        object15 = mbAdImage;
        object16 = string19;
        number = d9;
        bl2 = var116_119;
        bl3 = var118_124;
        this((String)string40, string39, (Integer)n12, (String)string38, string37, string36, (Integer)n11, (String)string35, (List)list11, (Integer)n10, (List)list10, list9, list8, list12, list7, (String)string34, string33, string32, string31, (List)list6, (String)string30, string29, string28, string27, string26, string25, string24, (CtxAttributeConfig)ctxAttributeConfig, (String)string23, string22, string21, string20, (MbAdImage)mbAdImage, (String)string19, (Double)d9, (Long)l8, (boolean)var116_119, (boolean)var118_124, bl5, string18);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ AdPlans copy$default(AdPlans adPlans2, String string2, String string3, Integer n8, String string4, String string5, String string6, Integer n9, String string7, List list2, Integer n10, List list3, List list4, List list5, List list6, List list7, String object, String object2, String object3, String object4, List object5, String object6, String object7, String object8, String object9, String object10, String object11, String object12, CtxAttributeConfig object13, String object14, String object15, String object16, String string8, MbAdImage object17, String object18, Double object19, Long object20, boolean bl, boolean bl2, boolean bl3, String string9, int n11, int n12, Object object21) {
        String string10;
        void var39_41;
        void var38_39;
        void var42_45;
        void var41_44;
        AdPlans adPlans3 = adPlans2;
        int bl4 = var41_44;
        int n13 = var42_45;
        int n14 = var41_44 & 1;
        String string11 = n14 != 0 ? adPlans2.id : string2;
        int n15 = bl4 & 2;
        String string12 = n15 != 0 ? adPlans3.name : string3;
        int n16 = bl4 & 4;
        Integer n17 = n16 != 0 ? adPlans3.sort : n8;
        int n18 = bl4 & 8;
        String string13 = n18 != 0 ? adPlans3.advertiserName : string4;
        int n19 = bl4 & 0x10;
        String string14 = n19 != 0 ? adPlans3.advertiserAvatar : string5;
        int n20 = bl4 & 0x20;
        String string15 = n20 != 0 ? adPlans3.advertiserAvatarPath : string6;
        int n21 = bl4 & 0x40;
        Integer n22 = n21 != 0 ? adPlans3.showedTimes : n9;
        int n23 = bl4 & 0x80;
        String string16 = n23 != 0 ? adPlans3.showDate : string7;
        int n24 = bl4 & 0x100;
        List list8 = n24 != 0 ? adPlans3.scenes : list2;
        int n25 = bl4 & 0x200;
        Integer n26 = n25 != 0 ? adPlans3.displayTimes : n10;
        int n27 = bl4 & 0x400;
        List list9 = n27 != 0 ? adPlans3.country : list3;
        int n28 = bl4 & 0x800;
        List list10 = n28 != 0 ? adPlans3.brand : list4;
        int n29 = bl4 & 0x1000;
        Object object22 = n29 != 0 ? adPlans3.denyBrand : list5;
        list5 = object22;
        n29 = bl4 & 0x2000;
        object22 = n29 != 0 ? adPlans3.model : list6;
        list6 = object22;
        n29 = bl4 & 0x4000;
        object22 = n29 != 0 ? adPlans3.denyModel : list7;
        int n30 = bl4 & 0x8000;
        list7 = object22;
        object22 = n30 != 0 ? adPlans3.filterClientVersion : object;
        n30 = bl4 & 0x10000;
        object = object22;
        object22 = n30 != 0 ? adPlans3.startTime : object2;
        n30 = bl4 & 0x20000;
        object2 = object22;
        object22 = n30 != 0 ? adPlans3.endTime : object3;
        n30 = bl4 & 0x40000;
        object3 = object22;
        object22 = n30 != 0 ? adPlans3.extraConfig : object4;
        n30 = bl4 & 0x80000;
        object4 = object22;
        object22 = n30 != 0 ? adPlans3.adMaterialList : object5;
        n30 = bl4 & 0x100000;
        object5 = object22;
        object22 = n30 != 0 ? adPlans3.adPlanCreateTime : object6;
        n30 = bl4 & 0x200000;
        object6 = object22;
        object22 = n30 != 0 ? adPlans3.adPlanUpdateTime : object7;
        n30 = bl4 & 0x400000;
        object7 = object22;
        object22 = n30 != 0 ? adPlans3.adShowLevel : object8;
        n30 = bl4 & 0x800000;
        object8 = object22;
        object22 = n30 != 0 ? adPlans3.appStarDesc : object9;
        n30 = bl4 & 0x1000000;
        object9 = object22;
        object22 = n30 != 0 ? adPlans3.appSizeDesc : object10;
        n30 = bl4 & 0x2000000;
        object10 = object22;
        object22 = n30 != 0 ? adPlans3.ctxEnableExpr : object11;
        n30 = bl4 & 0x4000000;
        object11 = object22;
        object22 = n30 != 0 ? adPlans3.ctxDisableExpr : object12;
        n30 = bl4 & 0x8000000;
        object12 = object22;
        object22 = n30 != 0 ? adPlans3.ctxAttributeConfig : object13;
        n30 = bl4 & 0x10000000;
        object13 = object22;
        object22 = n30 != 0 ? adPlans3.dispatchTimeStart : object14;
        n30 = bl4 & 0x20000000;
        object14 = object22;
        object22 = n30 != 0 ? adPlans3.dispatchTimeEnd : object15;
        n30 = bl4 & 0x40000000;
        object15 = object22;
        object22 = n30 != 0 ? adPlans3.adSource : object16;
        n30 = -1 << -1;
        Object object23 = (bl4 &= n30) ? adPlans3.extAdSlot : string8;
        n30 = n13 & 1;
        string8 = object23;
        object23 = n30 != 0 ? adPlans3.extImage : object17;
        n30 = n13 & 2;
        object17 = object23;
        object23 = n30 != 0 ? adPlans3.version : object18;
        n30 = n13 & 4;
        object18 = object23;
        object23 = n30 != 0 ? adPlans3.bidEcpmCent : object19;
        n30 = n13 & 8;
        object19 = object23;
        object23 = n30 != 0 ? adPlans3.ecpmCent : object20;
        n30 = n13 & 0x10;
        object20 = object23;
        bl4 = n30 != 0 ? (int)adPlans3.isValid : (int)bl;
        n30 = n13 & 0x20;
        int bl5 = bl4;
        bl4 = n30 != 0 ? (int)adPlans3.h5LinkPreload : var38_39;
        n30 = n13 & 0x40;
        int bl6 = bl4;
        bl4 = n30 != 0 ? (int)adPlans3.h5LinkOpenByCct : var39_41;
        String string17 = (n13 &= 0x80) != 0 ? adPlans3.countryCode : string10;
        string2 = string11;
        string3 = string12;
        n8 = n17;
        string4 = string13;
        string5 = string14;
        string6 = string15;
        n9 = n22;
        string7 = string16;
        list2 = list8;
        n10 = n26;
        list3 = list9;
        list4 = list10;
        object16 = object22;
        int bl7 = bl4;
        string10 = string17;
        return adPlans2.copy(string11, string12, n17, string13, string14, string15, n22, string16, list8, n26, list9, list10, list5, list6, list7, (String)object, (String)object2, (String)object3, (String)object4, (List)object5, (String)object6, (String)object7, (String)object8, (String)object9, (String)object10, (String)object11, (String)object12, (CtxAttributeConfig)object13, (String)object14, (String)object15, (String)object22, string8, (MbAdImage)object17, (String)object18, (Double)object19, (Long)object20, (boolean)bl5, (boolean)bl6, (boolean)bl4, string17);
    }

    public final String component1() {
        return this.id;
    }

    public final Integer component10() {
        return this.displayTimes;
    }

    public final List component11() {
        return this.country;
    }

    public final List component12() {
        return this.brand;
    }

    public final List component13() {
        return this.denyBrand;
    }

    public final List component14() {
        return this.model;
    }

    public final List component15() {
        return this.denyModel;
    }

    public final String component16() {
        return this.filterClientVersion;
    }

    public final String component17() {
        return this.startTime;
    }

    public final String component18() {
        return this.endTime;
    }

    public final String component19() {
        return this.extraConfig;
    }

    public final String component2() {
        return this.name;
    }

    public final List component20() {
        return this.adMaterialList;
    }

    public final String component21() {
        return this.adPlanCreateTime;
    }

    public final String component22() {
        return this.adPlanUpdateTime;
    }

    public final String component23() {
        return this.adShowLevel;
    }

    public final String component24() {
        return this.appStarDesc;
    }

    public final String component25() {
        return this.appSizeDesc;
    }

    public final String component26() {
        return this.ctxEnableExpr;
    }

    public final String component27() {
        return this.ctxDisableExpr;
    }

    public final CtxAttributeConfig component28() {
        return this.ctxAttributeConfig;
    }

    public final String component29() {
        return this.dispatchTimeStart;
    }

    public final Integer component3() {
        return this.sort;
    }

    public final String component30() {
        return this.dispatchTimeEnd;
    }

    public final String component31() {
        return this.adSource;
    }

    public final String component32() {
        return this.extAdSlot;
    }

    public final MbAdImage component33() {
        return this.extImage;
    }

    public final String component34() {
        return this.version;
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
        return this.advertiserName;
    }

    public final String component40() {
        return this.countryCode;
    }

    public final String component5() {
        return this.advertiserAvatar;
    }

    public final String component6() {
        return this.advertiserAvatarPath;
    }

    public final Integer component7() {
        return this.showedTimes;
    }

    public final String component8() {
        return this.showDate;
    }

    public final List component9() {
        return this.scenes;
    }

    public final AdPlans copy(String string2, String string3, Integer n8, String string4, String string5, String string6, Integer n9, String string7, List list2, Integer n10, List list3, List list4, List list5, List list6, List list7, String string8, String string9, String string10, String string11, List list8, String string12, String string13, String string14, String string15, String string16, String string17, String string18, CtxAttributeConfig ctxAttributeConfig, String string19, String string20, String string21, String string22, MbAdImage mbAdImage, String string23, Double d9, Long l8, boolean bl, boolean bl2, boolean bl3, String string24) {
        AdPlans adPlans2 = new AdPlans(string2, string3, n8, string4, string5, string6, n9, string7, list2, n10, list3, list4, list5, list6, list7, string8, string9, string10, string11, list8, string12, string13, string14, string15, string16, string17, string18, ctxAttributeConfig, string19, string20, string21, string22, mbAdImage, string23, d9, l8, bl, bl2, bl3, string24);
        return adPlans2;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AdPlans;
        if (!bl2) {
            return false;
        }
        object = (AdPlans)object;
        Object object2 = this.id;
        Object object3 = ((AdPlans)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((AdPlans)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.sort;
        object3 = ((AdPlans)object).sort;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.advertiserName;
        object3 = ((AdPlans)object).advertiserName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.advertiserAvatar;
        object3 = ((AdPlans)object).advertiserAvatar;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.advertiserAvatarPath;
        object3 = ((AdPlans)object).advertiserAvatarPath;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.showedTimes;
        object3 = ((AdPlans)object).showedTimes;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.showDate;
        object3 = ((AdPlans)object).showDate;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.scenes;
        object3 = ((AdPlans)object).scenes;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.displayTimes;
        object3 = ((AdPlans)object).displayTimes;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.country;
        object3 = ((AdPlans)object).country;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.brand;
        object3 = ((AdPlans)object).brand;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.denyBrand;
        object3 = ((AdPlans)object).denyBrand;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.model;
        object3 = ((AdPlans)object).model;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.denyModel;
        object3 = ((AdPlans)object).denyModel;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.filterClientVersion;
        object3 = ((AdPlans)object).filterClientVersion;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.startTime;
        object3 = ((AdPlans)object).startTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.endTime;
        object3 = ((AdPlans)object).endTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.extraConfig;
        object3 = ((AdPlans)object).extraConfig;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adMaterialList;
        object3 = ((AdPlans)object).adMaterialList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adPlanCreateTime;
        object3 = ((AdPlans)object).adPlanCreateTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adPlanUpdateTime;
        object3 = ((AdPlans)object).adPlanUpdateTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adShowLevel;
        object3 = ((AdPlans)object).adShowLevel;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.appStarDesc;
        object3 = ((AdPlans)object).appStarDesc;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.appSizeDesc;
        object3 = ((AdPlans)object).appSizeDesc;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ctxEnableExpr;
        object3 = ((AdPlans)object).ctxEnableExpr;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ctxDisableExpr;
        object3 = ((AdPlans)object).ctxDisableExpr;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ctxAttributeConfig;
        object3 = ((AdPlans)object).ctxAttributeConfig;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.dispatchTimeStart;
        object3 = ((AdPlans)object).dispatchTimeStart;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.dispatchTimeEnd;
        object3 = ((AdPlans)object).dispatchTimeEnd;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adSource;
        object3 = ((AdPlans)object).adSource;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.extAdSlot;
        object3 = ((AdPlans)object).extAdSlot;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.extImage;
        object3 = ((AdPlans)object).extImage;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.version;
        object3 = ((AdPlans)object).version;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.bidEcpmCent;
        object3 = ((AdPlans)object).bidEcpmCent;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ecpmCent;
        object3 = ((AdPlans)object).ecpmCent;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.isValid;
        boolean bl3 = ((AdPlans)object).isValid;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.h5LinkPreload;
        bl3 = ((AdPlans)object).h5LinkPreload;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.h5LinkOpenByCct;
        bl3 = ((AdPlans)object).h5LinkOpenByCct;
        if (bl2 != bl3) {
            return false;
        }
        object2 = this.countryCode;
        object = ((AdPlans)object).countryCode;
        boolean bl4 = Intrinsics.c(object2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final List getAdMaterialList() {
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

    public final CtxAttributeConfig getCtxAttributeConfig() {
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

    public final MbAdImage getExtImage() {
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
        Object object = this.name;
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
        object = this.scenes;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.country;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.filterClientVersion;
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
        object = this.adMaterialList;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.adPlanUpdateTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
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
            n8 = ((CtxAttributeConfig)object).hashCode();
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
        object = this.extImage;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((MbAdImage)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.version;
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

    public final void setAdMaterialList(List list2) {
        this.adMaterialList = list2;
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

    public final void setBidEcpmCent(Double d9) {
        this.bidEcpmCent = d9;
    }

    public final void setCountryCode(String string2) {
        this.countryCode = string2;
    }

    public final void setCtxAttributeConfig(CtxAttributeConfig ctxAttributeConfig) {
        this.ctxAttributeConfig = ctxAttributeConfig;
    }

    public final void setDispatchTimeEnd(String string2) {
        this.dispatchTimeEnd = string2;
    }

    public final void setDispatchTimeStart(String string2) {
        this.dispatchTimeStart = string2;
    }

    public final void setEcpmCent(Long l8) {
        this.ecpmCent = l8;
    }

    public final void setExtAdSlot(String string2) {
        this.extAdSlot = string2;
    }

    public final void setExtImage(MbAdImage mbAdImage) {
        this.extImage = mbAdImage;
    }

    public final void setShowDate(String string2) {
        this.showDate = string2;
    }

    public final void setShowedTimes(Integer n8) {
        this.showedTimes = n8;
    }

    public final void setValid(boolean bl) {
        this.isValid = bl;
    }

    public final void setVersion(String string2) {
        this.version = string2;
    }

    public String toString() {
        Object object = this;
        Object object2 = this.id;
        String string2 = this.name;
        Integer n8 = this.sort;
        String string3 = this.advertiserName;
        String string4 = this.advertiserAvatar;
        String string5 = this.advertiserAvatarPath;
        Integer n9 = this.showedTimes;
        String string6 = this.showDate;
        List list2 = this.scenes;
        Integer n10 = this.displayTimes;
        List list3 = this.country;
        List list4 = this.brand;
        List list5 = this.denyBrand;
        List list6 = this.model;
        List list7 = this.denyModel;
        String string7 = this.filterClientVersion;
        String string8 = this.startTime;
        String string9 = this.endTime;
        String string10 = this.extraConfig;
        List list8 = this.adMaterialList;
        String string11 = this.adPlanCreateTime;
        String string12 = this.adPlanUpdateTime;
        String string13 = this.adShowLevel;
        String string14 = this.appStarDesc;
        String string15 = this.appSizeDesc;
        String string16 = this.ctxEnableExpr;
        String string17 = this.ctxDisableExpr;
        CtxAttributeConfig ctxAttributeConfig = this.ctxAttributeConfig;
        String string18 = this.dispatchTimeStart;
        String string19 = this.dispatchTimeEnd;
        String string20 = this.adSource;
        String string21 = this.extAdSlot;
        MbAdImage mbAdImage = this.extImage;
        String string22 = this.version;
        Double d9 = this.bidEcpmCent;
        Long l8 = this.ecpmCent;
        boolean bl = this.isValid;
        boolean bl2 = this.h5LinkPreload;
        boolean bl3 = this.h5LinkOpenByCct;
        String string23 = this.countryCode;
        object = new StringBuilder();
        ((StringBuilder)object).append("AdPlans(id=");
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(", name=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", sort=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", advertiserName=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", advertiserAvatar=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", advertiserAvatarPath=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", showedTimes=");
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", showDate=");
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", scenes=");
        ((StringBuilder)object).append(list2);
        ((StringBuilder)object).append(", displayTimes=");
        ((StringBuilder)object).append(n10);
        ((StringBuilder)object).append(", country=");
        ((StringBuilder)object).append(list3);
        ((StringBuilder)object).append(", brand=");
        ((StringBuilder)object).append(list4);
        ((StringBuilder)object).append(", denyBrand=");
        ((StringBuilder)object).append(list5);
        ((StringBuilder)object).append(", model=");
        ((StringBuilder)object).append(list6);
        ((StringBuilder)object).append(", denyModel=");
        object2 = list7;
        ((StringBuilder)object).append(list7);
        ((StringBuilder)object).append(", filterClientVersion=");
        object2 = string7;
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", startTime=");
        object2 = string8;
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", endTime=");
        object2 = string9;
        ((StringBuilder)object).append(string9);
        ((StringBuilder)object).append(", extraConfig=");
        object2 = string10;
        ((StringBuilder)object).append(string10);
        ((StringBuilder)object).append(", adMaterialList=");
        object2 = list8;
        ((StringBuilder)object).append(list8);
        ((StringBuilder)object).append(", adPlanCreateTime=");
        object2 = string11;
        ((StringBuilder)object).append(string11);
        ((StringBuilder)object).append(", adPlanUpdateTime=");
        object2 = string12;
        ((StringBuilder)object).append(string12);
        ((StringBuilder)object).append(", adShowLevel=");
        object2 = string13;
        ((StringBuilder)object).append(string13);
        ((StringBuilder)object).append(", appStarDesc=");
        object2 = string14;
        ((StringBuilder)object).append(string14);
        ((StringBuilder)object).append(", appSizeDesc=");
        object2 = string15;
        ((StringBuilder)object).append(string15);
        ((StringBuilder)object).append(", ctxEnableExpr=");
        object2 = string16;
        ((StringBuilder)object).append(string16);
        ((StringBuilder)object).append(", ctxDisableExpr=");
        object2 = string17;
        ((StringBuilder)object).append(string17);
        ((StringBuilder)object).append(", ctxAttributeConfig=");
        object2 = ctxAttributeConfig;
        ((StringBuilder)object).append(ctxAttributeConfig);
        ((StringBuilder)object).append(", dispatchTimeStart=");
        object2 = string18;
        ((StringBuilder)object).append(string18);
        ((StringBuilder)object).append(", dispatchTimeEnd=");
        object2 = string19;
        ((StringBuilder)object).append(string19);
        ((StringBuilder)object).append(", adSource=");
        object2 = string20;
        ((StringBuilder)object).append(string20);
        ((StringBuilder)object).append(", extAdSlot=");
        object2 = string21;
        ((StringBuilder)object).append(string21);
        ((StringBuilder)object).append(", extImage=");
        object2 = mbAdImage;
        ((StringBuilder)object).append(mbAdImage);
        ((StringBuilder)object).append(", version=");
        object2 = string22;
        ((StringBuilder)object).append(string22);
        ((StringBuilder)object).append(", bidEcpmCent=");
        object2 = d9;
        ((StringBuilder)object).append(d9);
        ((StringBuilder)object).append(", ecpmCent=");
        object2 = l8;
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append(", isValid=");
        ((StringBuilder)object).append(bl);
        ((StringBuilder)object).append(", h5LinkPreload=");
        ((StringBuilder)object).append(bl2);
        ((StringBuilder)object).append(", h5LinkOpenByCct=");
        ((StringBuilder)object).append(bl3);
        ((StringBuilder)object).append(", countryCode=");
        object2 = string23;
        ((StringBuilder)object).append(string23);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        int n9;
        Intrinsics.h(parcel, "dest");
        Object object = this.id;
        parcel.writeString((String)object);
        object = this.name;
        parcel.writeString((String)object);
        object = this.sort;
        int n10 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n9 = (Integer)object;
            parcel.writeInt(n9);
        }
        object = this.advertiserName;
        parcel.writeString((String)object);
        object = this.advertiserAvatar;
        parcel.writeString((String)object);
        object = this.advertiserAvatarPath;
        parcel.writeString((String)object);
        object = this.showedTimes;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n9 = (Integer)object;
            parcel.writeInt(n9);
        }
        object = this.showDate;
        parcel.writeString((String)object);
        object = this.scenes;
        parcel.writeStringList((List<String>)object);
        object = this.displayTimes;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n9 = (Integer)object;
            parcel.writeInt(n9);
        }
        object = this.country;
        parcel.writeStringList((List<String>)object);
        object = this.brand;
        parcel.writeStringList((List<String>)object);
        object = this.denyBrand;
        parcel.writeStringList((List<String>)object);
        object = this.model;
        parcel.writeStringList((List<String>)object);
        object = this.denyModel;
        parcel.writeStringList((List<String>)object);
        object = this.filterClientVersion;
        parcel.writeString((String)object);
        object = this.startTime;
        parcel.writeString((String)object);
        object = this.endTime;
        parcel.writeString((String)object);
        object = this.extraConfig;
        parcel.writeString((String)object);
        object = this.adMaterialList;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            int n11 = object.size();
            parcel.writeInt(n11);
            object = object.iterator();
            while ((n11 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                AdMaterialList adMaterialList2 = (AdMaterialList)object.next();
                adMaterialList2.writeToParcel(parcel, n8);
            }
        }
        object = this.adPlanCreateTime;
        parcel.writeString((String)object);
        object = this.adPlanUpdateTime;
        parcel.writeString((String)object);
        object = this.adShowLevel;
        parcel.writeString((String)object);
        object = this.appStarDesc;
        parcel.writeString((String)object);
        object = this.appSizeDesc;
        parcel.writeString((String)object);
        object = this.ctxEnableExpr;
        parcel.writeString((String)object);
        object = this.ctxDisableExpr;
        parcel.writeString((String)object);
        object = this.ctxAttributeConfig;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            ((CtxAttributeConfig)object).writeToParcel(parcel, n8);
        }
        object = this.dispatchTimeStart;
        parcel.writeString((String)object);
        object = this.dispatchTimeEnd;
        parcel.writeString((String)object);
        object = this.adSource;
        parcel.writeString((String)object);
        object = this.extAdSlot;
        parcel.writeString((String)object);
        object = this.extImage;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            ((MbAdImage)object).writeToParcel(parcel, n8);
        }
        Object object2 = this.version;
        parcel.writeString((String)object2);
        object2 = this.bidEcpmCent;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            double d9 = (Double)object2;
            parcel.writeDouble(d9);
        }
        object2 = this.ecpmCent;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            long l8 = (Long)object2;
            parcel.writeLong(l8);
        }
        n8 = this.isValid ? 1 : 0;
        parcel.writeInt(n8);
        n8 = this.h5LinkPreload ? 1 : 0;
        parcel.writeInt(n8);
        n8 = this.h5LinkOpenByCct ? 1 : 0;
        parcel.writeInt(n8);
        object2 = this.countryCode;
        parcel.writeString((String)object2);
    }
}

