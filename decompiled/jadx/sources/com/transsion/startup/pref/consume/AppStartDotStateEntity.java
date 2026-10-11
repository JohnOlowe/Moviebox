package com.transsion.startup.pref.consume;

import androidx.annotation.Keep;
import androidx.collection.s;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\b\u0018\u0000 C2\u00020\u0001:\u0001DBy\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0015J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0015J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0001\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010\u0015J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0013J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b.\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u0018R\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010/\u001a\u0004\b1\u0010\u0018\"\u0004\b2\u00103R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010,\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u00106R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010,\u001a\u0004\b7\u0010\u0015\"\u0004\b8\u00106R$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010,\u001a\u0004\b9\u0010\u0015\"\u0004\b:\u00106R$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010,\u001a\u0004\b;\u0010\u0015\"\u0004\b<\u00106R$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010,\u001a\u0004\b=\u0010\u0015\"\u0004\b>\u00106R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010?\u001a\u0004\b@\u0010 \"\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/transsion/startup/pref/consume/AppStartDotStateEntity;", "Ljava/io/Serializable;", "", "state", "", "alias", "type", "", "timestamp", "totalTime", "totalMem", "availMem", "threshold", "totalSize", "availableSize", "coreSize", "<init>", "(ILjava/lang/String;IJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "()J", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "()Ljava/lang/Integer;", "copy", "(ILjava/lang/String;IJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/transsion/startup/pref/consume/AppStartDotStateEntity;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getState", "Ljava/lang/String;", "getAlias", "getType", "J", "getTimestamp", "getTotalTime", "setTotalTime", "(J)V", "getTotalMem", "setTotalMem", "(Ljava/lang/String;)V", "getAvailMem", "setAvailMem", "getThreshold", "setThreshold", "getTotalSize", "setTotalSize", "getAvailableSize", "setAvailableSize", "Ljava/lang/Integer;", "getCoreSize", "setCoreSize", "(Ljava/lang/Integer;)V", "Companion", "a", "Startup_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class AppStartDotStateEntity implements Serializable {
    public static final a Companion = new a((DefaultConstructorMarker) null);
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

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public AppStartDotStateEntity(int i11, String str, int i12, long j11, long j12, String str2, String str3, String str4, String str5, String str6, Integer num) {
        Intrinsics.h(str, "alias");
        this.state = i11;
        this.alias = str;
        this.type = i12;
        this.timestamp = j11;
        this.totalTime = j12;
        this.totalMem = str2;
        this.availMem = str3;
        this.threshold = str4;
        this.totalSize = str5;
        this.availableSize = str6;
        this.coreSize = num;
    }

    public static /* synthetic */ AppStartDotStateEntity copy$default(AppStartDotStateEntity appStartDotStateEntity, int i11, String str, int i12, long j11, long j12, String str2, String str3, String str4, String str5, String str6, Integer num, int i13, Object obj) {
        int i14;
        String str7;
        int i15;
        long j13;
        long j14;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        Integer num2;
        AppStartDotStateEntity appStartDotStateEntity2 = appStartDotStateEntity;
        int i16 = i13;
        if ((i16 & 1) != 0) {
            i14 = appStartDotStateEntity2.state;
        } else {
            i14 = i11;
        }
        if ((i16 & 2) != 0) {
            str7 = appStartDotStateEntity2.alias;
        } else {
            str7 = str;
        }
        if ((i16 & 4) != 0) {
            i15 = appStartDotStateEntity2.type;
        } else {
            i15 = i12;
        }
        if ((i16 & 8) != 0) {
            j13 = appStartDotStateEntity2.timestamp;
        } else {
            j13 = j11;
        }
        if ((i16 & 16) != 0) {
            j14 = appStartDotStateEntity2.totalTime;
        } else {
            j14 = j12;
        }
        if ((i16 & 32) != 0) {
            str8 = appStartDotStateEntity2.totalMem;
        } else {
            str8 = str2;
        }
        if ((i16 & 64) != 0) {
            str9 = appStartDotStateEntity2.availMem;
        } else {
            str9 = str3;
        }
        if ((i16 & 128) != 0) {
            str10 = appStartDotStateEntity2.threshold;
        } else {
            str10 = str4;
        }
        if ((i16 & 256) != 0) {
            str11 = appStartDotStateEntity2.totalSize;
        } else {
            str11 = str5;
        }
        if ((i16 & 512) != 0) {
            str12 = appStartDotStateEntity2.availableSize;
        } else {
            str12 = str6;
        }
        if ((i16 & 1024) != 0) {
            num2 = appStartDotStateEntity2.coreSize;
        } else {
            num2 = num;
        }
        return appStartDotStateEntity.copy(i14, str7, i15, j13, j14, str8, str9, str10, str11, str12, num2);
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

    public final AppStartDotStateEntity copy(int i11, String str, int i12, long j11, long j12, String str2, String str3, String str4, String str5, String str6, Integer num) {
        String str7 = str;
        Intrinsics.h(str7, "alias");
        return new AppStartDotStateEntity(i11, str7, i12, j11, j12, str2, str3, str4, str5, str6, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppStartDotStateEntity)) {
            return false;
        }
        AppStartDotStateEntity appStartDotStateEntity = (AppStartDotStateEntity) obj;
        if (this.state == appStartDotStateEntity.state && Intrinsics.c(this.alias, appStartDotStateEntity.alias) && this.type == appStartDotStateEntity.type && this.timestamp == appStartDotStateEntity.timestamp && this.totalTime == appStartDotStateEntity.totalTime && Intrinsics.c(this.totalMem, appStartDotStateEntity.totalMem) && Intrinsics.c(this.availMem, appStartDotStateEntity.availMem) && Intrinsics.c(this.threshold, appStartDotStateEntity.threshold) && Intrinsics.c(this.totalSize, appStartDotStateEntity.totalSize) && Intrinsics.c(this.availableSize, appStartDotStateEntity.availableSize) && Intrinsics.c(this.coreSize, appStartDotStateEntity.coreSize)) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int hashCode = ((((((((this.state * 31) + this.alias.hashCode()) * 31) + this.type) * 31) + s.a(this.timestamp)) * 31) + s.a(this.totalTime)) * 31;
        String str = this.totalMem;
        int i16 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i17 = (hashCode + i11) * 31;
        String str2 = this.availMem;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i18 = (i17 + i12) * 31;
        String str3 = this.threshold;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i19 = (i18 + i13) * 31;
        String str4 = this.totalSize;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i20 = (i19 + i14) * 31;
        String str5 = this.availableSize;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i21 = (i20 + i15) * 31;
        Integer num = this.coreSize;
        if (num != null) {
            i16 = num.hashCode();
        }
        return i21 + i16;
    }

    public final void setAvailMem(String str) {
        this.availMem = str;
    }

    public final void setAvailableSize(String str) {
        this.availableSize = str;
    }

    public final void setCoreSize(Integer num) {
        this.coreSize = num;
    }

    public final void setThreshold(String str) {
        this.threshold = str;
    }

    public final void setTotalMem(String str) {
        this.totalMem = str;
    }

    public final void setTotalSize(String str) {
        this.totalSize = str;
    }

    public final void setTotalTime(long j11) {
        this.totalTime = j11;
    }

    public String toString() {
        int i11 = this.state;
        String str = this.alias;
        int i12 = this.type;
        long j11 = this.timestamp;
        long j12 = this.totalTime;
        String str2 = this.totalMem;
        String str3 = this.availMem;
        String str4 = this.threshold;
        String str5 = this.totalSize;
        String str6 = this.availableSize;
        Integer num = this.coreSize;
        return "AppStartDotStateEntity(state=" + i11 + ", alias=" + str + ", type=" + i12 + ", timestamp=" + j11 + ", totalTime=" + j12 + ", totalMem=" + str2 + ", availMem=" + str3 + ", threshold=" + str4 + ", totalSize=" + str5 + ", availableSize=" + str6 + ", coreSize=" + num + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AppStartDotStateEntity(int r18, java.lang.String r19, int r20, long r21, long r23, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.Integer r30, int r31, kotlin.jvm.internal.DefaultConstructorMarker r32) {
        /*
            r17 = this;
            r0 = r31
            r1 = r0 & 16
            if (r1 == 0) goto L_0x000a
            r1 = 0
            r9 = r1
            goto L_0x000c
        L_0x000a:
            r9 = r23
        L_0x000c:
            r1 = r0 & 32
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x0014
            r11 = r2
            goto L_0x0016
        L_0x0014:
            r11 = r25
        L_0x0016:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x001c
            r12 = r2
            goto L_0x001e
        L_0x001c:
            r12 = r26
        L_0x001e:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x0024
            r13 = r2
            goto L_0x0026
        L_0x0024:
            r13 = r27
        L_0x0026:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x002c
            r14 = r2
            goto L_0x002e
        L_0x002c:
            r14 = r28
        L_0x002e:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L_0x0034
            r15 = r2
            goto L_0x0036
        L_0x0034:
            r15 = r29
        L_0x0036:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x0042
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r16 = r0
            goto L_0x0044
        L_0x0042:
            r16 = r30
        L_0x0044:
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r3.<init>(r4, r5, r6, r7, r9, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.startup.pref.consume.AppStartDotStateEntity.<init>(int, java.lang.String, int, long, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
