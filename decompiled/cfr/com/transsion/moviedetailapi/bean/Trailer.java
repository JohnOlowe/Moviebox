/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PreVideoAddress;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class Trailer
implements Serializable {
    private Cover cover;
    private String musicName;
    private String subjectId;
    private int subjectType;
    private PreVideoAddress videoAddress;

    public Trailer() {
        this(0, null, null, null, null, 31, null);
    }

    public Trailer(int n8, PreVideoAddress preVideoAddress, Cover cover, String string2, String string3) {
        this.subjectType = n8;
        this.videoAddress = preVideoAddress;
        this.cover = cover;
        this.subjectId = string2;
        this.musicName = string3;
    }

    public /* synthetic */ Trailer(int n8, PreVideoAddress serializable, Cover object, String object2, String object3, int n9, DefaultConstructorMarker object4) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = 0;
        }
        n10 = n9 & 2;
        Cover cover = null;
        if (n10 != 0) {
            n10 = 0;
            object4 = null;
        } else {
            object4 = serializable;
        }
        int n11 = n9 & 4;
        if (n11 == 0) {
            cover = object;
        }
        n11 = n9 & 8;
        object = "";
        Object object5 = n11 != 0 ? object : object2;
        n11 = n9 & 0x10;
        Object object6 = n11 != 0 ? object : object3;
        serializable = this;
        object2 = object4;
        object3 = cover;
        object4 = object6;
        this(n8, (PreVideoAddress)object2, cover, (String)object5, (String)object6);
    }

    public static /* synthetic */ Trailer copy$default(Trailer trailer, int n8, PreVideoAddress serializable, Cover cover, String object, String object2, int n9, Object object3) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = trailer.subjectType;
        }
        if ((n10 = n9 & 2) != 0) {
            serializable = trailer.videoAddress;
        }
        object3 = serializable;
        int n11 = n9 & 4;
        if (n11 != 0) {
            cover = trailer.cover;
        }
        Cover cover2 = cover;
        n11 = n9 & 8;
        if (n11 != 0) {
            object = trailer.subjectId;
        }
        String string2 = object;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            object2 = trailer.musicName;
        }
        String string3 = object2;
        serializable = trailer;
        object = object3;
        object2 = cover2;
        object3 = string3;
        return trailer.copy(n8, (PreVideoAddress)object, cover2, string2, string3);
    }

    public final int component1() {
        return this.subjectType;
    }

    public final PreVideoAddress component2() {
        return this.videoAddress;
    }

    public final Cover component3() {
        return this.cover;
    }

    public final String component4() {
        return this.subjectId;
    }

    public final String component5() {
        return this.musicName;
    }

    public final Trailer copy(int n8, PreVideoAddress preVideoAddress, Cover cover, String string2, String string3) {
        Trailer trailer = new Trailer(n8, preVideoAddress, cover, string2, string3);
        return trailer;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof Trailer;
        if (n8 == 0) {
            return false;
        }
        object = (Trailer)object;
        n8 = this.subjectType;
        int n9 = ((Trailer)object).subjectType;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.videoAddress;
        Object object3 = ((Trailer)object).videoAddress;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.cover;
        object3 = ((Trailer)object).cover;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.subjectId;
        object3 = ((Trailer)object).subjectId;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.musicName;
        object = ((Trailer)object).musicName;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final String getMusicName() {
        return this.musicName;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final int getSubjectType() {
        return this.subjectType;
    }

    public final PreVideoAddress getVideoAddress() {
        return this.videoAddress;
    }

    public int hashCode() {
        int n8;
        int n9 = this.subjectType * 31;
        Object object = this.videoAddress;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((PreVideoAddress)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.cover;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Cover)object).hashCode();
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
        object = this.musicName;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setCover(Cover cover) {
        this.cover = cover;
    }

    public final void setMusicName(String string2) {
        this.musicName = string2;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setSubjectType(int n8) {
        this.subjectType = n8;
    }

    public final void setVideoAddress(PreVideoAddress preVideoAddress) {
        this.videoAddress = preVideoAddress;
    }

    public String toString() {
        int n8 = this.subjectType;
        PreVideoAddress preVideoAddress = this.videoAddress;
        Cover cover = this.cover;
        String string2 = this.subjectId;
        String string3 = this.musicName;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Trailer(subjectType=");
        stringBuilder.append(n8);
        stringBuilder.append(", videoAddress=");
        stringBuilder.append(preVideoAddress);
        stringBuilder.append(", cover=");
        stringBuilder.append(cover);
        stringBuilder.append(", subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", musicName=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

