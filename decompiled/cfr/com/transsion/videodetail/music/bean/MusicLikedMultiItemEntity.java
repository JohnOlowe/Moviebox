/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.videodetail.music.bean.MusicLikedItemStateEnum;
import com.transsion.videodetail.music.bean.MusicLikedMultiItemEntity$a;
import com.transsion.videodetail.music.bean.MusicLikedMultiItemEntity$b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

public final class MusicLikedMultiItemEntity
implements a,
Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final MusicLikedMultiItemEntity$a Companion;
    public static final int ITEM_TYPE_AD = 2;
    public static final int ITEM_TYPE_MUSIC_BEAN = 1;
    private final MusicLikedDbBean musicLikedDbBean;
    private MusicLikedItemStateEnum state;
    private final int type;

    static {
        Object object = new MusicLikedMultiItemEntity$a(null);
        Companion = object;
        CREATOR = object = new MusicLikedMultiItemEntity$b();
    }

    public MusicLikedMultiItemEntity() {
        this(null, 0, null, 7, null);
    }

    public MusicLikedMultiItemEntity(MusicLikedDbBean musicLikedDbBean, int n8, MusicLikedItemStateEnum musicLikedItemStateEnum) {
        Intrinsics.h((Object)musicLikedItemStateEnum, "state");
        this.musicLikedDbBean = musicLikedDbBean;
        this.type = n8;
        this.state = musicLikedItemStateEnum;
    }

    public /* synthetic */ MusicLikedMultiItemEntity(MusicLikedDbBean musicLikedDbBean, int n8, MusicLikedItemStateEnum musicLikedItemStateEnum, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            musicLikedDbBean = null;
        }
        if ((n10 = n9 & 2) != 0) {
            n8 = 1;
        }
        if ((n9 &= 4) != 0) {
            musicLikedItemStateEnum = MusicLikedItemStateEnum.NONE;
        }
        this(musicLikedDbBean, n8, musicLikedItemStateEnum);
    }

    public static /* synthetic */ MusicLikedMultiItemEntity copy$default(MusicLikedMultiItemEntity musicLikedMultiItemEntity, MusicLikedDbBean musicLikedDbBean, int n8, MusicLikedItemStateEnum musicLikedItemStateEnum, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            musicLikedDbBean = musicLikedMultiItemEntity.musicLikedDbBean;
        }
        if ((n10 = n9 & 2) != 0) {
            n8 = musicLikedMultiItemEntity.type;
        }
        if ((n9 &= 4) != 0) {
            musicLikedItemStateEnum = musicLikedMultiItemEntity.state;
        }
        return musicLikedMultiItemEntity.copy(musicLikedDbBean, n8, musicLikedItemStateEnum);
    }

    public final MusicLikedDbBean component1() {
        return this.musicLikedDbBean;
    }

    public final int component2() {
        return this.type;
    }

    public final MusicLikedItemStateEnum component3() {
        return this.state;
    }

    public final MusicLikedMultiItemEntity copy(MusicLikedDbBean musicLikedDbBean, int n8, MusicLikedItemStateEnum musicLikedItemStateEnum) {
        Intrinsics.h((Object)musicLikedItemStateEnum, "state");
        MusicLikedMultiItemEntity musicLikedMultiItemEntity = new MusicLikedMultiItemEntity(musicLikedDbBean, n8, musicLikedItemStateEnum);
        return musicLikedMultiItemEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof MusicLikedMultiItemEntity;
        if (n8 == 0) {
            return false;
        }
        object = (MusicLikedMultiItemEntity)object;
        Object object2 = this.musicLikedDbBean;
        MusicLikedDbBean musicLikedDbBean = ((MusicLikedMultiItemEntity)object).musicLikedDbBean;
        n8 = Intrinsics.c(object2, musicLikedDbBean);
        if (n8 == 0) {
            return false;
        }
        n8 = this.type;
        int n9 = ((MusicLikedMultiItemEntity)object).type;
        if (n8 != n9) {
            return false;
        }
        object2 = this.state;
        object = ((MusicLikedMultiItemEntity)object).state;
        if (object2 != object) {
            return false;
        }
        return bl;
    }

    public int getItemType() {
        return this.type;
    }

    public final MusicLikedDbBean getMusicLikedDbBean() {
        return this.musicLikedDbBean;
    }

    public final MusicLikedItemStateEnum getState() {
        return this.state;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        MusicLikedDbBean musicLikedDbBean = this.musicLikedDbBean;
        if (musicLikedDbBean == null) {
            n8 = 0;
            musicLikedDbBean = null;
        } else {
            n8 = musicLikedDbBean.hashCode();
        }
        n8 *= 31;
        int n9 = this.type;
        n8 = (n8 + n9) * 31;
        n9 = ((Object)((Object)this.state)).hashCode();
        return n8 + n9;
    }

    public final boolean isDownloaded() {
        Object object = this.musicLikedDbBean;
        object = object != null ? ((MusicLikedDbBean)object).getPath() : null;
        return TextUtils.isEmpty((CharSequence)object) ^ true;
    }

    public final void setState(MusicLikedItemStateEnum musicLikedItemStateEnum) {
        Intrinsics.h((Object)musicLikedItemStateEnum, "<set-?>");
        this.state = musicLikedItemStateEnum;
    }

    public String toString() {
        MusicLikedDbBean musicLikedDbBean = this.musicLikedDbBean;
        int n8 = this.type;
        MusicLikedItemStateEnum musicLikedItemStateEnum = this.state;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MusicLikedMultiItemEntity(musicLikedDbBean=");
        stringBuilder.append(musicLikedDbBean);
        stringBuilder.append(", type=");
        stringBuilder.append(n8);
        stringBuilder.append(", state=");
        stringBuilder.append((Object)musicLikedItemStateEnum);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        MusicLikedDbBean musicLikedDbBean = this.musicLikedDbBean;
        parcel.writeParcelable(musicLikedDbBean, n8);
        n8 = this.type;
        parcel.writeInt(n8);
        String string2 = this.state.name();
        parcel.writeString(string2);
    }
}

