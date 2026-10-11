package com.transsion.mpush.core.net;

import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.config.PagerConfig;
import com.transsion.mpush.core.config.PermanentConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/transsion/mpush/core/net/SdkPermanentMsgResp;", "", "pager", "Lcom/transsion/mpush/core/config/PagerConfig;", "cfg", "Lcom/transsion/mpush/core/config/PermanentConfig;", "title", "", "items", "", "Lcom/transsion/mpush/api/PermanentPushMessage;", "<init>", "(Lcom/transsion/mpush/core/config/PagerConfig;Lcom/transsion/mpush/core/config/PermanentConfig;Ljava/lang/String;Ljava/util/List;)V", "getPager", "()Lcom/transsion/mpush/core/config/PagerConfig;", "getCfg", "()Lcom/transsion/mpush/core/config/PermanentConfig;", "getTitle", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "MBPush_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SdkPermanentMsgResp {
    private final PermanentConfig cfg;
    private final List<PermanentPushMessage> items;
    private final PagerConfig pager;
    private final String title;

    public SdkPermanentMsgResp(PagerConfig pagerConfig, PermanentConfig permanentConfig, String str, List<PermanentPushMessage> list) {
        this.pager = pagerConfig;
        this.cfg = permanentConfig;
        this.title = str;
        this.items = list;
    }

    public static /* synthetic */ SdkPermanentMsgResp copy$default(SdkPermanentMsgResp sdkPermanentMsgResp, PagerConfig pagerConfig, PermanentConfig permanentConfig, String str, List<PermanentPushMessage> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            pagerConfig = sdkPermanentMsgResp.pager;
        }
        if ((i11 & 2) != 0) {
            permanentConfig = sdkPermanentMsgResp.cfg;
        }
        if ((i11 & 4) != 0) {
            str = sdkPermanentMsgResp.title;
        }
        if ((i11 & 8) != 0) {
            list = sdkPermanentMsgResp.items;
        }
        return sdkPermanentMsgResp.copy(pagerConfig, permanentConfig, str, list);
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

    public final List<PermanentPushMessage> component4() {
        return this.items;
    }

    public final SdkPermanentMsgResp copy(PagerConfig pagerConfig, PermanentConfig permanentConfig, String str, List<PermanentPushMessage> list) {
        return new SdkPermanentMsgResp(pagerConfig, permanentConfig, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SdkPermanentMsgResp)) {
            return false;
        }
        SdkPermanentMsgResp sdkPermanentMsgResp = (SdkPermanentMsgResp) obj;
        if (Intrinsics.c(this.pager, sdkPermanentMsgResp.pager) && Intrinsics.c(this.cfg, sdkPermanentMsgResp.cfg) && Intrinsics.c(this.title, sdkPermanentMsgResp.title) && Intrinsics.c(this.items, sdkPermanentMsgResp.items)) {
            return true;
        }
        return false;
    }

    public final PermanentConfig getCfg() {
        return this.cfg;
    }

    public final List<PermanentPushMessage> getItems() {
        return this.items;
    }

    public final PagerConfig getPager() {
        return this.pager;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        PagerConfig pagerConfig = this.pager;
        int i14 = 0;
        if (pagerConfig == null) {
            i11 = 0;
        } else {
            i11 = pagerConfig.hashCode();
        }
        int i15 = i11 * 31;
        PermanentConfig permanentConfig = this.cfg;
        if (permanentConfig == null) {
            i12 = 0;
        } else {
            i12 = permanentConfig.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        String str = this.title;
        if (str == null) {
            i13 = 0;
        } else {
            i13 = str.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        List<PermanentPushMessage> list = this.items;
        if (list != null) {
            i14 = list.hashCode();
        }
        return i17 + i14;
    }

    public String toString() {
        PagerConfig pagerConfig = this.pager;
        PermanentConfig permanentConfig = this.cfg;
        String str = this.title;
        List<PermanentPushMessage> list = this.items;
        return "SdkPermanentMsgResp(pager=" + pagerConfig + ", cfg=" + permanentConfig + ", title=" + str + ", items=" + list + ")";
    }
}
