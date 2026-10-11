/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web;

import com.blankj.utilcode.util.o;
import com.transsion.lib_web.download_render.data.config.ConfigData;
import com.transsion.lib_web.download_render.utils.RenderSource;
import com.transsion.mb.config.manager.ConfigBean;
import gm.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sm.f;
import sm.f$a;

public final class LoadUrlData {
    private boolean htmlUseRemote;
    private String originUrl;
    private RenderSource source;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public LoadUrlData(String object, RenderSource object2) {
        Object object3;
        String string2;
        block20: {
            block19: {
                Intrinsics.h(object, "originUrl");
                string2 = "source";
                Intrinsics.h(object2, string2);
                this.originUrl = object;
                this.source = object2;
                try {
                    object = f.c;
                }
                catch (Throwable throwable) {
                    return;
                }
                object = ((f$a)object).a();
                object2 = "dr_config";
                string2 = null;
                int n8 = 2;
                object3 = null;
                object = f.d((f)object, (String)object2, false, n8, null);
                if (object == null) break block19;
                object = ((ConfigBean)object).getValue();
                if (object == null) break block19;
                boolean bl = StringsKt.q0(object);
                if (!bl) {
                    object3 = object;
                }
                if (object3 != null) break block20;
            }
            object3 = "{}";
        }
        object = ConfigData.class;
        object = o.d((String)object3, object);
        object = (ConfigData)object;
        boolean bl = ((ConfigData)object).getHtmlUseRemote();
        this.htmlUseRemote = bl;
        object2 = i.a;
        string2 = "DR_Config";
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "config:";
        stringBuilder.append(string3);
        stringBuilder.append((String)object3);
        object3 = ", htmlUseRemote:";
        stringBuilder.append((String)object3);
        stringBuilder.append(bl);
        object = stringBuilder.toString();
        ((i)object2).a(string2, (String)object);
    }

    public /* synthetic */ LoadUrlData(String string2, RenderSource renderSource, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            string2 = "";
        }
        this(string2, renderSource);
    }

    public static /* synthetic */ LoadUrlData copy$default(LoadUrlData loadUrlData, String string2, RenderSource renderSource, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = loadUrlData.originUrl;
        }
        if ((n8 &= 2) != 0) {
            renderSource = loadUrlData.source;
        }
        return loadUrlData.copy(string2, renderSource);
    }

    public final String component1() {
        return this.originUrl;
    }

    public final RenderSource component2() {
        return this.source;
    }

    public final LoadUrlData copy(String string2, RenderSource renderSource) {
        Intrinsics.h(string2, "originUrl");
        Intrinsics.h((Object)renderSource, "source");
        LoadUrlData loadUrlData = new LoadUrlData(string2, renderSource);
        return loadUrlData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LoadUrlData;
        if (!bl2) {
            return false;
        }
        object = (LoadUrlData)object;
        Object object2 = this.originUrl;
        String string2 = ((LoadUrlData)object).originUrl;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.source;
        object = ((LoadUrlData)object).source;
        if (object2 != object) {
            return false;
        }
        return bl;
    }

    public final String getOriginUrl() {
        return this.originUrl;
    }

    public final RenderSource getSource() {
        return this.source;
    }

    public int hashCode() {
        int n8 = this.originUrl.hashCode() * 31;
        int n9 = ((Object)((Object)this.source)).hashCode();
        return n8 + n9;
    }

    public final boolean htmlUseRemoteEnable() {
        return this.htmlUseRemote;
    }

    public final void setOriginUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.originUrl = string2;
    }

    public final void setSource(RenderSource renderSource) {
        Intrinsics.h((Object)renderSource, "<set-?>");
        this.source = renderSource;
    }

    public String toString() {
        String string2 = this.originUrl;
        RenderSource renderSource = this.source;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LoadUrlData(originUrl=");
        stringBuilder.append(string2);
        stringBuilder.append(", source=");
        stringBuilder.append((Object)renderSource);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

