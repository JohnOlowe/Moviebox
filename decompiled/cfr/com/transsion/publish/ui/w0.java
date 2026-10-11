/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import com.transsion.publish.ui.SelectLocationFragment;
import com.transsion.room.api.bean.LocationPlace;
import kotlin.jvm.functions.Function1;

public final class w0
implements Function1 {
    public final /* synthetic */ SelectLocationFragment a;

    public /* synthetic */ w0(SelectLocationFragment selectLocationFragment) {
        this.a = selectLocationFragment;
    }

    public final Object invoke(Object object) {
        SelectLocationFragment selectLocationFragment = this.a;
        object = (LocationPlace)object;
        return SelectLocationFragment.n0(selectLocationFragment, (LocationPlace)object);
    }
}

