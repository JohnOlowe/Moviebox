/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.model;

import ax.a;
import com.tencent.mmkv.MMKV;
import com.transsion.usercenter.setting.labelsfeedback.model.FbOption$a;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class FbOption
implements Serializable {
    public static final FbOption$a Companion;
    private static final Lazy mmkv$delegate;
    private int id;
    private String name;
    private List options;
    private Integer selectedIndex;

    static {
        Object object = new FbOption$a(null);
        Companion = object;
        object = new a();
        mmkv$delegate = LazyKt.b((Function0)object);
    }

    public FbOption() {
        List list2;
        this.name = "";
        this.options = list2 = CollectionsKt.l();
    }

    public FbOption(int n8, String string2) {
        List list2;
        Intrinsics.h(string2, "name");
        this.name = "";
        this.options = list2 = CollectionsKt.l();
        this.id = n8;
        this.name = string2;
    }

    public static /* synthetic */ MMKV a() {
        return FbOption.mmkv_delegate$lambda$0();
    }

    public static final /* synthetic */ Lazy access$getMmkv$delegate$cp() {
        return mmkv$delegate;
    }

    private static final MMKV mmkv_delegate$lambda$0() {
        MMKV mMKV = MMKV.I("feedback_mmkv");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final List getOptions() {
        return this.options;
    }

    public final Integer getSelectedIndex() {
        return this.selectedIndex;
    }

    public final void setId(int n8) {
        this.id = n8;
    }

    public final void setName(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.name = string2;
    }

    public final void setOptions(List list2) {
        Intrinsics.h(list2, "<set-?>");
        this.options = list2;
    }

    public final void setSelectedIndex(Integer n8) {
        this.selectedIndex = n8;
    }
}

