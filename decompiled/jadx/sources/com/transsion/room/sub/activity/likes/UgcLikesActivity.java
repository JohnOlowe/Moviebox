package com.transsion.room.sub.activity.likes;

import ak.x;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.m;
import androidx.viewpager2.widget.ViewPager2;
import bq.d;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.R$string;
import com.transsion.room.sub.adapter.likes.b;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/transsion/room/sub/activity/likes/UgcLikesActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lbq/d;", "<init>", "()V", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tab", "", "isSelected", "", "k0", "(Lcom/google/android/material/tabs/TabLayout$Tab;Z)V", "h0", "()Lbq/d;", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "isTranslucent", "()Z", "isStatusDark", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UgcLikesActivity extends BaseActivity<d> {
    /* access modifiers changed from: private */
    public static final void i0(b bVar, UgcLikesActivity ugcLikesActivity, TabLayout.Tab tab, int i11) {
        boolean z10;
        Intrinsics.h(tab, "tab");
        tab.setText((CharSequence) bVar.h(i11));
        if (i11 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        ugcLikesActivity.k0(tab, z10);
    }

    /* access modifiers changed from: private */
    public static final void j0(UgcLikesActivity ugcLikesActivity, View view) {
        ugcLikesActivity.finish();
    }

    /* access modifiers changed from: private */
    public final void k0(TabLayout.Tab tab, boolean z10) {
        View customView;
        TextView textView;
        Typeface typeface;
        int i11;
        float f11;
        int i12;
        if (tab.getCustomView() != null && (customView = tab.getCustomView()) != null && (textView = (TextView) customView.findViewById(R$id.tv_tab_title)) != null) {
            if (z10) {
                typeface = Typeface.create(Typeface.DEFAULT, 1);
            } else {
                typeface = Typeface.create(Typeface.DEFAULT, 0);
            }
            textView.setTypeface(typeface);
            if (z10) {
                i11 = R$style.style_import_text;
            } else {
                i11 = R$style.style_regular_text;
            }
            m.q(textView, i11);
            if (z10) {
                f11 = 16.0f;
            } else {
                f11 = 14.0f;
            }
            textView.setTextSize(f11);
            if (z10) {
                i12 = R$color.white;
            } else {
                i12 = R$color.white_80;
            }
            textView.setTextColor(androidx.core.content.b.getColor(this, i12));
        }
    }

    /* renamed from: h0 */
    public d getViewBinding() {
        d c11 = d.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(Bundle bundle) {
        if (bundle == null) {
            b bVar = new b(this);
            ((d) getMViewBinding()).f50475h.setAdapter(bVar);
            TabLayout tabLayout = ((d) getMViewBinding()).f50473f;
            Intrinsics.g(tabLayout, "tabLayout");
            ViewPager2 viewPager2 = ((d) getMViewBinding()).f50475h;
            Intrinsics.g(viewPager2, "viewPager2");
            new TabLayoutMediator(tabLayout, viewPager2, new gq.a(bVar, this)).attach();
            viewPager2.setCurrentItem(0, false);
            ((d) getMViewBinding()).f50471d.setOnClickListener(new gq.b(this));
            tabLayout.removeAllTabs();
            for (String text : CollectionsKt.o(getString(R$string.play_hub), getString(R$string.buzz_box))) {
                TabLayout.Tab newTab = tabLayout.newTab();
                Intrinsics.g(newTab, "newTab(...)");
                View inflate = LayoutInflater.from(this).inflate(R$layout.ugc_likes_item_tab_custom, tabLayout, false);
                ((TextView) inflate.findViewById(R$id.tv_tab_title)).setText(text);
                newTab.setCustomView(inflate);
                tabLayout.addTab(newTab);
            }
            TabLayout.Tab tabAt = tabLayout.getTabAt(0);
            if (tabAt != null) {
                tabAt.select();
                k0(tabAt, true);
            }
            ((d) getMViewBinding()).f50473f.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new a(this, viewPager2));
        }
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    /* compiled from: source */
    public static final class a implements TabLayout.OnTabSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UgcLikesActivity f60491a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewPager2 f60492b;

        a(UgcLikesActivity ugcLikesActivity, ViewPager2 viewPager2) {
            this.f60491a = ugcLikesActivity;
            this.f60492b = viewPager2;
        }

        public void onTabSelected(TabLayout.Tab tab) {
            UgcLikesActivity ugcLikesActivity = this.f60491a;
            Intrinsics.e(tab);
            ugcLikesActivity.k0(tab, true);
            this.f60492b.setCurrentItem(tab.getPosition(), true);
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            UgcLikesActivity ugcLikesActivity = this.f60491a;
            Intrinsics.e(tab);
            ugcLikesActivity.k0(tab, false);
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }
    }
}
