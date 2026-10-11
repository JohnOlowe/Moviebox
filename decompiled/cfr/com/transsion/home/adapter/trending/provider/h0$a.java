/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.home.bean.LiveListItem;
import kotlin.jvm.internal.Intrinsics;

public final class h0$a
extends DiffUtil$e {
    h0$a() {
    }

    public boolean a(LiveListItem object, LiveListItem object2) {
        boolean bl;
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        String string2 = ((LiveListItem)object).getMatchId();
        String string3 = ((LiveListItem)object2).getMatchId();
        boolean bl2 = Intrinsics.c(string2, string3);
        if (bl2 && (bl = Intrinsics.c(object = ((LiveListItem)object).getStatus(), object2 = ((LiveListItem)object2).getStatus()))) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public boolean b(LiveListItem object, LiveListItem object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((LiveListItem)object).getMatchId();
        object2 = ((LiveListItem)object2).getMatchId();
        return Intrinsics.c(object, object2);
    }
}

