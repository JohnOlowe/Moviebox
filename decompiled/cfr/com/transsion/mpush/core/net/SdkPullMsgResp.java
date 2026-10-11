/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.net;

import com.transsion.mpush.core.config.PushConfig;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SdkPullMsgResp {
    private PushConfig config;
    private final List items;
    private List seekingItems;

    public SdkPullMsgResp(List list2, PushConfig pushConfig, List list3) {
        this.items = list2;
        this.config = pushConfig;
        this.seekingItems = list3;
    }

    public /* synthetic */ SdkPullMsgResp(List list2, PushConfig pushConfig, List list3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 4) != 0) {
            list3 = null;
        }
        this(list2, pushConfig, list3);
    }

    public static /* synthetic */ SdkPullMsgResp copy$default(SdkPullMsgResp sdkPullMsgResp, List list2, PushConfig pushConfig, List list3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = sdkPullMsgResp.items;
        }
        if ((n9 = n8 & 2) != 0) {
            pushConfig = sdkPullMsgResp.config;
        }
        if ((n8 &= 4) != 0) {
            list3 = sdkPullMsgResp.seekingItems;
        }
        return sdkPullMsgResp.copy(list2, pushConfig, list3);
    }

    public final List component1() {
        return this.items;
    }

    public final PushConfig component2() {
        return this.config;
    }

    public final List component3() {
        return this.seekingItems;
    }

    public final SdkPullMsgResp copy(List list2, PushConfig pushConfig, List list3) {
        SdkPullMsgResp sdkPullMsgResp = new SdkPullMsgResp(list2, pushConfig, list3);
        return sdkPullMsgResp;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SdkPullMsgResp;
        if (!bl2) {
            return false;
        }
        object = (SdkPullMsgResp)object;
        Object object2 = this.items;
        Object object3 = ((SdkPullMsgResp)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.config;
        object3 = ((SdkPullMsgResp)object).config;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.seekingItems;
        object = ((SdkPullMsgResp)object).seekingItems;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final PushConfig getConfig() {
        return this.config;
    }

    public final List getItems() {
        return this.items;
    }

    public final List getSeekingItems() {
        return this.seekingItems;
    }

    public int hashCode() {
        int n8;
        int n9;
        List list2 = this.items;
        int n10 = 0;
        if (list2 == null) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = ((Object)list2).hashCode();
        }
        n9 *= 31;
        Object object = this.config;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((PushConfig)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.seekingItems;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setConfig(PushConfig pushConfig) {
        this.config = pushConfig;
    }

    public final void setSeekingItems(List list2) {
        this.seekingItems = list2;
    }

    public String toString() {
        List list2 = this.items;
        PushConfig pushConfig = this.config;
        List list3 = this.seekingItems;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SdkPullMsgResp(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", config=");
        stringBuilder.append(pushConfig);
        stringBuilder.append(", seekingItems=");
        stringBuilder.append(list3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

