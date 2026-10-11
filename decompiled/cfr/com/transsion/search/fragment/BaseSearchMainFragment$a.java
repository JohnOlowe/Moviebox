/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment;

import com.transsion.search.fragment.BaseSearchMainFragment;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class BaseSearchMainFragment$a {
    private BaseSearchMainFragment$a() {
    }

    public /* synthetic */ BaseSearchMainFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final String a() {
        return BaseSearchMainFragment.access$getSSearchId$cp();
    }

    public final void b() {
        String string2 = UUID.randomUUID().toString();
        Intrinsics.g(string2, "toString(...)");
        BaseSearchMainFragment.access$setSSearchId$cp(string2);
    }
}

