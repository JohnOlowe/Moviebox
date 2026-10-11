/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import com.tencent.mmkv.MMKV;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.FirstFrame;
import com.transsion.shorttv_pugc.bean.Video;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.shorttv_pugc.utils.h;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class Media
implements Serializable {
    private List addressList;
    private List audio;
    private Cover cover;
    private FirstFrame firstFrame;
    private List image;
    private String mediaType;
    private List video;
    private Video videoAddress;

    public Media(List list2, Cover cover, FirstFrame firstFrame, List list3, String string2, List list4, Video video, List list5) {
        this.audio = list2;
        this.cover = cover;
        this.firstFrame = firstFrame;
        this.image = list3;
        this.mediaType = string2;
        this.video = list4;
        this.videoAddress = video;
        this.addressList = list5;
    }

    public static /* synthetic */ Media copy$default(Media media, List list2, Cover cover, FirstFrame firstFrame, List list3, String string2, List list4, Video video, List list5, int n8, Object object) {
        Media media2 = media;
        int n9 = n8;
        int n10 = n8 & 1;
        List list6 = n10 != 0 ? media.audio : list2;
        int n11 = n9 & 2;
        Cover cover2 = n11 != 0 ? media2.cover : cover;
        int n12 = n9 & 4;
        FirstFrame firstFrame2 = n12 != 0 ? media2.firstFrame : firstFrame;
        int n13 = n9 & 8;
        List list7 = n13 != 0 ? media2.image : list3;
        int n14 = n9 & 0x10;
        String string3 = n14 != 0 ? media2.mediaType : string2;
        int n15 = n9 & 0x20;
        List list8 = n15 != 0 ? media2.video : list4;
        int n16 = n9 & 0x40;
        Video video2 = n16 != 0 ? media2.videoAddress : video;
        List list9 = (n9 &= 0x80) != 0 ? media2.addressList : list5;
        list2 = list6;
        cover = cover2;
        firstFrame = firstFrame2;
        list3 = list7;
        string2 = string3;
        list4 = list8;
        video = video2;
        list5 = list9;
        return media.copy(list6, cover2, firstFrame2, list7, string3, list8, video2, list9);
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

    public final List component8() {
        return this.addressList;
    }

    public final Media copy(List list2, Cover cover, FirstFrame firstFrame, List list3, String string2, List list4, Video video, List list5) {
        Media media = new Media(list2, cover, firstFrame, list3, string2, list4, video, list5);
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
        object3 = ((Media)object).videoAddress;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.addressList;
        object = ((Media)object).addressList;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getAddressList() {
        return this.addressList;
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

    public final Video getVideo() {
        int n8;
        Object object = this.addressList;
        if (object != null && (n8 = object.isEmpty()) == 0) {
            object = h.a.f();
            n8 = ((MMKV)object).getInt("k_short_tv_resolution", 0);
            List list2 = this.addressList;
            if (list2 != null) {
                object = ShortTvExtKt.g(list2, n8);
            } else {
                n8 = 0;
                object = null;
            }
            return object;
        }
        return this.videoAddress;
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
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Video)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.addressList;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setAddressList(List list2) {
        this.addressList = list2;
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
        List list5 = this.addressList;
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
        stringBuilder.append(", addressList=");
        stringBuilder.append(list5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

