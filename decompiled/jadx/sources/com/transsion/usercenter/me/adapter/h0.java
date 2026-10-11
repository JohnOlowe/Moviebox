package com.transsion.usercenter.me.adapter;

import ak.k;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$mipmap;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.me.u;
import com.transsion.usercenter.profile.bean.ButtonInfo;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.usercenter.profile.bean.ZeroInfo;
import com.transsion.web.api.WebConstants;
import ej.f;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class h0 extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final o f69080e;

    public h0() {
        this((o) null, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final Unit A(ButtonInfo buttonInfo, h0 h0Var, MeItemInfo meItemInfo, View view) {
        Function1<MeItemInfo, Unit> Q1;
        String link;
        Intrinsics.h(view, "it");
        if (!(buttonInfo == null || (link = buttonInfo.getLink()) == null)) {
            k.h(link, (String) null, 1, (Object) null);
        }
        u.f69151a.b("free_buy");
        o oVar = h0Var.f69080e;
        if (!(oVar == null || (Q1 = oVar.Q1()) == null)) {
            Q1.invoke(meItemInfo);
        }
        return Unit.f74408a;
    }

    public int l() {
        return 3;
    }

    public int m() {
        return R$layout.mine_item_vip_layout;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, MeItemInfo meItemInfo) {
        ZeroInfo zeroInfo;
        boolean z10;
        int i11;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(meItemInfo, WebConstants.FIELD_ITEM);
        Object data = meItemInfo.getData();
        String str = null;
        if (data instanceof ZeroInfo) {
            zeroInfo = (ZeroInfo) data;
        } else {
            zeroInfo = null;
        }
        if (zeroInfo != null) {
            ButtonInfo button = zeroInfo.getButton();
            View view = baseViewHolder.itemView;
            Intrinsics.g(view, "itemView");
            c.c(view, 0, new g0(button, this, meItemInfo), 1, (Object) null);
            ((TextView) baseViewHolder.getView(R$id.titleTv)).setText(zeroInfo.getTitle());
            TextView textView = (TextView) baseViewHolder.getView(R$id.desTv);
            textView.setText(zeroInfo.getSubtitle());
            String subtitle = zeroInfo.getSubtitle();
            if (subtitle == null || subtitle.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textView.setVisibility(i11);
            f.f61182a.m(k()).g(zeroInfo.getIconUrl()).i(R$mipmap.ic_point_purchase).d((ImageView) baseViewHolder.getView(R$id.icIV));
            TextView textView2 = (TextView) baseViewHolder.getView(R$id.btnTv);
            View view2 = baseViewHolder.getView(R$id.arrowIV);
            textView2.setVisibility(8);
            view2.setVisibility(8);
            if (zeroInfo.getShowButton()) {
                if (button != null) {
                    str = button.getType();
                }
                if (Intrinsics.c(str, "TEXT")) {
                    textView2.setText(button.getText());
                    textView2.setVisibility(0);
                } else if (Intrinsics.c(str, "ARROW")) {
                    view2.setVisibility(0);
                }
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0(o oVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : oVar);
    }

    public h0(o oVar) {
        this.f69080e = oVar;
    }
}
