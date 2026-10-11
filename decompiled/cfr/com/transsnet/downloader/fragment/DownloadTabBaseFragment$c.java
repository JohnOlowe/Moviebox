/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment;
import java.util.List;

public final class DownloadTabBaseFragment$c
extends FragmentStateAdapter {
    final /* synthetic */ DownloadTabBaseFragment a;
    final /* synthetic */ List b;

    DownloadTabBaseFragment$c(DownloadTabBaseFragment downloadTabBaseFragment, List list2) {
        this.a = downloadTabBaseFragment;
        this.b = list2;
        super(downloadTabBaseFragment);
    }

    public Fragment createFragment(int n8) {
        return this.a.d0(n8);
    }

    public int getItemCount() {
        return this.b.size();
    }
}

