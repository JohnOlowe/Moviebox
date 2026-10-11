package com.transsion.usercenter.me.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.me.u;
import com.transsion.usercenter.message.UserMessageActivity;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.usercenter.profile.f;
import com.transsion.web.api.WebConstants;
import jg.c;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class n extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final o f69094e;

    /* renamed from: f  reason: collision with root package name */
    private f f69095f;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69096a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69096a = function1;
        }

        public final Function a() {
            return this.f69096a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f69096a.invoke(obj);
        }
    }

    public n() {
        this((o) null, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final Unit B(TextView textView, Integer num) {
        boolean z10;
        int i11 = 0;
        if (num.intValue() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            i11 = 8;
        }
        textView.setVisibility(i11);
        textView.setText(num.toString());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit C(n nVar, MeItemInfo meItemInfo, View view) {
        Function1<MeItemInfo, Unit> Q1;
        Intrinsics.h(view, "it");
        u.f69151a.b("notice");
        nVar.k().startActivity(new Intent(nVar.k(), UserMessageActivity.class));
        f fVar = nVar.f69095f;
        if (fVar != null) {
            fVar.e();
        }
        o oVar = nVar.f69094e;
        if (!(oVar == null || (Q1 = oVar.Q1()) == null)) {
            Q1.invoke(meItemInfo);
        }
        return Unit.f74408a;
    }

    /* renamed from: A */
    public void b(BaseViewHolder baseViewHolder, MeItemInfo meItemInfo) {
        BaseActivity baseActivity;
        b0 h11;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(meItemInfo, WebConstants.FIELD_ITEM);
        Context k11 = k();
        if (k11 instanceof BaseActivity) {
            baseActivity = (BaseActivity) k11;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            TextView textView = (TextView) baseViewHolder.getView(R$id.desTv);
            f fVar = this.f69095f;
            if (!(fVar == null || (h11 = fVar.h()) == null)) {
                h11.j(baseActivity, new a(new l(textView)));
            }
        }
        ((TextView) baseViewHolder.getView(R$id.titleTv)).setText(k().getString(R$string.messages_title_name));
        View view = baseViewHolder.itemView;
        Intrinsics.g(view, "itemView");
        c.c(view, 0, new m(this, meItemInfo), 1, (Object) null);
        baseViewHolder.getView(R$id.divider).setVisibility(0);
    }

    public int l() {
        return 6;
    }

    public int m() {
        return R$layout.message_item_icon_layout;
    }

    public void v(BaseViewHolder baseViewHolder, int i11) {
        BaseActivity baseActivity;
        Intrinsics.h(baseViewHolder, "viewHolder");
        super.v(baseViewHolder, i11);
        TextView textView = (TextView) baseViewHolder.getView(R$id.desTv);
        textView.setTextSize(11.0f);
        textView.setPadding(dk.a.b(4), dk.a.b(1), dk.a.b(4), dk.a.b(1));
        textView.setTextColor(k().getResources().getColor(R$color.white));
        textView.setBackgroundResource(R$drawable.bg_red_r7);
        baseViewHolder.getView(R$id.bgView).setBackgroundResource(R$color.white_6);
        ((ImageView) baseViewHolder.getView(R$id.icIV)).setImageResource(com.tn.lib.widget.R$drawable.ic_me_message);
        Context k11 = k();
        if (k11 instanceof BaseActivity) {
            baseActivity = (BaseActivity) k11;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            this.f69095f = (f) new v0((y0) baseActivity).a(f.class);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(o oVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : oVar);
    }

    public n(o oVar) {
        this.f69094e = oVar;
    }
}
