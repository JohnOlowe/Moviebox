/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class VideoDetailStreamList
implements Serializable {
    private int ep;
    private int se;
    private final List streams;
    private String title;

    public VideoDetailStreamList(List list2, int n8, int n9, String string2) {
        Intrinsics.h(list2, "streams");
        this.streams = list2;
        this.se = n8;
        this.ep = n9;
        this.title = string2;
    }

    public /* synthetic */ VideoDetailStreamList(List list2, int n8, int n9, String string2, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 2;
        if (n11 != 0) {
            n8 = 0;
        }
        if ((n11 = n10 & 4) != 0) {
            n9 = 0;
        }
        if ((n10 &= 8) != 0) {
            string2 = null;
        }
        this(list2, n8, n9, string2);
    }

    public static /* synthetic */ VideoDetailStreamList copy$default(VideoDetailStreamList videoDetailStreamList, List list2, int n8, int n9, String string2, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            list2 = videoDetailStreamList.streams;
        }
        if ((n11 = n10 & 2) != 0) {
            n8 = videoDetailStreamList.se;
        }
        if ((n11 = n10 & 4) != 0) {
            n9 = videoDetailStreamList.ep;
        }
        if ((n10 &= 8) != 0) {
            string2 = videoDetailStreamList.title;
        }
        return videoDetailStreamList.copy(list2, n8, n9, string2);
    }

    public final List component1() {
        return this.streams;
    }

    public final int component2() {
        return this.se;
    }

    public final int component3() {
        return this.ep;
    }

    public final String component4() {
        return this.title;
    }

    public final VideoDetailStreamList copy(List list2, int n8, int n9, String string2) {
        Intrinsics.h(list2, "streams");
        VideoDetailStreamList videoDetailStreamList = new VideoDetailStreamList(list2, n8, n9, string2);
        return videoDetailStreamList;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof VideoDetailStreamList;
        if (n8 == 0) {
            return false;
        }
        object = (VideoDetailStreamList)object;
        Object object2 = this.streams;
        List list2 = ((VideoDetailStreamList)object).streams;
        n8 = Intrinsics.c(object2, list2);
        if (n8 == 0) {
            return false;
        }
        n8 = this.se;
        int n9 = ((VideoDetailStreamList)object).se;
        if (n8 != n9) {
            return false;
        }
        n8 = this.ep;
        n9 = ((VideoDetailStreamList)object).ep;
        if (n8 != n9) {
            return false;
        }
        object2 = this.title;
        object = ((VideoDetailStreamList)object).title;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getEp() {
        return this.ep;
    }

    public final int getSe() {
        return this.se;
    }

    public final List getStreams() {
        return this.streams;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        List list2 = this.streams;
        int n8 = ((Object)list2).hashCode() * 31;
        int n9 = this.se;
        n8 = (n8 + n9) * 31;
        n9 = this.ep;
        n8 = (n8 + n9) * 31;
        String string2 = this.title;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        return n8 + n9;
    }

    public final void setEp(int n8) {
        this.ep = n8;
    }

    public final void setSe(int n8) {
        this.se = n8;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        List list2 = this.streams;
        int n8 = this.se;
        int n9 = this.ep;
        String string2 = this.title;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VideoDetailStreamList(streams=");
        stringBuilder.append(list2);
        stringBuilder.append(", se=");
        stringBuilder.append(n8);
        stringBuilder.append(", ep=");
        stringBuilder.append(n9);
        stringBuilder.append(", title=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

