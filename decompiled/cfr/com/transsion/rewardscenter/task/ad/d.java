/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.rewardscenter.task.ad.AdTaskType;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper;
import com.transsion.rewardscenter.task.ad.r;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenter.task.ad.v$a;
import com.transsion.rewardscenter.task.ad.v$b;
import com.transsion.rewardscenter.task.ad.v$c;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends BaseProviderMultiAdapter {
    public static final int G = 8;

    public d(MemberTaskAdHelper memberTaskAdHelper) {
        super(null, 1, null);
        BaseItemProvider baseItemProvider = new r(memberTaskAdHelper);
        this.F1(baseItemProvider);
        super();
        this.F1(baseItemProvider);
        super(memberTaskAdHelper);
        this.F1(baseItemProvider);
        super(memberTaskAdHelper);
        this.F1(baseItemProvider);
    }

    protected int N1(List object, int n8) {
        block5: {
            int n9;
            block3: {
                block4: {
                    block2: {
                        String string2 = "data";
                        Intrinsics.h(object, string2);
                        object = (v)object.get(n8);
                        n8 = object instanceof v$c;
                        if (n8 == 0) break block2;
                        object = AdTaskType.STAGE_AD;
                        n9 = ((AdTaskType)((Object)object)).getValue();
                        break block3;
                    }
                    n8 = object instanceof v$a;
                    if (n8 == 0) break block4;
                    object = AdTaskType.REGULAR_AD;
                    n9 = ((AdTaskType)((Object)object)).getValue();
                    break block3;
                }
                n9 = object instanceof v$b;
                if (n9 == 0) break block5;
                object = AdTaskType.REWARD_AD;
                n9 = ((AdTaskType)((Object)object)).getValue();
            }
            return n9;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }
}

