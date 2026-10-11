/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import com.transsion.subtitle.bean.SubtitleSearchListBean;
import com.transsion.subtitle.fragment.SubtitleSearchResultListFragment;
import kotlin.jvm.functions.Function1;

public final class j
implements Function1 {
    public final /* synthetic */ SubtitleSearchResultListFragment a;

    public /* synthetic */ j(SubtitleSearchResultListFragment subtitleSearchResultListFragment) {
        this.a = subtitleSearchResultListFragment;
    }

    public final Object invoke(Object object) {
        SubtitleSearchResultListFragment subtitleSearchResultListFragment = this.a;
        object = (SubtitleSearchListBean)object;
        return SubtitleSearchResultListFragment.r0(subtitleSearchResultListFragment, (SubtitleSearchListBean)object);
    }
}

