/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.attribution;

import com.transsion.ad.db.pslink.AttributionPoint$AttributionType;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.ps.attribution.AttributionProduceManager$a;
import com.transsion.ad.ps.attribution.AttributionProduceManager$reportUrl$1;
import com.transsion.ad.ps.attribution.BaseAttributionProvider;
import com.transsion.ad.ps.model.RecommendInfo;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class AttributionProduceManager
extends BaseAttributionProvider {
    public static final AttributionProduceManager c;

    static {
        AttributionProduceManager attributionProduceManager;
        c = attributionProduceManager = new AttributionProduceManager();
    }

    private AttributionProduceManager() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void k(AdPlans list2, AttributionPoint$AttributionType object) {
        Throwable throwable2;
        block12: {
            block7: {
                Object object2;
                Object object3;
                block11: {
                    block10: {
                        block8: {
                            block9: {
                                try {
                                    object3 = Result.Companion;
                                    list2 = list2 != null ? ((AdPlans)((Object)list2)).getAdMaterialList() : null;
                                    if (list2 == null) break block7;
                                    object3 = list2;
                                    object3 = list2;
                                    Object object4 = object3.isEmpty();
                                    int n8 = 1;
                                    if ((object4 ^= n8) != n8) break block7;
                                    object4 = 0;
                                    object3 = null;
                                    list2 = list2.get(0);
                                    list2 = (AdMaterialList)((Object)list2);
                                    list2 = ((AdMaterialList)((Object)list2)).getPsRecommendInfo();
                                    object3 = AttributionProduceManager$a.a;
                                    int n9 = ((Enum)object).ordinal();
                                    object4 = object3[n9];
                                    object2 = "";
                                    if (object4 == n8) break block8;
                                    n8 = 2;
                                    if (object4 == n8) break block9;
                                    n8 = 3;
                                    if (object4 != n8) {
                                        list2 = new NoWhenBranchMatchedException();
                                        throw list2;
                                    }
                                    if (list2 != null && (object3 = ((RecommendInfo)((Object)list2)).getGpAttributionLink()) != null) break block10;
                                    break block11;
                                }
                                catch (Throwable throwable2) {
                                    break block12;
                                }
                            }
                            if (list2 != null && (object3 = ((RecommendInfo)((Object)list2)).getAttributionLink()) != null) break block10;
                            break block11;
                        }
                        if (list2 == null || (object3 = ((RecommendInfo)((Object)list2)).getShowAttributionLink()) == null) break block11;
                    }
                    object2 = object3;
                }
                object3 = c;
                super.n((RecommendInfo)((Object)list2), (AttributionPoint$AttributionType)((Object)object), (String)object2);
            }
            list2 = Unit.a;
            Result.constructor-impl(list2);
            return;
        }
        object = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
    }

    private final void n(RecommendInfo recommendInfo, AttributionPoint$AttributionType attributionPoint$AttributionType, String string2) {
        n0 n02 = o0.a(y0.b());
        AttributionProduceManager$reportUrl$1 attributionProduceManager$reportUrl$1 = new AttributionProduceManager$reportUrl$1(string2, recommendInfo, attributionPoint$AttributionType, null);
        i.d(n02, null, null, attributionProduceManager$reportUrl$1, 3, null);
    }

    public final void l(AdPlans adPlans2, AttributionPoint$AttributionType attributionPoint$AttributionType) {
        boolean bl;
        Intrinsics.h((Object)attributionPoint$AttributionType, "type");
        AdPlanSourceManager adPlanSourceManager = AdPlanSourceManager.a;
        boolean bl2 = adPlanSourceManager.j(adPlans2);
        if (bl2 || (bl = adPlanSourceManager.l(adPlans2))) {
            this.k(adPlans2, attributionPoint$AttributionType);
        }
    }

    public final void m(AdPlans adPlans2) {
        boolean bl;
        Object object = AdPlanSourceManager.a;
        boolean bl2 = object.j(adPlans2);
        if (bl2 || (bl = object.l(adPlans2))) {
            object = AttributionPoint$AttributionType.DISPLAY;
            this.k(adPlans2, (AttributionPoint$AttributionType)((Object)object));
        }
    }
}

