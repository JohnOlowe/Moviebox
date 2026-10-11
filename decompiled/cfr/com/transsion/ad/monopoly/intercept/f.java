/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

public final class f
extends BaseAdSceneCtxExprHandler {
    public String j(String string2, MbAdDbPlans mbAdDbPlans, Map map2) {
        String string3 = "sceneId";
        Intrinsics.h(string2, string3);
        string2 = "ctxMap";
        Intrinsics.h(map2, string2);
        string2 = mbAdDbPlans != null ? mbAdDbPlans.getCtxDisableExpr() : null;
        return string2;
    }

    public String k() {
        return "\u547d\u4e2d \u9ed1\u540d\u5355,\u5f53\u524d\u5e7f\u544a\u8ba1\u5212 \u4e0d\u6ee1\u8db3\u5c55\u793a\u6761\u4ef6";
    }

    public String l() {
        return "\u672a\u547d\u4e2d \u9ed1\u540d\u5355,\u5f53\u524d\u5e7f\u544a\u8ba1\u5212 \u6ee1\u8db3\u5c55\u793a\u6761\u4ef6";
    }

    public boolean m(boolean bl) {
        return bl ^ true;
    }
}

