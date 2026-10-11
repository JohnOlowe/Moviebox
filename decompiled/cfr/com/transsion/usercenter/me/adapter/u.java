/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import ak.k;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.b;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.R$string;
import com.transsion.baseui.adapter.BaseItemBindingProvider;
import com.transsion.usercenter.me.adapter.o;
import com.transsion.usercenter.me.adapter.s;
import com.transsion.usercenter.me.adapter.t;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.usercenter.profile.bean.MineNovel;
import com.transsion.usercenter.profile.bean.MineNovelItem;
import dk.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import fw.z0;
import java.util.ArrayList;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class u
extends BaseItemBindingProvider {
    private final o g;

    public u() {
        this(null, 1, null);
    }

    public u(o o8) {
        this.g = o8;
    }

    public /* synthetic */ u(o o8, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            o8 = null;
        }
        this(o8);
    }

    public static /* synthetic */ void A(MineNovelItem mineNovelItem, int n8, View view) {
        u.D(mineNovelItem, n8, view);
    }

    public static /* synthetic */ Unit B(MineNovel mineNovel, u u8, MeItemInfo meItemInfo, View view) {
        return u.G(mineNovel, u8, meItemInfo, view);
    }

    private final void C(z0 z02, MineNovelItem object, int n8) {
        Object object2;
        Object object3;
        Object object4;
        int n9;
        Object object5 = z02.b().getContext();
        ImageView imageView = new ImageView((Context)object5);
        int n10 = 20;
        int n11 = dk.a.b(n10);
        int n12 = dk.a.b(n10);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(n11, n12);
        n11 = 2;
        n12 = 1;
        int n13 = n8 != n12 ? (n8 != n11 ? R$mipmap.ic_mine_novel_library : R$mipmap.ic_mine_novel_download) : R$mipmap.ic_mine_novel_history;
        String string2 = ((MineNovelItem)object).getIcUrl();
        if (string2 != null && (n9 = string2.length()) != 0) {
            object4 = ej.f.a;
            Intrinsics.e(object5);
            object4 = ((f$a)object4).m((Context)object5);
            string2 = ((MineNovelItem)object).getIcUrl();
            Intrinsics.e(string2);
            object4 = ((f$b)object4).g(string2);
            n9 = dk.a.b(n10);
            object4 = ((f$b)object4).m(n9);
            n10 = dk.a.b(n10);
            object3 = ((f$b)object4).c(n10);
            ((f$b)object3).d(imageView);
        } else {
            imageView.setImageResource(n13);
        }
        Intrinsics.e(object5);
        object3 = new TnTextView((Context)object5);
        object4 = jg.a.d((Context)object5);
        ((TextView)object3).setTypeface((Typeface)object4);
        float f9 = 12.0f;
        ((TextView)object3).setTextSize(f9);
        n13 = R$color.white_80;
        n13 = b.getColor((Context)object5, n13);
        ((TextView)object3).setTextColor(n13);
        n11 = n8 != n12 ? (n8 != n11 ? R$string.Library : R$string.Downloads) : R$string.History;
        object4 = ((MineNovelItem)object).getTitle();
        if (object4 != null && (n13 = object4.length()) != 0) {
            object2 = ((MineNovelItem)object).getTitle();
            ((TextView)object3).setText((CharSequence)object2);
        } else {
            object4 = ((Context)object5).getResources();
            object2 = ((Resources)object4).getString(n11);
            ((TextView)object3).setText((CharSequence)object2);
        }
        n13 = -2;
        object2 = new LinearLayout.LayoutParams(n13, n13);
        ((LinearLayout.LayoutParams)object2).topMargin = n13 = dk.a.b(4);
        object4 = new LinearLayout((Context)object5);
        ((LinearLayout)object4).setOrientation(n12);
        ((ViewGroup)object4).addView((View)imageView, layoutParams);
        ((ViewGroup)object4).addView((View)object3, (ViewGroup.LayoutParams)object2);
        ((LinearLayout)object4).setGravity(17);
        object5 = new t((MineNovelItem)object, n8);
        ((View)object4).setOnClickListener((View.OnClickListener)object5);
        object = new LinearLayout.LayoutParams(0, -1);
        ((LinearLayout.LayoutParams)object).weight = 1.0f;
        z02.e.addView((View)object4, (ViewGroup.LayoutParams)object);
    }

    private static final void D(MineNovelItem object, int n8, View object2) {
        object2 = com.transsion.usercenter.me.u.a;
        String string2 = ((MineNovelItem)object).getTitle();
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "novel_";
        stringBuilder.append(string3);
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        ((com.transsion.usercenter.me.u)object2).c(string2, n8);
        object = ((MineNovelItem)object).getDeeplink();
        if (object != null) {
            n8 = 1;
            object2 = null;
            k.h((String)object, null, n8, null);
        }
    }

    private final void E(z0 object, MineNovel iterator) {
        int n8;
        Object object2 = ((MineNovel)((Object)iterator)).getSubItems();
        Object object3 = "llBottom";
        if (object2 != null && (n8 = object2.isEmpty()) == 0) {
            int n9;
            Object object4;
            Object object5;
            ArrayList arrayList;
            ((z0)object).e.removeAllViews();
            object2 = ((z0)object).e;
            Intrinsics.g(object2, (String)object3);
            c.k((View)object2);
            iterator = ((MineNovel)((Object)iterator)).getSubItems();
            n8 = 0;
            object2 = null;
            int n10 = 1;
            if (iterator != null) {
                boolean bl;
                iterator = (Iterable)((Object)iterator);
                arrayList = new ArrayList();
                iterator = iterator.iterator();
                while (bl = iterator.hasNext()) {
                    int n11;
                    object5 = iterator.next();
                    object4 = object5;
                    object4 = ((MineNovelItem)object5).getDeeplink();
                    if (object4 != null && (n11 = object4.length()) != 0) {
                        n11 = 0;
                        object4 = null;
                    } else {
                        n11 = n10;
                    }
                    if (n11 != 0) continue;
                    arrayList.add(object5);
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null && (n9 = arrayList.isEmpty()) == 0) {
                n9 = arrayList.size();
                while (n8 < n9) {
                    object3 = (MineNovelItem)arrayList.get(n8);
                    this.C((z0)object, (MineNovelItem)object3, n8);
                    int n12 = arrayList.size() - n10;
                    if (n8 < n12) {
                        object3 = ((z0)object).e;
                        object4 = this.k();
                        object5 = new Object((Context)object4);
                        int n13 = dk.a.b(8);
                        int n14 = -1;
                        object4 = new LinearLayout.LayoutParams(n13, n14);
                        ((ViewGroup)object3).addView((View)object5, (ViewGroup.LayoutParams)object4);
                    }
                    ++n8;
                }
                return;
            }
            object = ((z0)object).e;
            Intrinsics.g(object, (String)object3);
            c.g((View)object);
            return;
        }
        object = ((z0)object).e;
        Intrinsics.g(object, (String)object3);
        c.g((View)object);
    }

    private static final Unit G(MineNovel object, u u8, MeItemInfo meItemInfo, View object2) {
        Intrinsics.h(object2, "it");
        object2 = com.transsion.usercenter.me.u.a;
        String string2 = "novel";
        ((com.transsion.usercenter.me.u)object2).b(string2);
        object = ((MineNovel)object).getDeeplink();
        if (object != null) {
            int n8 = 1;
            string2 = null;
            k.h((String)object, null, n8, null);
        }
        if ((object = u8.g) != null && (object = ((o)object).Q1()) != null) {
            object.invoke(meItemInfo);
        }
        return Unit.a;
    }

    public void F(z0 z02, BaseViewHolder object, MeItemInfo object2) {
        int n8;
        int n9;
        Intrinsics.h(z02, "binding");
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        Object object3 = ((MeItemInfo)object2).getData();
        int n10 = object3 instanceof MineNovel;
        object3 = n10 != 0 ? (MineNovel)object3 : null;
        if (object3 == null) {
            return;
        }
        Object object4 = com.transsion.usercenter.me.u.a;
        String string2 = "novel";
        ((com.transsion.usercenter.me.u)object4).a(string2);
        View view = ((RecyclerView$b0)object).itemView;
        Intrinsics.g(view, "itemView");
        s s8 = new s((MineNovel)object3, this, (MeItemInfo)object2);
        int n11 = 1;
        long l8 = 0L;
        c.c(view, l8, s8, n11, null);
        object = z02.f;
        object2 = ((MineNovel)object3).getTitle();
        ((TextView)object).setText((CharSequence)object2);
        object = z02.c;
        Intrinsics.g(object, "desTv");
        object2 = ((MineNovel)object3).getDes();
        n10 = 0;
        object4 = null;
        if (object2 != null && (n9 = object2.length()) != 0) {
            n9 = 0;
            object2 = null;
        } else {
            n9 = 1;
        }
        if (n9 != 0) {
            n10 = 8;
        }
        ((View)object).setVisibility(n10);
        object = z02.c;
        object2 = ((MineNovel)object3).getDes();
        ((TextView)object).setText((CharSequence)object2);
        object = ((MineNovel)object3).getButtonText();
        if (object != null && (n8 = object.length()) != 0) {
            object = z02.b;
            object2 = ((MineNovel)object3).getButtonText();
            ((TextView)object).setText((CharSequence)object2);
        }
        if ((object = ((MineNovel)object3).getIcUrl()) != null && (n8 = object.length()) != 0) {
            object = ej.f.a;
            object2 = this.k();
            object = ((f$a)object).m((Context)object2);
            object2 = ((MineNovel)object3).getIcUrl();
            Intrinsics.e(object2);
            object = ((f$b)object).g((String)object2);
            n9 = 20;
            n10 = dk.a.b(n9);
            object = ((f$b)object).m(n10);
            n9 = dk.a.b(n9);
            object = ((f$b)object).c(n9);
            object2 = z02.d;
            object4 = "icIV";
            Intrinsics.g(object2, (String)object4);
            ((f$b)object).d((ImageView)object2);
        } else {
            object = z02.d;
            n9 = R$mipmap.ic_mine_novel;
            ((ImageView)object).setImageResource(n9);
        }
        this.E(z02, (MineNovel)object3);
    }

    public z0 H(LayoutInflater object, ViewGroup viewGroup) {
        Intrinsics.h(object, "inflater");
        Intrinsics.h(viewGroup, "parent");
        object = z0.c(LayoutInflater.from(this.k()), viewGroup, false);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public int l() {
        return 7;
    }
}

