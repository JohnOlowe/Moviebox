package com.transsion.videodetail.music.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.web.api.WebConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J$\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0006\u0010\u0015\u001a\u00020\u0003J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0003R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lcom/transsion/videodetail/music/bean/MusicLikedRemoteActionBean;", "Landroid/os/Parcelable;", "action", "", "item", "Lcom/transsion/videodetail/music/bean/MusicLikedRemoteItemBean;", "<init>", "(Ljava/lang/Integer;Lcom/transsion/videodetail/music/bean/MusicLikedRemoteItemBean;)V", "getAction", "()Ljava/lang/Integer;", "setAction", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getItem", "()Lcom/transsion/videodetail/music/bean/MusicLikedRemoteItemBean;", "setItem", "(Lcom/transsion/videodetail/music/bean/MusicLikedRemoteItemBean;)V", "component1", "component2", "copy", "(Ljava/lang/Integer;Lcom/transsion/videodetail/music/bean/MusicLikedRemoteItemBean;)Lcom/transsion/videodetail/music/bean/MusicLikedRemoteActionBean;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MusicLikedRemoteActionBean implements Parcelable {
    public static final Parcelable.Creator<MusicLikedRemoteActionBean> CREATOR = new a();
    private Integer action;
    private MusicLikedRemoteItemBean item;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final MusicLikedRemoteActionBean createFromParcel(Parcel parcel) {
            Integer num;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            return new MusicLikedRemoteActionBean(num, MusicLikedRemoteItemBean.CREATOR.createFromParcel(parcel));
        }

        /* renamed from: b */
        public final MusicLikedRemoteActionBean[] newArray(int i11) {
            return new MusicLikedRemoteActionBean[i11];
        }
    }

    public MusicLikedRemoteActionBean(Integer num, MusicLikedRemoteItemBean musicLikedRemoteItemBean) {
        Intrinsics.h(musicLikedRemoteItemBean, WebConstants.FIELD_ITEM);
        this.action = num;
        this.item = musicLikedRemoteItemBean;
    }

    public static /* synthetic */ MusicLikedRemoteActionBean copy$default(MusicLikedRemoteActionBean musicLikedRemoteActionBean, Integer num, MusicLikedRemoteItemBean musicLikedRemoteItemBean, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = musicLikedRemoteActionBean.action;
        }
        if ((i11 & 2) != 0) {
            musicLikedRemoteItemBean = musicLikedRemoteActionBean.item;
        }
        return musicLikedRemoteActionBean.copy(num, musicLikedRemoteItemBean);
    }

    public final Integer component1() {
        return this.action;
    }

    public final MusicLikedRemoteItemBean component2() {
        return this.item;
    }

    public final MusicLikedRemoteActionBean copy(Integer num, MusicLikedRemoteItemBean musicLikedRemoteItemBean) {
        Intrinsics.h(musicLikedRemoteItemBean, WebConstants.FIELD_ITEM);
        return new MusicLikedRemoteActionBean(num, musicLikedRemoteItemBean);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicLikedRemoteActionBean)) {
            return false;
        }
        MusicLikedRemoteActionBean musicLikedRemoteActionBean = (MusicLikedRemoteActionBean) obj;
        if (Intrinsics.c(this.action, musicLikedRemoteActionBean.action) && Intrinsics.c(this.item, musicLikedRemoteActionBean.item)) {
            return true;
        }
        return false;
    }

    public final Integer getAction() {
        return this.action;
    }

    public final MusicLikedRemoteItemBean getItem() {
        return this.item;
    }

    public int hashCode() {
        int i11;
        Integer num = this.action;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        return (i11 * 31) + this.item.hashCode();
    }

    public final void setAction(Integer num) {
        this.action = num;
    }

    public final void setItem(MusicLikedRemoteItemBean musicLikedRemoteItemBean) {
        Intrinsics.h(musicLikedRemoteItemBean, "<set-?>");
        this.item = musicLikedRemoteItemBean;
    }

    public String toString() {
        Integer num = this.action;
        MusicLikedRemoteItemBean musicLikedRemoteItemBean = this.item;
        return "MusicLikedRemoteActionBean(action=" + num + ", item=" + musicLikedRemoteItemBean + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        int intValue;
        Intrinsics.h(parcel, "dest");
        Integer num = this.action;
        if (num == null) {
            intValue = 0;
        } else {
            parcel.writeInt(1);
            intValue = num.intValue();
        }
        parcel.writeInt(intValue);
        this.item.writeToParcel(parcel, i11);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MusicLikedRemoteActionBean(Integer num, MusicLikedRemoteItemBean musicLikedRemoteItemBean, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : num, musicLikedRemoteItemBean);
    }
}
