package com.transsion.videodetail.music.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0010\b\b\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u00010B'\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ0\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b \u0010\u0015J\u001a\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b&\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0015R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0015¨\u00061"}, d2 = {"Lcom/transsion/videodetail/music/bean/MusicLikedMultiItemEntity;", "Ln6/a;", "Landroid/os/Parcelable;", "Lcom/transsion/baselib/db/music/MusicLikedDbBean;", "musicLikedDbBean", "", "type", "Lcom/transsion/videodetail/music/bean/MusicLikedItemStateEnum;", "state", "<init>", "(Lcom/transsion/baselib/db/music/MusicLikedDbBean;ILcom/transsion/videodetail/music/bean/MusicLikedItemStateEnum;)V", "", "isDownloaded", "()Z", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/transsion/baselib/db/music/MusicLikedDbBean;", "component2", "component3", "()Lcom/transsion/videodetail/music/bean/MusicLikedItemStateEnum;", "copy", "(Lcom/transsion/baselib/db/music/MusicLikedDbBean;ILcom/transsion/videodetail/music/bean/MusicLikedItemStateEnum;)Lcom/transsion/videodetail/music/bean/MusicLikedMultiItemEntity;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/transsion/baselib/db/music/MusicLikedDbBean;", "getMusicLikedDbBean", "I", "getType", "Lcom/transsion/videodetail/music/bean/MusicLikedItemStateEnum;", "getState", "setState", "(Lcom/transsion/videodetail/music/bean/MusicLikedItemStateEnum;)V", "getItemType", "itemType", "Companion", "a", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MusicLikedMultiItemEntity implements n6.a, Parcelable {
    public static final Parcelable.Creator<MusicLikedMultiItemEntity> CREATOR = new b();
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int ITEM_TYPE_AD = 2;
    public static final int ITEM_TYPE_MUSIC_BEAN = 1;
    private final MusicLikedDbBean musicLikedDbBean;
    private MusicLikedItemStateEnum state;
    private final int type;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements Parcelable.Creator {
        /* renamed from: a */
        public final MusicLikedMultiItemEntity createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new MusicLikedMultiItemEntity((MusicLikedDbBean) parcel.readParcelable(MusicLikedMultiItemEntity.class.getClassLoader()), parcel.readInt(), MusicLikedItemStateEnum.valueOf(parcel.readString()));
        }

        /* renamed from: b */
        public final MusicLikedMultiItemEntity[] newArray(int i11) {
            return new MusicLikedMultiItemEntity[i11];
        }
    }

    public MusicLikedMultiItemEntity() {
        this((MusicLikedDbBean) null, 0, (MusicLikedItemStateEnum) null, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MusicLikedMultiItemEntity copy$default(MusicLikedMultiItemEntity musicLikedMultiItemEntity, MusicLikedDbBean musicLikedDbBean2, int i11, MusicLikedItemStateEnum musicLikedItemStateEnum, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            musicLikedDbBean2 = musicLikedMultiItemEntity.musicLikedDbBean;
        }
        if ((i12 & 2) != 0) {
            i11 = musicLikedMultiItemEntity.type;
        }
        if ((i12 & 4) != 0) {
            musicLikedItemStateEnum = musicLikedMultiItemEntity.state;
        }
        return musicLikedMultiItemEntity.copy(musicLikedDbBean2, i11, musicLikedItemStateEnum);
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

    public final MusicLikedMultiItemEntity copy(MusicLikedDbBean musicLikedDbBean2, int i11, MusicLikedItemStateEnum musicLikedItemStateEnum) {
        Intrinsics.h(musicLikedItemStateEnum, "state");
        return new MusicLikedMultiItemEntity(musicLikedDbBean2, i11, musicLikedItemStateEnum);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicLikedMultiItemEntity)) {
            return false;
        }
        MusicLikedMultiItemEntity musicLikedMultiItemEntity = (MusicLikedMultiItemEntity) obj;
        if (Intrinsics.c(this.musicLikedDbBean, musicLikedMultiItemEntity.musicLikedDbBean) && this.type == musicLikedMultiItemEntity.type && this.state == musicLikedMultiItemEntity.state) {
            return true;
        }
        return false;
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
        int i11;
        MusicLikedDbBean musicLikedDbBean2 = this.musicLikedDbBean;
        if (musicLikedDbBean2 == null) {
            i11 = 0;
        } else {
            i11 = musicLikedDbBean2.hashCode();
        }
        return (((i11 * 31) + this.type) * 31) + this.state.hashCode();
    }

    public final boolean isDownloaded() {
        String str;
        MusicLikedDbBean musicLikedDbBean2 = this.musicLikedDbBean;
        if (musicLikedDbBean2 != null) {
            str = musicLikedDbBean2.getPath();
        } else {
            str = null;
        }
        return !TextUtils.isEmpty(str);
    }

    public final void setState(MusicLikedItemStateEnum musicLikedItemStateEnum) {
        Intrinsics.h(musicLikedItemStateEnum, "<set-?>");
        this.state = musicLikedItemStateEnum;
    }

    public String toString() {
        MusicLikedDbBean musicLikedDbBean2 = this.musicLikedDbBean;
        int i11 = this.type;
        MusicLikedItemStateEnum musicLikedItemStateEnum = this.state;
        return "MusicLikedMultiItemEntity(musicLikedDbBean=" + musicLikedDbBean2 + ", type=" + i11 + ", state=" + musicLikedItemStateEnum + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeParcelable(this.musicLikedDbBean, i11);
        parcel.writeInt(this.type);
        parcel.writeString(this.state.name());
    }

    public MusicLikedMultiItemEntity(MusicLikedDbBean musicLikedDbBean2, int i11, MusicLikedItemStateEnum musicLikedItemStateEnum) {
        Intrinsics.h(musicLikedItemStateEnum, "state");
        this.musicLikedDbBean = musicLikedDbBean2;
        this.type = i11;
        this.state = musicLikedItemStateEnum;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MusicLikedMultiItemEntity(MusicLikedDbBean musicLikedDbBean2, int i11, MusicLikedItemStateEnum musicLikedItemStateEnum, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : musicLikedDbBean2, (i12 & 2) != 0 ? 1 : i11, (i12 & 4) != 0 ? MusicLikedItemStateEnum.NONE : musicLikedItemStateEnum);
    }
}
