/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.content.Context;
import android.view.View;
import com.transsion.baselib.db.download.SubtitleLanguageMapBean;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment$b$a;
import com.transsion.subtitle.view.SubtitleSearchTabTitleView;
import j00.a;
import j00.c;
import j00.d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;

public final class SubtitleSearchDownloadFragment$b
extends a {
    final /* synthetic */ List b;
    final /* synthetic */ SubtitleSearchDownloadFragment c;

    SubtitleSearchDownloadFragment$b(List list2, SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
        this.b = list2;
        this.c = subtitleSearchDownloadFragment;
    }

    public int a() {
        return this.b.size();
    }

    public c b(Context context) {
        Intrinsics.h(context, "context");
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        Integer n8 = 0;
        Integer[] integerArray = new Integer[]{n8};
        linePagerIndicator.setColors(integerArray);
        return linePagerIndicator;
    }

    public d c(Context object, int n8) {
        Intrinsics.h(object, "context");
        SubtitleSearchTabTitleView subtitleSearchTabTitleView = new SubtitleSearchTabTitleView((Context)object);
        object = this.b;
        SubtitleSearchDownloadFragment subtitleSearchDownloadFragment = this.c;
        object = ((SubtitleLanguageMapBean)object.get(n8)).getLanName();
        subtitleSearchTabTitleView.setTextWithString((CharSequence)object);
        object = new SubtitleSearchDownloadFragment$b$a(subtitleSearchDownloadFragment, n8);
        subtitleSearchTabTitleView.setOnClickListener((View.OnClickListener)object);
        return subtitleSearchTabTitleView;
    }
}

