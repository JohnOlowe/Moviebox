/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.api.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class MediaAudioEntity
implements Serializable {
    private long bitrate;
    private long duration;
    private long size;
    private String url = "";

    public final long getBitrate() {
        return this.bitrate;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final long getSize() {
        return this.size;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setBitrate(long l8) {
        this.bitrate = l8;
    }

    public final void setDuration(long l8) {
        this.duration = l8;
    }

    public final void setSize(long l8) {
        this.size = l8;
    }

    public final void setUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.url = string2;
    }
}

