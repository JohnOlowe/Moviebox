/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.activity.likes;

import ak.x;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.m;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import bq.d;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.android.material.tabs.TabLayoutMediator$TabConfigurationStrategy;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.R$string;
import com.transsion.room.sub.activity.likes.UgcLikesActivity$a;
import com.transsion.room.sub.adapter.likes.b;
import gq.a;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class UgcLikesActivity
extends BaseActivity {
    public static /* synthetic */ void e0(UgcLikesActivity ugcLikesActivity, View view) {
        UgcLikesActivity.j0(ugcLikesActivity, view);
    }

    public static /* synthetic */ void f0(b b9, UgcLikesActivity ugcLikesActivity, TabLayout$Tab tabLayout$Tab, int n8) {
        UgcLikesActivity.i0(b9, ugcLikesActivity, tabLayout$Tab, n8);
    }

    public static final /* synthetic */ void g0(UgcLikesActivity ugcLikesActivity, TabLayout$Tab tabLayout$Tab, boolean bl) {
        ugcLikesActivity.k0(tabLayout$Tab, bl);
    }

    private static final void i0(b object, UgcLikesActivity ugcLikesActivity, TabLayout$Tab tabLayout$Tab, int n8) {
        boolean bl;
        String string2 = "tab";
        Intrinsics.h(tabLayout$Tab, string2);
        object = ((b)object).h(n8);
        tabLayout$Tab.setText((CharSequence)object);
        if (n8 == 0) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        ugcLikesActivity.k0(tabLayout$Tab, bl);
    }

    private static final void j0(UgcLikesActivity ugcLikesActivity, View view) {
        ugcLikesActivity.finish();
    }

    /*
     * WARNING - void declaration
     */
    private final void k0(TabLayout$Tab object, boolean bl) {
        int n8;
        Object object2 = ((TabLayout$Tab)object).getCustomView();
        if (object2 == null) {
            return;
        }
        if ((object = ((TabLayout$Tab)object).getCustomView()) != null && (object = (TextView)((View)object).findViewById(n8 = R$id.tv_tab_title)) != null) {
            void var2_5;
            float f9;
            if (bl) {
                object2 = Typeface.DEFAULT;
                int n9 = 1;
                object2 = Typeface.create((Typeface)object2, n9);
            } else {
                object2 = Typeface.DEFAULT;
                boolean bl2 = false;
                object2 = Typeface.create((Typeface)object2, 0);
            }
            ((TextView)object).setTypeface((Typeface)object2);
            n8 = bl ? R$style.style_import_text : R$style.style_regular_text;
            m.q((TextView)object, n8);
            if (bl) {
                n8 = 1098907648;
                f9 = 16.0f;
            } else {
                n8 = 1096810496;
                f9 = 14.0f;
            }
            ((TextView)object).setTextSize(f9);
            if (bl) {
                int n10 = R$color.white;
            } else {
                int n11 = R$color.white_80;
            }
            int n12 = androidx.core.content.b.getColor(this, (int)var2_5);
            ((TextView)object).setTextColor(n12);
        }
    }

    public d h0() {
        d d9 = d.c(this.getLayoutInflater());
        Intrinsics.g(d9, "inflate(...)");
        return d9;
    }

    public void initView(Bundle object) {
        if (object == null) {
            object = new b(this);
            ((d)this.getMViewBinding()).h.setAdapter((RecyclerView$Adapter)object);
            Object object2 = ((d)this.getMViewBinding()).f;
            Intrinsics.g(object2, "tabLayout");
            ViewPager2 viewPager2 = ((d)this.getMViewBinding()).h;
            Intrinsics.g(viewPager2, "viewPager2");
            Object object3 = new a((b)object, this);
            Iterator iterator = new Iterator((TabLayout)object2, viewPager2, (TabLayoutMediator$TabConfigurationStrategy)object3);
            ((TabLayoutMediator)((Object)iterator)).attach();
            object = null;
            viewPager2.setCurrentItem(0, false);
            iterator = ((d)this.getMViewBinding()).d;
            object3 = new gq.b(this);
            ((View)((Object)iterator)).setOnClickListener((View.OnClickListener)object3);
            ((TabLayout)object2).removeAllTabs();
            int n8 = R$string.play_hub;
            iterator = this.getString(n8);
            int n9 = R$string.buzz_box;
            object3 = this.getString(n9);
            iterator = ((Iterable)CollectionsKt.o(iterator, object3)).iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object3 = (String)iterator.next();
                TabLayout$Tab tabLayout$Tab = ((TabLayout)object2).newTab();
                Intrinsics.g(tabLayout$Tab, "newTab(...)");
                Object object4 = LayoutInflater.from(this);
                int n10 = R$layout.ugc_likes_item_tab_custom;
                object4 = ((LayoutInflater)object4).inflate(n10, (ViewGroup)object2, false);
                n10 = R$id.tv_tab_title;
                TextView textView = (TextView)((View)object4).findViewById(n10);
                textView.setText((CharSequence)object3);
                tabLayout$Tab.setCustomView((View)object4);
                ((TabLayout)object2).addTab(tabLayout$Tab);
            }
            object = ((TabLayout)object2).getTabAt(0);
            if (object != null) {
                ((TabLayout$Tab)object).select();
                boolean bl = true;
                this.k0((TabLayout$Tab)object, bl);
            }
            object = ((d)this.getMViewBinding()).f;
            object2 = new UgcLikesActivity$a(this, viewPager2);
            ((TabLayout)object).addOnTabSelectedListener((TabLayout$OnTabSelectedListener)object2);
        }
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }
}

