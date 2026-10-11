package com.transsion.ad.monopoly.plan;

import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.MbAdImage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f51527a = new b();

    private b() {
    }

    public final MbAdImage a(AdPlans adPlans) {
        Intrinsics.h(adPlans, "plan");
        return adPlans.getExtImage();
    }

    public final MbAdImage b(AdPlans adPlans) {
        Intrinsics.h(adPlans, "plan");
        AdMaterialList c11 = c(adPlans);
        if (c11 != null) {
            return c11.getImage();
        }
        return null;
    }

    public final AdMaterialList c(AdPlans adPlans) {
        Intrinsics.h(adPlans, "plan");
        List<AdMaterialList> adMaterialList = adPlans.getAdMaterialList();
        if (adMaterialList == null || !(!adMaterialList.isEmpty())) {
            return null;
        }
        return adMaterialList.get(0);
    }
}
