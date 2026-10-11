/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadResource;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoDownload
extends UGCVideo {
    private final List resources;

    public UGCVideoDownload() {
        this(null, 1, null);
    }

    public UGCVideoDownload(List list2) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, null, null, null, null, -1 >>> 3, null);
        this.resources = list2;
    }

    public /* synthetic */ UGCVideoDownload(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            list2 = null;
        }
        this(list2);
    }

    public static /* synthetic */ UGCVideoDownload copy$default(UGCVideoDownload uGCVideoDownload, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = uGCVideoDownload.resources;
        }
        return uGCVideoDownload.copy(list2);
    }

    public final List component1() {
        return this.resources;
    }

    public final UGCVideoDownload copy(List list2) {
        UGCVideoDownload uGCVideoDownload = new UGCVideoDownload(list2);
        return uGCVideoDownload;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoDownload;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoDownload)object;
        List list2 = this.resources;
        object = ((UGCVideoDownload)object).resources;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final UGCVideoDownloadResource getResource() {
        Object object = this.resources;
        object = object != null ? (UGCVideoDownloadResource)CollectionsKt.k0((List)object) : null;
        return object;
    }

    public final List getResources() {
        return this.resources;
    }

    public int hashCode() {
        int n8;
        List list2 = this.resources;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n8;
    }

    public String toString() {
        List list2 = this.resources;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoDownload(resources=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

