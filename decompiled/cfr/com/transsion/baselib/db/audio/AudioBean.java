/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.audio;

import com.transsion.baselib.db.audio.AudioBean$a;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AudioBean
implements Serializable {
    public static final AudioBean$a Companion;
    public static final int STATUS_ERROR = 7;
    public static final int STATUS_FINISHED = 6;
    public static final int STATUS_NONE = 0;
    public static final int STATUS_NO_OPEN = 1;
    public static final int STATUS_PAUSED = 4;
    public static final int STATUS_PLAYING = 3;
    private String audioUrl;
    private Integer bitrate;
    private String cover;
    private String desc;
    private Long duration;
    private int ep;
    private String groupId;
    private boolean isChangeToLocalPath;
    private String localPath;
    private String ops;
    private String postId;
    private Long readProcess;
    private String resourceId;
    private int se;
    private Long size;
    private int status;
    private String subjectId;
    private String subjectTitle;
    private String title;
    private Long updateTimeStamp;
    private String url;

    static {
        AudioBean$a audioBean$a;
        Companion = audioBean$a = new AudioBean$a(null);
    }

    public AudioBean(String string2, String string3, Long l8, Long l9, String string4, String string5, String string6, Integer n8, Long l10, Long l11, String string7, String string8, String string9, String string10, String string11, String string12, int n9, String string13, int n10, int n11) {
        Intrinsics.h(string2, "audioUrl");
        this.audioUrl = string2;
        this.cover = string3;
        this.duration = l8;
        this.size = l9;
        this.url = string4;
        this.title = string5;
        this.desc = string6;
        this.bitrate = n8;
        this.updateTimeStamp = l10;
        this.readProcess = l11;
        this.localPath = string7;
        this.ops = string8;
        this.resourceId = string9;
        this.postId = string10;
        this.subjectId = string11;
        this.groupId = string12;
        this.status = n9;
        this.subjectTitle = string13;
        this.se = n10;
        this.ep = n11;
    }

    public /* synthetic */ AudioBean(String string2, String string3, Long l8, Long l9, String string4, String string5, String string6, Integer n8, Long l10, Long l11, String string7, String string8, String string9, String string10, String string11, String string12, int n9, String string13, int n10, int n11, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        Number number;
        Number number2;
        Number number3;
        int n13 = n12;
        int n14 = n12 & 0x40;
        String string14 = "";
        String string15 = n14 != 0 ? string14 : string6;
        n14 = n13 & 0x80;
        Number number4 = n14 != 0 ? (Number)(number3 = Integer.valueOf(0)) : (Number)n8;
        n14 = n13 & 0x100;
        long l12 = 0L;
        if (n14 != 0) {
            number3 = l12;
            number2 = number3;
        } else {
            number2 = l10;
        }
        n14 = n13 & 0x200;
        if (n14 != 0) {
            number3 = l12;
            number = number3;
        } else {
            number = l11;
        }
        n14 = n13 & 0x400;
        String string16 = n14 != 0 ? string14 : string7;
        n14 = n13 & 0x800;
        String string17 = n14 != 0 ? string14 : string8;
        n14 = n13 & 0x1000;
        String string18 = n14 != 0 ? string14 : string9;
        n14 = n13 & 0x2000;
        String string19 = n14 != 0 ? string14 : string10;
        n14 = n13 & 0x4000;
        String string20 = n14 != 0 ? string14 : string11;
        n14 = 0x8000 & n13;
        String string21 = n14 != 0 ? string14 : string12;
        n14 = 0x10000 & n13;
        int n15 = n14 != 0 ? (n14 = 1) : n9;
        n14 = 0x20000 & n13;
        String string22 = n14 != 0 ? string14 : string13;
        n14 = 0x40000 & n13;
        int n16 = n14 != 0 ? 0 : n10;
        n14 = 524288;
        int n17 = (n13 &= n14) != 0 ? 0 : n11;
        this(string2, string3, l8, l9, string4, string5, string15, (Integer)number4, (Long)number2, (Long)number, string16, string17, string18, string19, string20, string21, n15, string22, n16, n17);
    }

    public static /* synthetic */ AudioBean copy$default(AudioBean audioBean, String string2, String string3, Long l8, Long l9, String string4, String string5, String string6, Integer n8, Long l10, Long l11, String string7, String string8, String string9, String string10, String string11, String string12, int n9, String string13, int n10, int n11, int n12, Object object) {
        AudioBean audioBean2 = audioBean;
        int n13 = n12;
        int n14 = n12 & 1;
        String string14 = n14 != 0 ? audioBean.audioUrl : string2;
        int n15 = n13 & 2;
        String string15 = n15 != 0 ? audioBean2.cover : string3;
        int n16 = n13 & 4;
        Long l12 = n16 != 0 ? audioBean2.duration : l8;
        int n17 = n13 & 8;
        Long l13 = n17 != 0 ? audioBean2.size : l9;
        int n18 = n13 & 0x10;
        String string16 = n18 != 0 ? audioBean2.url : string4;
        int n19 = n13 & 0x20;
        String string17 = n19 != 0 ? audioBean2.title : string5;
        int n20 = n13 & 0x40;
        String string18 = n20 != 0 ? audioBean2.desc : string6;
        int n21 = n13 & 0x80;
        Integer n22 = n21 != 0 ? audioBean2.bitrate : n8;
        int n23 = n13 & 0x100;
        Long l14 = n23 != 0 ? audioBean2.updateTimeStamp : l10;
        int n24 = n13 & 0x200;
        Long l15 = n24 != 0 ? audioBean2.readProcess : l11;
        int n25 = n13 & 0x400;
        String string19 = n25 != 0 ? audioBean2.localPath : string7;
        int n26 = n13 & 0x800;
        String string20 = n26 != 0 ? audioBean2.ops : string8;
        int n27 = n13 & 0x1000;
        String string21 = n27 != 0 ? audioBean2.resourceId : string9;
        int n28 = n13 & 0x2000;
        String string22 = n28 != 0 ? audioBean2.postId : string10;
        string10 = string22;
        n28 = n13 & 0x4000;
        string22 = n28 != 0 ? audioBean2.subjectId : string11;
        int n29 = n13 & 0x8000;
        string11 = string22;
        string22 = n29 != 0 ? audioBean2.groupId : string12;
        n29 = n13 & 0x10000;
        string12 = string22;
        n28 = n29 != 0 ? audioBean2.status : n9;
        n29 = n13 & 0x20000;
        n9 = n28;
        string22 = n29 != 0 ? audioBean2.subjectTitle : string13;
        n29 = n13 & 0x40000;
        string13 = string22;
        n28 = n29 != 0 ? audioBean2.se : n10;
        n29 = 524288;
        n13 = (n13 &= n29) != 0 ? audioBean2.ep : n11;
        string2 = string14;
        string3 = string15;
        l8 = l12;
        l9 = l13;
        string4 = string16;
        string5 = string17;
        string6 = string18;
        n8 = n22;
        l10 = l14;
        l11 = l15;
        string7 = string19;
        string8 = string20;
        string9 = string21;
        n10 = n28;
        n11 = n13;
        return audioBean.copy(string14, string15, l12, l13, string16, string17, string18, n22, l14, l15, string19, string20, string21, string10, string11, string12, n9, string13, n28, n13);
    }

    public final String component1() {
        return this.audioUrl;
    }

    public final Long component10() {
        return this.readProcess;
    }

    public final String component11() {
        return this.localPath;
    }

    public final String component12() {
        return this.ops;
    }

    public final String component13() {
        return this.resourceId;
    }

    public final String component14() {
        return this.postId;
    }

    public final String component15() {
        return this.subjectId;
    }

    public final String component16() {
        return this.groupId;
    }

    public final int component17() {
        return this.status;
    }

    public final String component18() {
        return this.subjectTitle;
    }

    public final int component19() {
        return this.se;
    }

    public final String component2() {
        return this.cover;
    }

    public final int component20() {
        return this.ep;
    }

    public final Long component3() {
        return this.duration;
    }

    public final Long component4() {
        return this.size;
    }

    public final String component5() {
        return this.url;
    }

    public final String component6() {
        return this.title;
    }

    public final String component7() {
        return this.desc;
    }

    public final Integer component8() {
        return this.bitrate;
    }

    public final Long component9() {
        return this.updateTimeStamp;
    }

    public final AudioBean copy(String string2, String string3, Long l8, Long l9, String string4, String string5, String string6, Integer n8, Long l10, Long l11, String string7, String string8, String string9, String string10, String string11, String string12, int n9, String string13, int n10, int n11) {
        Intrinsics.h(string2, "audioUrl");
        AudioBean audioBean = new AudioBean(string2, string3, l8, l9, string4, string5, string6, n8, l10, l11, string7, string8, string9, string10, string11, string12, n9, string13, n10, n11);
        return audioBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof AudioBean;
        if (n8 == 0) {
            return false;
        }
        object = (AudioBean)object;
        Object object2 = this.audioUrl;
        Object object3 = ((AudioBean)object).audioUrl;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.cover;
        object3 = ((AudioBean)object).cover;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.duration;
        object3 = ((AudioBean)object).duration;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.size;
        object3 = ((AudioBean)object).size;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.url;
        object3 = ((AudioBean)object).url;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.title;
        object3 = ((AudioBean)object).title;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.desc;
        object3 = ((AudioBean)object).desc;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.bitrate;
        object3 = ((AudioBean)object).bitrate;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.updateTimeStamp;
        object3 = ((AudioBean)object).updateTimeStamp;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.readProcess;
        object3 = ((AudioBean)object).readProcess;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.localPath;
        object3 = ((AudioBean)object).localPath;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.ops;
        object3 = ((AudioBean)object).ops;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.resourceId;
        object3 = ((AudioBean)object).resourceId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.postId;
        object3 = ((AudioBean)object).postId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.subjectId;
        object3 = ((AudioBean)object).subjectId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.groupId;
        object3 = ((AudioBean)object).groupId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.status;
        int n9 = ((AudioBean)object).status;
        if (n8 != n9) {
            return false;
        }
        object2 = this.subjectTitle;
        object3 = ((AudioBean)object).subjectTitle;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.se;
        n9 = ((AudioBean)object).se;
        if (n8 != n9) {
            return false;
        }
        n8 = this.ep;
        int n10 = ((AudioBean)object).ep;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final String getAudioUrl() {
        return this.audioUrl;
    }

    public final Integer getBitrate() {
        return this.bitrate;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final int getEp() {
        return this.ep;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getLocalPath() {
        return this.localPath;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final Long getReadProcess() {
        return this.readProcess;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final int getSe() {
        return this.se;
    }

    public final Long getSize() {
        return this.size;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getSubjectTitle() {
        return this.subjectTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Long getUpdateTimeStamp() {
        return this.updateTimeStamp;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int n8;
        String string2 = this.audioUrl;
        int n9 = string2.hashCode() * 31;
        Object object = this.cover;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.duration;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.size;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.url;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.desc;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.bitrate;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.updateTimeStamp;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.readProcess;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.localPath;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ops;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.resourceId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.postId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subjectId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.groupId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.status;
        n9 = (n9 + n8) * 31;
        object = this.subjectTitle;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        n9 = (n9 + n10) * 31;
        n8 = this.se;
        n9 = (n9 + n8) * 31;
        n8 = this.ep;
        return n9 + n8;
    }

    public final boolean isChangeToLocalPath() {
        return this.isChangeToLocalPath;
    }

    public final void setAudioUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.audioUrl = string2;
    }

    public final void setBitrate(Integer n8) {
        this.bitrate = n8;
    }

    public final void setChangeToLocalPath(boolean bl) {
        this.isChangeToLocalPath = bl;
    }

    public final void setCover(String string2) {
        this.cover = string2;
    }

    public final void setDesc(String string2) {
        this.desc = string2;
    }

    public final void setDuration(Long l8) {
        this.duration = l8;
    }

    public final void setEp(int n8) {
        this.ep = n8;
    }

    public final void setGroupId(String string2) {
        this.groupId = string2;
    }

    public final void setLocalPath(String string2) {
        this.localPath = string2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPostId(String string2) {
        this.postId = string2;
    }

    public final void setReadProcess(Long l8) {
        this.readProcess = l8;
    }

    public final void setResourceId(String string2) {
        this.resourceId = string2;
    }

    public final void setSe(int n8) {
        this.se = n8;
    }

    public final void setSize(Long l8) {
        this.size = l8;
    }

    public final void setStatus(int n8) {
        this.status = n8;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setSubjectTitle(String string2) {
        this.subjectTitle = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setUpdateTimeStamp(Long l8) {
        this.updateTimeStamp = l8;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public String toString() {
        Serializable serializable = this;
        String string2 = this.audioUrl;
        String string3 = this.cover;
        Long l8 = this.duration;
        Long l9 = this.size;
        String string4 = this.url;
        String string5 = this.title;
        String string6 = this.desc;
        Integer n8 = this.bitrate;
        Long l10 = this.updateTimeStamp;
        Long l11 = this.readProcess;
        String string7 = this.localPath;
        String string8 = this.ops;
        String string9 = this.resourceId;
        String string10 = this.postId;
        String string11 = this.subjectId;
        String string12 = this.groupId;
        int n9 = this.status;
        String string13 = this.subjectTitle;
        int n10 = this.se;
        int n11 = this.ep;
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("AudioBean(audioUrl=");
        ((StringBuilder)serializable).append(string2);
        ((StringBuilder)serializable).append(", cover=");
        ((StringBuilder)serializable).append(string3);
        ((StringBuilder)serializable).append(", duration=");
        ((StringBuilder)serializable).append(l8);
        ((StringBuilder)serializable).append(", size=");
        ((StringBuilder)serializable).append(l9);
        ((StringBuilder)serializable).append(", url=");
        ((StringBuilder)serializable).append(string4);
        ((StringBuilder)serializable).append(", title=");
        ((StringBuilder)serializable).append(string5);
        ((StringBuilder)serializable).append(", desc=");
        ((StringBuilder)serializable).append(string6);
        ((StringBuilder)serializable).append(", bitrate=");
        ((StringBuilder)serializable).append(n8);
        ((StringBuilder)serializable).append(", updateTimeStamp=");
        ((StringBuilder)serializable).append(l10);
        ((StringBuilder)serializable).append(", readProcess=");
        ((StringBuilder)serializable).append(l11);
        ((StringBuilder)serializable).append(", localPath=");
        ((StringBuilder)serializable).append(string7);
        ((StringBuilder)serializable).append(", ops=");
        ((StringBuilder)serializable).append(string8);
        ((StringBuilder)serializable).append(", resourceId=");
        ((StringBuilder)serializable).append(string9);
        ((StringBuilder)serializable).append(", postId=");
        ((StringBuilder)serializable).append(string10);
        ((StringBuilder)serializable).append(", subjectId=");
        string2 = string11;
        ((StringBuilder)serializable).append(string11);
        ((StringBuilder)serializable).append(", groupId=");
        string2 = string12;
        ((StringBuilder)serializable).append(string12);
        ((StringBuilder)serializable).append(", status=");
        ((StringBuilder)serializable).append(n9);
        ((StringBuilder)serializable).append(", subjectTitle=");
        string2 = string13;
        ((StringBuilder)serializable).append(string13);
        ((StringBuilder)serializable).append(", se=");
        ((StringBuilder)serializable).append(n10);
        ((StringBuilder)serializable).append(", ep=");
        ((StringBuilder)serializable).append(n11);
        ((StringBuilder)serializable).append(")");
        return ((StringBuilder)serializable).toString();
    }
}

