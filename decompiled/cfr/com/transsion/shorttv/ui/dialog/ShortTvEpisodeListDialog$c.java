/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.dialog;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog;
import com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog$a;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import java.util.List;
import js.e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ms.s;

public final class ShortTvEpisodeListDialog$c
extends RecyclerView$r {
    private int a;
    private int b;
    final /* synthetic */ ShortTvEpisodeListDialog c;
    final /* synthetic */ s d;
    final /* synthetic */ String e;

    ShortTvEpisodeListDialog$c(ShortTvEpisodeListDialog shortTvEpisodeListDialog, s s8, String string2) {
        this.c = shortTvEpisodeListDialog;
        this.d = s8;
        this.e = string2;
    }

    public void onScrollStateChanged(RecyclerView object, int n8) {
        Object object2 = "recyclerView";
        Intrinsics.h(object, (String)object2);
        super.onScrollStateChanged((RecyclerView)object, n8);
        object = ShortTvEpisodeListDialog.u0(this.c);
        if (object != null) {
            int n9;
            object2 = this.d;
            ShortTvEpisodeListDialog shortTvEpisodeListDialog = this.c;
            String string2 = this.e;
            int n10 = ((LinearLayoutManager)object).findFirstCompletelyVisibleItemPosition();
            if (n10 != (n9 = this.a)) {
                this.a = n10;
                n9 = this.b;
                if ((n10 /= 25) != n9) {
                    Object object3 = ((s)object2).e;
                    ShortTvEpisodeListDialog$a shortTvEpisodeListDialog$a = ShortTvEpisodeListDialog.x0(shortTvEpisodeListDialog);
                    ((TabLayout)object3).removeOnTabSelectedListener(shortTvEpisodeListDialog$a);
                    object3 = ((s)object2).e.getTabAt(n10);
                    if (object3 != null) {
                        ((TabLayout$Tab)object3).select();
                    }
                    object2 = ((s)object2).e;
                    object3 = ShortTvEpisodeListDialog.x0(shortTvEpisodeListDialog);
                    ((TabLayout)object2).addOnTabSelectedListener((TabLayout$OnTabSelectedListener)object3);
                    this.b = n10;
                }
            }
            if (n8 == 0) {
                int n11;
                n8 = ((LinearLayoutManager)object).findFirstVisibleItemPosition();
                int n12 = ((LinearLayoutManager)object).findLastVisibleItemPosition();
                object2 = ShortTvEpisodeListDialog.s0(shortTvEpisodeListDialog).getData();
                Object object4 = (e)CollectionsKt.l0((List)object2, n8);
                if (object4 != null && (n11 = ((e)object4).c()) > 0) {
                    object2 = ShortTvEpisodeListDialog.y0(shortTvEpisodeListDialog);
                    n8 = ((e)object4).c();
                    ((ShortTvViewModel)object2).w0(string2, n8);
                }
                if ((object = (e)CollectionsKt.l0((List)(object4 = ShortTvEpisodeListDialog.s0(shortTvEpisodeListDialog).getData()), n12)) != null && (n8 = ((e)object).c()) > 0) {
                    object4 = ShortTvEpisodeListDialog.y0(shortTvEpisodeListDialog);
                    n12 = ((e)object).c();
                    ((ShortTvViewModel)object4).w0(string2, n12);
                }
            }
        }
    }
}

