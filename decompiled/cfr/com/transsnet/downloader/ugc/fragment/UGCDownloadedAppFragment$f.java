/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedListFragment;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class UGCDownloadedAppFragment$f
extends FragmentStateAdapter {
    final /* synthetic */ UGCDownloadedAppFragment a;
    final /* synthetic */ String b;

    UGCDownloadedAppFragment$f(UGCDownloadedAppFragment uGCDownloadedAppFragment, String string2) {
        this.a = uGCDownloadedAppFragment;
        this.b = string2;
        super(uGCDownloadedAppFragment);
    }

    public Fragment createFragment(int n8) {
        boolean bl;
        Object object = UGCDownloadedAppFragment.j0(this.a);
        String string2 = (String)CollectionsKt.l0((List)object, n8);
        if (string2 == null) {
            string2 = "";
        }
        if (bl = Intrinsics.c(string2, object = this.b)) {
            string2 = "TAB_ALL";
        }
        return UGCDownloadedListFragment.m.a(string2);
    }

    public int getItemCount() {
        return UGCDownloadedAppFragment.j0(this.a).size();
    }
}

