/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.bean;

import ao.e;
import com.transsion.shorttv.bean.Link;
import com.transsion.shorttv.bean.Media;
import com.transsion.shorttv.utils.h;
import com.transsion.shorttv.utils.i;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTVItem
implements Serializable {
    private String description;
    private transient int downloadStatus;
    private int ep;
    private String id;
    private Link link;
    private int needPaid;
    private transient long playProgress;
    private int se;
    private String subjectId;
    private Media video;
    private String videoId;

    public ShortTVItem() {
        this(null, null, 0, 0, null, null, null, null, 0L, 0, 0, 2047, null);
    }

    public ShortTVItem(String string2, String string3, int n8, int n9, String string4, Media media, Link link, String string5, long l8, int n10, int n11) {
        this.id = string2;
        this.subjectId = string3;
        this.se = n8;
        this.ep = n9;
        this.videoId = string4;
        this.video = media;
        this.link = link;
        this.description = string5;
        this.playProgress = l8;
        this.downloadStatus = n10;
        this.needPaid = n11;
    }

    public /* synthetic */ ShortTVItem(String object, String string2, int n8, int n9, String string3, Media object2, Link serializable, String object3, long l8, int n10, int n11, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        Link link;
        Media media;
        String string4;
        String string5;
        String string6;
        int n13 = n12;
        int n14 = n12 & 1;
        String string7 = null;
        if (n14 != 0) {
            n14 = 0;
            string6 = null;
        } else {
            string6 = object;
        }
        int n15 = n13 & 2;
        if (n15 != 0) {
            n15 = 0;
            string5 = null;
        } else {
            string5 = string2;
        }
        int n16 = n13 & 4;
        int n17 = 0;
        n16 = n16 != 0 ? 0 : n8;
        int n18 = n13 & 8;
        n18 = n18 != 0 ? 0 : n9;
        int n19 = n13 & 0x10;
        if (n19 != 0) {
            n19 = 0;
            string4 = null;
        } else {
            string4 = string3;
        }
        int n20 = n13 & 0x20;
        if (n20 != 0) {
            n20 = 0;
            media = null;
        } else {
            media = object2;
        }
        int n21 = n13 & 0x40;
        if (n21 != 0) {
            n21 = 0;
            link = null;
        } else {
            link = serializable;
        }
        int n22 = n13 & 0x80;
        if (n22 == 0) {
            string7 = object3;
        }
        n22 = n13 & 0x100;
        long l9 = n22 != 0 ? 0L : l8;
        int n23 = n13 & 0x200;
        n23 = n23 != 0 ? 0 : n10;
        if ((n13 &= 0x400) == 0) {
            n17 = n11;
        }
        object = this;
        string2 = string6;
        n9 = n16;
        object2 = string4;
        serializable = media;
        object3 = link;
        n11 = n23;
        n12 = n17;
        this(string6, string5, n16, n18, string4, media, link, string7, l9, n23, n17);
    }

    public static /* synthetic */ ShortTVItem copy$default(ShortTVItem shortTVItem, String string2, String string3, int n8, int n9, String string4, Media media, Link link, String string5, long l8, int n10, int n11, int n12, Object object) {
        ShortTVItem shortTVItem2 = shortTVItem;
        int n13 = n12;
        int n14 = n12 & 1;
        String string6 = n14 != 0 ? shortTVItem.id : string2;
        int n15 = n13 & 2;
        String string7 = n15 != 0 ? shortTVItem2.subjectId : string3;
        int n16 = n13 & 4;
        n16 = n16 != 0 ? shortTVItem2.se : n8;
        int n17 = n13 & 8;
        n17 = n17 != 0 ? shortTVItem2.ep : n9;
        int n18 = n13 & 0x10;
        String string8 = n18 != 0 ? shortTVItem2.videoId : string4;
        int n19 = n13 & 0x20;
        Media media2 = n19 != 0 ? shortTVItem2.video : media;
        int n20 = n13 & 0x40;
        Link link2 = n20 != 0 ? shortTVItem2.link : link;
        int n21 = n13 & 0x80;
        String string9 = n21 != 0 ? shortTVItem2.description : string5;
        int n22 = n13 & 0x100;
        long l9 = n22 != 0 ? shortTVItem2.playProgress : l8;
        int n23 = n13 & 0x200;
        n23 = n23 != 0 ? shortTVItem2.downloadStatus : n10;
        n13 = (n13 &= 0x400) != 0 ? shortTVItem2.needPaid : n11;
        string2 = string6;
        string3 = string7;
        n8 = n16;
        n9 = n17;
        string4 = string8;
        media = media2;
        link = link2;
        string5 = string9;
        l8 = l9;
        n10 = n23;
        n11 = n13;
        return shortTVItem.copy(string6, string7, n16, n17, string8, media2, link2, string9, l9, n23, n13);
    }

    public final String component1() {
        return this.id;
    }

    public final int component10() {
        return this.downloadStatus;
    }

    public final int component11() {
        return this.needPaid;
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

    public final String component8() {
        return this.description;
    }

    public final long component9() {
        return this.playProgress;
    }

    public final ShortTVItem copy(String string2, String string3, int n8, int n9, String string4, Media media, Link link, String string5, long l8, int n10, int n11) {
        ShortTVItem shortTVItem = new ShortTVItem(string2, string3, n8, n9, string4, media, link, string5, l8, n10, n11);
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
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.shorttv.bean.ShortTVItem");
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

    public final int getNeedPaid() {
        return this.needPaid;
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

    public final void setNeedPaid(int n8) {
        this.needPaid = n8;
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

    /*
     * Unable to fully structure code
     */
    public final e toMediaSource() {
        var1_1 = h.a.d();
        var2_2 = var1_1.getInt("k_short_tv_resolution", 0);
        var3_3 = this.video;
        var4_4 = null;
        if (var3_3 != null && (var3_3 = var3_3.getAddressList()) != null) {
            var1_1 = i.d((List)var3_3, var2_2);
        } else {
            var2_2 = 0;
            var1_1 = null;
        }
        if (var1_1 != null && (var1_1 = var1_1.getUrl()) != null) lbl-1000:
        // 2 sources

        {
            while (true) {
                var5_5 = var1_1;
                break;
            }
        } else {
            var1_1 = this.video;
            if (var1_1 != null && (var1_1 = var1_1.getVideoAddress()) != null) {
                var1_1 = var1_1.getUrl();
                ** continue;
            }
            var5_5 = null;
        }
        if (var5_5 != null && (var2_2 = var5_5.length()) != 0) {
            var6_6 = this.ep;
            var7_7 = 24;
            var4_4 = new e((String)var5_5, (String)var5_5, var6_6, null, null, var7_7, null);
        }
        return var4_4;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.subjectId;
        int n8 = this.se;
        int n9 = this.ep;
        String string4 = this.videoId;
        Media media = this.video;
        Link link = this.link;
        String string5 = this.description;
        long l8 = this.playProgress;
        int n10 = this.downloadStatus;
        int n11 = this.needPaid;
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
        stringBuilder.append(", description=");
        stringBuilder.append(string5);
        stringBuilder.append(", playProgress=");
        stringBuilder.append(l8);
        stringBuilder.append(", downloadStatus=");
        stringBuilder.append(n10);
        stringBuilder.append(", needPaid=");
        stringBuilder.append(n11);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final String toStringAboutLock() {
        String string2 = this.id;
        int n8 = this.ep;
        int n9 = this.needPaid;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShortTVItem(miniId=");
        stringBuilder.append(string2);
        stringBuilder.append(", ep=");
        stringBuilder.append(n8);
        stringBuilder.append(", needPaid=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

