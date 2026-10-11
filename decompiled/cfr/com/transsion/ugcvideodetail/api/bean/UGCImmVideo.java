/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import ao.e;
import com.transsion.player.enum.PlayMimeType;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import java.io.Serializable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import pv.a;

public final class UGCImmVideo
implements Serializable {
    private transient int downloadStatus;
    private boolean isCollectionList;
    private boolean isFree;
    private transient int lockStatus;
    private final UGCVideoPlayInfo playInfo;
    private final UGCVideo ugcVideo;

    public UGCImmVideo(UGCVideo uGCVideo, UGCVideoPlayInfo uGCVideoPlayInfo) {
        this.ugcVideo = uGCVideo;
        this.playInfo = uGCVideoPlayInfo;
        this.lockStatus = 1;
        this.downloadStatus = -1;
    }

    public static /* synthetic */ UGCImmVideo copy$default(UGCImmVideo uGCImmVideo, UGCVideo uGCVideo, UGCVideoPlayInfo uGCVideoPlayInfo, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            uGCVideo = uGCImmVideo.ugcVideo;
        }
        if ((n8 &= 2) != 0) {
            uGCVideoPlayInfo = uGCImmVideo.playInfo;
        }
        return uGCImmVideo.copy(uGCVideo, uGCVideoPlayInfo);
    }

    private final PlayMimeType getFormat(UGCVideoPlayStream object) {
        boolean bl;
        String string2;
        boolean bl2 = Intrinsics.c(object = ((UGCVideoPlayStream)object).getFormat(), string2 = "DASH");
        object = bl2 ? PlayMimeType.DASH : ((bl = Intrinsics.c(object, string2 = "HLS")) ? PlayMimeType.HLS : PlayMimeType.DEFAULT);
        return object;
    }

    public final UGCVideo component1() {
        return this.ugcVideo;
    }

    public final UGCVideoPlayInfo component2() {
        return this.playInfo;
    }

    public final UGCImmVideo copy(UGCVideo uGCVideo, UGCVideoPlayInfo uGCVideoPlayInfo) {
        UGCImmVideo uGCImmVideo = new UGCImmVideo(uGCVideo, uGCVideoPlayInfo);
        return uGCImmVideo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCImmVideo;
        if (!bl2) {
            return false;
        }
        object = (UGCImmVideo)object;
        Serializable serializable = this.ugcVideo;
        UGCVideo uGCVideo = ((UGCImmVideo)object).ugcVideo;
        bl2 = Intrinsics.c(serializable, uGCVideo);
        if (!bl2) {
            return false;
        }
        serializable = this.playInfo;
        object = ((UGCImmVideo)object).playInfo;
        boolean bl3 = Intrinsics.c(serializable, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final int getDownloadStatus() {
        return this.downloadStatus;
    }

    public final int getLockStatus() {
        return this.lockStatus;
    }

    public final UGCVideoPlayInfo getPlayInfo() {
        return this.playInfo;
    }

    public final UGCVideo getUgcVideo() {
        return this.ugcVideo;
    }

    public int hashCode() {
        int n8;
        UGCVideo uGCVideo = this.ugcVideo;
        int n9 = 0;
        if (uGCVideo == null) {
            n8 = 0;
            uGCVideo = null;
        } else {
            n8 = uGCVideo.hashCode();
        }
        n8 *= 31;
        UGCVideoPlayInfo uGCVideoPlayInfo = this.playInfo;
        if (uGCVideoPlayInfo != null) {
            n9 = uGCVideoPlayInfo.hashCode();
        }
        return n8 + n9;
    }

    public final boolean isCollectionList() {
        return this.isCollectionList;
    }

    public final boolean isDataComplete() {
        boolean bl;
        UGCVideoPlayInfo uGCVideoPlayInfo = this.playInfo;
        if (uGCVideoPlayInfo != null) {
            bl = true;
        } else {
            bl = false;
            uGCVideoPlayInfo = null;
        }
        return bl;
    }

    public final boolean isFree() {
        int n8 = this.lockStatus;
        int n9 = 1;
        if (n8 != n9) {
            n9 = 0;
        }
        return n9 != 0;
    }

    public final void setCollectionList(boolean bl) {
        this.isCollectionList = bl;
    }

    public final void setDownloadStatus(int n8) {
        this.downloadStatus = n8;
    }

    public final void setFree(boolean bl) {
        this.isFree = bl;
        this.lockStatus = 1;
    }

    public final void setLockStatus(int n8) {
        this.lockStatus = n8;
    }

    public final e toMediaSource() {
        int n8;
        String string2;
        Object object;
        int n9;
        String string3;
        LinkedHashMap<Object, String> linkedHashMap;
        Object object2 = a.a;
        Object object3 = this.playInfo;
        object2 = ((a)object2).a((UGCVideoPlayInfo)object3);
        object3 = null;
        if (object2 != null) {
            linkedHashMap = ((UGCVideoPlayStream)object2).getUrl();
            string3 = linkedHashMap;
        } else {
            string3 = null;
        }
        if (object2 != null && (linkedHashMap = ((UGCVideoPlayStream)object2).getSignCookie()) != null && (n9 = linkedHashMap.length()) > 0) {
            linkedHashMap = new LinkedHashMap<Object, String>();
            object = "cookie";
            string2 = ((UGCVideoPlayStream)object2).getSignCookie();
            linkedHashMap.put(object, string2);
        } else {
            n9 = 0;
            linkedHashMap = null;
        }
        if (string3 != null && (n8 = string3.length()) != 0) {
            object = this.ugcVideo;
            if (object != null) {
                n8 = ((UGCVideo)object).videoUGCPosition();
            } else {
                n8 = 0;
                object = null;
            }
            int n10 = 24;
            object = object3;
            string2 = string3;
            object3 = new e(string3, string3, n8, null, null, n10, null);
            object2 = this.getFormat((UGCVideoPlayStream)object2);
            ((e)object3).u((PlayMimeType)((Object)object2));
            ((e)object3).q(linkedHashMap);
        }
        return object3;
    }

    public String toString() {
        UGCVideo uGCVideo = this.ugcVideo;
        UGCVideoPlayInfo uGCVideoPlayInfo = this.playInfo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCImmVideo(ugcVideo=");
        stringBuilder.append(uGCVideo);
        stringBuilder.append(", playInfo=");
        stringBuilder.append(uGCVideoPlayInfo);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

