/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvItemType$a {
    private ShortTvItemType$a() {
    }

    public /* synthetic */ ShortTvItemType$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ShortTvItemType a(String string2) {
        ShortTvItemType shortTvItemType2;
        block2: {
            Intrinsics.h(string2, "value");
            for (ShortTvItemType shortTvItemType2 : ShortTvItemType.values()) {
                String string3 = shortTvItemType2.getValue();
                boolean bl = Intrinsics.c(string3, string2);
                if (!bl) {
                    continue;
                }
                break block2;
            }
            shortTvItemType2 = null;
        }
        return shortTvItemType2;
    }
}

