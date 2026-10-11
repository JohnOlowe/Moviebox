/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.collection.s;
import androidx.compose.foundation.e;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean$a;
import com.transsion.baselib.utils.PlayMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class UGCVideoDetailPlayBean {
    public static final UGCVideoDetailPlayBean$a Companion;
    public static final String SINGLE_VIDEO_PREFIX = "SINGLE_";
    private String averageHueLight;
    private final Integer cateLev1Id;
    private final Integer cateLev2Id;
    private final Integer cateLev3Id;
    private final Integer cateLev4Id;
    private final String collectionId;
    private final String coverUrl;
    private String description;
    private String downloadFilePath;
    private String downloadResid;
    private long downloadSize;
    private String downloadUrl;
    private boolean hasDelete;
    private String kidId;
    private Long lastAdEndTimeStamp;
    private Long lastAdStartTimeStamp;
    private String ops;
    private String playMode;
    private final int position;
    private long progress;
    private boolean rewardFree;
    private boolean rewardPlayed;
    private boolean rewardUnlock;
    private Long subjectDurationSeconds;
    private Integer subjectType;
    private String subtitleSelectId;
    private final String thumbnail;
    private long timeStamp;
    private final String title;
    private Long totalDuration;
    private final String type;
    private String ugcVideoId;
    private String uid;
    private String userAvatar;
    private String userName;
    private String videoStyle;

    static {
        UGCVideoDetailPlayBean$a uGCVideoDetailPlayBean$a;
        Companion = uGCVideoDetailPlayBean$a = new UGCVideoDetailPlayBean$a(null);
    }

    public UGCVideoDetailPlayBean(String string2, String string3, long l8, String string4, String string5, String string6, int n8, String string7, Integer n9, Integer n10, Integer n11, Integer n12, long l9, String string8, Long l10, Long l11, String string9, Integer n13, boolean bl, String string10, String string11, String string12, String string13, long l12, Long l13, Long l14, boolean bl2, boolean bl3, boolean bl4, String string14, String string15, String string16, String string17, String string18, String string19, String string20) {
        Intrinsics.h(string2, "collectionId");
        Intrinsics.h(string3, "ugcVideoId");
        Intrinsics.h(string10, "playMode");
        this.collectionId = string2;
        this.ugcVideoId = string3;
        this.progress = l8;
        this.title = string4;
        this.coverUrl = string5;
        this.thumbnail = string6;
        this.position = n8;
        this.type = string7;
        this.cateLev1Id = n9;
        this.cateLev2Id = n10;
        this.cateLev3Id = n11;
        this.cateLev4Id = n12;
        this.timeStamp = l9;
        this.subtitleSelectId = string8;
        this.totalDuration = l10;
        this.subjectDurationSeconds = l11;
        this.averageHueLight = string9;
        this.subjectType = n13;
        this.hasDelete = bl;
        this.playMode = string10;
        this.downloadUrl = string11;
        this.downloadResid = string12;
        this.downloadFilePath = string13;
        this.downloadSize = l12;
        this.lastAdStartTimeStamp = l13;
        this.lastAdEndTimeStamp = l14;
        this.rewardPlayed = bl2;
        this.rewardUnlock = bl3;
        this.rewardFree = bl4;
        this.ops = string14;
        this.uid = string15;
        this.userName = string16;
        this.userAvatar = string17;
        this.description = string18;
        this.videoStyle = string19;
        this.kidId = string20;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ UGCVideoDetailPlayBean(String string2, String string3, long l8, String string4, String string5, String string6, int n8, String string7, Integer object, Integer n9, Integer object2, Integer n10, long l9, String object3, Long l10, Long l11, String string8, Integer number, boolean bl, String string9, String object4, String string10, String string11, long l12, Long object5, Long l13, boolean bl2, boolean bl3, boolean bl4, String string12, String string13, String string14, String string15, String string16, String string17, String string18, int n11, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        void var93_95;
        void var92_91;
        void var77_74;
        String string19;
        String string20;
        String string21;
        String string22;
        String string23;
        String string24;
        String string25;
        Long l14;
        Object object6;
        String string26;
        String string27;
        Object object7;
        Number n13;
        String string29;
        Object string30;
        Integer n14;
        Object n15;
        Integer n16;
        Object n17;
        String string31;
        String string32;
        String string33;
        String string34;
        int n18 = n11;
        int n19 = n11 & 4;
        long l16 = 0L;
        Long l17 = l16;
        long l18 = n19 != 0 ? l16 : l8;
        n19 = n18 & 8;
        if (n19 != 0) {
            n19 = 0;
            string34 = null;
        } else {
            string34 = string4;
        }
        int n20 = n18 & 0x10;
        if (n20 != 0) {
            n20 = 0;
            string33 = null;
        } else {
            string33 = string5;
        }
        int n21 = n18 & 0x20;
        if (n21 != 0) {
            n21 = 0;
            string32 = null;
        } else {
            string32 = string6;
        }
        int n22 = n18 & 0x40;
        boolean bl5 = false;
        n22 = n22 != 0 ? 0 : n8;
        int n23 = n18 & 0x80;
        if (n23 != 0) {
            n23 = 0;
            string31 = null;
        } else {
            string31 = string7;
        }
        int n24 = n18 & 0x100;
        if (n24 != 0) {
            n24 = 0;
            n17 = null;
        } else {
            n17 = object;
        }
        int n25 = n18 & 0x200;
        if (n25 != 0) {
            n25 = 0;
            n16 = null;
        } else {
            n16 = n9;
        }
        int n26 = n18 & 0x400;
        if (n26 != 0) {
            n26 = 0;
            n15 = null;
        } else {
            n15 = object2;
        }
        int n27 = n18 & 0x800;
        if (n27 != 0) {
            n27 = 0;
            n14 = null;
        } else {
            n14 = n10;
        }
        int n28 = n18 & 0x1000;
        long l19 = n28 != 0 ? 0L : l9;
        n28 = n18 & 0x2000;
        if (n28 != 0) {
            n28 = 0;
            string30 = null;
        } else {
            string30 = object3;
        }
        int n29 = n18 & 0x4000;
        Long l20 = n29 != 0 ? l17 : l10;
        int n30 = n18 & 0x8000;
        if (n30 == 0) {
            l17 = l11;
        }
        n30 = n18 & 0x10000;
        if (n30 != 0) {
            n30 = 0;
            string29 = null;
        } else {
            string29 = string8;
        }
        int n31 = n18 & 0x20000;
        if (n31 != 0) {
            n31 = 1;
            n13 = n31;
        } else {
            n13 = number;
        }
        int bl6 = n18 & 0x40000;
        if (bl6 != 0) {
            boolean bl7 = false;
        } else {
            boolean bl8 = bl;
        }
        int n32 = n18 & 0x80000;
        String string28 = n32 != 0 ? PlayMode.STREAM.getValue() : string9;
        int n33 = n18 & 0x100000;
        if (n33 != 0) {
            n33 = 0;
            object7 = null;
        } else {
            object7 = object4;
        }
        int n34 = n18 & 0x200000;
        if (n34 != 0) {
            n34 = 0;
            string27 = null;
        } else {
            string27 = string10;
        }
        int n35 = n18 & 0x400000;
        if (n35 != 0) {
            n35 = 0;
            string26 = null;
        } else {
            string26 = string11;
        }
        int n36 = n18 & 0x800000;
        long l15 = n36 != 0 ? 0L : l12;
        n36 = n18 & 0x1000000;
        if (n36 != 0) {
            n36 = 0;
            object6 = null;
        } else {
            object6 = object5;
        }
        int n37 = n18 & 0x2000000;
        if (n37 != 0) {
            n37 = 0;
            l14 = null;
        } else {
            l14 = l13;
        }
        int n38 = n18 & 0x4000000;
        if (n38 != 0) {
            boolean bl9 = false;
        } else {
            boolean bl10 = bl2;
        }
        int n39 = n18 & 0x8000000;
        if (n39 != 0) {
            boolean bl11 = false;
        } else {
            boolean bl12 = bl3;
        }
        int n40 = n18 & 0x10000000;
        if (n40 == 0) {
            bl5 = bl4;
        }
        n40 = n18 & 0x20000000;
        if (n40 != 0) {
            n40 = 0;
            string25 = null;
        } else {
            string25 = string12;
        }
        int n41 = n18 & 0x40000000;
        if (n41 != 0) {
            n41 = 0;
            string24 = null;
        } else {
            string24 = string13;
        }
        int n42 = -1 << -1;
        if ((n18 &= n42) != 0) {
            n18 = 0;
            string23 = null;
        } else {
            string23 = string14;
        }
        n42 = n12 & 1;
        if (n42 != 0) {
            n42 = 0;
            string22 = null;
        } else {
            string22 = string15;
        }
        int n43 = n12 & 2;
        if (n43 != 0) {
            n43 = 0;
            string21 = null;
        } else {
            string21 = string16;
        }
        int n44 = n12 & 4;
        if (n44 != 0) {
            n44 = 0;
            string20 = null;
        } else {
            string20 = string17;
        }
        int n45 = n12 & 8;
        if (n45 != 0) {
            n45 = 0;
            string19 = null;
        } else {
            string19 = string18;
        }
        string4 = string3;
        string7 = string33;
        object = string32;
        object2 = string31;
        n10 = n17;
        object3 = n14;
        string8 = string30;
        number = l20;
        string9 = string29;
        object4 = n13;
        string11 = string28;
        object5 = string26;
        string15 = string25;
        string16 = string24;
        string17 = string23;
        string18 = string22;
        this(string2, string3, l18, string34, string33, string32, n22, string31, (Integer)n17, n16, (Integer)n15, n14, l19, (String)string30, l20, l17, string29, (Integer)n13, (boolean)var77_74, string28, (String)object7, string27, string26, l15, (Long)object6, l14, (boolean)var92_91, (boolean)var93_95, bl5, string25, string24, string23, string22, string21, string20, string19);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ UGCVideoDetailPlayBean copy$default(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, String string2, String string3, long l8, String string4, String string5, String string6, int n8, String string7, Integer n9, Integer n10, Integer n11, Integer n12, long l9, String object, Long l10, Long l11, String object2, Integer object3, boolean bl, String object4, String object5, String object6, String object7, long l12, Long object8, Long object9, boolean bl2, boolean bl3, boolean bl4, String object10, String object11, String string8, String string9, String string10, String string11, String string12, int n13, int n14, Object object12) {
        String string13;
        String string14;
        String string15;
        String string16;
        void var41_42;
        String string17;
        Object object13;
        Object object14;
        void var32_32;
        void var31_30;
        void var30_28;
        Object object15;
        Object object16;
        long l13;
        Object object17;
        Object object18;
        Object object19;
        Object object20;
        void var40_41;
        UGCVideoDetailPlayBean uGCVideoDetailPlayBean2 = uGCVideoDetailPlayBean;
        int n15 = var40_41;
        int n16 = var40_41 & 1;
        String string18 = n16 != 0 ? uGCVideoDetailPlayBean.collectionId : string2;
        int n17 = n15 & 2;
        String string19 = n17 != 0 ? uGCVideoDetailPlayBean2.ugcVideoId : string3;
        int n18 = n15 & 4;
        long l14 = n18 != 0 ? uGCVideoDetailPlayBean2.progress : l8;
        int n19 = n15 & 8;
        String string20 = n19 != 0 ? uGCVideoDetailPlayBean2.title : string4;
        int n20 = n15 & 0x10;
        String string21 = n20 != 0 ? uGCVideoDetailPlayBean2.coverUrl : string5;
        int n21 = n15 & 0x20;
        String string22 = n21 != 0 ? uGCVideoDetailPlayBean2.thumbnail : string6;
        int n22 = n15 & 0x40;
        n22 = n22 != 0 ? uGCVideoDetailPlayBean2.position : n8;
        int n23 = n15 & 0x80;
        String string23 = n23 != 0 ? uGCVideoDetailPlayBean2.type : string7;
        int n24 = n15 & 0x100;
        Integer n25 = n24 != 0 ? uGCVideoDetailPlayBean2.cateLev1Id : n9;
        int n26 = n15 & 0x200;
        Integer n27 = n26 != 0 ? uGCVideoDetailPlayBean2.cateLev2Id : n10;
        int n28 = n15 & 0x400;
        Integer n29 = n28 != 0 ? uGCVideoDetailPlayBean2.cateLev3Id : n11;
        int n30 = n15 & 0x800;
        Object object21 = n30 != 0 ? uGCVideoDetailPlayBean2.cateLev4Id : n12;
        boolean bl5 = n15 & 0x1000;
        n12 = object21;
        long l15 = bl5 ? uGCVideoDetailPlayBean2.timeStamp : l9;
        l9 = l15;
        n30 = n15 & 0x2000;
        object21 = n30 != 0 ? uGCVideoDetailPlayBean2.subtitleSelectId : object;
        bl5 = n15 & 0x4000;
        Object object22 = bl5 ? uGCVideoDetailPlayBean2.totalDuration : l10;
        int n31 = n15 & 0x8000;
        l10 = object22;
        object22 = n31 != 0 ? uGCVideoDetailPlayBean2.subjectDurationSeconds : l11;
        n31 = n15 & 0x10000;
        l11 = object22;
        object22 = n31 != 0 ? uGCVideoDetailPlayBean2.averageHueLight : object2;
        n31 = n15 & 0x20000;
        object2 = object22;
        object22 = n31 != 0 ? uGCVideoDetailPlayBean2.subjectType : object3;
        n31 = n15 & 0x40000;
        object3 = object22;
        bl5 = n31 != 0 ? (boolean)uGCVideoDetailPlayBean2.hasDelete : (boolean)bl;
        n31 = n15 & 0x80000;
        boolean bl6 = bl5;
        object22 = n31 != 0 ? uGCVideoDetailPlayBean2.playMode : object20;
        n31 = n15 & 0x100000;
        object20 = object22;
        object22 = n31 != 0 ? uGCVideoDetailPlayBean2.downloadUrl : object19;
        n31 = n15 & 0x200000;
        object19 = object22;
        object22 = n31 != 0 ? uGCVideoDetailPlayBean2.downloadResid : object18;
        n31 = n15 & 0x400000;
        object18 = object22;
        object22 = n31 != 0 ? uGCVideoDetailPlayBean2.downloadFilePath : object17;
        n31 = n15 & 0x800000;
        object = object21;
        object17 = object22;
        l15 = n31 != 0 ? uGCVideoDetailPlayBean2.downloadSize : l13;
        n31 = n15 & 0x1000000;
        l13 = l15;
        object21 = n31 != 0 ? uGCVideoDetailPlayBean2.lastAdStartTimeStamp : object16;
        bl5 = 0x2000000 & n15;
        object22 = bl5 ? uGCVideoDetailPlayBean2.lastAdEndTimeStamp : object15;
        n31 = n15 & 0x4000000;
        object15 = object22;
        bl5 = n31 != 0 ? (boolean)uGCVideoDetailPlayBean2.rewardPlayed : var30_28;
        n31 = n15 & 0x8000000;
        boolean bl7 = bl5;
        bl5 = n31 != 0 ? (boolean)uGCVideoDetailPlayBean2.rewardUnlock : var31_30;
        n31 = n15 & 0x10000000;
        boolean bl8 = bl5;
        bl5 = n31 != 0 ? (boolean)uGCVideoDetailPlayBean2.rewardFree : var32_32;
        n31 = n15 & 0x20000000;
        boolean bl9 = bl5;
        object22 = n31 != 0 ? uGCVideoDetailPlayBean2.ops : object14;
        n31 = n15 & 0x40000000;
        object14 = object22;
        object22 = n31 != 0 ? uGCVideoDetailPlayBean2.uid : object13;
        n31 = -1 << -1;
        String string24 = (n15 &= n31) != 0 ? uGCVideoDetailPlayBean2.userName : string17;
        n31 = var41_42 & 1;
        string17 = string24;
        string24 = n31 != 0 ? uGCVideoDetailPlayBean2.userAvatar : string16;
        n31 = var41_42 & 2;
        string16 = string24;
        string24 = n31 != 0 ? uGCVideoDetailPlayBean2.description : string15;
        n31 = var41_42 & 4;
        string15 = string24;
        string24 = n31 != 0 ? uGCVideoDetailPlayBean2.videoStyle : string14;
        n31 = var41_42 & 8;
        string14 = string24;
        string24 = n31 != 0 ? uGCVideoDetailPlayBean2.kidId : string13;
        string2 = string18;
        string3 = string19;
        l8 = l14;
        string4 = string20;
        string5 = string21;
        string6 = string22;
        n8 = n22;
        string7 = string23;
        n9 = n25;
        n10 = n27;
        n11 = n29;
        object16 = object21;
        object13 = object22;
        string13 = string24;
        return uGCVideoDetailPlayBean.copy(string18, string19, l14, string20, string21, string22, n22, string23, n25, n27, n29, n12, l9, (String)object, l10, l11, (String)object2, (Integer)object3, bl6, (String)object20, (String)object19, (String)object18, (String)object17, l13, (Long)object21, (Long)object15, bl7, bl8, bl9, (String)object14, (String)object22, string17, string16, string15, string14, string24);
    }

    public final String component1() {
        return this.collectionId;
    }

    public final Integer component10() {
        return this.cateLev2Id;
    }

    public final Integer component11() {
        return this.cateLev3Id;
    }

    public final Integer component12() {
        return this.cateLev4Id;
    }

    public final long component13() {
        return this.timeStamp;
    }

    public final String component14() {
        return this.subtitleSelectId;
    }

    public final Long component15() {
        return this.totalDuration;
    }

    public final Long component16() {
        return this.subjectDurationSeconds;
    }

    public final String component17() {
        return this.averageHueLight;
    }

    public final Integer component18() {
        return this.subjectType;
    }

    public final boolean component19() {
        return this.hasDelete;
    }

    public final String component2() {
        return this.ugcVideoId;
    }

    public final String component20() {
        return this.playMode;
    }

    public final String component21() {
        return this.downloadUrl;
    }

    public final String component22() {
        return this.downloadResid;
    }

    public final String component23() {
        return this.downloadFilePath;
    }

    public final long component24() {
        return this.downloadSize;
    }

    public final Long component25() {
        return this.lastAdStartTimeStamp;
    }

    public final Long component26() {
        return this.lastAdEndTimeStamp;
    }

    public final boolean component27() {
        return this.rewardPlayed;
    }

    public final boolean component28() {
        return this.rewardUnlock;
    }

    public final boolean component29() {
        return this.rewardFree;
    }

    public final long component3() {
        return this.progress;
    }

    public final String component30() {
        return this.ops;
    }

    public final String component31() {
        return this.uid;
    }

    public final String component32() {
        return this.userName;
    }

    public final String component33() {
        return this.userAvatar;
    }

    public final String component34() {
        return this.description;
    }

    public final String component35() {
        return this.videoStyle;
    }

    public final String component36() {
        return this.kidId;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.coverUrl;
    }

    public final String component6() {
        return this.thumbnail;
    }

    public final int component7() {
        return this.position;
    }

    public final String component8() {
        return this.type;
    }

    public final Integer component9() {
        return this.cateLev1Id;
    }

    public final UGCVideoDetailPlayBean copy(String string2, String string3, long l8, String string4, String string5, String string6, int n8, String string7, Integer n9, Integer n10, Integer n11, Integer n12, long l9, String string8, Long l10, Long l11, String string9, Integer n13, boolean bl, String string10, String string11, String string12, String string13, long l12, Long l13, Long l14, boolean bl2, boolean bl3, boolean bl4, String string14, String string15, String string16, String string17, String string18, String string19, String string20) {
        Intrinsics.h(string2, "collectionId");
        Intrinsics.h(string3, "ugcVideoId");
        Intrinsics.h(string10, "playMode");
        UGCVideoDetailPlayBean uGCVideoDetailPlayBean = new UGCVideoDetailPlayBean(string2, string3, l8, string4, string5, string6, n8, string7, n9, n10, n11, n12, l9, string8, l10, l11, string9, n13, bl, string10, string11, string12, string13, l12, l13, l14, bl2, bl3, bl4, string14, string15, string16, string17, string18, string19, string20);
        return uGCVideoDetailPlayBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof UGCVideoDetailPlayBean;
        if (n8 == 0) {
            return false;
        }
        object = (UGCVideoDetailPlayBean)object;
        Object object2 = this.collectionId;
        Object object3 = ((UGCVideoDetailPlayBean)object).collectionId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.ugcVideoId;
        object3 = ((UGCVideoDetailPlayBean)object).ugcVideoId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        long l8 = this.progress;
        long l9 = ((UGCVideoDetailPlayBean)object).progress;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        object2 = this.title;
        object3 = ((UGCVideoDetailPlayBean)object).title;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.coverUrl;
        object3 = ((UGCVideoDetailPlayBean)object).coverUrl;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.thumbnail;
        object3 = ((UGCVideoDetailPlayBean)object).thumbnail;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.position;
        int n9 = ((UGCVideoDetailPlayBean)object).position;
        if (n8 != n9) {
            return false;
        }
        object2 = this.type;
        object3 = ((UGCVideoDetailPlayBean)object).type;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.cateLev1Id;
        object3 = ((UGCVideoDetailPlayBean)object).cateLev1Id;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.cateLev2Id;
        object3 = ((UGCVideoDetailPlayBean)object).cateLev2Id;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.cateLev3Id;
        object3 = ((UGCVideoDetailPlayBean)object).cateLev3Id;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.cateLev4Id;
        object3 = ((UGCVideoDetailPlayBean)object).cateLev4Id;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        l8 = this.timeStamp;
        l9 = ((UGCVideoDetailPlayBean)object).timeStamp;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        object2 = this.subtitleSelectId;
        object3 = ((UGCVideoDetailPlayBean)object).subtitleSelectId;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.totalDuration;
        object3 = ((UGCVideoDetailPlayBean)object).totalDuration;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.subjectDurationSeconds;
        object3 = ((UGCVideoDetailPlayBean)object).subjectDurationSeconds;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.averageHueLight;
        object3 = ((UGCVideoDetailPlayBean)object).averageHueLight;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.subjectType;
        object3 = ((UGCVideoDetailPlayBean)object).subjectType;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.hasDelete ? 1 : 0;
        n9 = ((UGCVideoDetailPlayBean)object).hasDelete ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        object2 = this.playMode;
        object3 = ((UGCVideoDetailPlayBean)object).playMode;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.downloadUrl;
        object3 = ((UGCVideoDetailPlayBean)object).downloadUrl;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.downloadResid;
        object3 = ((UGCVideoDetailPlayBean)object).downloadResid;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.downloadFilePath;
        object3 = ((UGCVideoDetailPlayBean)object).downloadFilePath;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        l8 = this.downloadSize;
        l9 = ((UGCVideoDetailPlayBean)object).downloadSize;
        long l12 = l8 - l9;
        n8 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        object2 = this.lastAdStartTimeStamp;
        object3 = ((UGCVideoDetailPlayBean)object).lastAdStartTimeStamp;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.lastAdEndTimeStamp;
        object3 = ((UGCVideoDetailPlayBean)object).lastAdEndTimeStamp;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.rewardPlayed ? 1 : 0;
        n9 = ((UGCVideoDetailPlayBean)object).rewardPlayed ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        n8 = this.rewardUnlock ? 1 : 0;
        n9 = ((UGCVideoDetailPlayBean)object).rewardUnlock ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        n8 = this.rewardFree ? 1 : 0;
        n9 = ((UGCVideoDetailPlayBean)object).rewardFree ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        object2 = this.ops;
        object3 = ((UGCVideoDetailPlayBean)object).ops;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.uid;
        object3 = ((UGCVideoDetailPlayBean)object).uid;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.userName;
        object3 = ((UGCVideoDetailPlayBean)object).userName;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.userAvatar;
        object3 = ((UGCVideoDetailPlayBean)object).userAvatar;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.description;
        object3 = ((UGCVideoDetailPlayBean)object).description;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.videoStyle;
        object3 = ((UGCVideoDetailPlayBean)object).videoStyle;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.kidId;
        object = ((UGCVideoDetailPlayBean)object).kidId;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getAverageHueLight() {
        return this.averageHueLight;
    }

    public final Integer getCateLev1Id() {
        return this.cateLev1Id;
    }

    public final Integer getCateLev2Id() {
        return this.cateLev2Id;
    }

    public final Integer getCateLev3Id() {
        return this.cateLev3Id;
    }

    public final Integer getCateLev4Id() {
        return this.cateLev4Id;
    }

    public final String getCollectionId() {
        return this.collectionId;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDownloadFilePath() {
        return this.downloadFilePath;
    }

    public final String getDownloadResid() {
        return this.downloadResid;
    }

    public final long getDownloadSize() {
        return this.downloadSize;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final boolean getHasDelete() {
        return this.hasDelete;
    }

    public final String getKidId() {
        return this.kidId;
    }

    public final Long getLastAdEndTimeStamp() {
        return this.lastAdEndTimeStamp;
    }

    public final Long getLastAdStartTimeStamp() {
        return this.lastAdStartTimeStamp;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getPlayMode() {
        return this.playMode;
    }

    public final int getPosition() {
        return this.position;
    }

    public final long getProgress() {
        return this.progress;
    }

    public final boolean getRewardFree() {
        return this.rewardFree;
    }

    public final boolean getRewardPlayed() {
        return this.rewardPlayed;
    }

    public final boolean getRewardUnlock() {
        return this.rewardUnlock;
    }

    public final Long getSubjectDurationSeconds() {
        return this.subjectDurationSeconds;
    }

    public final Integer getSubjectType() {
        return this.subjectType;
    }

    public final String getSubtitleSelectId() {
        return this.subtitleSelectId;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Long getTotalDuration() {
        return this.totalDuration;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getUserAvatar() {
        return this.userAvatar;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String getVideoStyle() {
        return this.videoStyle;
    }

    public int hashCode() {
        String string2 = this.collectionId;
        int n8 = string2.hashCode() * 31;
        int n9 = this.ugcVideoId.hashCode();
        n8 = (n8 + n9) * 31;
        long l8 = this.progress;
        n9 = s.a(l8);
        n8 = (n8 + n9) * 31;
        Object object = this.title;
        int n10 = 0;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.coverUrl;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.thumbnail;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = this.position;
        n8 = (n8 + n9) * 31;
        object = this.type;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.cateLev1Id;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.cateLev2Id;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.cateLev3Id;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.cateLev4Id;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        long l9 = this.timeStamp;
        n9 = s.a(l9);
        n8 = (n8 + n9) * 31;
        object = this.subtitleSelectId;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.totalDuration;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.subjectDurationSeconds;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.averageHueLight;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.subjectType;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.hasDelete);
        n8 = (n8 + n9) * 31;
        n9 = this.playMode.hashCode();
        n8 = (n8 + n9) * 31;
        object = this.downloadUrl;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.downloadResid;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.downloadFilePath;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        l9 = this.downloadSize;
        n9 = s.a(l9);
        n8 = (n8 + n9) * 31;
        object = this.lastAdStartTimeStamp;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.lastAdEndTimeStamp;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.rewardPlayed);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.rewardUnlock);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.rewardFree);
        n8 = (n8 + n9) * 31;
        object = this.ops;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.uid;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.userName;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.userAvatar;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.description;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.videoStyle;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.kidId;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n8 + n10;
    }

    public final boolean isSingleVideo() {
        return StringsKt.W(this.collectionId, SINGLE_VIDEO_PREFIX, false, 2, null);
    }

    public final void setAverageHueLight(String string2) {
        this.averageHueLight = string2;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setDownloadFilePath(String string2) {
        this.downloadFilePath = string2;
    }

    public final void setDownloadResid(String string2) {
        this.downloadResid = string2;
    }

    public final void setDownloadSize(long l8) {
        this.downloadSize = l8;
    }

    public final void setDownloadUrl(String string2) {
        this.downloadUrl = string2;
    }

    public final void setHasDelete(boolean bl) {
        this.hasDelete = bl;
    }

    public final void setKidId(String string2) {
        this.kidId = string2;
    }

    public final void setLastAdEndTimeStamp(Long l8) {
        this.lastAdEndTimeStamp = l8;
    }

    public final void setLastAdStartTimeStamp(Long l8) {
        this.lastAdStartTimeStamp = l8;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPlayMode(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.playMode = string2;
    }

    public final void setProgress(long l8) {
        this.progress = l8;
    }

    public final void setRewardFree(boolean bl) {
        this.rewardFree = bl;
    }

    public final void setRewardPlayed(boolean bl) {
        this.rewardPlayed = bl;
    }

    public final void setRewardUnlock(boolean bl) {
        this.rewardUnlock = bl;
    }

    public final void setSubjectDurationSeconds(Long l8) {
        this.subjectDurationSeconds = l8;
    }

    public final void setSubjectType(Integer n8) {
        this.subjectType = n8;
    }

    public final void setSubtitleSelectId(String string2) {
        this.subtitleSelectId = string2;
    }

    public final void setTimeStamp(long l8) {
        this.timeStamp = l8;
    }

    public final void setTotalDuration(Long l8) {
        this.totalDuration = l8;
    }

    public final void setUgcVideoId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.ugcVideoId = string2;
    }

    public final void setUid(String string2) {
        this.uid = string2;
    }

    public final void setUserAvatar(String string2) {
        this.userAvatar = string2;
    }

    public final void setUserName(String string2) {
        this.userName = string2;
    }

    public final void setVideoStyle(String string2) {
        this.videoStyle = string2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final UGCVideoDetailPlayBean toBusinessBean() {
        Object object = this.collectionId;
        String string2 = SINGLE_VIDEO_PREFIX;
        int n8 = 2;
        boolean bl = StringsKt.W((String)object, string2, false, n8, null);
        object = bl ? "" : this.collectionId;
        String string3 = object;
        object = this;
        return UGCVideoDetailPlayBean.copy$default(this, string3, null, 0L, null, null, null, 0, null, null, null, null, null, 0L, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, null, -2, 15, null);
    }

    public String toString() {
        Object object = this;
        Object object2 = this.collectionId;
        String string2 = this.ugcVideoId;
        long l8 = this.progress;
        String string3 = this.title;
        String string4 = this.coverUrl;
        String string5 = this.thumbnail;
        int n8 = this.position;
        String string6 = this.type;
        Integer n9 = this.cateLev1Id;
        Integer n10 = this.cateLev2Id;
        Integer n11 = this.cateLev3Id;
        Integer n12 = this.cateLev4Id;
        long l9 = this.timeStamp;
        Object object3 = this.subtitleSelectId;
        Long l10 = this.totalDuration;
        Long l11 = this.subjectDurationSeconds;
        String string7 = this.averageHueLight;
        Integer n13 = this.subjectType;
        boolean bl = this.hasDelete;
        String string8 = this.playMode;
        String string9 = this.downloadUrl;
        String string10 = this.downloadResid;
        String string11 = this.downloadFilePath;
        String string12 = object3;
        String string13 = string11;
        long l12 = this.downloadSize;
        object3 = this.lastAdStartTimeStamp;
        Long l13 = this.lastAdEndTimeStamp;
        boolean bl2 = this.rewardPlayed;
        boolean bl3 = this.rewardUnlock;
        boolean bl4 = this.rewardFree;
        String string14 = this.ops;
        String string15 = this.uid;
        String string16 = this.userName;
        String string17 = this.userAvatar;
        String string18 = this.description;
        String string19 = this.videoStyle;
        string11 = this.kidId;
        object = new StringBuilder();
        ((StringBuilder)object).append("UGCVideoDetailPlayBean(collectionId=");
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(", ugcVideoId=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", progress=");
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append(", title=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", coverUrl=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", thumbnail=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", position=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", type=");
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", cateLev1Id=");
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", cateLev2Id=");
        ((StringBuilder)object).append(n10);
        ((StringBuilder)object).append(", cateLev3Id=");
        ((StringBuilder)object).append(n11);
        ((StringBuilder)object).append(", cateLev4Id=");
        ((StringBuilder)object).append(n12);
        ((StringBuilder)object).append(", timeStamp=");
        ((StringBuilder)object).append(l9);
        ((StringBuilder)object).append(", subtitleSelectId=");
        object2 = string12;
        ((StringBuilder)object).append(string12);
        ((StringBuilder)object).append(", totalDuration=");
        object2 = l10;
        ((StringBuilder)object).append(l10);
        ((StringBuilder)object).append(", subjectDurationSeconds=");
        object2 = l11;
        ((StringBuilder)object).append(l11);
        ((StringBuilder)object).append(", averageHueLight=");
        object2 = string7;
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", subjectType=");
        object2 = n13;
        ((StringBuilder)object).append(n13);
        ((StringBuilder)object).append(", hasDelete=");
        ((StringBuilder)object).append(bl);
        ((StringBuilder)object).append(", playMode=");
        object2 = string8;
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", downloadUrl=");
        object2 = string9;
        ((StringBuilder)object).append(string9);
        ((StringBuilder)object).append(", downloadResid=");
        object2 = string10;
        ((StringBuilder)object).append(string10);
        ((StringBuilder)object).append(", downloadFilePath=");
        object2 = string13;
        ((StringBuilder)object).append(string13);
        ((StringBuilder)object).append(", downloadSize=");
        ((StringBuilder)object).append(l12);
        ((StringBuilder)object).append(", lastAdStartTimeStamp=");
        ((StringBuilder)object).append(object3);
        ((StringBuilder)object).append(", lastAdEndTimeStamp=");
        object2 = l13;
        ((StringBuilder)object).append(l13);
        ((StringBuilder)object).append(", rewardPlayed=");
        ((StringBuilder)object).append(bl2);
        ((StringBuilder)object).append(", rewardUnlock=");
        ((StringBuilder)object).append(bl3);
        ((StringBuilder)object).append(", rewardFree=");
        ((StringBuilder)object).append(bl4);
        ((StringBuilder)object).append(", ops=");
        object2 = string14;
        ((StringBuilder)object).append(string14);
        ((StringBuilder)object).append(", uid=");
        object2 = string15;
        ((StringBuilder)object).append(string15);
        ((StringBuilder)object).append(", userName=");
        object2 = string16;
        ((StringBuilder)object).append(string16);
        ((StringBuilder)object).append(", userAvatar=");
        object2 = string17;
        ((StringBuilder)object).append(string17);
        ((StringBuilder)object).append(", description=");
        object2 = string18;
        ((StringBuilder)object).append(string18);
        ((StringBuilder)object).append(", videoStyle=");
        object2 = string19;
        ((StringBuilder)object).append(string19);
        ((StringBuilder)object).append(", kidId=");
        object2 = string11;
        ((StringBuilder)object).append(string11);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }
}

