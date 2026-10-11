/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.constant;

import com.transsion.search_pugc.constant.ResultCollectItemWrapper$Type;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ResultCollectItemWrapper {
    private final UGCVideo a;
    private final ResultCollectItemWrapper$Type b;

    public ResultCollectItemWrapper() {
        this(null, null, 3, null);
    }

    public ResultCollectItemWrapper(UGCVideo uGCVideo, ResultCollectItemWrapper$Type resultCollectItemWrapper$Type) {
        Intrinsics.h((Object)resultCollectItemWrapper$Type, "type");
        this.a = uGCVideo;
        this.b = resultCollectItemWrapper$Type;
    }

    public /* synthetic */ ResultCollectItemWrapper(UGCVideo uGCVideo, ResultCollectItemWrapper$Type resultCollectItemWrapper$Type, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            uGCVideo = null;
        }
        if ((n8 &= 2) != 0) {
            resultCollectItemWrapper$Type = ResultCollectItemWrapper$Type.DATA;
        }
        this(uGCVideo, resultCollectItemWrapper$Type);
    }

    public final UGCVideo a() {
        return this.a;
    }

    public final ResultCollectItemWrapper$Type b() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ResultCollectItemWrapper;
        if (!bl2) {
            return false;
        }
        object = (ResultCollectItemWrapper)object;
        Object object2 = this.a;
        UGCVideo uGCVideo = ((ResultCollectItemWrapper)object).a;
        bl2 = Intrinsics.c(object2, uGCVideo);
        if (!bl2) {
            return false;
        }
        object2 = this.b;
        object = ((ResultCollectItemWrapper)object).b;
        if (object2 != object) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8;
        UGCVideo uGCVideo = this.a;
        if (uGCVideo == null) {
            n8 = 0;
            uGCVideo = null;
        } else {
            n8 = uGCVideo.hashCode();
        }
        int n9 = ((Object)((Object)this.b)).hashCode();
        return (n8 *= 31) + n9;
    }

    public String toString() {
        UGCVideo uGCVideo = this.a;
        ResultCollectItemWrapper$Type resultCollectItemWrapper$Type = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ResultCollectItemWrapper(data=");
        stringBuilder.append(uGCVideo);
        stringBuilder.append(", type=");
        stringBuilder.append((Object)resultCollectItemWrapper$Type);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

