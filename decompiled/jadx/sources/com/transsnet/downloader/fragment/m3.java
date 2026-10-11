package com.transsnet.downloader.fragment;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/* compiled from: source */
public final /* synthetic */ class m3 implements TabLayoutMediator.TabConfigurationStrategy {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadReDetectorMultiFragment f71324a;

    public /* synthetic */ m3(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
        this.f71324a = downloadReDetectorMultiFragment;
    }

    public final void onConfigureTab(TabLayout.Tab tab, int i11) {
        DownloadReDetectorMultiFragment.q1(this.f71324a, tab, i11);
    }
}
