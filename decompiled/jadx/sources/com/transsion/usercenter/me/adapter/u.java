package com.transsion.usercenter.me.adapter;

import ak.k;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.R$string;
import com.transsion.baseui.adapter.BaseItemBindingProvider;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.usercenter.profile.bean.MineNovel;
import com.transsion.usercenter.profile.bean.MineNovelItem;
import com.transsion.web.api.WebConstants;
import dk.a;
import ej.f;
import fw.z0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class u extends BaseItemBindingProvider {

    /* renamed from: g  reason: collision with root package name */
    private final o f69105g;

    public u() {
        this((o) null, 1, (DefaultConstructorMarker) null);
    }

    private final void C(z0 z0Var, MineNovelItem mineNovelItem, int i11) {
        int i12;
        int i13;
        Context context = z0Var.getRoot().getContext();
        ImageView imageView = new ImageView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a.b(20), a.b(20));
        if (i11 == 1) {
            i12 = R$mipmap.ic_mine_novel_history;
        } else if (i11 != 2) {
            i12 = R$mipmap.ic_mine_novel_library;
        } else {
            i12 = R$mipmap.ic_mine_novel_download;
        }
        String icUrl = mineNovelItem.getIcUrl();
        if (icUrl == null || icUrl.length() == 0) {
            imageView.setImageResource(i12);
        } else {
            f.a aVar = f.f61182a;
            Intrinsics.e(context);
            f.b m11 = aVar.m(context);
            String icUrl2 = mineNovelItem.getIcUrl();
            Intrinsics.e(icUrl2);
            m11.g(icUrl2).m(a.b(20)).c(a.b(20)).d(imageView);
        }
        Intrinsics.e(context);
        TnTextView tnTextView = new TnTextView(context);
        tnTextView.setTypeface(jg.a.d(context));
        tnTextView.setTextSize(12.0f);
        tnTextView.setTextColor(b.getColor(context, R$color.white_80));
        if (i11 == 1) {
            i13 = R$string.History;
        } else if (i11 != 2) {
            i13 = R$string.Library;
        } else {
            i13 = R$string.Downloads;
        }
        String title = mineNovelItem.getTitle();
        if (title == null || title.length() == 0) {
            tnTextView.setText(context.getResources().getString(i13));
        } else {
            tnTextView.setText(mineNovelItem.getTitle());
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = a.b(4);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(tnTextView, layoutParams2);
        linearLayout.setGravity(17);
        linearLayout.setOnClickListener(new t(mineNovelItem, i11));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -1);
        layoutParams3.weight = 1.0f;
        z0Var.f73650e.addView(linearLayout, layoutParams3);
    }

    /* access modifiers changed from: private */
    public static final void D(MineNovelItem mineNovelItem, int i11, View view) {
        com.transsion.usercenter.me.u uVar = com.transsion.usercenter.me.u.f69151a;
        String title = mineNovelItem.getTitle();
        uVar.c("novel_" + title, i11);
        String deeplink = mineNovelItem.getDeeplink();
        if (deeplink != null) {
            k.h(deeplink, (String) null, 1, (Object) null);
        }
    }

    private final void E(z0 z0Var, MineNovel mineNovel) {
        ArrayList arrayList;
        boolean z10;
        Collection subItems = mineNovel.getSubItems();
        if (subItems == null || subItems.isEmpty()) {
            LinearLayout linearLayout = z0Var.f73650e;
            Intrinsics.g(linearLayout, "llBottom");
            c.g(linearLayout);
            return;
        }
        z0Var.f73650e.removeAllViews();
        LinearLayout linearLayout2 = z0Var.f73650e;
        Intrinsics.g(linearLayout2, "llBottom");
        c.k(linearLayout2);
        List<MineNovelItem> subItems2 = mineNovel.getSubItems();
        if (subItems2 != null) {
            arrayList = new ArrayList();
            for (Object next : subItems2) {
                String deeplink = ((MineNovelItem) next).getDeeplink();
                if (deeplink == null || deeplink.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    arrayList.add(next);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            LinearLayout linearLayout3 = z0Var.f73650e;
            Intrinsics.g(linearLayout3, "llBottom");
            c.g(linearLayout3);
            return;
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C(z0Var, (MineNovelItem) arrayList.get(i11), i11);
            if (i11 < arrayList.size() - 1) {
                z0Var.f73650e.addView(new View(k()), new LinearLayout.LayoutParams(a.b(8), -1));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit G(MineNovel mineNovel, u uVar, MeItemInfo meItemInfo, View view) {
        Function1<MeItemInfo, Unit> Q1;
        Intrinsics.h(view, "it");
        com.transsion.usercenter.me.u.f69151a.b("novel");
        String deeplink = mineNovel.getDeeplink();
        if (deeplink != null) {
            k.h(deeplink, (String) null, 1, (Object) null);
        }
        o oVar = uVar.f69105g;
        if (!(oVar == null || (Q1 = oVar.Q1()) == null)) {
            Q1.invoke(meItemInfo);
        }
        return Unit.f74408a;
    }

    /* renamed from: F */
    public void y(z0 z0Var, BaseViewHolder baseViewHolder, MeItemInfo meItemInfo) {
        MineNovel mineNovel;
        boolean z10;
        Intrinsics.h(z0Var, "binding");
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(meItemInfo, WebConstants.FIELD_ITEM);
        Object data = meItemInfo.getData();
        if (data instanceof MineNovel) {
            mineNovel = (MineNovel) data;
        } else {
            mineNovel = null;
        }
        if (mineNovel != null) {
            com.transsion.usercenter.me.u.f69151a.a("novel");
            View view = baseViewHolder.itemView;
            Intrinsics.g(view, "itemView");
            c.c(view, 0, new s(mineNovel, this, meItemInfo), 1, (Object) null);
            z0Var.f73651f.setText(mineNovel.getTitle());
            AppCompatTextView appCompatTextView = z0Var.f73648c;
            Intrinsics.g(appCompatTextView, "desTv");
            String des = mineNovel.getDes();
            int i11 = 0;
            if (des == null || des.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                i11 = 8;
            }
            appCompatTextView.setVisibility(i11);
            z0Var.f73648c.setText(mineNovel.getDes());
            String buttonText = mineNovel.getButtonText();
            if (!(buttonText == null || buttonText.length() == 0)) {
                z0Var.f73647b.setText(mineNovel.getButtonText());
            }
            String icUrl = mineNovel.getIcUrl();
            if (icUrl == null || icUrl.length() == 0) {
                z0Var.f73649d.setImageResource(R$mipmap.ic_mine_novel);
            } else {
                f.b m11 = f.f61182a.m(k());
                String icUrl2 = mineNovel.getIcUrl();
                Intrinsics.e(icUrl2);
                f.b c11 = m11.g(icUrl2).m(a.b(20)).c(a.b(20));
                ImageView imageView = z0Var.f73649d;
                Intrinsics.g(imageView, "icIV");
                c11.d(imageView);
            }
            E(z0Var, mineNovel);
        }
    }

    /* renamed from: H */
    public z0 z(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Intrinsics.h(layoutInflater, "inflater");
        Intrinsics.h(viewGroup, "parent");
        z0 c11 = z0.c(LayoutInflater.from(k()), viewGroup, false);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public int l() {
        return 7;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(o oVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : oVar);
    }

    public u(o oVar) {
        this.f69105g = oVar;
    }
}
