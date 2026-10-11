/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.shorttv_pugc.ui.fragment.ShotTvDialogListFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

public final class ShotTvDialogListFragment$c
extends RecyclerView$r {
    final /* synthetic */ LinearLayoutManager a;
    final /* synthetic */ Ref$BooleanRef b;
    final /* synthetic */ int c;
    final /* synthetic */ ShotTvDialogListFragment d;
    final /* synthetic */ Ref$BooleanRef e;
    final /* synthetic */ int f;

    ShotTvDialogListFragment$c(LinearLayoutManager linearLayoutManager, Ref$BooleanRef ref$BooleanRef, int n8, ShotTvDialogListFragment shotTvDialogListFragment, Ref$BooleanRef ref$BooleanRef2, int n9) {
        this.a = linearLayoutManager;
        this.b = ref$BooleanRef;
        this.c = n8;
        this.d = shotTvDialogListFragment;
        this.e = ref$BooleanRef2;
        this.f = n9;
    }

    public void onScrolled(RecyclerView object, int n8, int n9) {
        Intrinsics.h(object, "recyclerView");
        super.onScrolled((RecyclerView)object, n8, n9);
        object = this.a;
        int n10 = ((RecyclerView$m)object).getItemCount();
        Object object2 = this.a;
        n8 = ((LinearLayoutManager)object2).findFirstVisibleItemPosition();
        LinearLayoutManager linearLayoutManager = this.a;
        n9 = linearLayoutManager.findLastVisibleItemPosition();
        Ref$BooleanRef ref$BooleanRef = this.b;
        int n11 = ref$BooleanRef.element;
        int n12 = 1;
        if (n11 == 0 && n8 <= (n11 = this.c)) {
            ref$BooleanRef.element = n12;
            object2 = this.d;
            ShotTvDialogListFragment.o0((ShotTvDialogListFragment)object2);
        }
        object2 = this.e;
        int n13 = ((Ref$BooleanRef)object2).element;
        if (n13 == 0) {
            n10 -= n12;
            n13 = this.f;
            if (n9 >= (n10 -= n13)) {
                ((Ref$BooleanRef)object2).element = n12;
                object = this.d;
                ShotTvDialogListFragment.n0((ShotTvDialogListFragment)object);
            }
        }
    }
}

