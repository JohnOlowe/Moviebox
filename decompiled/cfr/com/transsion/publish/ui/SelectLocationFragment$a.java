/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.publish.ui.SelectLocationFragment;
import com.transsion.room.api.bean.LocationPlace;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SelectLocationFragment$a {
    private SelectLocationFragment$a() {
    }

    public /* synthetic */ SelectLocationFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SelectLocationFragment a(LocationPlace object) {
        SelectLocationFragment selectLocationFragment = new SelectLocationFragment();
        object = TuplesKt.a("location_data", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        selectLocationFragment.setArguments((Bundle)object);
        return selectLocationFragment;
    }
}

