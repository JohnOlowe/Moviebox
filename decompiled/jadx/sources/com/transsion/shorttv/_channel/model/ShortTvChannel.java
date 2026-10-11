package com.transsion.shorttv._channel.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001BC\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003JI\u0010!\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0006HÖ\u0001J\t\u0010'\u001a\u00020\bHÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/transsion/shorttv/_channel/model/ShortTvChannel;", "Ljava/io/Serializable;", "items", "", "Lcom/transsion/shorttv/_channel/model/ShortTvItem;", "subjectType", "", "channelId", "", "channelName", "style", "Lcom/transsion/shorttv/_channel/model/ShortTvLayoutStyle;", "<init>", "(Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Lcom/transsion/shorttv/_channel/model/ShortTvLayoutStyle;)V", "getItems", "()Ljava/util/List;", "getSubjectType", "()I", "getChannelId", "()Ljava/lang/String;", "setChannelId", "(Ljava/lang/String;)V", "getChannelName", "setChannelName", "getStyle", "()Lcom/transsion/shorttv/_channel/model/ShortTvLayoutStyle;", "setStyle", "(Lcom/transsion/shorttv/_channel/model/ShortTvLayoutStyle;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvChannel implements Serializable {
    @SerializedName("channelId")
    private String channelId;
    @SerializedName("channelName")
    private String channelName;
    @SerializedName("items")
    private final List<ShortTvItem> items;
    private ShortTvLayoutStyle style;
    @SerializedName("subjectType")
    private final int subjectType;

    public ShortTvChannel(List<ShortTvItem> list, int i11, String str, String str2, ShortTvLayoutStyle shortTvLayoutStyle) {
        this.items = list;
        this.subjectType = i11;
        this.channelId = str;
        this.channelName = str2;
        this.style = shortTvLayoutStyle;
    }

    public static /* synthetic */ ShortTvChannel copy$default(ShortTvChannel shortTvChannel, List<ShortTvItem> list, int i11, String str, String str2, ShortTvLayoutStyle shortTvLayoutStyle, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            list = shortTvChannel.items;
        }
        if ((i12 & 2) != 0) {
            i11 = shortTvChannel.subjectType;
        }
        int i13 = i11;
        if ((i12 & 4) != 0) {
            str = shortTvChannel.channelId;
        }
        String str3 = str;
        if ((i12 & 8) != 0) {
            str2 = shortTvChannel.channelName;
        }
        String str4 = str2;
        if ((i12 & 16) != 0) {
            shortTvLayoutStyle = shortTvChannel.style;
        }
        return shortTvChannel.copy(list, i13, str3, str4, shortTvLayoutStyle);
    }

    public final List<ShortTvItem> component1() {
        return this.items;
    }

    public final int component2() {
        return this.subjectType;
    }

    public final String component3() {
        return this.channelId;
    }

    public final String component4() {
        return this.channelName;
    }

    public final ShortTvLayoutStyle component5() {
        return this.style;
    }

    public final ShortTvChannel copy(List<ShortTvItem> list, int i11, String str, String str2, ShortTvLayoutStyle shortTvLayoutStyle) {
        return new ShortTvChannel(list, i11, str, str2, shortTvLayoutStyle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortTvChannel)) {
            return false;
        }
        ShortTvChannel shortTvChannel = (ShortTvChannel) obj;
        if (Intrinsics.c(this.items, shortTvChannel.items) && this.subjectType == shortTvChannel.subjectType && Intrinsics.c(this.channelId, shortTvChannel.channelId) && Intrinsics.c(this.channelName, shortTvChannel.channelName) && Intrinsics.c(this.style, shortTvChannel.style)) {
            return true;
        }
        return false;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final List<ShortTvItem> getItems() {
        return this.items;
    }

    public final ShortTvLayoutStyle getStyle() {
        return this.style;
    }

    public final int getSubjectType() {
        return this.subjectType;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        List<ShortTvItem> list = this.items;
        int i14 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i15 = ((i11 * 31) + this.subjectType) * 31;
        String str = this.channelId;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        String str2 = this.channelName;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        ShortTvLayoutStyle shortTvLayoutStyle = this.style;
        if (shortTvLayoutStyle != null) {
            i14 = shortTvLayoutStyle.hashCode();
        }
        return i17 + i14;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setChannelName(String str) {
        this.channelName = str;
    }

    public final void setStyle(ShortTvLayoutStyle shortTvLayoutStyle) {
        this.style = shortTvLayoutStyle;
    }

    public String toString() {
        List<ShortTvItem> list = this.items;
        int i11 = this.subjectType;
        String str = this.channelId;
        String str2 = this.channelName;
        ShortTvLayoutStyle shortTvLayoutStyle = this.style;
        return "ShortTvChannel(items=" + list + ", subjectType=" + i11 + ", channelId=" + str + ", channelName=" + str2 + ", style=" + shortTvLayoutStyle + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShortTvChannel(List list, int i11, String str, String str2, ShortTvLayoutStyle shortTvLayoutStyle, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i11, (i12 & 4) != 0 ? null : str, (i12 & 8) != 0 ? null : str2, (i12 & 16) != 0 ? null : shortTvLayoutStyle);
    }
}
