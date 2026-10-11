/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.consume;

import androidx.collection.s;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ConsumeBean
implements Serializable {
    private int appVersion;
    private String consumeJson;
    private int dataType;
    private int id;
    private long updateTimeStamp;

    public ConsumeBean(int n8, long l8, int n9, int n10, String string2) {
        this.id = n8;
        this.updateTimeStamp = l8;
        this.dataType = n9;
        this.appVersion = n10;
        this.consumeJson = string2;
    }

    public /* synthetic */ ConsumeBean(int n8, long l8, int n9, int n10, String string2, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        int n12 = n11 & 1;
        if (n12 != 0) {
            n8 = 0;
        }
        int n13 = n8;
        n8 = n11 & 0x10;
        if (n8 != 0) {
            string2 = "";
        }
        this(n13, l8, n9, n10, string2);
    }

    public static /* synthetic */ ConsumeBean copy$default(ConsumeBean consumeBean, int n8, long l8, int n9, int n10, String string2, int n11, Object object) {
        int n12 = n11 & 1;
        if (n12 != 0) {
            n8 = consumeBean.id;
        }
        if ((n12 = n11 & 2) != 0) {
            l8 = consumeBean.updateTimeStamp;
        }
        long l9 = l8;
        int n13 = n11 & 4;
        if (n13 != 0) {
            n9 = consumeBean.dataType;
        }
        n12 = n9;
        n13 = n11 & 8;
        if (n13 != 0) {
            n10 = consumeBean.appVersion;
        }
        int n14 = n10;
        n13 = n11 & 0x10;
        if (n13 != 0) {
            string2 = consumeBean.consumeJson;
        }
        n11 = n14;
        return consumeBean.copy(n8, l9, n12, n14, string2);
    }

    public final int component1() {
        return this.id;
    }

    public final long component2() {
        return this.updateTimeStamp;
    }

    public final int component3() {
        return this.dataType;
    }

    public final int component4() {
        return this.appVersion;
    }

    public final String component5() {
        return this.consumeJson;
    }

    public final ConsumeBean copy(int n8, long l8, int n9, int n10, String string2) {
        ConsumeBean consumeBean = new ConsumeBean(n8, l8, n9, n10, string2);
        return consumeBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ConsumeBean;
        if (n8 == 0) {
            return false;
        }
        object = (ConsumeBean)object;
        n8 = this.id;
        int n9 = ((ConsumeBean)object).id;
        if (n8 != n9) {
            return false;
        }
        long l8 = this.updateTimeStamp;
        long l9 = ((ConsumeBean)object).updateTimeStamp;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        n8 = this.dataType;
        n9 = ((ConsumeBean)object).dataType;
        if (n8 != n9) {
            return false;
        }
        n8 = this.appVersion;
        n9 = ((ConsumeBean)object).appVersion;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.consumeJson;
        object = ((ConsumeBean)object).consumeJson;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getAppVersion() {
        return this.appVersion;
    }

    public final String getConsumeJson() {
        return this.consumeJson;
    }

    public final int getDataType() {
        return this.dataType;
    }

    public final int getId() {
        return this.id;
    }

    public final long getUpdateTimeStamp() {
        return this.updateTimeStamp;
    }

    public int hashCode() {
        int n8 = this.id * 31;
        long l8 = this.updateTimeStamp;
        int n9 = s.a(l8);
        n8 = (n8 + n9) * 31;
        n9 = this.dataType;
        n8 = (n8 + n9) * 31;
        n9 = this.appVersion;
        n8 = (n8 + n9) * 31;
        String string2 = this.consumeJson;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        return n8 + n9;
    }

    public final void setAppVersion(int n8) {
        this.appVersion = n8;
    }

    public final void setConsumeJson(String string2) {
        this.consumeJson = string2;
    }

    public final void setDataType(int n8) {
        this.dataType = n8;
    }

    public final void setId(int n8) {
        this.id = n8;
    }

    public final void setUpdateTimeStamp(long l8) {
        this.updateTimeStamp = l8;
    }

    public String toString() {
        int n8 = this.id;
        long l8 = this.updateTimeStamp;
        int n9 = this.dataType;
        int n10 = this.appVersion;
        String string2 = this.consumeJson;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConsumeBean(id=");
        stringBuilder.append(n8);
        stringBuilder.append(", updateTimeStamp=");
        stringBuilder.append(l8);
        stringBuilder.append(", dataType=");
        stringBuilder.append(n9);
        stringBuilder.append(", appVersion=");
        stringBuilder.append(n10);
        stringBuilder.append(", consumeJson=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

