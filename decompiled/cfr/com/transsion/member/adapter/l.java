/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.adapter;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.u;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.member.MemberViewModel;
import com.transsion.memberapi.MemberTaskItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import um.c;
import um.n;

public final class l
extends BaseProviderMultiAdapter {
    public static final int H = 8;
    private final Set G;

    public l(u u8, MemberViewModel memberViewModel, Fragment object) {
        Intrinsics.h(u8, "owner");
        Intrinsics.h(memberViewModel, "viewModel");
        Intrinsics.h(object, "fragment");
        super(null, 1, null);
        Object object2 = new LinkedHashSet();
        this.G = object2;
        object2 = new n();
        this.F1((BaseItemProvider)object2);
        object2 = new um.l((Fragment)object, memberViewModel);
        this.F1((BaseItemProvider)object2);
        object = new c(u8, memberViewModel);
        this.F1((BaseItemProvider)object);
    }

    public void F1(BaseItemProvider baseItemProvider) {
        Intrinsics.h(baseItemProvider, "provider");
        Set set = this.G;
        Integer n8 = baseItemProvider.l();
        set.add(n8);
        super.F1(baseItemProvider);
    }

    protected int N1(List object, int n8) {
        int n9;
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = ((MemberTaskItem)object.get(n8)).getTaskSubType();
        if (object != null) {
            n9 = (Integer)object;
        } else {
            n9 = 0;
            object = null;
        }
        return n9;
    }

    public void n1(Collection object) {
        boolean bl;
        ArrayList<MemberTaskItem> arrayList = new ArrayList<MemberTaskItem>();
        if (object == null) {
            object = new ArrayList();
        }
        object = object.iterator();
        while (bl = object.hasNext()) {
            Object object2 = this.G;
            Object object3 = (MemberTaskItem)object.next();
            Object object4 = ((MemberTaskItem)object3).getTaskSubType();
            boolean bl2 = CollectionsKt.b0((Iterable)object2, object4);
            if (bl2) {
                arrayList.add((MemberTaskItem)object3);
                continue;
            }
            object4 = a.a;
            object3 = ((MemberTaskItem)object3).getTaskSubType();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("task type ");
            ((StringBuilder)object2).append(object3);
            object3 = " not support";
            ((StringBuilder)object2).append((String)object3);
            String string2 = ((StringBuilder)object2).toString();
            int n8 = 4;
            String string3 = "MemberTask";
            a$a.f((a$a)object4, string3, string2, false, n8, null);
        }
        super.n1(arrayList);
    }
}

