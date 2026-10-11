/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.videodetail.music.bean.MusicLikedRemoteActionBean$a;
import com.transsion.videodetail.music.bean.MusicLikedRemoteItemBean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MusicLikedRemoteActionBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Integer action;
    private MusicLikedRemoteItemBean item;

    static {
        MusicLikedRemoteActionBean$a musicLikedRemoteActionBean$a = new MusicLikedRemoteActionBean$a();
        CREATOR = musicLikedRemoteActionBean$a;
    }

    public MusicLikedRemoteActionBean(Integer n8, MusicLikedRemoteItemBean musicLikedRemoteItemBean) {
        Intrinsics.h(musicLikedRemoteItemBean, "item");
        this.action = n8;
        this.item = musicLikedRemoteItemBean;
    }

    public /* synthetic */ MusicLikedRemoteActionBean(Integer n8, MusicLikedRemoteItemBean musicLikedRemoteItemBean, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = 0;
        }
        this(n8, musicLikedRemoteItemBean);
    }

    public static /* synthetic */ MusicLikedRemoteActionBean copy$default(MusicLikedRemoteActionBean musicLikedRemoteActionBean, Integer n8, MusicLikedRemoteItemBean musicLikedRemoteItemBean, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = musicLikedRemoteActionBean.action;
        }
        if ((n9 &= 2) != 0) {
            musicLikedRemoteItemBean = musicLikedRemoteActionBean.item;
        }
        return musicLikedRemoteActionBean.copy(n8, musicLikedRemoteItemBean);
    }

    public final Integer component1() {
        return this.action;
    }

    public final MusicLikedRemoteItemBean component2() {
        return this.item;
    }

    public final MusicLikedRemoteActionBean copy(Integer n8, MusicLikedRemoteItemBean musicLikedRemoteItemBean) {
        Intrinsics.h(musicLikedRemoteItemBean, "item");
        MusicLikedRemoteActionBean musicLikedRemoteActionBean = new MusicLikedRemoteActionBean(n8, musicLikedRemoteItemBean);
        return musicLikedRemoteActionBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MusicLikedRemoteActionBean;
        if (!bl2) {
            return false;
        }
        object = (MusicLikedRemoteActionBean)object;
        Object object2 = this.action;
        Integer n8 = ((MusicLikedRemoteActionBean)object).action;
        bl2 = Intrinsics.c(object2, n8);
        if (!bl2) {
            return false;
        }
        object2 = this.item;
        object = ((MusicLikedRemoteActionBean)object).item;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getAction() {
        return this.action;
    }

    public final MusicLikedRemoteItemBean getItem() {
        return this.item;
    }

    public int hashCode() {
        int n8;
        Integer n9 = this.action;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            n8 = ((Object)n9).hashCode();
        }
        int n10 = this.item.hashCode();
        return (n8 *= 31) + n10;
    }

    public final void setAction(Integer n8) {
        this.action = n8;
    }

    public final void setItem(MusicLikedRemoteItemBean musicLikedRemoteItemBean) {
        Intrinsics.h(musicLikedRemoteItemBean, "<set-?>");
        this.item = musicLikedRemoteItemBean;
    }

    public String toString() {
        Integer n8 = this.action;
        MusicLikedRemoteItemBean musicLikedRemoteItemBean = this.item;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MusicLikedRemoteActionBean(action=");
        stringBuilder.append(n8);
        stringBuilder.append(", item=");
        stringBuilder.append(musicLikedRemoteItemBean);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        int n9;
        Intrinsics.h(parcel, "dest");
        Integer n10 = this.action;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            int n11 = 1;
            parcel.writeInt(n11);
            n9 = n10;
        }
        parcel.writeInt(n9);
        this.item.writeToParcel(parcel, n8);
    }
}

