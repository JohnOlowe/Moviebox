/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import ao.e;
import com.transsion.shorttv_pugc.ShorttvModel$StreamInfo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.Link;
import com.transsion.shorttv_pugc.bean.Media;
import com.transsion.shorttv_pugc.bean.Video;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTVItem
implements Serializable {
    private int coin;
    private String description;
    private transient int downloadStatus;
    private int ep;
    private String id;
    private Link link;
    private int lockStatus;
    private transient long playProgress;
    private int se;
    private String subjectId;
    private Media video;
    private String videoId;

    public ShortTVItem() {
        this(null, null, 0, 0, null, null, null, 0, 0, null, 0L, 0, 4095, null);
    }

    public ShortTVItem(ShorttvModel$UGCVideo shorttvModel$UGCVideo, ShorttvModel$StreamInfo shorttvModel$StreamInfo) {
        int n8;
        Intrinsics.h(shorttvModel$UGCVideo, "ugcVideo");
        Intrinsics.h(shorttvModel$StreamInfo, "streamInfo");
        int n9 = 4095;
        ShortTVItem shortTVItem = null;
        int n10 = 0;
        Object object = null;
        Cover cover = null;
        String string2 = null;
        long l8 = 0L;
        Object object2 = this;
        this(null, null, 0, 0, null, null, null, 0, 0, null, l8, 0, n9, null);
        object2 = shorttvModel$StreamInfo.getId();
        if (object2 == null) {
            object2 = shorttvModel$StreamInfo.getUrl();
        }
        shortTVItem = this;
        this.id = object2;
        this.subjectId = object2 = shorttvModel$UGCVideo.getUgcVideoId();
        object2 = shorttvModel$UGCVideo.getBelongToCollection();
        if (object2 != null && (object2 = ((ShorttvModel$UGCVideoCollection)object2).getCollectionId()) != null) {
            n8 = ((String)object2).hashCode();
        } else {
            n8 = 0;
            object2 = null;
        }
        shortTVItem.se = n8;
        object2 = shorttvModel$UGCVideo.getBelongToCollection();
        if (object2 != null && (object2 = ((ShorttvModel$UGCVideoCollection)object2).getPosition()) != null) {
            n8 = (Integer)object2;
        } else {
            n8 = 0;
            object2 = null;
        }
        shortTVItem.ep = n8;
        shortTVItem.videoId = object2 = shorttvModel$StreamInfo.getId();
        shortTVItem.description = object2 = shorttvModel$UGCVideo.getDescription();
        cover = shorttvModel$UGCVideo.getCover();
        string2 = shorttvModel$StreamInfo.getFormat();
        object = shorttvModel$StreamInfo.getDuration();
        if (object != null) {
            long l9 = (Long)object;
            n10 = (int)l9;
            object = n10;
        } else {
            n10 = 0;
            object = null;
        }
        String string3 = shorttvModel$StreamInfo.getUrl();
        Video video = new Video(null, null, (Integer)object, null, null, null, string3, null, null);
        object = object2;
        shortTVItem.video = object2 = new Media(null, cover, null, null, string2, null, video, null);
        shortTVItem.lockStatus = 1;
        shortTVItem.coin = 0;
        shortTVItem.playProgress = 0L;
        shortTVItem.downloadStatus = 0;
    }

    public ShortTVItem(String string2, String string3, int n8, int n9, String string4, Media media, Link link, int n10, int n11, String string5, long l8, int n12) {
        this.id = string2;
        this.subjectId = string3;
        this.se = n8;
        this.ep = n9;
        this.videoId = string4;
        this.video = media;
        this.link = link;
        this.lockStatus = n10;
        this.coin = n11;
        this.description = string5;
        this.playProgress = l8;
        this.downloadStatus = n12;
    }

    public /* synthetic */ ShortTVItem(String object, String string2, int n8, int n9, String string3, Media object2, Link serializable, int n10, int n11, String string4, long l8, int n12, int n13, DefaultConstructorMarker defaultConstructorMarker) {
        Link link;
        Media media;
        String string5;
        String string6;
        String string7;
        int n14 = n13;
        int n15 = n13 & 1;
        String string8 = null;
        if (n15 != 0) {
            n15 = 0;
            string7 = null;
        } else {
            string7 = object;
        }
        int n16 = n14 & 2;
        if (n16 != 0) {
            n16 = 0;
            string6 = null;
        } else {
            string6 = string2;
        }
        int n17 = n14 & 4;
        int n18 = 0;
        n17 = n17 != 0 ? 0 : n8;
        int n19 = n14 & 8;
        n19 = n19 != 0 ? 0 : n9;
        int n20 = n14 & 0x10;
        if (n20 != 0) {
            n20 = 0;
            string5 = null;
        } else {
            string5 = string3;
        }
        int n21 = n14 & 0x20;
        if (n21 != 0) {
            n21 = 0;
            media = null;
        } else {
            media = object2;
        }
        int n22 = n14 & 0x40;
        if (n22 != 0) {
            n22 = 0;
            link = null;
        } else {
            link = serializable;
        }
        int n23 = n14 & 0x80;
        n23 = n23 != 0 ? 0 : n10;
        int n24 = n14 & 0x100;
        n24 = n24 != 0 ? 0 : n11;
        int n25 = n14 & 0x200;
        if (n25 == 0) {
            string8 = string4;
        }
        n25 = n14 & 0x400;
        long l9 = n25 != 0 ? 0L : l8;
        if ((n14 &= 0x800) == 0) {
            n18 = n12;
        }
        object = this;
        string2 = string7;
        n9 = n17;
        object2 = string5;
        serializable = media;
        n11 = n23;
        n13 = n18;
        this(string7, string6, n17, n19, string5, media, link, n23, n24, string8, l9, n18);
    }

    public static /* synthetic */ ShortTVItem copy$default(ShortTVItem shortTVItem, String string2, String string3, int n8, int n9, String string4, Media media, Link link, int n10, int n11, String string5, long l8, int n12, int n13, Object object) {
        ShortTVItem shortTVItem2 = shortTVItem;
        int n14 = n13;
        int n15 = n13 & 1;
        String string6 = n15 != 0 ? shortTVItem.id : string2;
        int n16 = n14 & 2;
        String string7 = n16 != 0 ? shortTVItem2.subjectId : string3;
        int n17 = n14 & 4;
        n17 = n17 != 0 ? shortTVItem2.se : n8;
        int n18 = n14 & 8;
        n18 = n18 != 0 ? shortTVItem2.ep : n9;
        int n19 = n14 & 0x10;
        String string8 = n19 != 0 ? shortTVItem2.videoId : string4;
        int n20 = n14 & 0x20;
        Media media2 = n20 != 0 ? shortTVItem2.video : media;
        int n21 = n14 & 0x40;
        Link link2 = n21 != 0 ? shortTVItem2.link : link;
        int n22 = n14 & 0x80;
        n22 = n22 != 0 ? shortTVItem2.lockStatus : n10;
        int n23 = n14 & 0x100;
        n23 = n23 != 0 ? shortTVItem2.coin : n11;
        int n24 = n14 & 0x200;
        String string9 = n24 != 0 ? shortTVItem2.description : string5;
        int n25 = n14 & 0x400;
        long l9 = n25 != 0 ? shortTVItem2.playProgress : l8;
        n14 = (n14 &= 0x800) != 0 ? shortTVItem2.downloadStatus : n12;
        string2 = string6;
        string3 = string7;
        n8 = n17;
        n9 = n18;
        string4 = string8;
        media = media2;
        link = link2;
        n10 = n22;
        n11 = n23;
        string5 = string9;
        l8 = l9;
        n12 = n14;
        return shortTVItem.copy(string6, string7, n17, n18, string8, media2, link2, n22, n23, string9, l9, n14);
    }

    public final String component1() {
        return this.id;
    }

    public final String component10() {
        return this.description;
    }

    public final long component11() {
        return this.playProgress;
    }

    public final int component12() {
        return this.downloadStatus;
    }

    public final String component2() {
        return this.subjectId;
    }

    public final int component3() {
        return this.se;
    }

    public final int component4() {
        return this.ep;
    }

    public final String component5() {
        return this.videoId;
    }

    public final Media component6() {
        return this.video;
    }

    public final Link component7() {
        return this.link;
    }

    public final int component8() {
        return this.lockStatus;
    }

    public final int component9() {
        return this.coin;
    }

    public final ShortTVItem copy(String string2, String string3, int n8, int n9, String string4, Media media, Link link, int n10, int n11, String string5, long l8, int n12) {
        ShortTVItem shortTVItem = new ShortTVItem(string2, string3, n8, n9, string4, media, link, n10, n11, string5, l8, n12);
        return shortTVItem;
    }

    public boolean equals(Object object) {
        int n8;
        Object object2;
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        if (object != null) {
            object2 = object.getClass();
        } else {
            n8 = 0;
            object2 = null;
        }
        n8 = Intrinsics.c(ShortTVItem.class, object2);
        if (n8 == 0) {
            return false;
        }
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.shorttv_pugc.bean.ShortTVItem");
        object = (ShortTVItem)object;
        object2 = this.subjectId;
        String string2 = ((ShortTVItem)object).subjectId;
        n8 = Intrinsics.c(object2, string2);
        if (n8 == 0) {
            return false;
        }
        n8 = this.se;
        int n9 = ((ShortTVItem)object).se;
        if (n8 != n9) {
            return false;
        }
        n8 = this.ep;
        int n10 = ((ShortTVItem)object).ep;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getCoin() {
        return this.coin;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getDownloadStatus() {
        return this.downloadStatus;
    }

    public final int getEp() {
        return this.ep;
    }

    public final String getId() {
        return this.id;
    }

    public final Link getLink() {
        return this.link;
    }

    public final int getLockStatus() {
        return this.lockStatus;
    }

    public final long getPlayProgress() {
        return this.playProgress;
    }

    public final int getSe() {
        return this.se;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final Media getVideo() {
        return this.video;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        int n8;
        String string2 = this.subjectId;
        if (string2 != null) {
            n8 = string2.hashCode();
        } else {
            n8 = 0;
            string2 = null;
        }
        n8 *= 31;
        int n9 = this.se;
        n8 = (n8 + n9) * 31;
        n9 = this.ep;
        return n8 + n9;
    }

    public final void setCoin(int n8) {
        this.coin = n8;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setDownloadStatus(int n8) {
        this.downloadStatus = n8;
    }

    public final void setEp(int n8) {
        this.ep = n8;
    }

    public final void setId(String string2) {
        this.id = string2;
    }

    public final void setLink(Link link) {
        this.link = link;
    }

    public final void setLockStatus(int n8) {
        this.lockStatus = n8;
    }

    public final void setPlayProgress(long l8) {
        this.playProgress = l8;
    }

    public final void setSe(int n8) {
        this.se = n8;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setVideo(Media media) {
        this.video = media;
    }

    public final void setVideoId(String string2) {
        this.videoId = string2;
    }

    public final e toMediaSource() {
        int n8;
        Object object = this.video;
        e e9 = null;
        Object object2 = object != null && (object = ((Media)object).getVideoAddress()) != null ? (object = ((Video)object).getUrl()) : null;
        if (object2 != null && (n8 = object2.length()) != 0) {
            int n9 = this.ep;
            int n10 = 24;
            e9 = new e((String)object2, (String)object2, n9, null, null, n10, null);
        }
        return e9;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.subjectId;
        int n8 = this.se;
        int n9 = this.ep;
        String string4 = this.videoId;
        Media media = this.video;
        Link link = this.link;
        int n10 = this.lockStatus;
        int n11 = this.coin;
        String string5 = this.description;
        long l8 = this.playProgress;
        int n12 = this.downloadStatus;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShortTVItem(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", subjectId=");
        stringBuilder.append(string3);
        stringBuilder.append(", se=");
        stringBuilder.append(n8);
        stringBuilder.append(", ep=");
        stringBuilder.append(n9);
        stringBuilder.append(", videoId=");
        stringBuilder.append(string4);
        stringBuilder.append(", video=");
        stringBuilder.append(media);
        stringBuilder.append(", link=");
        stringBuilder.append(link);
        stringBuilder.append(", lockStatus=");
        stringBuilder.append(n10);
        stringBuilder.append(", coin=");
        stringBuilder.append(n11);
        stringBuilder.append(", description=");
        stringBuilder.append(string5);
        stringBuilder.append(", playProgress=");
        stringBuilder.append(l8);
        stringBuilder.append(", downloadStatus=");
        stringBuilder.append(n12);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

