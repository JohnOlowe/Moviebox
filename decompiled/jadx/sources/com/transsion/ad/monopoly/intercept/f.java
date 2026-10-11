package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.db.plan.MbAdDbPlans;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f extends BaseAdSceneCtxExprHandler {
    public String j(String str, MbAdDbPlans mbAdDbPlans, Map map) {
        Intrinsics.h(str, "sceneId");
        Intrinsics.h(map, "ctxMap");
        if (mbAdDbPlans != null) {
            return mbAdDbPlans.getCtxDisableExpr();
        }
        return null;
    }

    public String k() {
        return "命中 黑名单,当前广告计划 不满足展示条件";
    }

    public String l() {
        return "未命中 黑名单,当前广告计划 满足展示条件";
    }

    public boolean m(boolean z10) {
        return !z10;
    }
}
