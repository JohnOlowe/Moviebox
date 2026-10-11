/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.consume;

import androidx.collection.s;
import com.transsion.startup.pref.consume.AppStartDotStateEntity$a;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AppStartDotStateEntity
implements Serializable {
    public static final AppStartDotStateEntity$a Companion;
    public static final int DOT_STATE_END = 3;
    public static final int DOT_STATE_PROCESS = 2;
    public static final int DOT_STATE_START = 1;
    public static final int DOT_TYPE_CONSUME = 3;
    public static final int DOT_TYPE_NET = 2;
    public static final int DOT_TYPE_UI = 1;
    private final String alias;
    private String availMem;
    private String availableSize;
    private Integer coreSize;
    private final int state;
    private String threshold;
    private final long timestamp;
    private String totalMem;
    private String totalSize;
    private long totalTime;
    private final int type;

    static {
        AppStartDotStateEntity$a appStartDotStateEntity$a;
        Companion = appStartDotStateEntity$a = new AppStartDotStateEntity$a(null);
    }

    public AppStartDotStateEntity(int n8, String string2, int n9, long l8, long l9, String string3, String string4, String string5, String string6, String string7, Integer n10) {
        Intrinsics.h(string2, "alias");
        this.state = n8;
        this.alias = string2;
        this.type = n9;
        this.timestamp = l8;
        this.totalTime = l9;
        this.totalMem = string3;
        this.availMem = string4;
        this.threshold = string5;
        this.totalSize = string6;
        this.availableSize = string7;
        this.coreSize = n10;
    }

    public /* synthetic */ AppStartDotStateEntity(int n8, String string2, int n9, long l8, long l9, String string3, String string4, String string5, String string6, String string7, Integer n10, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        Integer n12;
        long l10;
        int n13 = n11;
        int n14 = n11 & 0x10;
        long l11 = n14 != 0 ? (l10 = 0L) : l9;
        n14 = n13 & 0x20;
        String string8 = "";
        String string9 = n14 != 0 ? string8 : string3;
        n14 = n13 & 0x40;
        String string10 = n14 != 0 ? string8 : string4;
        n14 = n13 & 0x80;
        String string11 = n14 != 0 ? string8 : string5;
        n14 = n13 & 0x100;
        String string12 = n14 != 0 ? string8 : string6;
        n14 = n13 & 0x200;
        String string13 = n14 != 0 ? string8 : string7;
        if ((n13 &= 0x400) != 0) {
            Integer n15;
            n13 = 0;
            n12 = n15 = Integer.valueOf(0);
        } else {
            n12 = n10;
        }
        this(n8, string2, n9, l8, l11, string9, string10, string11, string12, string13, n12);
    }

    public static /* synthetic */ AppStartDotStateEntity copy$default(AppStartDotStateEntity appStartDotStateEntity, int n8, String string2, int n9, long l8, long l9, String string3, String string4, String string5, String string6, String string7, Integer n10, int n11, Object object) {
        AppStartDotStateEntity appStartDotStateEntity2 = appStartDotStateEntity;
        int n12 = n11;
        int n13 = n11 & 1;
        n13 = n13 != 0 ? appStartDotStateEntity.state : n8;
        int n14 = n12 & 2;
        String string8 = n14 != 0 ? appStartDotStateEntity2.alias : string2;
        int n15 = n12 & 4;
        n15 = n15 != 0 ? appStartDotStateEntity2.type : n9;
        int n16 = n12 & 8;
        long l10 = n16 != 0 ? appStartDotStateEntity2.timestamp : l8;
        int n17 = n12 & 0x10;
        long l11 = n17 != 0 ? appStartDotStateEntity2.totalTime : l9;
        int n18 = n12 & 0x20;
        String string9 = n18 != 0 ? appStartDotStateEntity2.totalMem : string3;
        int n19 = n12 & 0x40;
        String string10 = n19 != 0 ? appStartDotStateEntity2.availMem : string4;
        int n20 = n12 & 0x80;
        String string11 = n20 != 0 ? appStartDotStateEntity2.threshold : string5;
        int n21 = n12 & 0x100;
        String string12 = n21 != 0 ? appStartDotStateEntity2.totalSize : string6;
        int n22 = n12 & 0x200;
        String string13 = n22 != 0 ? appStartDotStateEntity2.availableSize : string7;
        Integer n23 = (n12 &= 0x400) != 0 ? appStartDotStateEntity2.coreSize : n10;
        n8 = n13;
        string2 = string8;
        n9 = n15;
        l8 = l10;
        l9 = l11;
        string3 = string9;
        string4 = string10;
        string5 = string11;
        string6 = string12;
        string7 = string13;
        n10 = n23;
        return appStartDotStateEntity.copy(n13, string8, n15, l10, l11, string9, string10, string11, string12, string13, n23);
    }

    public final int component1() {
        return this.state;
    }

    public final String component10() {
        return this.availableSize;
    }

    public final Integer component11() {
        return this.coreSize;
    }

    public final String component2() {
        return this.alias;
    }

    public final int component3() {
        return this.type;
    }

    public final long component4() {
        return this.timestamp;
    }

    public final long component5() {
        return this.totalTime;
    }

    public final String component6() {
        return this.totalMem;
    }

    public final String component7() {
        return this.availMem;
    }

    public final String component8() {
        return this.threshold;
    }

    public final String component9() {
        return this.totalSize;
    }

    public final AppStartDotStateEntity copy(int n8, String string2, int n9, long l8, long l9, String string3, String string4, String string5, String string6, String string7, Integer n10) {
        Intrinsics.h(string2, "alias");
        AppStartDotStateEntity appStartDotStateEntity = new AppStartDotStateEntity(n8, string2, n9, l8, l9, string3, string4, string5, string6, string7, n10);
        return appStartDotStateEntity;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof AppStartDotStateEntity;
        if (n8 == 0) {
            return false;
        }
        object = (AppStartDotStateEntity)object;
        n8 = this.state;
        int n9 = ((AppStartDotStateEntity)object).state;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.alias;
        String string2 = ((AppStartDotStateEntity)object).alias;
        n8 = Intrinsics.c(object2, string2) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.type;
        n9 = ((AppStartDotStateEntity)object).type;
        if (n8 != n9) {
            return false;
        }
        long l8 = this.timestamp;
        long l9 = ((AppStartDotStateEntity)object).timestamp;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        l8 = this.totalTime;
        l9 = ((AppStartDotStateEntity)object).totalTime;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        object2 = this.totalMem;
        string2 = ((AppStartDotStateEntity)object).totalMem;
        n8 = Intrinsics.c(object2, string2) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.availMem;
        string2 = ((AppStartDotStateEntity)object).availMem;
        n8 = Intrinsics.c(object2, string2) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.threshold;
        string2 = ((AppStartDotStateEntity)object).threshold;
        n8 = Intrinsics.c(object2, string2) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.totalSize;
        string2 = ((AppStartDotStateEntity)object).totalSize;
        n8 = Intrinsics.c(object2, string2) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.availableSize;
        string2 = ((AppStartDotStateEntity)object).availableSize;
        n8 = Intrinsics.c(object2, string2) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.coreSize;
        object = ((AppStartDotStateEntity)object).coreSize;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getAlias() {
        return this.alias;
    }

    public final String getAvailMem() {
        return this.availMem;
    }

    public final String getAvailableSize() {
        return this.availableSize;
    }

    public final Integer getCoreSize() {
        return this.coreSize;
    }

    public final int getState() {
        return this.state;
    }

    public final String getThreshold() {
        return this.threshold;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getTotalMem() {
        return this.totalMem;
    }

    public final String getTotalSize() {
        return this.totalSize;
    }

    public final long getTotalTime() {
        return this.totalTime;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int n8 = this.state * 31;
        int n9 = this.alias.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.type;
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.timestamp);
        n8 = (n8 + n9) * 31;
        long l8 = this.totalTime;
        n9 = s.a(l8);
        n8 = (n8 + n9) * 31;
        Object object = this.totalMem;
        int n10 = 0;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.availMem;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.threshold;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.totalSize;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.availableSize;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.coreSize;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n8 + n10;
    }

    public final void setAvailMem(String string2) {
        this.availMem = string2;
    }

    public final void setAvailableSize(String string2) {
        this.availableSize = string2;
    }

    public final void setCoreSize(Integer n8) {
        this.coreSize = n8;
    }

    public final void setThreshold(String string2) {
        this.threshold = string2;
    }

    public final void setTotalMem(String string2) {
        this.totalMem = string2;
    }

    public final void setTotalSize(String string2) {
        this.totalSize = string2;
    }

    public final void setTotalTime(long l8) {
        this.totalTime = l8;
    }

    public String toString() {
        int n8 = this.state;
        String string2 = this.alias;
        int n9 = this.type;
        long l8 = this.timestamp;
        long l9 = this.totalTime;
        String string3 = this.totalMem;
        String string4 = this.availMem;
        String string5 = this.threshold;
        String string6 = this.totalSize;
        String string7 = this.availableSize;
        Integer n10 = this.coreSize;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppStartDotStateEntity(state=");
        stringBuilder.append(n8);
        stringBuilder.append(", alias=");
        stringBuilder.append(string2);
        stringBuilder.append(", type=");
        stringBuilder.append(n9);
        stringBuilder.append(", timestamp=");
        stringBuilder.append(l8);
        stringBuilder.append(", totalTime=");
        stringBuilder.append(l9);
        stringBuilder.append(", totalMem=");
        stringBuilder.append(string3);
        stringBuilder.append(", availMem=");
        stringBuilder.append(string4);
        stringBuilder.append(", threshold=");
        stringBuilder.append(string5);
        stringBuilder.append(", totalSize=");
        stringBuilder.append(string6);
        stringBuilder.append(", availableSize=");
        stringBuilder.append(string7);
        stringBuilder.append(", coreSize=");
        stringBuilder.append(n10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

