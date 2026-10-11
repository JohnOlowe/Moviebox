/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import androidx.fragment.app.FragmentActivity;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment;
import com.transsnet.downloader.fragment.y2;
import com.transsnet.downloader.manager.f;
import kotlin.Unit;
import ok.b;
import ok.b$a;

public final class DownloadReDetectorGroupMainFragment$initView$4$2$a
implements b {
    final /* synthetic */ DownloadReDetectorGroupMainFragment a;

    DownloadReDetectorGroupMainFragment$initView$4$2$a(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        this.a = downloadReDetectorGroupMainFragment;
    }

    public static /* synthetic */ Unit b(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        return DownloadReDetectorGroupMainFragment$initView$4$2$a.c(downloadReDetectorGroupMainFragment);
    }

    private static final Unit c(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        DownloadReDetectorGroupMainFragment.j1(downloadReDetectorGroupMainFragment);
        return Unit.a;
    }

    public void a(boolean bl) {
        b$a.a(this, bl);
    }

    public void onFail() {
    }

    public void onSuccess() {
        DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment;
        Subject subject;
        FragmentActivity fragmentActivity = this.a.getActivity();
        if (fragmentActivity != null && (subject = DownloadReDetectorGroupMainFragment.h1(downloadReDetectorGroupMainFragment = this.a)) != null) {
            f f9 = f.a.a();
            y2 y22 = new y2(downloadReDetectorGroupMainFragment);
            f9.j(fragmentActivity, subject, y22);
        }
    }
}

