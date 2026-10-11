/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import androidx.fragment.app.Fragment;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.adapter.u0$b$a;
import com.transsnet.downloader.fragment.DownloadedBaseFragment;
import com.transsnet.downloader.fragment.FileManagerFragment;

public final class DownloadedBaseFragment$a
implements u0$b {
    final /* synthetic */ DownloadedBaseFragment a;

    DownloadedBaseFragment$a(DownloadedBaseFragment downloadedBaseFragment) {
        this.a = downloadedBaseFragment;
    }

    public void a(int n8, int n9) {
        n8 = 4;
        if (n9 == n8 || n9 == (n8 = 5)) {
            Fragment fragment = this.a.getParentFragment();
            n9 = fragment instanceof FileManagerFragment;
            if (n9 != 0) {
                fragment = (FileManagerFragment)fragment;
            } else {
                n8 = 0;
                fragment = null;
            }
            if (fragment != null) {
                ((FileManagerFragment)fragment).b1();
            }
        }
    }

    public void b(int n8, int n9, int n10, boolean bl) {
        u0$b$a.a(this, n8, n9, n10, bl);
    }
}

