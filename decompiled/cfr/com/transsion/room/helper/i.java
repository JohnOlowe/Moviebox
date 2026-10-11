/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import androidx.fragment.app.FragmentActivity;
import com.transsion.room.helper.LocationPlaceHelper;
import java.util.List;
import kotlin.jvm.functions.Function1;
import ze.c;

public final class i
implements c {
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ i(FragmentActivity fragmentActivity, Function1 function1) {
        this.a = fragmentActivity;
        this.b = function1;
    }

    public final void a(boolean bl, List list2, List list3) {
        FragmentActivity fragmentActivity = this.a;
        Function1 function1 = this.b;
        LocationPlaceHelper.a(fragmentActivity, function1, bl, list2, list3);
    }
}

