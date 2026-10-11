/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.adapter.u0$b$a;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import com.transsnet.downloader.fragment.FileManagerFragment;
import com.transsnet.downloader.widget.DownloadTransferLaterTipsView;
import py.x;

public final class DownloadPanelFragment$g
implements u0$b {
    final /* synthetic */ DownloadPanelFragment a;

    DownloadPanelFragment$g(DownloadPanelFragment downloadPanelFragment) {
        this.a = downloadPanelFragment;
    }

    private final void c() {
        Fragment fragment = this.a.getParentFragment();
        boolean bl = fragment instanceof FileManagerFragment;
        fragment = bl ? (FileManagerFragment)fragment : null;
        if (fragment != null) {
            ((FileManagerFragment)fragment).b1();
        }
    }

    public void a(int n8, int n9) {
        n8 = 4;
        if (n9 != n8 && n9 != (n8 = 5)) {
            Object object;
            n8 = 6;
            if (n9 == n8 && (n8 = (int)(DownloadPanelFragment.C0((DownloadPanelFragment)(object = this.a)) ? 1 : 0)) != 0) {
                object = b.a.b();
                String string2 = "download_transfer_later_guide";
                ((MMKV)object).putBoolean(string2, false);
                object = (x)this.a.getMViewBinding();
                if (object != null && (object = ((x)object).d) != null) {
                    ((View)object).setVisibility(0);
                    ((DownloadTransferLaterTipsView)object).startCountdown();
                }
                object = this.a;
                DownloadPanelFragment.H0((DownloadPanelFragment)object, false);
            }
        } else {
            this.c();
        }
    }

    public void b(int n8, int n9, int n10, boolean bl) {
        u0$b$a.a(this, n8, n9, n10, bl);
    }
}

