/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.Video;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class Media
implements Serializable {
    private List audio;
    private Cover cover;
    private FirstFrame firstFrame;
    private List image;
    private String mediaType;
    private List video;
    private Video videoAddress;

    public Media(List list2, Cover cover, FirstFrame firstFrame, List list3, String string2, List list4, Video video) {
        this.audio = list2;
        this.cover = cover;
        this.firstFrame = firstFrame;
        this.image = list3;
        this.mediaType = string2;
        this.video = list4;
        this.videoAddress = video;
    }

    public static /* synthetic */ Media copy$default(Media media, List list2, Cover serializable, FirstFrame object, List object2, String object3, List list3, Video object4, int n8, Object object5) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = media.audio;
        }
        if ((n9 = n8 & 2) != 0) {
            serializable = media.cover;
        }
        object5 = serializable;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object = media.firstFrame;
        }
        FirstFrame firstFrame = object;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = media.image;
        }
        List list4 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object3 = media.mediaType;
        }
        String string2 = object3;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            list3 = media.video;
        }
        List list5 = list3;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            object4 = media.videoAddress;
        }
        Video video = object4;
        serializable = media;
        object = list2;
        object2 = object5;
        object3 = firstFrame;
        list3 = list4;
        object4 = string2;
        object5 = video;
        return media.copy(list2, (Cover)object2, firstFrame, list4, string2, list5, video);
    }

    public final List component1() {
        return this.audio;
    }

    public final Cover component2() {
        return this.cover;
    }

    public final FirstFrame component3() {
        return this.firstFrame;
    }

    public final List component4() {
        return this.image;
    }

    public final String component5() {
        return this.mediaType;
    }

    public final List component6() {
        return this.video;
    }

    public final Video component7() {
        return this.videoAddress;
    }

    public final Media copy(List list2, Cover cover, FirstFrame firstFrame, List list3, String string2, List list4, Video video) {
        Media media = new Media(list2, cover, firstFrame, list3, string2, list4, video);
        return media;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Media;
        if (!bl2) {
            return false;
        }
        object = (Media)object;
        Object object2 = this.audio;
        Object object3 = ((Media)object).audio;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.cover;
        object3 = ((Media)object).cover;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.firstFrame;
        object3 = ((Media)object).firstFrame;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.image;
        object3 = ((Media)object).image;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.mediaType;
        object3 = ((Media)object).mediaType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.video;
        object3 = ((Media)object).video;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.videoAddress;
        object = ((Media)object).videoAddress;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getAudio() {
        return this.audio;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final FirstFrame getFirstFrame() {
        return this.firstFrame;
    }

    public final List getImage() {
        return this.image;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    public final List getVideo() {
        return this.video;
    }

    public final Video getVideoAddress() {
        return this.videoAddress;
    }

    public int hashCode() {
        int n8;
        int n9;
        List list2 = this.audio;
        int n10 = 0;
        if (list2 == null) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = ((Object)list2).hashCode();
        }
        n9 *= 31;
        Object object = this.cover;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Cover)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.firstFrame;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((FirstFrame)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.image;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.mediaType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.video;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.videoAddress;
        if (object != null) {
            n10 = ((Video)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setAudio(List list2) {
        this.audio = list2;
    }

    public final void setCover(Cover cover) {
        this.cover = cover;
    }

    public final void setFirstFrame(FirstFrame firstFrame) {
        this.firstFrame = firstFrame;
    }

    public final void setImage(List list2) {
        this.image = list2;
    }

    public final void setMediaType(String string2) {
        this.mediaType = string2;
    }

    public final void setVideo(List list2) {
        this.video = list2;
    }

    public final void setVideoAddress(Video video) {
        this.videoAddress = video;
    }

    public String toString() {
        List list2 = this.audio;
        Cover cover = this.cover;
        FirstFrame firstFrame = this.firstFrame;
        List list3 = this.image;
        String string2 = this.mediaType;
        List list4 = this.video;
        Video video = this.videoAddress;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Media(audio=");
        stringBuilder.append(list2);
        stringBuilder.append(", cover=");
        stringBuilder.append(cover);
        stringBuilder.append(", firstFrame=");
        stringBuilder.append(firstFrame);
        stringBuilder.append(", image=");
        stringBuilder.append(list3);
        stringBuilder.append(", mediaType=");
        stringBuilder.append(string2);
        stringBuilder.append(", video=");
        stringBuilder.append(list4);
        stringBuilder.append(", videoAddress=");
        stringBuilder.append(video);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

