package com.transsion.usercenter.profile.fragment;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.transsion.usercenter.profile.fragment.UserProfileFragment;

/* compiled from: source */
public final /* synthetic */ class p implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f69313a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f69314b;

    public /* synthetic */ p(ViewPager2 viewPager2, int i11) {
        this.f69313a = viewPager2;
        this.f69314b = i11;
    }

    public final void onClick(View view) {
        UserProfileFragment.c.j(this.f69313a, this.f69314b, view);
    }
}
