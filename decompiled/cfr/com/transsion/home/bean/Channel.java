/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import com.transsion.home.bean.LayoutStyle;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class Channel
implements Serializable {
    public static final int $stable = 8;
    private String channelId;
    private String channelName;
    private final List items;
    private LayoutStyle style;
    private final int subjectType;

    public Channel(List list2, int n8, String string2, String string3, LayoutStyle layoutStyle) {
        this.items = list2;
        this.subjectType = n8;
        this.channelId = string2;
        this.channelName = string3;
        this.style = layoutStyle;
    }

    public /* synthetic */ Channel(List list2, int n8, String string2, String string3, LayoutStyle layoutStyle, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 4;
        String string4 = n10 != 0 ? null : string2;
        int n11 = n9 & 8;
        String string5 = n11 != 0 ? null : string3;
        n11 = n9 & 0x10;
        LayoutStyle layoutStyle2 = n11 != 0 ? null : layoutStyle;
        this(list2, n8, string4, string5, layoutStyle2);
    }

    public static /* synthetic */ Channel copy$default(Channel channel, List list2, int n8, String object, String string2, LayoutStyle object2, int n9, Object object3) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            list2 = channel.items;
        }
        if ((n10 = n9 & 2) != 0) {
            n8 = channel.subjectType;
        }
        n10 = n8;
        n8 = n9 & 4;
        if (n8 != 0) {
            object = channel.channelId;
        }
        String string3 = object;
        n8 = n9 & 8;
        if (n8 != 0) {
            string2 = channel.channelName;
        }
        String string4 = string2;
        n8 = n9 & 0x10;
        if (n8 != 0) {
            object2 = channel.style;
        }
        LayoutStyle layoutStyle = object2;
        object = list2;
        object2 = string3;
        return channel.copy(list2, n10, string3, string4, layoutStyle);
    }

    public final List component1() {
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

    public final Channel copy(List list2, int n8, String string2, String string3, LayoutStyle layoutStyle) {
        Channel channel = new Channel(list2, n8, string2, string3, layoutStyle);
        return channel;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof Channel;
        if (n8 == 0) {
            return false;
        }
        object = (Channel)object;
        Object object2 = this.items;
        Object object3 = ((Channel)object).items;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.subjectType;
        int n9 = ((Channel)object).subjectType;
        if (n8 != n9) {
            return false;
        }
        object2 = this.channelId;
        object3 = ((Channel)object).channelId;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.channelName;
        object3 = ((Channel)object).channelName;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.style;
        object = ((Channel)object).style;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final List getItems() {
        return this.items;
    }

    public final LayoutStyle getStyle() {
        return this.style;
    }

    public final int getSubjectType() {
        return this.subjectType;
    }

    public int hashCode() {
        int n8;
        List list2 = this.items;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        int n10 = this.subjectType;
        n8 = (n8 + n10) * 31;
        Object object = this.channelId;
        if (object == null) {
            n10 = 0;
            object = null;
        } else {
            n10 = ((String)object).hashCode();
        }
        n8 = (n8 + n10) * 31;
        object = this.channelName;
        if (object == null) {
            n10 = 0;
            object = null;
        } else {
            n10 = ((String)object).hashCode();
        }
        n8 = (n8 + n10) * 31;
        object = this.style;
        if (object != null) {
            n9 = ((LayoutStyle)object).hashCode();
        }
        return n8 + n9;
    }

    public final void setChannelId(String string2) {
        this.channelId = string2;
    }

    public final void setChannelName(String string2) {
        this.channelName = string2;
    }

    public final void setStyle(LayoutStyle layoutStyle) {
        this.style = layoutStyle;
    }

    public String toString() {
        List list2 = this.items;
        int n8 = this.subjectType;
        String string2 = this.channelId;
        String string3 = this.channelName;
        LayoutStyle layoutStyle = this.style;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Channel(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", subjectType=");
        stringBuilder.append(n8);
        stringBuilder.append(", channelId=");
        stringBuilder.append(string2);
        stringBuilder.append(", channelName=");
        stringBuilder.append(string3);
        stringBuilder.append(", style=");
        stringBuilder.append(layoutStyle);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

