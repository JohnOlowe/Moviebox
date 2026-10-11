package com.transsion.lib_web.download_render.data.config;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/transsion/lib_web/download_render/data/config/ConfigData;", "", "maxCacheSize", "", "maxUsedTime", "maxUpgradeTime", "htmlUseRemote", "", "requestMinInterval", "<init>", "(JJJZJ)V", "getMaxCacheSize", "()J", "getMaxUsedTime", "getMaxUpgradeTime", "getHtmlUseRemote", "()Z", "getRequestMinInterval", "lib_web_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ConfigData {
    private final boolean htmlUseRemote;
    private final long maxCacheSize;
    private final long maxUpgradeTime;
    private final long maxUsedTime;
    private final long requestMinInterval;

    public ConfigData() {
        this(0, 0, 0, false, 0, 31, (DefaultConstructorMarker) null);
    }

    public final boolean getHtmlUseRemote() {
        return this.htmlUseRemote;
    }

    public final long getMaxCacheSize() {
        return this.maxCacheSize;
    }

    public final long getMaxUpgradeTime() {
        return this.maxUpgradeTime;
    }

    public final long getMaxUsedTime() {
        return this.maxUsedTime;
    }

    public final long getRequestMinInterval() {
        return this.requestMinInterval;
    }

    public ConfigData(long j11, long j12, long j13, boolean z10, long j14) {
        this.maxCacheSize = j11;
        this.maxUsedTime = j12;
        this.maxUpgradeTime = j13;
        this.htmlUseRemote = z10;
        this.requestMinInterval = j14;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ConfigData(long r10, long r12, long r14, boolean r16, long r17, int r19, kotlin.jvm.internal.DefaultConstructorMarker r20) {
        /*
            r9 = this;
            r0 = r19 & 1
            if (r0 == 0) goto L_0x0008
            r0 = 104857600(0x6400000, double:5.1806538E-316)
            goto L_0x0009
        L_0x0008:
            r0 = r10
        L_0x0009:
            r2 = r19 & 2
            r3 = 2592000000(0x9a7ec800, double:1.280618154E-314)
            if (r2 == 0) goto L_0x0014
            r5 = r3
            goto L_0x0015
        L_0x0014:
            r5 = r12
        L_0x0015:
            r2 = r19 & 4
            if (r2 == 0) goto L_0x001a
            goto L_0x001b
        L_0x001a:
            r3 = r14
        L_0x001b:
            r2 = r19 & 8
            if (r2 == 0) goto L_0x0021
            r2 = 0
            goto L_0x0023
        L_0x0021:
            r2 = r16
        L_0x0023:
            r7 = r19 & 16
            if (r7 == 0) goto L_0x002b
            r7 = 3600000(0x36ee80, double:1.7786363E-317)
            goto L_0x002d
        L_0x002b:
            r7 = r17
        L_0x002d:
            r10 = r9
            r11 = r0
            r13 = r5
            r15 = r3
            r17 = r2
            r18 = r7
            r10.<init>(r11, r13, r15, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.lib_web.download_render.data.config.ConfigData.<init>(long, long, long, boolean, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
