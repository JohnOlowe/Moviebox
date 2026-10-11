package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B-\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001cHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001cR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006'"}, d2 = {"Lcom/transsion/room/sub/bean/subscription/SubscriptionFeedBean;", "Landroid/os/Parcelable;", "nextCursor", "", "feedItems", "", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "hasMore", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "getNextCursor", "()Ljava/lang/String;", "setNextCursor", "(Ljava/lang/String;)V", "getFeedItems", "()Ljava/util/List;", "setFeedItems", "(Ljava/util/List;)V", "getHasMore", "()Z", "setHasMore", "(Z)V", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SubscriptionFeedBean implements Parcelable {
    public static final Parcelable.Creator<SubscriptionFeedBean> CREATOR = new a();
    private List<UGCVideo> feedItems;
    private boolean hasMore;
    private String nextCursor;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final SubscriptionFeedBean createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            boolean z10 = false;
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
            if (parcel.readInt() != 0) {
                z10 = true;
            }
            return new SubscriptionFeedBean(readString, arrayList, z10);
        }

        /* renamed from: b */
        public final SubscriptionFeedBean[] newArray(int i11) {
            return new SubscriptionFeedBean[i11];
        }
    }

    public SubscriptionFeedBean(String str, List<UGCVideo> list, boolean z10) {
        this.nextCursor = str;
        this.feedItems = list;
        this.hasMore = z10;
    }

    public static /* synthetic */ SubscriptionFeedBean copy$default(SubscriptionFeedBean subscriptionFeedBean, String str, List<UGCVideo> list, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = subscriptionFeedBean.nextCursor;
        }
        if ((i11 & 2) != 0) {
            list = subscriptionFeedBean.feedItems;
        }
        if ((i11 & 4) != 0) {
            z10 = subscriptionFeedBean.hasMore;
        }
        return subscriptionFeedBean.copy(str, list, z10);
    }

    public final String component1() {
        return this.nextCursor;
    }

    public final List<UGCVideo> component2() {
        return this.feedItems;
    }

    public final boolean component3() {
        return this.hasMore;
    }

    public final SubscriptionFeedBean copy(String str, List<UGCVideo> list, boolean z10) {
        return new SubscriptionFeedBean(str, list, z10);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscriptionFeedBean)) {
            return false;
        }
        SubscriptionFeedBean subscriptionFeedBean = (SubscriptionFeedBean) obj;
        if (Intrinsics.c(this.nextCursor, subscriptionFeedBean.nextCursor) && Intrinsics.c(this.feedItems, subscriptionFeedBean.feedItems) && this.hasMore == subscriptionFeedBean.hasMore) {
            return true;
        }
        return false;
    }

    public final List<UGCVideo> getFeedItems() {
        return this.feedItems;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNextCursor() {
        return this.nextCursor;
    }

    public int hashCode() {
        int i11;
        String str = this.nextCursor;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i13 = i11 * 31;
        List<UGCVideo> list = this.feedItems;
        if (list != null) {
            i12 = list.hashCode();
        }
        return ((i13 + i12) * 31) + e.a(this.hasMore);
    }

    public final void setFeedItems(List<UGCVideo> list) {
        this.feedItems = list;
    }

    public final void setHasMore(boolean z10) {
        this.hasMore = z10;
    }

    public final void setNextCursor(String str) {
        this.nextCursor = str;
    }

    public String toString() {
        String str = this.nextCursor;
        List<UGCVideo> list = this.feedItems;
        boolean z10 = this.hasMore;
        return "SubscriptionFeedBean(nextCursor=" + str + ", feedItems=" + list + ", hasMore=" + z10 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.nextCursor);
        List<UGCVideo> list = this.feedItems;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (UGCVideo writeSerializable : list) {
                parcel.writeSerializable(writeSerializable);
            }
        }
        parcel.writeInt(this.hasMore ? 1 : 0);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SubscriptionFeedBean(String str, List list, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, list, (i11 & 4) != 0 ? false : z10);
    }
}
