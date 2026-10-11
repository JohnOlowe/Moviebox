/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import com.transsion.shorttv._channel.model.ShortTvLayoutStyle;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvChannel
implements Serializable {
    private String channelId;
    private String channelName;
    private final List items;
    private ShortTvLayoutStyle style;
    private final int subjectType;

    public ShortTvChannel(List list2, int n8, String string2, String string3, ShortTvLayoutStyle shortTvLayoutStyle) {
        this.items = list2;
        this.subjectType = n8;
        this.channelId = string2;
        this.channelName = string3;
        this.style = shortTvLayoutStyle;
    }

    public /* synthetic */ ShortTvChannel(List list2, int n8, String string2, String string3, ShortTvLayoutStyle shortTvLayoutStyle, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 4;
        String string4 = n10 != 0 ? null : string2;
        int n11 = n9 & 8;
        String string5 = n11 != 0 ? null : string3;
        n11 = n9 & 0x10;
        ShortTvLayoutStyle shortTvLayoutStyle2 = n11 != 0 ? null : shortTvLayoutStyle;
        this(list2, n8, string4, string5, shortTvLayoutStyle2);
    }

    public static /* synthetic */ ShortTvChannel copy$default(ShortTvChannel shortTvChannel, List list2, int n8, String object, String string2, ShortTvLayoutStyle object2, int n9, Object object3) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            list2 = shortTvChannel.items;
        }
        if ((n10 = n9 & 2) != 0) {
            n8 = shortTvChannel.subjectType;
        }
        n10 = n8;
        n8 = n9 & 4;
        if (n8 != 0) {
            object = shortTvChannel.channelId;
        }
        String string3 = object;
        n8 = n9 & 8;
        if (n8 != 0) {
            string2 = shortTvChannel.channelName;
        }
        String string4 = string2;
        n8 = n9 & 0x10;
        if (n8 != 0) {
            object2 = shortTvChannel.style;
        }
        ShortTvLayoutStyle shortTvLayoutStyle = object2;
        object = list2;
        object2 = string3;
        return shortTvChannel.copy(list2, n10, string3, string4, shortTvLayoutStyle);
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

    public final ShortTvLayoutStyle component5() {
        return this.style;
    }

    public final ShortTvChannel copy(List list2, int n8, String string2, String string3, ShortTvLayoutStyle shortTvLayoutStyle) {
        ShortTvChannel shortTvChannel = new ShortTvChannel(list2, n8, string2, string3, shortTvLayoutStyle);
        return shortTvChannel;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ShortTvChannel;
        if (n8 == 0) {
            return false;
        }
        object = (ShortTvChannel)object;
        Object object2 = this.items;
        Object object3 = ((ShortTvChannel)object).items;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.subjectType;
        int n9 = ((ShortTvChannel)object).subjectType;
        if (n8 != n9) {
            return false;
        }
        object2 = this.channelId;
        object3 = ((ShortTvChannel)object).channelId;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.channelName;
        object3 = ((ShortTvChannel)object).channelName;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.style;
        object = ((ShortTvChannel)object).style;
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

    public final ShortTvLayoutStyle getStyle() {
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
            n9 = ((ShortTvLayoutStyle)object).hashCode();
        }
        return n8 + n9;
    }

    public final void setChannelId(String string2) {
        this.channelId = string2;
    }

    public final void setChannelName(String string2) {
        this.channelName = string2;
    }

    public final void setStyle(ShortTvLayoutStyle shortTvLayoutStyle) {
        this.style = shortTvLayoutStyle;
    }

    public String toString() {
        List list2 = this.items;
        int n8 = this.subjectType;
        String string2 = this.channelId;
        String string3 = this.channelName;
        ShortTvLayoutStyle shortTvLayoutStyle = this.style;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShortTvChannel(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", subjectType=");
        stringBuilder.append(n8);
        stringBuilder.append(", channelId=");
        stringBuilder.append(string2);
        stringBuilder.append(", channelName=");
        stringBuilder.append(string3);
        stringBuilder.append(", style=");
        stringBuilder.append(shortTvLayoutStyle);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

