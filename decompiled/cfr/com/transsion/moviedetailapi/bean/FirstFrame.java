/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class FirstFrame
implements Serializable {
    private String format;
    private Integer height;
    private Integer size;
    private String thumbnail;
    private String url;
    private Integer width;

    public FirstFrame(String string2, Integer n8, Integer n9, String string3, Integer n10, String string4) {
        this.format = string2;
        this.height = n8;
        this.size = n9;
        this.url = string3;
        this.width = n10;
        this.thumbnail = string4;
    }

    public static /* synthetic */ FirstFrame copy$default(FirstFrame firstFrame, String string2, Integer serializable, Integer object, String object2, Integer n8, String string3, int n9, Object object3) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = firstFrame.format;
        }
        if ((n10 = n9 & 2) != 0) {
            serializable = firstFrame.height;
        }
        object3 = serializable;
        int n11 = n9 & 4;
        if (n11 != 0) {
            object = firstFrame.size;
        }
        Integer n12 = object;
        n11 = n9 & 8;
        if (n11 != 0) {
            object2 = firstFrame.url;
        }
        String string4 = object2;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            n8 = firstFrame.width;
        }
        Integer n13 = n8;
        n11 = n9 & 0x20;
        if (n11 != 0) {
            string3 = firstFrame.thumbnail;
        }
        String string5 = string3;
        serializable = firstFrame;
        object = string2;
        object2 = object3;
        n8 = n12;
        string3 = string4;
        object3 = string5;
        return firstFrame.copy(string2, (Integer)object2, n12, string4, n13, string5);
    }

    public final String component1() {
        return this.format;
    }

    public final Integer component2() {
        return this.height;
    }

    public final Integer component3() {
        return this.size;
    }

    public final String component4() {
        return this.url;
    }

    public final Integer component5() {
        return this.width;
    }

    public final String component6() {
        return this.thumbnail;
    }

    public final FirstFrame copy(String string2, Integer n8, Integer n9, String string3, Integer n10, String string4) {
        FirstFrame firstFrame = new FirstFrame(string2, n8, n9, string3, n10, string4);
        return firstFrame;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof FirstFrame;
        if (!bl2) {
            return false;
        }
        object = (FirstFrame)object;
        Object object2 = this.format;
        Object object3 = ((FirstFrame)object).format;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.height;
        object3 = ((FirstFrame)object).height;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.size;
        object3 = ((FirstFrame)object).size;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object3 = ((FirstFrame)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.width;
        object3 = ((FirstFrame)object).width;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.thumbnail;
        object = ((FirstFrame)object).thumbnail;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getFormat() {
        return this.format;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Integer getSize() {
        return this.size;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.format;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.height;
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
        object = this.width;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.thumbnail;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setFormat(String string2) {
        this.format = string2;
    }

    public final void setHeight(Integer n8) {
        this.height = n8;
    }

    public final void setSize(Integer n8) {
        this.size = n8;
    }

    public final void setThumbnail(String string2) {
        this.thumbnail = string2;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public final void setWidth(Integer n8) {
        this.width = n8;
    }

    public String toString() {
        String string2 = this.format;
        Integer n8 = this.height;
        Integer n9 = this.size;
        String string3 = this.url;
        Integer n10 = this.width;
        String string4 = this.thumbnail;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FirstFrame(format=");
        stringBuilder.append(string2);
        stringBuilder.append(", height=");
        stringBuilder.append(n8);
        stringBuilder.append(", size=");
        stringBuilder.append(n9);
        stringBuilder.append(", url=");
        stringBuilder.append(string3);
        stringBuilder.append(", width=");
        stringBuilder.append(n10);
        stringBuilder.append(", thumbnail=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

