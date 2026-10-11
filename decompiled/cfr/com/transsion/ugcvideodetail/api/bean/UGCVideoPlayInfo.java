/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import com.transsion.moviedetailapi.bean.FirstFrame;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoPlayInfo
implements Serializable {
    private transient int downloadStatus;
    private final FirstFrame firstImage;
    private List resources;
    private String ugcVideoId;

    public UGCVideoPlayInfo(String string2, List list2, FirstFrame firstFrame) {
        Intrinsics.h(list2, "resources");
        this.ugcVideoId = string2;
        this.resources = list2;
        this.firstImage = firstFrame;
    }

    public /* synthetic */ UGCVideoPlayInfo(String string2, List list2, FirstFrame firstFrame, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            string2 = null;
        }
        this(string2, list2, firstFrame);
    }

    public static /* synthetic */ UGCVideoPlayInfo copy$default(UGCVideoPlayInfo uGCVideoPlayInfo, String string2, List list2, FirstFrame firstFrame, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = uGCVideoPlayInfo.ugcVideoId;
        }
        if ((n9 = n8 & 2) != 0) {
            list2 = uGCVideoPlayInfo.resources;
        }
        if ((n8 &= 4) != 0) {
            firstFrame = uGCVideoPlayInfo.firstImage;
        }
        return uGCVideoPlayInfo.copy(string2, list2, firstFrame);
    }

    public final String component1() {
        return this.ugcVideoId;
    }

    public final List component2() {
        return this.resources;
    }

    public final FirstFrame component3() {
        return this.firstImage;
    }

    public final UGCVideoPlayInfo copy(String string2, List list2, FirstFrame firstFrame) {
        Intrinsics.h(list2, "resources");
        UGCVideoPlayInfo uGCVideoPlayInfo = new UGCVideoPlayInfo(string2, list2, firstFrame);
        return uGCVideoPlayInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoPlayInfo;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoPlayInfo)object;
        Object object2 = this.ugcVideoId;
        Object object3 = ((UGCVideoPlayInfo)object).ugcVideoId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.resources;
        object3 = ((UGCVideoPlayInfo)object).resources;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.firstImage;
        object = ((UGCVideoPlayInfo)object).firstImage;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final int getDownloadStatus() {
        return this.downloadStatus;
    }

    public final FirstFrame getFirstImage() {
        return this.firstImage;
    }

    public final List getResources() {
        return this.resources;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public int hashCode() {
        int n8;
        String string2 = this.ugcVideoId;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        int n10 = ((Object)this.resources).hashCode();
        n8 = (n8 + n10) * 31;
        FirstFrame firstFrame = this.firstImage;
        if (firstFrame != null) {
            n9 = firstFrame.hashCode();
        }
        return n8 + n9;
    }

    public final void setDownloadStatus(int n8) {
        this.downloadStatus = n8;
    }

    public final void setResources(List list2) {
        Intrinsics.h(list2, "<set-?>");
        this.resources = list2;
    }

    public final void setUgcVideoId(String string2) {
        this.ugcVideoId = string2;
    }

    public String toString() {
        String string2 = this.ugcVideoId;
        List list2 = this.resources;
        FirstFrame firstFrame = this.firstImage;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoPlayInfo(ugcVideoId=");
        stringBuilder.append(string2);
        stringBuilder.append(", resources=");
        stringBuilder.append(list2);
        stringBuilder.append(", firstImage=");
        stringBuilder.append(firstFrame);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

