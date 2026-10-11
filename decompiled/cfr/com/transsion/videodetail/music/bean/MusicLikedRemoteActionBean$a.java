/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.videodetail.music.bean.MusicLikedRemoteActionBean;
import com.transsion.videodetail.music.bean.MusicLikedRemoteItemBean;
import kotlin.jvm.internal.Intrinsics;

public final class MusicLikedRemoteActionBean$a
implements Parcelable.Creator {
    public final MusicLikedRemoteActionBean a(Parcel object) {
        Integer n8;
        Intrinsics.h(object, "parcel");
        int n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            n9 = 0;
            n8 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            n8 = n9;
        }
        object = (MusicLikedRemoteItemBean)MusicLikedRemoteItemBean.CREATOR.createFromParcel((Parcel)object);
        MusicLikedRemoteActionBean musicLikedRemoteActionBean = new MusicLikedRemoteActionBean(n8, (MusicLikedRemoteItemBean)object);
        return musicLikedRemoteActionBean;
    }

    public final MusicLikedRemoteActionBean[] b(int n8) {
        return new MusicLikedRemoteActionBean[n8];
    }
}

