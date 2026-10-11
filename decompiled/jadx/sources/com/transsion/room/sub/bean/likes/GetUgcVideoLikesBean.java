package com.transsion.room.sub.bean.likes;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0015R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lcom/transsion/room/sub/bean/likes/GetUgcVideoLikesBean;", "Landroid/os/Parcelable;", "pager", "Lcom/transsion/room/sub/bean/likes/PagerInfoLikes;", "items", "", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "<init>", "(Lcom/transsion/room/sub/bean/likes/PagerInfoLikes;Ljava/util/List;)V", "getPager", "()Lcom/transsion/room/sub/bean/likes/PagerInfoLikes;", "setPager", "(Lcom/transsion/room/sub/bean/likes/PagerInfoLikes;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class GetUgcVideoLikesBean implements Parcelable {
    public static final Parcelable.Creator<GetUgcVideoLikesBean> CREATOR = new a();
    private List<UGCVideo> items;
    private PagerInfoLikes pager;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final GetUgcVideoLikesBean createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            PagerInfoLikes createFromParcel = PagerInfoLikes.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList2.add(parcel.readSerializable());
                }
                arrayList = arrayList2;
            }
            return new GetUgcVideoLikesBean(createFromParcel, arrayList);
        }

        /* renamed from: b */
        public final GetUgcVideoLikesBean[] newArray(int i11) {
            return new GetUgcVideoLikesBean[i11];
        }
    }

    public GetUgcVideoLikesBean(PagerInfoLikes pagerInfoLikes, List<UGCVideo> list) {
        Intrinsics.h(pagerInfoLikes, "pager");
        this.pager = pagerInfoLikes;
        this.items = list;
    }

    public static /* synthetic */ GetUgcVideoLikesBean copy$default(GetUgcVideoLikesBean getUgcVideoLikesBean, PagerInfoLikes pagerInfoLikes, List<UGCVideo> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            pagerInfoLikes = getUgcVideoLikesBean.pager;
        }
        if ((i11 & 2) != 0) {
            list = getUgcVideoLikesBean.items;
        }
        return getUgcVideoLikesBean.copy(pagerInfoLikes, list);
    }

    public final PagerInfoLikes component1() {
        return this.pager;
    }

    public final List<UGCVideo> component2() {
        return this.items;
    }

    public final GetUgcVideoLikesBean copy(PagerInfoLikes pagerInfoLikes, List<UGCVideo> list) {
        Intrinsics.h(pagerInfoLikes, "pager");
        return new GetUgcVideoLikesBean(pagerInfoLikes, list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetUgcVideoLikesBean)) {
            return false;
        }
        GetUgcVideoLikesBean getUgcVideoLikesBean = (GetUgcVideoLikesBean) obj;
        if (Intrinsics.c(this.pager, getUgcVideoLikesBean.pager) && Intrinsics.c(this.items, getUgcVideoLikesBean.items)) {
            return true;
        }
        return false;
    }

    public final List<UGCVideo> getItems() {
        return this.items;
    }

    public final PagerInfoLikes getPager() {
        return this.pager;
    }

    public int hashCode() {
        int i11;
        int hashCode = this.pager.hashCode() * 31;
        List<UGCVideo> list = this.items;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        return hashCode + i11;
    }

    public final void setItems(List<UGCVideo> list) {
        this.items = list;
    }

    public final void setPager(PagerInfoLikes pagerInfoLikes) {
        Intrinsics.h(pagerInfoLikes, "<set-?>");
        this.pager = pagerInfoLikes;
    }

    public String toString() {
        PagerInfoLikes pagerInfoLikes = this.pager;
        List<UGCVideo> list = this.items;
        return "GetUgcVideoLikesBean(pager=" + pagerInfoLikes + ", items=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        this.pager.writeToParcel(parcel, i11);
        List<UGCVideo> list = this.items;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (UGCVideo writeSerializable : list) {
            parcel.writeSerializable(writeSerializable);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GetUgcVideoLikesBean(PagerInfoLikes pagerInfoLikes, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new PagerInfoLikes(false, (String) null, (String) null, 0, 0, 31, (DefaultConstructorMarker) null) : pagerInfoLikes, list);
    }
}
