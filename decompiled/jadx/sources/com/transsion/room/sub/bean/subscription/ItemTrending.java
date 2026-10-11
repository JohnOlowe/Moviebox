package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006!"}, d2 = {"Lcom/transsion/room/sub/bean/subscription/ItemTrending;", "Landroid/os/Parcelable;", "content", "Lcom/transsion/room/sub/bean/subscription/TopicItemTrending;", "displayMeta", "Lcom/transsion/room/sub/bean/subscription/DisplayMeta;", "<init>", "(Lcom/transsion/room/sub/bean/subscription/TopicItemTrending;Lcom/transsion/room/sub/bean/subscription/DisplayMeta;)V", "getContent", "()Lcom/transsion/room/sub/bean/subscription/TopicItemTrending;", "setContent", "(Lcom/transsion/room/sub/bean/subscription/TopicItemTrending;)V", "getDisplayMeta", "()Lcom/transsion/room/sub/bean/subscription/DisplayMeta;", "setDisplayMeta", "(Lcom/transsion/room/sub/bean/subscription/DisplayMeta;)V", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ItemTrending implements Parcelable {
    public static final Parcelable.Creator<ItemTrending> CREATOR = new a();
    private TopicItemTrending content;
    private DisplayMeta displayMeta;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final ItemTrending createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new ItemTrending(TopicItemTrending.CREATOR.createFromParcel(parcel), DisplayMeta.CREATOR.createFromParcel(parcel));
        }

        /* renamed from: b */
        public final ItemTrending[] newArray(int i11) {
            return new ItemTrending[i11];
        }
    }

    public ItemTrending() {
        this((TopicItemTrending) null, (DisplayMeta) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ItemTrending copy$default(ItemTrending itemTrending, TopicItemTrending topicItemTrending, DisplayMeta displayMeta2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            topicItemTrending = itemTrending.content;
        }
        if ((i11 & 2) != 0) {
            displayMeta2 = itemTrending.displayMeta;
        }
        return itemTrending.copy(topicItemTrending, displayMeta2);
    }

    public final TopicItemTrending component1() {
        return this.content;
    }

    public final DisplayMeta component2() {
        return this.displayMeta;
    }

    public final ItemTrending copy(TopicItemTrending topicItemTrending, DisplayMeta displayMeta2) {
        Intrinsics.h(topicItemTrending, "content");
        Intrinsics.h(displayMeta2, "displayMeta");
        return new ItemTrending(topicItemTrending, displayMeta2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemTrending)) {
            return false;
        }
        ItemTrending itemTrending = (ItemTrending) obj;
        if (Intrinsics.c(this.content, itemTrending.content) && Intrinsics.c(this.displayMeta, itemTrending.displayMeta)) {
            return true;
        }
        return false;
    }

    public final TopicItemTrending getContent() {
        return this.content;
    }

    public final DisplayMeta getDisplayMeta() {
        return this.displayMeta;
    }

    public int hashCode() {
        return (this.content.hashCode() * 31) + this.displayMeta.hashCode();
    }

    public final void setContent(TopicItemTrending topicItemTrending) {
        Intrinsics.h(topicItemTrending, "<set-?>");
        this.content = topicItemTrending;
    }

    public final void setDisplayMeta(DisplayMeta displayMeta2) {
        Intrinsics.h(displayMeta2, "<set-?>");
        this.displayMeta = displayMeta2;
    }

    public String toString() {
        TopicItemTrending topicItemTrending = this.content;
        DisplayMeta displayMeta2 = this.displayMeta;
        return "ItemTrending(content=" + topicItemTrending + ", displayMeta=" + displayMeta2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        this.content.writeToParcel(parcel, i11);
        this.displayMeta.writeToParcel(parcel, i11);
    }

    public ItemTrending(TopicItemTrending topicItemTrending, DisplayMeta displayMeta2) {
        Intrinsics.h(topicItemTrending, "content");
        Intrinsics.h(displayMeta2, "displayMeta");
        this.content = topicItemTrending;
        this.displayMeta = displayMeta2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ItemTrending(TopicItemTrending topicItemTrending, DisplayMeta displayMeta2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new TopicItemTrending((String) null, (UGCVideo) null, (CollectionItemTrending) null, (VerticalRankItemTrending) null, 15, (DefaultConstructorMarker) null) : topicItemTrending, (i11 & 2) != 0 ? new DisplayMeta((String) null, 1, (DefaultConstructorMarker) null) : displayMeta2);
    }
}
