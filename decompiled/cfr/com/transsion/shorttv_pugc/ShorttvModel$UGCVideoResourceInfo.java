/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$UGCVideoResourceInfo
implements Serializable {
    private Integer ep;
    private Integer se;
    private String subjectId;
    private String type;
    private String ugcVideoId;
    private String videoId;

    public ShorttvModel$UGCVideoResourceInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public ShorttvModel$UGCVideoResourceInfo(String string2, String string3, String string4, String string5, Integer n8, Integer n9) {
        this.ugcVideoId = string2;
        this.videoId = string3;
        this.type = string4;
        this.subjectId = string5;
        this.se = n8;
        this.ep = n9;
    }

    public /* synthetic */ ShorttvModel$UGCVideoResourceInfo(String object, String object2, String string2, String string3, Integer object3, Integer n8, int n9, DefaultConstructorMarker object4) {
        int n10 = n9 & 1;
        String string4 = null;
        if (n10 != 0) {
            n10 = 0;
            object4 = null;
        } else {
            object4 = object;
        }
        int n11 = n9 & 2;
        Object object5 = n11 != 0 ? null : object2;
        n11 = n9 & 4;
        String string5 = n11 != 0 ? null : string2;
        n11 = n9 & 8;
        if (n11 == 0) {
            string4 = string3;
        }
        n11 = n9 & 0x10;
        object2 = null;
        if (n11 != 0) {
            object3 = 0;
        }
        Integer n12 = object3;
        n11 = n9 & 0x20;
        if (n11 != 0) {
            n8 = 0;
        }
        Integer n13 = n8;
        object = this;
        object2 = object4;
        string2 = object5;
        string3 = string5;
        object3 = string4;
        n8 = n12;
        this((String)object4, (String)object5, string5, string4, n12, n13);
    }

    public static /* synthetic */ ShorttvModel$UGCVideoResourceInfo copy$default(ShorttvModel$UGCVideoResourceInfo shorttvModel$UGCVideoResourceInfo, String string2, String object, String string3, String object2, Integer object3, Integer object4, int n8, Object object5) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = shorttvModel$UGCVideoResourceInfo.ugcVideoId;
        }
        if ((n9 = n8 & 2) != 0) {
            object = shorttvModel$UGCVideoResourceInfo.videoId;
        }
        object5 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = shorttvModel$UGCVideoResourceInfo.type;
        }
        String string4 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = shorttvModel$UGCVideoResourceInfo.subjectId;
        }
        String string5 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object3 = shorttvModel$UGCVideoResourceInfo.se;
        }
        Integer n11 = object3;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object4 = shorttvModel$UGCVideoResourceInfo.ep;
        }
        Integer n12 = object4;
        object = shorttvModel$UGCVideoResourceInfo;
        string3 = string2;
        object2 = object5;
        object3 = string4;
        object4 = string5;
        object5 = n12;
        return shorttvModel$UGCVideoResourceInfo.copy(string2, (String)object2, string4, string5, n11, n12);
    }

    public final String component1() {
        return this.ugcVideoId;
    }

    public final String component2() {
        return this.videoId;
    }

    public final String component3() {
        return this.type;
    }

    public final String component4() {
        return this.subjectId;
    }

    public final Integer component5() {
        return this.se;
    }

    public final Integer component6() {
        return this.ep;
    }

    public final ShorttvModel$UGCVideoResourceInfo copy(String string2, String string3, String string4, String string5, Integer n8, Integer n9) {
        ShorttvModel$UGCVideoResourceInfo shorttvModel$UGCVideoResourceInfo = new ShorttvModel$UGCVideoResourceInfo(string2, string3, string4, string5, n8, n9);
        return shorttvModel$UGCVideoResourceInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShorttvModel$UGCVideoResourceInfo;
        if (!bl2) {
            return false;
        }
        object = (ShorttvModel$UGCVideoResourceInfo)object;
        Object object2 = this.ugcVideoId;
        Object object3 = ((ShorttvModel$UGCVideoResourceInfo)object).ugcVideoId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.videoId;
        object3 = ((ShorttvModel$UGCVideoResourceInfo)object).videoId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.type;
        object3 = ((ShorttvModel$UGCVideoResourceInfo)object).type;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subjectId;
        object3 = ((ShorttvModel$UGCVideoResourceInfo)object).subjectId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.se;
        object3 = ((ShorttvModel$UGCVideoResourceInfo)object).se;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ep;
        object = ((ShorttvModel$UGCVideoResourceInfo)object).ep;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getEp() {
        return this.ep;
    }

    public final Integer getSe() {
        return this.se;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.ugcVideoId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.videoId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.type;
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
        object = this.se;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ep;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setEp(Integer n8) {
        this.ep = n8;
    }

    public final void setSe(Integer n8) {
        this.se = n8;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setType(String string2) {
        this.type = string2;
    }

    public final void setUgcVideoId(String string2) {
        this.ugcVideoId = string2;
    }

    public final void setVideoId(String string2) {
        this.videoId = string2;
    }

    public String toString() {
        String string2 = this.ugcVideoId;
        String string3 = this.videoId;
        String string4 = this.type;
        String string5 = this.subjectId;
        Integer n8 = this.se;
        Integer n9 = this.ep;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoResourceInfo(ugcVideoId=");
        stringBuilder.append(string2);
        stringBuilder.append(", videoId=");
        stringBuilder.append(string3);
        stringBuilder.append(", type=");
        stringBuilder.append(string4);
        stringBuilder.append(", subjectId=");
        stringBuilder.append(string5);
        stringBuilder.append(", se=");
        stringBuilder.append(n8);
        stringBuilder.append(", ep=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

