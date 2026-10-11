/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.dialog;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog;
import ms.s;

public final class ShortTvEpisodeListDialog$a
implements TabLayout$OnTabSelectedListener {
    final /* synthetic */ ShortTvEpisodeListDialog a;

    ShortTvEpisodeListDialog$a(ShortTvEpisodeListDialog shortTvEpisodeListDialog) {
        this.a = shortTvEpisodeListDialog;
    }

    public void onTabReselected(TabLayout$Tab tabLayout$Tab) {
    }

    public void onTabSelected(TabLayout$Tab object) {
        Object object2 = ShortTvEpisodeListDialog.t0(this.a);
        if (object2 != null) {
            int n8;
            int n9;
            Object object3 = this.a;
            if (object != null && (n9 = ((TabLayout$Tab)object).isSelected()) == (n8 = 1) && (n9 = ((RecyclerView)(object = ((s)object2).d)).getScrollState()) == 0) {
                object = ((s)object2).e;
                n9 = ((TabLayout)object).getSelectedTabPosition() * 25;
                GridLayoutManager gridLayoutManager = ShortTvEpisodeListDialog.u0((ShortTvEpisodeListDialog)object3);
                if (gridLayoutManager != null) {
                    n8 = gridLayoutManager.findFirstCompletelyVisibleItemPosition();
                    n9 = (n9 - n8) / 5;
                    int n10 = ShortTvEpisodeListDialog.v0((ShortTvEpisodeListDialog)object3);
                    object3 = ((s)object2).d;
                    if ((n10 = (int)(((View)object3).canScrollVertically(n9 *= n10) ? 1 : 0)) != 0) {
                        object2 = ((s)object2).d;
                        n10 = 0;
                        object3 = null;
                        ((RecyclerView)object2).scrollBy(0, n9);
                    }
                }
            }
        }
    }

    public void onTabUnselected(TabLayout$Tab tabLayout$Tab) {
    }
}

