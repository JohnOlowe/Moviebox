package com.transsion.home.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001BC\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003JI\u0010!\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0006HÖ\u0001J\t\u0010'\u001a\u00020\bHÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/transsion/home/bean/Channel;", "Ljava/io/Serializable;", "items", "", "Lcom/transsion/home/bean/Item;", "subjectType", "", "channelId", "", "channelName", "style", "Lcom/transsion/home/bean/LayoutStyle;", "<init>", "(Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Lcom/transsion/home/bean/LayoutStyle;)V", "getItems", "()Ljava/util/List;", "getSubjectType", "()I", "getChannelId", "()Ljava/lang/String;", "setChannelId", "(Ljava/lang/String;)V", "getChannelName", "setChannelName", "getStyle", "()Lcom/transsion/home/bean/LayoutStyle;", "setStyle", "(Lcom/transsion/home/bean/LayoutStyle;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class Channel implements Serializable {
    public static final int $stable = 8;
    @SerializedName("channelId")
    private String channelId;
    @SerializedName("channelName")
    private String channelName;
    @SerializedName("items")
    private final List<Item> items;
    private LayoutStyle style;
    @SerializedName("subjectType")
    private final int subjectType;

    public Channel(List<Item> list, int i11, String str, String str2, LayoutStyle layoutStyle) {
        this.items = list;
        this.subjectType = i11;
        this.channelId = str;
        this.channelName = str2;
        this.style = layoutStyle;
    }

    public static /* synthetic */ Channel copy$default(Channel channel, List<Item> list, int i11, String str, String str2, LayoutStyle layoutStyle, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            list = channel.items;
        }
        if ((i12 & 2) != 0) {
            i11 = channel.subjectType;
        }
        int i13 = i11;
        if ((i12 & 4) != 0) {
            str = channel.channelId;
        }
        String str3 = str;
        if ((i12 & 8) != 0) {
            str2 = channel.channelName;
        }
        String str4 = str2;
        if ((i12 & 16) != 0) {
            layoutStyle = channel.style;
        }
        return channel.copy(list, i13, str3, str4, layoutStyle);
    }

    public final List<Item> component1() {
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

    public final LayoutStyle component5() {
        return this.style;
    }

    public final Channel copy(List<Item> list, int i11, String str, String str2, LayoutStyle layoutStyle) {
        return new Channel(list, i11, str, str2, layoutStyle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Channel)) {
            return false;
        }
        Channel channel = (Channel) obj;
        if (Intrinsics.c(this.items, channel.items) && this.subjectType == channel.subjectType && Intrinsics.c(this.channelId, channel.channelId) && Intrinsics.c(this.channelName, channel.channelName) && Intrinsics.c(this.style, channel.style)) {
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

    public final List<Item> getItems() {
        return this.items;
    }

    public final LayoutStyle getStyle() {
        return this.style;
    }

    public final int getSubjectType() {
        return this.subjectType;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        List<Item> list = this.items;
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
        LayoutStyle layoutStyle = this.style;
        if (layoutStyle != null) {
            i14 = layoutStyle.hashCode();
        }
        return i17 + i14;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setChannelName(String str) {
        this.channelName = str;
    }

    public final void setStyle(LayoutStyle layoutStyle) {
        this.style = layoutStyle;
    }

    public String toString() {
        List<Item> list = this.items;
        int i11 = this.subjectType;
        String str = this.channelId;
        String str2 = this.channelName;
        LayoutStyle layoutStyle = this.style;
        return "Channel(items=" + list + ", subjectType=" + i11 + ", channelId=" + str + ", channelName=" + str2 + ", style=" + layoutStyle + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Channel(List list, int i11, String str, String str2, LayoutStyle layoutStyle, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i11, (i12 & 4) != 0 ? null : str, (i12 & 8) != 0 ? null : str2, (i12 & 16) != 0 ? null : layoutStyle);
    }
}
