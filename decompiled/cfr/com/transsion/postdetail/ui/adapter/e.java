/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter;

import androidx.fragment.app.Fragment;
import bp.d;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.adapter.e$a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class e
extends BaseProviderMultiAdapter
implements i {
    public static final e$a G;
    public static final int H = 1;
    public static final int I = 2;

    static {
        e$a e$a;
        G = e$a = new e$a(null);
    }

    public e(List list2, Fragment fragment, boolean bl, String string2, String string3, boolean bl2, String string4, String string5, boolean bl3) {
        Object object = list2;
        Intrinsics.h(list2, "dataList");
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(string4, "commentId");
        Intrinsics.h(string5, "pageFrom");
        object = CollectionsKt.U0(list2);
        super((List)object);
        object = new bp.e(fragment, bl, string2, string3, bl2, string4, string5, bl3);
        this.F1((BaseItemProvider)object);
        object = new d();
        this.F1((BaseItemProvider)object);
    }

    public /* synthetic */ e(List list2, Fragment fragment, boolean bl, String string2, String string3, boolean bl2, String string4, String string5, boolean bl3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        boolean bl4;
        int n9 = n8;
        int n10 = n8 & 0x40;
        String string6 = "";
        String string7 = n10 != 0 ? string6 : string4;
        n10 = n9 & 0x80;
        String string8 = n10 != 0 ? string6 : string5;
        if ((n9 &= 0x100) != 0) {
            n9 = 0;
            bl4 = false;
        } else {
            bl4 = bl3;
        }
        this(list2, fragment, bl, string2, string3, bl2, string7, string8, bl4);
    }

    protected int N1(List object, int n8) {
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = ((PostSubjectItem)object.get(n8)).getNonAdDelegate();
        int n9 = object == null ? 1 : 2;
        return n9;
    }
}

