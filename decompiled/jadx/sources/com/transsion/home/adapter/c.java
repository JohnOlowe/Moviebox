package com.transsion.home.adapter;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.videodetail.music.ui.MusicTabLikedFragment;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c extends FragmentStateAdapter {

    /* renamed from: a  reason: collision with root package name */
    private final ViewPager2 f53382a;

    /* renamed from: b  reason: collision with root package name */
    private final int f53383b;

    /* renamed from: c  reason: collision with root package name */
    private final String f53384c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(ViewPager2 viewPager2, int i11, String str, Fragment fragment) {
        super(fragment);
        Intrinsics.h(fragment, "fragment");
        this.f53382a = viewPager2;
        this.f53383b = i11;
        this.f53384c = str;
    }

    /* access modifiers changed from: private */
    public static final Unit h(c cVar) {
        ViewPager2 viewPager2 = cVar.f53382a;
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(0);
        }
        return Unit.f74408a;
    }

    public Fragment createFragment(int i11) {
        if (i11 == 0) {
            return SubTabFragment.f54435u.b(this.f53383b, this.f53384c);
        }
        if (i11 != 1) {
            return new MusicTabLikedFragment();
        }
        MusicTabLikedFragment musicTabLikedFragment = new MusicTabLikedFragment();
        musicTabLikedFragment.m1(new b(this));
        return musicTabLikedFragment;
    }

    public int getItemCount() {
        return 2;
    }
}
