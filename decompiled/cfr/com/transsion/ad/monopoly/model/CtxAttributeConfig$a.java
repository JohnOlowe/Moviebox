/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.monopoly.model.CtxAttributeConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class CtxAttributeConfig$a
implements Parcelable.Creator {
    public final CtxAttributeConfig a(Parcel object) {
        Intrinsics.h(object, "parcel");
        object = ((Parcel)object).createStringArrayList();
        CtxAttributeConfig ctxAttributeConfig = new CtxAttributeConfig((List)object);
        return ctxAttributeConfig;
    }

    public final CtxAttributeConfig[] b(int n8) {
        return new CtxAttributeConfig[n8];
    }
}

