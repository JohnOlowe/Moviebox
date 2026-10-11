/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoDownloadResolutions {
    private final List resolutions;

    public UGCVideoDownloadResolutions() {
        this(null, 1, null);
    }

    public UGCVideoDownloadResolutions(List list2) {
        this.resolutions = list2;
    }

    public /* synthetic */ UGCVideoDownloadResolutions(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            list2 = null;
        }
        this(list2);
    }

    public static /* synthetic */ UGCVideoDownloadResolutions copy$default(UGCVideoDownloadResolutions uGCVideoDownloadResolutions, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = uGCVideoDownloadResolutions.resolutions;
        }
        return uGCVideoDownloadResolutions.copy(list2);
    }

    public final List component1() {
        return this.resolutions;
    }

    public final UGCVideoDownloadResolutions copy(List list2) {
        UGCVideoDownloadResolutions uGCVideoDownloadResolutions = new UGCVideoDownloadResolutions(list2);
        return uGCVideoDownloadResolutions;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoDownloadResolutions;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoDownloadResolutions)object;
        List list2 = this.resolutions;
        object = ((UGCVideoDownloadResolutions)object).resolutions;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getResolutions() {
        return this.resolutions;
    }

    public int hashCode() {
        int n8;
        List list2 = this.resolutions;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n8;
    }

    public String toString() {
        List list2 = this.resolutions;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoDownloadResolutions(resolutions=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

