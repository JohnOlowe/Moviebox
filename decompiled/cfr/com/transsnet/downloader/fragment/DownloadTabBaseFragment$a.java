/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment;
import com.transsnet.downloader.fragment.FileManagerFragment;
import com.transsnet.downloader.fragment.b5;
import com.transsnet.downloader.widget.FileManagerTabTitleView;
import ik.a;
import j00.c;
import j00.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;

public final class DownloadTabBaseFragment$a
extends a {
    private final ViewPager2 b;
    private final List c;
    private final List d;
    final /* synthetic */ DownloadTabBaseFragment e;

    public DownloadTabBaseFragment$a(DownloadTabBaseFragment arrayList, ViewPager2 viewPager2, List collection) {
        Intrinsics.h(collection, "defList");
        this.e = arrayList;
        this.b = viewPager2;
        this.c = collection;
        this.d = arrayList = new ArrayList();
        collection = collection;
        arrayList.addAll(collection);
    }

    public static /* synthetic */ void i(int n8, DownloadTabBaseFragment downloadTabBaseFragment, DownloadTabBaseFragment$a downloadTabBaseFragment$a, View view) {
        DownloadTabBaseFragment$a.l(n8, downloadTabBaseFragment, downloadTabBaseFragment$a, view);
    }

    private final LinearLayout.LayoutParams j(int n8, List list2) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        int n9 = dk.a.b(4);
        int n10 = 0;
        if (n8 == 0) {
            n10 = n9 * 2;
            n8 = 0;
        } else {
            int n11 = list2.size() + -1;
            n8 = n8 == n11 ? n9 * 2 : 0;
        }
        layoutParams.setMarginStart(n10 += n9);
        layoutParams.setMarginEnd(n9 += n8);
        return layoutParams;
    }

    private static final void l(int n8, DownloadTabBaseFragment object, DownloadTabBaseFragment$a downloadTabBaseFragment$a, View view) {
        int n9 = 2;
        if (n8 == n9 && (object = ((DownloadTabBaseFragment)object).l0()) != null) {
            n9 = 0;
            ((FileManagerTabTitleView)object).setDotVisibility(false);
        }
        if ((object = downloadTabBaseFragment$a.b) != null) {
            boolean bl = true;
            ((ViewPager2)object).setCurrentItem(n8, bl);
        }
    }

    public int a() {
        return this.d.size();
    }

    public c b(Context context) {
        Intrinsics.h(context, "context");
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        Integer n8 = 0;
        Integer[] integerArray = new Integer[]{n8, n8, n8};
        linePagerIndicator.setColors(integerArray);
        return linePagerIndicator;
    }

    public d c(Context object, int n8) {
        Object object2;
        Intrinsics.h(object, "context");
        FileManagerTabTitleView fileManagerTabTitleView = new FileManagerTabTitleView((Context)object);
        object = this.e;
        int n9 = object instanceof FileManagerFragment;
        if (n9 != 0 && n8 == (n9 = 2)) {
            object2 = object;
            object2 = (FileManagerFragment)object;
            ((DownloadTabBaseFragment)object2).x0(fileManagerTabTitleView);
        }
        object2 = (String)this.d.get(n8);
        fileManagerTabTitleView.setTitle((String)object2);
        object2 = new b5(n8, (DownloadTabBaseFragment)object, this);
        fileManagerTabTitleView.setOnClickListener((View.OnClickListener)object2);
        return fileManagerTabTitleView;
    }

    public LinearLayout.LayoutParams h(Context object, int n8) {
        Intrinsics.h(object, "context");
        object = this.d;
        return this.j(n8, (List)object);
    }

    public final List k() {
        return this.d;
    }
}

