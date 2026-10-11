/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import androidx.collection.s;
import androidx.compose.foundation.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvInnerPlayBean {
    private String averageHueLight;
    private final String collectionId;
    private final String coverUrl;
    private String downloadFilePath;
    private String downloadResid;
    private long downloadSize;
    private String downloadUrl;
    private boolean hasDelete;
    private Long lastAdEndTimeStamp;
    private Long lastAdStartTimeStamp;
    private int position;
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
    private final String ugcVideoId;

    public ShortTvInnerPlayBean(String string2, String string3, long l8, String string4, String string5, String string6, int n8, String string7, long l9, String string8, Long l10, Long l11, String string9, Integer n9, boolean bl, String string10, String string11, String string12, long l12, Long l13, Long l14, boolean bl2, boolean bl3, boolean bl4) {
        Intrinsics.h(string2, "collectionId");
        Intrinsics.h(string3, "ugcVideoId");
        this.collectionId = string2;
        this.ugcVideoId = string3;
        this.progress = l8;
        this.title = string4;
        this.coverUrl = string5;
        this.thumbnail = string6;
        this.position = n8;
        this.type = string7;
        this.timeStamp = l9;
        this.subtitleSelectId = string8;
        this.totalDuration = l10;
        this.subjectDurationSeconds = l11;
        this.averageHueLight = string9;
        this.subjectType = n9;
        this.hasDelete = bl;
        this.downloadUrl = string10;
        this.downloadResid = string11;
        this.downloadFilePath = string12;
        this.downloadSize = l12;
        this.lastAdStartTimeStamp = l13;
        this.lastAdEndTimeStamp = l14;
        this.rewardPlayed = bl2;
        this.rewardUnlock = bl3;
        this.rewardFree = bl4;
    }

    public /* synthetic */ ShortTvInnerPlayBean(String string2, String string3, long l8, String string4, String string5, String string6, int n8, String string7, long l9, String string8, Long l10, Long l11, String string9, Integer n9, boolean bl, String string10, String string11, String string12, long l12, Long l13, Long l14, boolean bl2, boolean bl3, boolean bl4, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        Integer n11;
        int n12 = n10;
        int n13 = n10 & 4;
        long l15 = 0L;
        Long l16 = l15;
        long l17 = n13 != 0 ? l15 : l8;
        n13 = n12 & 8;
        String string13 = n13 != 0 ? null : string4;
        n13 = n12 & 0x10;
        String string14 = n13 != 0 ? null : string5;
        n13 = n12 & 0x20;
        String string15 = n13 != 0 ? null : string6;
        n13 = n12 & 0x40;
        int n14 = n13 != 0 ? 0 : n8;
        n13 = n12 & 0x80;
        String string16 = n13 != 0 ? null : string7;
        n13 = n12 & 0x100;
        long l18 = n13 != 0 ? l15 : l9;
        n13 = n12 & 0x200;
        String string17 = n13 != 0 ? null : string8;
        n13 = n12 & 0x400;
        Long l19 = n13 != 0 ? l16 : l10;
        n13 = n12 & 0x800;
        Long l20 = n13 != 0 ? l16 : l11;
        n13 = n12 & 0x1000;
        String string18 = n13 != 0 ? null : string9;
        n13 = n12 & 0x2000;
        if (n13 != 0) {
            Integer n15;
            n13 = 1;
            n11 = n15 = Integer.valueOf(n13);
        } else {
            n11 = n9;
        }
        n13 = n12 & 0x4000;
        boolean bl5 = n13 != 0 ? false : bl;
        n13 = 0x8000 & n12;
        String string19 = n13 != 0 ? null : string10;
        n13 = 0x10000 & n12;
        String string20 = n13 != 0 ? null : string11;
        n13 = 0x20000 & n12;
        String string21 = n13 != 0 ? null : string12;
        n13 = 0x40000 & n12;
        long l21 = n13 != 0 ? l15 : l12;
        n13 = 0x80000 & n12;
        Long l22 = n13 != 0 ? null : l13;
        n13 = 0x100000 & n12;
        Long l23 = n13 != 0 ? null : l14;
        n13 = 0x200000 & n12;
        boolean bl6 = n13 != 0 ? false : bl2;
        n13 = 0x400000 & n12;
        boolean bl7 = n13 != 0 ? false : bl3;
        n13 = 0x800000;
        boolean bl8 = (n12 &= n13) != 0 ? false : bl4;
        this(string2, string3, l17, string13, string14, string15, n14, string16, l18, string17, l19, l20, string18, n11, bl5, string19, string20, string21, l21, l22, l23, bl6, bl7, bl8);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ ShortTvInnerPlayBean copy$default(ShortTvInnerPlayBean shortTvInnerPlayBean, String string2, String string3, long l8, String string4, String string5, String string6, int n8, String string7, long l9, String string8, Long l10, Long l11, String object, Integer object2, boolean bl, String object3, String object4, String object5, long l12, Long l13, Long object6, boolean bl2, boolean bl3, boolean bl4, int n9, Object object7) {
        void var55_64;
        void var55_61;
        void var55_57;
        void var28_26;
        ShortTvInnerPlayBean shortTvInnerPlayBean2 = shortTvInnerPlayBean;
        int bl5 = var28_26;
        int n10 = var28_26 & 1;
        String string9 = n10 != 0 ? shortTvInnerPlayBean.collectionId : string2;
        int n11 = bl5 & 2;
        String string10 = n11 != 0 ? shortTvInnerPlayBean2.ugcVideoId : string3;
        int n12 = bl5 & 4;
        long l14 = n12 != 0 ? shortTvInnerPlayBean2.progress : l8;
        int n13 = bl5 & 8;
        String string11 = n13 != 0 ? shortTvInnerPlayBean2.title : string4;
        int n14 = bl5 & 0x10;
        String string12 = n14 != 0 ? shortTvInnerPlayBean2.coverUrl : string5;
        int n15 = bl5 & 0x20;
        String string13 = n15 != 0 ? shortTvInnerPlayBean2.thumbnail : string6;
        int n16 = bl5 & 0x40;
        n16 = n16 != 0 ? shortTvInnerPlayBean2.position : n8;
        int n17 = bl5 & 0x80;
        String string14 = n17 != 0 ? shortTvInnerPlayBean2.type : string7;
        int n18 = bl5 & 0x100;
        long l15 = n18 != 0 ? shortTvInnerPlayBean2.timeStamp : l9;
        int n19 = bl5 & 0x200;
        String string15 = n19 != 0 ? shortTvInnerPlayBean2.subtitleSelectId : string8;
        int n20 = bl5 & 0x400;
        Long l16 = n20 != 0 ? shortTvInnerPlayBean2.totalDuration : l10;
        int n21 = bl5 & 0x800;
        Object object8 = n21 != 0 ? shortTvInnerPlayBean2.subjectDurationSeconds : l11;
        l11 = object8;
        int n22 = bl5 & 0x1000;
        object8 = n22 != 0 ? shortTvInnerPlayBean2.averageHueLight : object;
        object = object8;
        int n23 = bl5 & 0x2000;
        object8 = n23 != 0 ? shortTvInnerPlayBean2.subjectType : object2;
        object2 = object8;
        int n24 = bl5 & 0x4000;
        if (n24 != 0) {
            boolean bl6 = shortTvInnerPlayBean2.hasDelete;
        } else {
            boolean bl7 = bl;
        }
        int n25 = bl5 & 0x8000;
        bl = var55_57;
        object8 = n25 != 0 ? shortTvInnerPlayBean2.downloadUrl : object3;
        n25 = bl5 & 0x10000;
        object3 = object8;
        object8 = n25 != 0 ? shortTvInnerPlayBean2.downloadResid : object4;
        n25 = bl5 & 0x20000;
        object4 = object8;
        object8 = n25 != 0 ? shortTvInnerPlayBean2.downloadFilePath : object5;
        n25 = bl5 & 0x40000;
        l10 = l16;
        object5 = object8;
        long l17 = n25 != 0 ? shortTvInnerPlayBean2.downloadSize : l12;
        n25 = bl5 & 0x80000;
        l12 = l17;
        l16 = n25 != 0 ? shortTvInnerPlayBean2.lastAdStartTimeStamp : l13;
        int n26 = 0x100000 & bl5;
        object8 = n26 != 0 ? shortTvInnerPlayBean2.lastAdEndTimeStamp : object6;
        n25 = bl5 & 0x200000;
        object6 = object8;
        if (n25 != 0) {
            boolean bl8 = shortTvInnerPlayBean2.rewardPlayed;
        } else {
            boolean bl9 = bl2;
        }
        n25 = bl5 & 0x400000;
        bl2 = var55_61;
        if (n25 != 0) {
            boolean bl10 = shortTvInnerPlayBean2.rewardUnlock;
        } else {
            boolean bl11 = bl3;
        }
        n25 = 0x800000;
        bl5 = (bl5 &= n25) ? (int)shortTvInnerPlayBean2.rewardFree : (int)bl4;
        string2 = string9;
        string3 = string10;
        l8 = l14;
        string4 = string11;
        string5 = string12;
        string6 = string13;
        n8 = n16;
        string7 = string14;
        l9 = l15;
        string8 = string15;
        l13 = l16;
        bl3 = var55_64;
        int bl12 = bl5;
        return shortTvInnerPlayBean.copy(string9, string10, l14, string11, string12, string13, n16, string14, l15, string15, l10, l11, (String)object, (Integer)object2, bl, (String)object3, (String)object4, (String)object5, l12, l16, (Long)object6, bl2, (boolean)var55_64, (boolean)bl5);
    }

    public final String component1() {
        return this.collectionId;
    }

    public final String component10() {
        return this.subtitleSelectId;
    }

    public final Long component11() {
        return this.totalDuration;
    }

    public final Long component12() {
        return this.subjectDurationSeconds;
    }

    public final String component13() {
        return this.averageHueLight;
    }

    public final Integer component14() {
        return this.subjectType;
    }

    public final boolean component15() {
        return this.hasDelete;
    }

    public final String component16() {
        return this.downloadUrl;
    }

    public final String component17() {
        return this.downloadResid;
    }

    public final String component18() {
        return this.downloadFilePath;
    }

    public final long component19() {
        return this.downloadSize;
    }

    public final String component2() {
        return this.ugcVideoId;
    }

    public final Long component20() {
        return this.lastAdStartTimeStamp;
    }

    public final Long component21() {
        return this.lastAdEndTimeStamp;
    }

    public final boolean component22() {
        return this.rewardPlayed;
    }

    public final boolean component23() {
        return this.rewardUnlock;
    }

    public final boolean component24() {
        return this.rewardFree;
    }

    public final long component3() {
        return this.progress;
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

    public final long component9() {
        return this.timeStamp;
    }

    public final ShortTvInnerPlayBean copy(String string2, String string3, long l8, String string4, String string5, String string6, int n8, String string7, long l9, String string8, Long l10, Long l11, String string9, Integer n9, boolean bl, String string10, String string11, String string12, long l12, Long l13, Long l14, boolean bl2, boolean bl3, boolean bl4) {
        Intrinsics.h(string2, "collectionId");
        Intrinsics.h(string3, "ugcVideoId");
        ShortTvInnerPlayBean shortTvInnerPlayBean = new ShortTvInnerPlayBean(string2, string3, l8, string4, string5, string6, n8, string7, l9, string8, l10, l11, string9, n9, bl, string10, string11, string12, l12, l13, l14, bl2, bl3, bl4);
        return shortTvInnerPlayBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ShortTvInnerPlayBean;
        if (n8 == 0) {
            return false;
        }
        object = (ShortTvInnerPlayBean)object;
        Object object2 = this.collectionId;
        Object object3 = ((ShortTvInnerPlayBean)object).collectionId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.ugcVideoId;
        object3 = ((ShortTvInnerPlayBean)object).ugcVideoId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        long l8 = this.progress;
        long l9 = ((ShortTvInnerPlayBean)object).progress;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        object2 = this.title;
        object3 = ((ShortTvInnerPlayBean)object).title;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.coverUrl;
        object3 = ((ShortTvInnerPlayBean)object).coverUrl;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.thumbnail;
        object3 = ((ShortTvInnerPlayBean)object).thumbnail;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.position;
        int n9 = ((ShortTvInnerPlayBean)object).position;
        if (n8 != n9) {
            return false;
        }
        object2 = this.type;
        object3 = ((ShortTvInnerPlayBean)object).type;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        l8 = this.timeStamp;
        l9 = ((ShortTvInnerPlayBean)object).timeStamp;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        object2 = this.subtitleSelectId;
        object3 = ((ShortTvInnerPlayBean)object).subtitleSelectId;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.totalDuration;
        object3 = ((ShortTvInnerPlayBean)object).totalDuration;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.subjectDurationSeconds;
        object3 = ((ShortTvInnerPlayBean)object).subjectDurationSeconds;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.averageHueLight;
        object3 = ((ShortTvInnerPlayBean)object).averageHueLight;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.subjectType;
        object3 = ((ShortTvInnerPlayBean)object).subjectType;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.hasDelete ? 1 : 0;
        n9 = ((ShortTvInnerPlayBean)object).hasDelete ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        object2 = this.downloadUrl;
        object3 = ((ShortTvInnerPlayBean)object).downloadUrl;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.downloadResid;
        object3 = ((ShortTvInnerPlayBean)object).downloadResid;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.downloadFilePath;
        object3 = ((ShortTvInnerPlayBean)object).downloadFilePath;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        l8 = this.downloadSize;
        l9 = ((ShortTvInnerPlayBean)object).downloadSize;
        long l12 = l8 - l9;
        n8 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        object2 = this.lastAdStartTimeStamp;
        object3 = ((ShortTvInnerPlayBean)object).lastAdStartTimeStamp;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.lastAdEndTimeStamp;
        object3 = ((ShortTvInnerPlayBean)object).lastAdEndTimeStamp;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.rewardPlayed ? 1 : 0;
        n9 = ((ShortTvInnerPlayBean)object).rewardPlayed ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        n8 = this.rewardUnlock ? 1 : 0;
        n9 = ((ShortTvInnerPlayBean)object).rewardUnlock ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        n8 = this.rewardFree ? 1 : 0;
        int n10 = ((ShortTvInnerPlayBean)object).rewardFree;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final String getAverageHueLight() {
        return this.averageHueLight;
    }

    public final String getCollectionId() {
        return this.collectionId;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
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

    public final Long getLastAdEndTimeStamp() {
        return this.lastAdEndTimeStamp;
    }

    public final Long getLastAdStartTimeStamp() {
        return this.lastAdStartTimeStamp;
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
        if (object != null) {
            n10 = object.hashCode();
        }
        n8 = (n8 + n10) * 31;
        n9 = e.a(this.rewardPlayed);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.rewardUnlock);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.rewardFree);
        return n8 + n9;
    }

    public final void setAverageHueLight(String string2) {
        this.averageHueLight = string2;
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

    public final void setLastAdEndTimeStamp(Long l8) {
        this.lastAdEndTimeStamp = l8;
    }

    public final void setLastAdStartTimeStamp(Long l8) {
        this.lastAdStartTimeStamp = l8;
    }

    public final void setPosition(int n8) {
        this.position = n8;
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
        long l9 = this.timeStamp;
        String string7 = this.subtitleSelectId;
        Long l10 = this.totalDuration;
        Long l11 = this.subjectDurationSeconds;
        String string8 = this.averageHueLight;
        Integer n9 = this.subjectType;
        boolean bl = this.hasDelete;
        String string9 = this.downloadUrl;
        String string10 = this.downloadResid;
        Object object3 = this.downloadFilePath;
        Long l12 = l11;
        String string11 = object3;
        long l13 = this.downloadSize;
        l11 = this.lastAdStartTimeStamp;
        object3 = this.lastAdEndTimeStamp;
        boolean bl2 = this.rewardPlayed;
        boolean bl3 = this.rewardUnlock;
        boolean bl4 = this.rewardFree;
        object = new StringBuilder();
        ((StringBuilder)object).append("ShortTvInnerPlayBean(collectionId=");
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
        ((StringBuilder)object).append(", timeStamp=");
        ((StringBuilder)object).append(l9);
        ((StringBuilder)object).append(", subtitleSelectId=");
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", totalDuration=");
        ((StringBuilder)object).append(l10);
        ((StringBuilder)object).append(", subjectDurationSeconds=");
        object2 = l12;
        ((StringBuilder)object).append(l12);
        ((StringBuilder)object).append(", averageHueLight=");
        object2 = string8;
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", subjectType=");
        object2 = n9;
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", hasDelete=");
        ((StringBuilder)object).append(bl);
        ((StringBuilder)object).append(", downloadUrl=");
        object2 = string9;
        ((StringBuilder)object).append(string9);
        ((StringBuilder)object).append(", downloadResid=");
        object2 = string10;
        ((StringBuilder)object).append(string10);
        ((StringBuilder)object).append(", downloadFilePath=");
        object2 = string11;
        ((StringBuilder)object).append(string11);
        ((StringBuilder)object).append(", downloadSize=");
        ((StringBuilder)object).append(l13);
        ((StringBuilder)object).append(", lastAdStartTimeStamp=");
        ((StringBuilder)object).append(l11);
        ((StringBuilder)object).append(", lastAdEndTimeStamp=");
        object2 = object3;
        ((StringBuilder)object).append(object3);
        ((StringBuilder)object).append(", rewardPlayed=");
        ((StringBuilder)object).append(bl2);
        ((StringBuilder)object).append(", rewardUnlock=");
        ((StringBuilder)object).append(bl3);
        ((StringBuilder)object).append(", rewardFree=");
        ((StringBuilder)object).append(bl4);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }
}

