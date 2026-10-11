/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv;

import android.os.Bundle;
import com.transsion.home.tv.TvCountrySelectDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TvCountrySelectDialog$a {
    private TvCountrySelectDialog$a() {
    }

    public /* synthetic */ TvCountrySelectDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final TvCountrySelectDialog a(List collection, int n8, String string2) {
        Intrinsics.h(collection, "countries");
        TvCountrySelectDialog tvCountrySelectDialog = new TvCountrySelectDialog();
        Bundle bundle = new Bundle();
        collection = collection;
        ArrayList arrayList = new ArrayList(collection);
        bundle.putParcelableArrayList("arg_countries", arrayList);
        bundle.putInt("arg_height", n8);
        bundle.putString("arg_selected_code", string2);
        tvCountrySelectDialog.setArguments(bundle);
        return tvCountrySelectDialog;
    }
}

