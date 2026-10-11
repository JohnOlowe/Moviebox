/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.plan;

import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.MbAdImage;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

public final class b {
    public static final b a;

    static {
        b b9;
        a = b9 = new b();
    }

    private b() {
    }

    public final MbAdImage a(AdPlans adPlans2) {
        Intrinsics.h(adPlans2, "plan");
        return adPlans2.getExtImage();
    }

    public final MbAdImage b(AdPlans parcelable) {
        String string2 = "plan";
        Intrinsics.h(parcelable, string2);
        parcelable = this.c((AdPlans)parcelable);
        parcelable = parcelable != null ? ((AdMaterialList)parcelable).getImage() : null;
        return parcelable;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final AdMaterialList c(AdPlans object) {
        Object object2 = "plan";
        Intrinsics.h(object, (String)object2);
        object = ((AdPlans)object).getAdMaterialList();
        if (object == null) return null;
        object2 = object;
        object2 = (Collection)object;
        boolean bl = object2.isEmpty();
        boolean bl2 = true;
        if ((bl ^= bl2) != bl2) return null;
        bl = false;
        object2 = null;
        return (AdMaterialList)object.get(0);
    }
}

