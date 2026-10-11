package com.transsion.lib_web;

import androidx.annotation.Keep;
import com.cloud.tmc.integration.event.EventConstants;
import com.transsion.lib_web.download_render.utils.RenderSource;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0012\u001a\u00020\u0011J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/transsion/lib_web/LoadUrlData;", "", "originUrl", "", "source", "Lcom/transsion/lib_web/download_render/utils/RenderSource;", "<init>", "(Ljava/lang/String;Lcom/transsion/lib_web/download_render/utils/RenderSource;)V", "getOriginUrl", "()Ljava/lang/String;", "setOriginUrl", "(Ljava/lang/String;)V", "getSource", "()Lcom/transsion/lib_web/download_render/utils/RenderSource;", "setSource", "(Lcom/transsion/lib_web/download_render/utils/RenderSource;)V", "htmlUseRemote", "", "htmlUseRemoteEnable", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "lib_web_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
@Keep
/* compiled from: source */
public final class LoadUrlData {
    private boolean htmlUseRemote;
    private String originUrl;
    private RenderSource source;

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002f, code lost:
        if (r2 == null) goto L_0x0031;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public LoadUrlData(java.lang.String r5, com.transsion.lib_web.download_render.utils.RenderSource r6) {
        /*
            r4 = this;
            java.lang.String r0 = "originUrl"
            kotlin.jvm.internal.Intrinsics.h(r5, r0)
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.h(r6, r0)
            r4.<init>()
            r4.originUrl = r5
            r4.source = r6
            sm.f$a r5 = sm.f.f2508c     // Catch:{ all -> 0x0061 }
            sm.f r5 = r5.a()     // Catch:{ all -> 0x0061 }
            java.lang.String r6 = "dr_config"
            r0 = 0
            r1 = 2
            r2 = 0
            com.transsion.mb.config.manager.ConfigBean r5 = sm.f.d(r5, r6, r0, r1, r2)     // Catch:{ all -> 0x0061 }
            if (r5 == 0) goto L_0x0031
            java.lang.String r5 = r5.getValue()     // Catch:{ all -> 0x0061 }
            if (r5 == 0) goto L_0x0031
            boolean r6 = kotlin.text.StringsKt.q0(r5)     // Catch:{ all -> 0x0061 }
            if (r6 != 0) goto L_0x002f
            r2 = r5
        L_0x002f:
            if (r2 != 0) goto L_0x0033
        L_0x0031:
            java.lang.String r2 = "{}"
        L_0x0033:
            java.lang.Class<com.transsion.lib_web.download_render.data.config.ConfigData> r5 = com.transsion.lib_web.download_render.data.config.ConfigData.class
            java.lang.Object r5 = com.blankj.utilcode.util.o.d(r2, r5)     // Catch:{ all -> 0x0061 }
            com.transsion.lib_web.download_render.data.config.ConfigData r5 = (com.transsion.lib_web.download_render.data.config.ConfigData) r5     // Catch:{ all -> 0x0061 }
            boolean r5 = r5.getHtmlUseRemote()     // Catch:{ all -> 0x0061 }
            r4.htmlUseRemote = r5     // Catch:{ all -> 0x0061 }
            gm.i r6 = gm.i.f61582a     // Catch:{ all -> 0x0061 }
            java.lang.String r0 = "DR_Config"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0061 }
            r1.<init>()     // Catch:{ all -> 0x0061 }
            java.lang.String r3 = "config:"
            r1.append(r3)     // Catch:{ all -> 0x0061 }
            r1.append(r2)     // Catch:{ all -> 0x0061 }
            java.lang.String r2 = ", htmlUseRemote:"
            r1.append(r2)     // Catch:{ all -> 0x0061 }
            r1.append(r5)     // Catch:{ all -> 0x0061 }
            java.lang.String r5 = r1.toString()     // Catch:{ all -> 0x0061 }
            r6.a(r0, r5)     // Catch:{ all -> 0x0061 }
        L_0x0061:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.lib_web.LoadUrlData.<init>(java.lang.String, com.transsion.lib_web.download_render.utils.RenderSource):void");
    }

    public static /* synthetic */ LoadUrlData copy$default(LoadUrlData loadUrlData, String str, RenderSource renderSource, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = loadUrlData.originUrl;
        }
        if ((i11 & 2) != 0) {
            renderSource = loadUrlData.source;
        }
        return loadUrlData.copy(str, renderSource);
    }

    public final String component1() {
        return this.originUrl;
    }

    public final RenderSource component2() {
        return this.source;
    }

    public final LoadUrlData copy(String str, RenderSource renderSource) {
        Intrinsics.h(str, "originUrl");
        Intrinsics.h(renderSource, EventConstants.KEY_SOURCE);
        return new LoadUrlData(str, renderSource);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoadUrlData)) {
            return false;
        }
        LoadUrlData loadUrlData = (LoadUrlData) obj;
        if (Intrinsics.c(this.originUrl, loadUrlData.originUrl) && this.source == loadUrlData.source) {
            return true;
        }
        return false;
    }

    public final String getOriginUrl() {
        return this.originUrl;
    }

    public final RenderSource getSource() {
        return this.source;
    }

    public int hashCode() {
        return (this.originUrl.hashCode() * 31) + this.source.hashCode();
    }

    public final boolean htmlUseRemoteEnable() {
        return this.htmlUseRemote;
    }

    public final void setOriginUrl(String str) {
        Intrinsics.h(str, "<set-?>");
        this.originUrl = str;
    }

    public final void setSource(RenderSource renderSource) {
        Intrinsics.h(renderSource, "<set-?>");
        this.source = renderSource;
    }

    public String toString() {
        String str = this.originUrl;
        RenderSource renderSource = this.source;
        return "LoadUrlData(originUrl=" + str + ", source=" + renderSource + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LoadUrlData(String str, RenderSource renderSource, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, renderSource);
    }
}
