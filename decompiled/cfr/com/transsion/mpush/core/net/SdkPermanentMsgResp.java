/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.net;

import com.transsion.mpush.core.config.PagerConfig;
import com.transsion.mpush.core.config.PermanentConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class SdkPermanentMsgResp {
    private final PermanentConfig cfg;
    private final List items;
    private final PagerConfig pager;
    private final String title;

    public SdkPermanentMsgResp(PagerConfig pagerConfig, PermanentConfig permanentConfig, String string2, List list2) {
        this.pager = pagerConfig;
        this.cfg = permanentConfig;
        this.title = string2;
        this.items = list2;
    }

    public static /* synthetic */ SdkPermanentMsgResp copy$default(SdkPermanentMsgResp sdkPermanentMsgResp, PagerConfig pagerConfig, PermanentConfig permanentConfig, String string2, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            pagerConfig = sdkPermanentMsgResp.pager;
        }
        if ((n9 = n8 & 2) != 0) {
            permanentConfig = sdkPermanentMsgResp.cfg;
        }
        if ((n9 = n8 & 4) != 0) {
            string2 = sdkPermanentMsgResp.title;
        }
        if ((n8 &= 8) != 0) {
            list2 = sdkPermanentMsgResp.items;
        }
        return sdkPermanentMsgResp.copy(pagerConfig, permanentConfig, string2, list2);
    }

    public final PagerConfig component1() {
        return this.pager;
    }

    public final PermanentConfig component2() {
        return this.cfg;
    }

    public final String component3() {
        return this.title;
    }

    public final List component4() {
        return this.items;
    }

    public final SdkPermanentMsgResp copy(PagerConfig pagerConfig, PermanentConfig permanentConfig, String string2, List list2) {
        SdkPermanentMsgResp sdkPermanentMsgResp = new SdkPermanentMsgResp(pagerConfig, permanentConfig, string2, list2);
        return sdkPermanentMsgResp;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SdkPermanentMsgResp;
        if (!bl2) {
            return false;
        }
        object = (SdkPermanentMsgResp)object;
        Object object2 = this.pager;
        Object object3 = ((SdkPermanentMsgResp)object).pager;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.cfg;
        object3 = ((SdkPermanentMsgResp)object).cfg;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((SdkPermanentMsgResp)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.items;
        object = ((SdkPermanentMsgResp)object).items;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final PermanentConfig getCfg() {
        return this.cfg;
    }

    public final List getItems() {
        return this.items;
    }

    public final PagerConfig getPager() {
        return this.pager;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        PagerConfig pagerConfig = this.pager;
        int n10 = 0;
        if (pagerConfig == null) {
            n9 = 0;
            pagerConfig = null;
        } else {
            n9 = pagerConfig.hashCode();
        }
        n9 *= 31;
        Object object = this.cfg;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((PermanentConfig)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.items;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        PagerConfig pagerConfig = this.pager;
        PermanentConfig permanentConfig = this.cfg;
        String string2 = this.title;
        List list2 = this.items;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SdkPermanentMsgResp(pager=");
        stringBuilder.append(pagerConfig);
        stringBuilder.append(", cfg=");
        stringBuilder.append(permanentConfig);
        stringBuilder.append(", title=");
        stringBuilder.append(string2);
        stringBuilder.append(", items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

