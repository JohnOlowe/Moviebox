/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.videodetail.music.bean.MusicLikedItemStateEnum;
import com.transsion.videodetail.music.bean.MusicLikedMultiItemEntity;
import kotlin.jvm.internal.Intrinsics;

public final class MusicLikedMultiItemEntity$b
implements Parcelable.Creator {
    public final MusicLikedMultiItemEntity a(Parcel object) {
        Intrinsics.h(object, "parcel");
        Object object2 = MusicLikedMultiItemEntity.class.getClassLoader();
        object2 = (MusicLikedDbBean)object.readParcelable((ClassLoader)object2);
        int n8 = object.readInt();
        object = MusicLikedItemStateEnum.valueOf(object.readString());
        MusicLikedMultiItemEntity musicLikedMultiItemEntity = new MusicLikedMultiItemEntity((MusicLikedDbBean)object2, n8, (MusicLikedItemStateEnum)((Object)object));
        return musicLikedMultiItemEntity;
    }

    public final MusicLikedMultiItemEntity[] b(int n8) {
        return new MusicLikedMultiItemEntity[n8];
    }
}

