/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.enum;

import com.transsion.home.enum.HomeTabType;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HomeTabType$a {
    private HomeTabType$a() {
    }

    public /* synthetic */ HomeTabType$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final HomeTabType a(String string2) {
        Object t8;
        block1: {
            boolean bl;
            Iterator iterator = HomeTabType.getEntries().iterator();
            while (bl = iterator.hasNext()) {
                Object object = t8 = iterator.next();
                object = ((HomeTabType)((Object)t8)).getValue();
                boolean bl2 = Intrinsics.c(object, string2);
                if (!bl2) continue;
                break block1;
            }
            bl = false;
            t8 = null;
        }
        return (HomeTabType)((Object)t8);
    }
}

