/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.videodetail.music.bean.LikeListActionEnum;
import com.transsion.videodetail.music.bean.MusicLikedRemoteItemBean;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class MusicLikedRemoteItemBean$a
implements Parcelable.Creator {
    public final MusicLikedRemoteItemBean a(Parcel object) {
        MusicLikedRemoteItemBean musicLikedRemoteItemBean;
        Object object2;
        Object object3;
        Intrinsics.h(object, "parcel");
        String string2 = object.readString();
        String string3 = object.readString();
        Object object4 = object.readSerializable();
        Serializable serializable = object4;
        serializable = (Cover)object4;
        String string4 = object.readString();
        String string5 = object.readString();
        String string6 = object.readString();
        int n8 = object.readInt();
        Serializable serializable2 = null;
        if (n8 == 0) {
            object3 = null;
        } else {
            n8 = object.readInt();
            object3 = object4 = Integer.valueOf(n8);
        }
        String string7 = object.readString();
        Object object5 = object.readString();
        n8 = object.readInt();
        if (n8 == 0) {
            object2 = null;
        } else {
            long l8 = object.readLong();
            object4 = l8;
            object2 = object4;
        }
        n8 = object.readInt();
        object = n8 == 0 ? null : LikeListActionEnum.valueOf(object.readString());
        object4 = musicLikedRemoteItemBean;
        serializable2 = object3;
        object3 = string7;
        string7 = object5;
        object5 = object2;
        object2 = object;
        musicLikedRemoteItemBean = new MusicLikedRemoteItemBean(string2, string3, (Cover)serializable, string4, string5, string6, (Integer)serializable2, (String)object3, string7, (Long)object5, (LikeListActionEnum)((Object)object));
        return musicLikedRemoteItemBean;
    }

    public final MusicLikedRemoteItemBean[] b(int n8) {
        return new MusicLikedRemoteItemBean[n8];
    }
}

