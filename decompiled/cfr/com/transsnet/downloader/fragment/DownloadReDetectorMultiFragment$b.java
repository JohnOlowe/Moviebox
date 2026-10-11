/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import androidx.fragment.app.FragmentActivity;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment;
import com.transsnet.downloader.fragment.n3;
import com.transsnet.downloader.manager.f;
import kotlin.Unit;
import ok.b;
import ok.b$a;
import ok.c;

public final class DownloadReDetectorMultiFragment$b
implements b {
    final /* synthetic */ DownloadReDetectorMultiFragment a;

    DownloadReDetectorMultiFragment$b(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
        this.a = downloadReDetectorMultiFragment;
    }

    public static /* synthetic */ Unit b(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
        return DownloadReDetectorMultiFragment$b.c(downloadReDetectorMultiFragment);
    }

    private static final Unit c(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
        DownloadReDetectorMultiFragment.T0(downloadReDetectorMultiFragment);
        return Unit.a;
    }

    public void a(boolean bl) {
        b$a.a(this, bl);
    }

    public void onFail() {
        c c9 = c.a;
        String string2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> interception() --> onFail() --> \u5931\u8d25\u4e86");
        string2 = stringBuilder.toString();
        c9.a(string2);
    }

    public void onSuccess() {
        DownloadReDetectorMultiFragment downloadReDetectorMultiFragment;
        Subject subject;
        FragmentActivity fragmentActivity = this.a.getActivity();
        if (fragmentActivity != null && (subject = DownloadReDetectorMultiFragment.S0(downloadReDetectorMultiFragment = this.a)) != null) {
            f f9 = f.a.a();
            n3 n32 = new n3(downloadReDetectorMultiFragment);
            f9.j(fragmentActivity, subject, n32);
        }
    }
}

