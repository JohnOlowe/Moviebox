/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.videodetail.music.bean.MusicLikedRemoteBean$a;
import com.transsion.videodetail.music.bean.MusicLikedRemoteItemBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class MusicLikedRemoteBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List items;
    private Pager pager;

    static {
        MusicLikedRemoteBean$a musicLikedRemoteBean$a = new MusicLikedRemoteBean$a();
        CREATOR = musicLikedRemoteBean$a;
    }

    public MusicLikedRemoteBean(List list2, Pager pager) {
        this.items = list2;
        this.pager = pager;
    }

    public final int describeContents() {
        return 0;
    }

    public final List getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Pager pager;
        Intrinsics.h(parcel, "dest");
        Object object = this.items;
        if (object == null) {
            n8 = 0;
            pager = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object.size();
            parcel.writeInt(n9);
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                MusicLikedRemoteItemBean musicLikedRemoteItemBean = (MusicLikedRemoteItemBean)object.next();
                musicLikedRemoteItemBean.writeToParcel(parcel, n8);
            }
        }
        pager = this.pager;
        parcel.writeSerializable(pager);
    }
}

