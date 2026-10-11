/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.rewardscenter.redeem.RedeemType;
import com.transsion.rewardscenter.redeem.e;
import com.transsion.rewardscenter.redeem.e$a;
import com.transsion.rewardscenter.redeem.e$b;
import com.transsion.rewardscenter.redeem.e$c;
import com.transsion.rewardscenter.redeem.i;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import wp.a;

public final class d
extends BaseProviderMultiAdapter {
    public static final int G = 8;

    public d(a a9) {
        Intrinsics.h(a9, "config");
        super(null, 1, null);
        BaseItemProvider baseItemProvider = new i();
        this.F1(baseItemProvider);
        super(a9);
        this.F1(baseItemProvider);
        super(a9);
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
                        object = (e)object.get(n8);
                        n8 = object instanceof e$c;
                        if (n8 == 0) break block2;
                        object = RedeemType.TITLE;
                        n9 = ((RedeemType)((Object)object)).getValue();
                        break block3;
                    }
                    n8 = object instanceof e$b;
                    if (n8 == 0) break block4;
                    object = RedeemType.SKU;
                    n9 = ((RedeemType)((Object)object)).getValue();
                    break block3;
                }
                n9 = object instanceof e$a;
                if (n9 == 0) break block5;
                object = RedeemType.LOTTERY;
                n9 = ((RedeemType)((Object)object)).getValue();
            }
            return n9;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }
}

