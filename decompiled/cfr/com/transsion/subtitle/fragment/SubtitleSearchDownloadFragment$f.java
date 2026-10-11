/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.SubtitleLanguageMapBean;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment;
import com.transsion.subtitle.fragment.SubtitleSearchResultListFragment;
import com.transsion.subtitle.fragment.SubtitleSearchResultListFragment$a;
import com.transsion.subtitle.fragment.h;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class SubtitleSearchDownloadFragment$f
extends FragmentStateAdapter {
    final /* synthetic */ SubtitleSearchDownloadFragment a;
    final /* synthetic */ List b;

    SubtitleSearchDownloadFragment$f(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment, List list2) {
        this.a = subtitleSearchDownloadFragment;
        this.b = list2;
        super(subtitleSearchDownloadFragment);
    }

    public static /* synthetic */ Unit g(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
        return SubtitleSearchDownloadFragment$f.h(subtitleSearchDownloadFragment);
    }

    private static final Unit h(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
        boolean bl = SubtitleSearchDownloadFragment.n0(subtitleSearchDownloadFragment);
        if (bl) {
            return Unit.a;
        }
        return Unit.a;
    }

    public Fragment createFragment(int n8) {
        Object object = SubtitleSearchResultListFragment.r;
        Object object2 = SubtitleSearchDownloadFragment.i0(this.a);
        SubtitleLanguageMapBean subtitleLanguageMapBean = (SubtitleLanguageMapBean)this.b.get(n8);
        String string2 = SubtitleSearchDownloadFragment.k0(this.a);
        String string3 = this.a.getPageName();
        object = ((SubtitleSearchResultListFragment$a)object).a((DownloadBean)object2, subtitleLanguageMapBean, string2, string3);
        object2 = this.a;
        Object object3 = n8;
        SubtitleSearchDownloadFragment.j0((SubtitleSearchDownloadFragment)object2).put(object3, object);
        object3 = SubtitleSearchDownloadFragment.m0((SubtitleSearchDownloadFragment)object2);
        ((SubtitleSearchResultListFragment)object).U0((Function1)object3);
        object3 = new h((SubtitleSearchDownloadFragment)object2);
        ((SubtitleSearchResultListFragment)object).T0((Function0)object3);
        return object;
    }

    public int getItemCount() {
        return this.b.size();
    }
}

