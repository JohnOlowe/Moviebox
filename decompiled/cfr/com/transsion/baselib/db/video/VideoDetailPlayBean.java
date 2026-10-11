/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.collection.s;
import androidx.compose.foundation.e;
import com.transsion.baselib.utils.PlayMode;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class VideoDetailPlayBean {
    private String averageHueLight;
    private final String coverUrl;
    private String downloadFilePath;
    private long downloadSize;
    private String downloadUrl;
    private ArrayList dubs;
    private final int ep;
    private boolean hasDelete;
    private final String id;
    private Long lastAdEndTimeStamp;
    private Long lastAdStartTimeStamp;
    private String ops;
    private String playMode;
    private long progress;
    private boolean rewardFree;
    private boolean rewardPlayed;
    private boolean rewardUnlock;
    private final int se;
    private Long subjectDurationSeconds;
    private final String subjectId;
    private Integer subjectType;
    private String subtitleSelectId;
    private final String thumbnail;
    private long timeStamp;
    private final String title;
    private Long totalDuration;
    private final String videoUrl;

    public VideoDetailPlayBean(String string2, String string3, int n8, int n9, long l8, String string4, String string5, String string6, String string7, long l9, String string8, Long l10, Long l11, String string9, Integer n10, boolean bl, String string10, String string11, String string12, long l12, ArrayList arrayList, Long l13, Long l14, boolean bl2, boolean bl3, boolean bl4, String string13) {
        Intrinsics.h(string2, "subjectId");
        Intrinsics.h(string3, "id");
        Intrinsics.h(string10, "playMode");
        this.subjectId = string2;
        this.id = string3;
        this.ep = n8;
        this.se = n9;
        this.progress = l8;
        this.title = string4;
        this.coverUrl = string5;
        this.thumbnail = string6;
        this.videoUrl = string7;
        this.timeStamp = l9;
        this.subtitleSelectId = string8;
        this.totalDuration = l10;
        this.subjectDurationSeconds = l11;
        this.averageHueLight = string9;
        this.subjectType = n10;
        this.hasDelete = bl;
        this.playMode = string10;
        this.downloadUrl = string11;
        this.downloadFilePath = string12;
        this.downloadSize = l12;
        this.dubs = arrayList;
        this.lastAdStartTimeStamp = l13;
        this.lastAdEndTimeStamp = l14;
        this.rewardPlayed = bl2;
        this.rewardUnlock = bl3;
        this.rewardFree = bl4;
        this.ops = string13;
    }

    public /* synthetic */ VideoDetailPlayBean(String string2, String string3, int n8, int n9, long l8, String string4, String string5, String string6, String string7, long l9, String string8, Long l10, Long l11, String string9, Integer n10, boolean bl, String string10, String string11, String string12, long l12, ArrayList arrayList, Long l13, Long l14, boolean bl2, boolean bl3, boolean bl4, String string13, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        Number number;
        Long l15;
        Long l16;
        Object object;
        int n12 = n11;
        int n13 = n11 & 4;
        int n14 = n13 != 0 ? 0 : n8;
        n13 = n12 & 8;
        int n15 = n13 != 0 ? 0 : n9;
        n13 = n12 & 0x10;
        long l17 = 0L;
        long l18 = n13 != 0 ? l17 : l8;
        n13 = n12 & 0x20;
        String string14 = n13 != 0 ? null : string4;
        n13 = n12 & 0x40;
        String string15 = n13 != 0 ? null : string5;
        n13 = n12 & 0x80;
        String string16 = n13 != 0 ? null : string6;
        n13 = n12 & 0x100;
        String string17 = n13 != 0 ? null : string7;
        n13 = n12 & 0x200;
        long l19 = n13 != 0 ? l17 : l9;
        n13 = n12 & 0x400;
        String string18 = n13 != 0 ? null : string8;
        n13 = n12 & 0x800;
        if (n13 != 0) {
            object = l17;
            l16 = object;
        } else {
            l16 = l10;
        }
        n13 = n12 & 0x1000;
        if (n13 != 0) {
            object = l17;
            l15 = object;
        } else {
            l15 = l11;
        }
        n13 = n12 & 0x2000;
        String string19 = n13 != 0 ? null : string9;
        n13 = n12 & 0x4000;
        if (n13 != 0) {
            n13 = 1;
            object = n13;
            number = object;
        } else {
            number = n10;
        }
        n13 = 0x8000 & n12;
        boolean bl5 = n13 != 0 ? false : bl;
        n13 = 0x10000 & n12;
        Object object2 = n13 != 0 ? (object = PlayMode.STREAM.getValue()) : string10;
        n13 = 0x20000 & n12;
        String string20 = n13 != 0 ? null : string11;
        n13 = 0x40000 & n12;
        String string21 = n13 != 0 ? null : string12;
        n13 = 0x80000 & n12;
        long l20 = n13 != 0 ? l17 : l12;
        n13 = 0x100000 & n12;
        ArrayList arrayList2 = n13 != 0 ? null : arrayList;
        n13 = 0x200000 & n12;
        Long l21 = n13 != 0 ? null : l13;
        n13 = 0x400000 & n12;
        Long l22 = n13 != 0 ? null : l14;
        n13 = 0x800000 & n12;
        boolean bl6 = n13 != 0 ? false : bl2;
        n13 = 0x1000000 & n12;
        boolean bl7 = n13 != 0 ? false : bl3;
        n13 = 0x2000000 & n12;
        boolean bl8 = n13 != 0 ? false : bl4;
        n13 = 0x4000000;
        String string22 = (n12 &= n13) != 0 ? null : string13;
        this(string2, string3, n14, n15, l18, string14, string15, string16, string17, l19, string18, l16, l15, string19, (Integer)number, bl5, (String)object2, string20, string21, l20, arrayList2, l21, l22, bl6, bl7, bl8, string22);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ VideoDetailPlayBean copy$default(VideoDetailPlayBean videoDetailPlayBean, String string2, String string3, int n8, int n9, long l8, String string4, String string5, String string6, String string7, long l9, String string8, Long l10, Long l11, String object, Integer object2, boolean bl, String object3, String object4, String object5, long l12, ArrayList object6, Long object7, Long object8, boolean bl2, boolean bl3, boolean bl4, String string9, int n10, Object object9) {
        void var57_68;
        void var57_65;
        void var57_62;
        void var57_58;
        VideoDetailPlayBean videoDetailPlayBean2 = videoDetailPlayBean;
        int n11 = n10;
        int n12 = n10 & 1;
        String string10 = n12 != 0 ? videoDetailPlayBean.subjectId : string2;
        int n13 = n11 & 2;
        String string11 = n13 != 0 ? videoDetailPlayBean2.id : string3;
        int n14 = n11 & 4;
        n14 = n14 != 0 ? videoDetailPlayBean2.ep : n8;
        int n15 = n11 & 8;
        n15 = n15 != 0 ? videoDetailPlayBean2.se : n9;
        int n16 = n11 & 0x10;
        long l13 = n16 != 0 ? videoDetailPlayBean2.progress : l8;
        int n17 = n11 & 0x20;
        String string12 = n17 != 0 ? videoDetailPlayBean2.title : string4;
        int n18 = n11 & 0x40;
        String string13 = n18 != 0 ? videoDetailPlayBean2.coverUrl : string5;
        int n19 = n11 & 0x80;
        String string14 = n19 != 0 ? videoDetailPlayBean2.thumbnail : string6;
        int n20 = n11 & 0x100;
        String string15 = n20 != 0 ? videoDetailPlayBean2.videoUrl : string7;
        int n21 = n11 & 0x200;
        long l14 = n21 != 0 ? videoDetailPlayBean2.timeStamp : l9;
        int n22 = n11 & 0x400;
        Object object10 = n22 != 0 ? videoDetailPlayBean2.subtitleSelectId : string8;
        int bl5 = n11 & 0x800;
        Object object11 = bl5 != 0 ? videoDetailPlayBean2.totalDuration : l10;
        l10 = object11;
        int n23 = n11 & 0x1000;
        object11 = n23 != 0 ? videoDetailPlayBean2.subjectDurationSeconds : l11;
        l11 = object11;
        int n24 = n11 & 0x2000;
        object11 = n24 != 0 ? videoDetailPlayBean2.averageHueLight : object;
        object = object11;
        int n25 = n11 & 0x4000;
        object11 = n25 != 0 ? videoDetailPlayBean2.subjectType : object2;
        int n26 = n11 & 0x8000;
        object2 = object11;
        if (n26 != 0) {
            boolean bl6 = videoDetailPlayBean2.hasDelete;
        } else {
            boolean bl7 = bl;
        }
        n26 = n11 & 0x10000;
        bl = var57_58;
        object11 = n26 != 0 ? videoDetailPlayBean2.playMode : object3;
        n26 = n11 & 0x20000;
        object3 = object11;
        object11 = n26 != 0 ? videoDetailPlayBean2.downloadUrl : object4;
        n26 = n11 & 0x40000;
        object4 = object11;
        object11 = n26 != 0 ? videoDetailPlayBean2.downloadFilePath : object5;
        n26 = n11 & 0x80000;
        string8 = object10;
        object5 = object11;
        long l15 = n26 != 0 ? videoDetailPlayBean2.downloadSize : l12;
        n26 = n11 & 0x100000;
        l12 = l15;
        object10 = n26 != 0 ? videoDetailPlayBean2.dubs : object6;
        int n27 = 0x200000 & n11;
        object11 = n27 != 0 ? videoDetailPlayBean2.lastAdStartTimeStamp : object7;
        n26 = n11 & 0x400000;
        object7 = object11;
        object11 = n26 != 0 ? videoDetailPlayBean2.lastAdEndTimeStamp : object8;
        n26 = n11 & 0x800000;
        object8 = object11;
        if (n26 != 0) {
            boolean bl8 = videoDetailPlayBean2.rewardPlayed;
        } else {
            boolean bl9 = bl2;
        }
        n26 = n11 & 0x1000000;
        bl2 = var57_62;
        if (n26 != 0) {
            boolean bl10 = videoDetailPlayBean2.rewardUnlock;
        } else {
            boolean bl11 = bl3;
        }
        n26 = n11 & 0x2000000;
        bl3 = var57_65;
        if (n26 != 0) {
            boolean bl12 = videoDetailPlayBean2.rewardFree;
        } else {
            boolean bl13 = bl4;
        }
        n26 = 0x4000000;
        String string16 = (n11 &= n26) != 0 ? videoDetailPlayBean2.ops : string9;
        string2 = string10;
        string3 = string11;
        n8 = n14;
        n9 = n15;
        l8 = l13;
        string4 = string12;
        string5 = string13;
        string6 = string14;
        string7 = string15;
        l9 = l14;
        object6 = object10;
        bl4 = var57_68;
        string9 = string16;
        return videoDetailPlayBean.copy(string10, string11, n14, n15, l13, string12, string13, string14, string15, l14, string8, l10, l11, (String)object, (Integer)object2, bl, (String)object3, (String)object4, (String)object5, l12, (ArrayList)object10, (Long)object7, (Long)object8, bl2, bl3, (boolean)var57_68, string16);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final long component10() {
        return this.timeStamp;
    }

    public final String component11() {
        return this.subtitleSelectId;
    }

    public final Long component12() {
        return this.totalDuration;
    }

    public final Long component13() {
        return this.subjectDurationSeconds;
    }

    public final String component14() {
        return this.averageHueLight;
    }

    public final Integer component15() {
        return this.subjectType;
    }

    public final boolean component16() {
        return this.hasDelete;
    }

    public final String component17() {
        return this.playMode;
    }

    public final String component18() {
        return this.downloadUrl;
    }

    public final String component19() {
        return this.downloadFilePath;
    }

    public final String component2() {
        return this.id;
    }

    public final long component20() {
        return this.downloadSize;
    }

    public final ArrayList component21() {
        return this.dubs;
    }

    public final Long component22() {
        return this.lastAdStartTimeStamp;
    }

    public final Long component23() {
        return this.lastAdEndTimeStamp;
    }

    public final boolean component24() {
        return this.rewardPlayed;
    }

    public final boolean component25() {
        return this.rewardUnlock;
    }

    public final boolean component26() {
        return this.rewardFree;
    }

    public final String component27() {
        return this.ops;
    }

    public final int component3() {
        return this.ep;
    }

    public final int component4() {
        return this.se;
    }

    public final long component5() {
        return this.progress;
    }

    public final String component6() {
        return this.title;
    }

    public final String component7() {
        return this.coverUrl;
    }

    public final String component8() {
        return this.thumbnail;
    }

    public final String component9() {
        return this.videoUrl;
    }

    public final VideoDetailPlayBean copy(String string2, String string3, int n8, int n9, long l8, String string4, String string5, String string6, String string7, long l9, String string8, Long l10, Long l11, String string9, Integer n10, boolean bl, String string10, String string11, String string12, long l12, ArrayList arrayList, Long l13, Long l14, boolean bl2, boolean bl3, boolean bl4, String string13) {
        Intrinsics.h(string2, "subjectId");
        Intrinsics.h(string3, "id");
        Intrinsics.h(string10, "playMode");
        VideoDetailPlayBean videoDetailPlayBean = new VideoDetailPlayBean(string2, string3, n8, n9, l8, string4, string5, string6, string7, l9, string8, l10, l11, string9, n10, bl, string10, string11, string12, l12, arrayList, l13, l14, bl2, bl3, bl4, string13);
        return videoDetailPlayBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof VideoDetailPlayBean;
        if (n8 == 0) {
            return false;
        }
        object = (VideoDetailPlayBean)object;
        Object object2 = this.subjectId;
        Object object3 = ((VideoDetailPlayBean)object).subjectId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.id;
        object3 = ((VideoDetailPlayBean)object).id;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.ep;
        int n9 = ((VideoDetailPlayBean)object).ep;
        if (n8 != n9) {
            return false;
        }
        n8 = this.se;
        n9 = ((VideoDetailPlayBean)object).se;
        if (n8 != n9) {
            return false;
        }
        long l8 = this.progress;
        long l9 = ((VideoDetailPlayBean)object).progress;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        object2 = this.title;
        object3 = ((VideoDetailPlayBean)object).title;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.coverUrl;
        object3 = ((VideoDetailPlayBean)object).coverUrl;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.thumbnail;
        object3 = ((VideoDetailPlayBean)object).thumbnail;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.videoUrl;
        object3 = ((VideoDetailPlayBean)object).videoUrl;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        l8 = this.timeStamp;
        l9 = ((VideoDetailPlayBean)object).timeStamp;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        object2 = this.subtitleSelectId;
        object3 = ((VideoDetailPlayBean)object).subtitleSelectId;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.totalDuration;
        object3 = ((VideoDetailPlayBean)object).totalDuration;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.subjectDurationSeconds;
        object3 = ((VideoDetailPlayBean)object).subjectDurationSeconds;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.averageHueLight;
        object3 = ((VideoDetailPlayBean)object).averageHueLight;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.subjectType;
        object3 = ((VideoDetailPlayBean)object).subjectType;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.hasDelete ? 1 : 0;
        n9 = ((VideoDetailPlayBean)object).hasDelete ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        object2 = this.playMode;
        object3 = ((VideoDetailPlayBean)object).playMode;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.downloadUrl;
        object3 = ((VideoDetailPlayBean)object).downloadUrl;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.downloadFilePath;
        object3 = ((VideoDetailPlayBean)object).downloadFilePath;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        l8 = this.downloadSize;
        l9 = ((VideoDetailPlayBean)object).downloadSize;
        long l12 = l8 - l9;
        n8 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        object2 = this.dubs;
        object3 = ((VideoDetailPlayBean)object).dubs;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.lastAdStartTimeStamp;
        object3 = ((VideoDetailPlayBean)object).lastAdStartTimeStamp;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.lastAdEndTimeStamp;
        object3 = ((VideoDetailPlayBean)object).lastAdEndTimeStamp;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.rewardPlayed ? 1 : 0;
        n9 = ((VideoDetailPlayBean)object).rewardPlayed ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        n8 = this.rewardUnlock ? 1 : 0;
        n9 = ((VideoDetailPlayBean)object).rewardUnlock ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        n8 = this.rewardFree ? 1 : 0;
        n9 = ((VideoDetailPlayBean)object).rewardFree ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        object2 = this.ops;
        object = ((VideoDetailPlayBean)object).ops;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getAverageHueLight() {
        return this.averageHueLight;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDownloadFilePath() {
        return this.downloadFilePath;
    }

    public final long getDownloadSize() {
        return this.downloadSize;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final ArrayList getDubs() {
        return this.dubs;
    }

    public final int getEp() {
        return this.ep;
    }

    public final boolean getHasDelete() {
        return this.hasDelete;
    }

    public final String getId() {
        return this.id;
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

    public final int getSe() {
        return this.se;
    }

    public final Long getSubjectDurationSeconds() {
        return this.subjectDurationSeconds;
    }

    public final String getSubjectId() {
        return this.subjectId;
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

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        String string2 = this.subjectId;
        int n8 = string2.hashCode() * 31;
        int n9 = this.id.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.ep;
        n8 = (n8 + n9) * 31;
        n9 = this.se;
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
        object = this.videoUrl;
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
        object = this.dubs;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((ArrayList)object).hashCode();
        }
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
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n8 + n10;
    }

    public final void setAverageHueLight(String string2) {
        this.averageHueLight = string2;
    }

    public final void setDownloadFilePath(String string2) {
        this.downloadFilePath = string2;
    }

    public final void setDownloadSize(long l8) {
        this.downloadSize = l8;
    }

    public final void setDownloadUrl(String string2) {
        this.downloadUrl = string2;
    }

    public final void setDubs(ArrayList arrayList) {
        this.dubs = arrayList;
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

    public String toString() {
        Object object = this;
        Object object2 = this.subjectId;
        String string2 = this.id;
        int n8 = this.ep;
        int n9 = this.se;
        long l8 = this.progress;
        String string3 = this.title;
        String string4 = this.coverUrl;
        String string5 = this.thumbnail;
        String string6 = this.videoUrl;
        long l9 = this.timeStamp;
        String string7 = this.subtitleSelectId;
        Serializable serializable = this.totalDuration;
        Long l10 = this.subjectDurationSeconds;
        String string8 = this.averageHueLight;
        Integer n10 = this.subjectType;
        boolean bl = this.hasDelete;
        String string9 = this.playMode;
        String string10 = this.downloadUrl;
        String string11 = this.downloadFilePath;
        Long l11 = serializable;
        String string12 = string11;
        long l12 = this.downloadSize;
        serializable = this.dubs;
        Long l13 = this.lastAdStartTimeStamp;
        Long l14 = this.lastAdEndTimeStamp;
        boolean bl2 = this.rewardPlayed;
        boolean bl3 = this.rewardUnlock;
        boolean bl4 = this.rewardFree;
        string11 = this.ops;
        object = new StringBuilder();
        ((StringBuilder)object).append("VideoDetailPlayBean(subjectId=");
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(", id=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", ep=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", se=");
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", progress=");
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append(", title=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", coverUrl=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", thumbnail=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", videoUrl=");
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", timeStamp=");
        ((StringBuilder)object).append(l9);
        ((StringBuilder)object).append(", subtitleSelectId=");
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", totalDuration=");
        object2 = l11;
        ((StringBuilder)object).append(l11);
        ((StringBuilder)object).append(", subjectDurationSeconds=");
        object2 = l10;
        ((StringBuilder)object).append(l10);
        ((StringBuilder)object).append(", averageHueLight=");
        object2 = string8;
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", subjectType=");
        object2 = n10;
        ((StringBuilder)object).append(n10);
        ((StringBuilder)object).append(", hasDelete=");
        ((StringBuilder)object).append(bl);
        ((StringBuilder)object).append(", playMode=");
        object2 = string9;
        ((StringBuilder)object).append(string9);
        ((StringBuilder)object).append(", downloadUrl=");
        object2 = string10;
        ((StringBuilder)object).append(string10);
        ((StringBuilder)object).append(", downloadFilePath=");
        object2 = string12;
        ((StringBuilder)object).append(string12);
        ((StringBuilder)object).append(", downloadSize=");
        ((StringBuilder)object).append(l12);
        ((StringBuilder)object).append(", dubs=");
        ((StringBuilder)object).append(serializable);
        ((StringBuilder)object).append(", lastAdStartTimeStamp=");
        object2 = l13;
        ((StringBuilder)object).append(l13);
        ((StringBuilder)object).append(", lastAdEndTimeStamp=");
        object2 = l14;
        ((StringBuilder)object).append(l14);
        ((StringBuilder)object).append(", rewardPlayed=");
        ((StringBuilder)object).append(bl2);
        ((StringBuilder)object).append(", rewardUnlock=");
        ((StringBuilder)object).append(bl3);
        ((StringBuilder)object).append(", rewardFree=");
        ((StringBuilder)object).append(bl4);
        ((StringBuilder)object).append(", ops=");
        object2 = string11;
        ((StringBuilder)object).append(string11);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }
}

