/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import com.transsion.videofloat.manager.VideoPipManagerImp;
import java.util.List;
import kotlin.jvm.functions.Function1;
import ze.c;

public final class y
implements c {
    public final /* synthetic */ VideoPipManagerImp a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ y(VideoPipManagerImp videoPipManagerImp, Function1 function1) {
        this.a = videoPipManagerImp;
        this.b = function1;
    }

    public final void a(boolean bl, List list2, List list3) {
        VideoPipManagerImp videoPipManagerImp = this.a;
        Function1 function1 = this.b;
        VideoPipManagerImp.n(videoPipManagerImp, function1, bl, list2, list3);
    }
}

