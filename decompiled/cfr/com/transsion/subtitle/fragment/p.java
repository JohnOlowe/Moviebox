/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.view.View;
import com.tn.lib.view.DefaultView;
import com.transsion.subtitle.fragment.SubtitleSearchResultListFragment;

public final class p
implements View.OnClickListener {
    public final /* synthetic */ SubtitleSearchResultListFragment a;
    public final /* synthetic */ DefaultView b;

    public /* synthetic */ p(SubtitleSearchResultListFragment subtitleSearchResultListFragment, DefaultView defaultView) {
        this.a = subtitleSearchResultListFragment;
        this.b = defaultView;
    }

    public final void onClick(View view) {
        SubtitleSearchResultListFragment subtitleSearchResultListFragment = this.a;
        DefaultView defaultView = this.b;
        SubtitleSearchResultListFragment.k0(subtitleSearchResultListFragment, defaultView, view);
    }
}

