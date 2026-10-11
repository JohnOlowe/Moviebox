package com.transsion.home.adapter.trending.adapter;

import ak.x;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.moviedetailapi.bean.ExplainBean;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/transsion/home/adapter/trending/adapter/a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/ExplainBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "datas", "<init>", "(Ljava/util/List;)V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/ExplainBean;)V", "", "getItemCount", "()I", "F", "Ljava/util/List;", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class a extends BaseQuickAdapter {
    public static final int G = 8;
    private final List<ExplainBean> F;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(List<ExplainBean> list) {
        super(R$layout.post_title_tag, CollectionsKt.U0(list));
        Intrinsics.h(list, "datas");
        this.F = list;
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, ExplainBean explainBean) {
        BaseViewHolder baseViewHolder2 = baseViewHolder;
        Intrinsics.h(baseViewHolder2, "holder");
        Intrinsics.h(explainBean, WebConstants.FIELD_ITEM);
        AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder2.getViewOrNull(R$id.tv_tag);
        if (appCompatTextView != null) {
            String text = explainBean.getText();
            SpannableString spannableString = new SpannableString(text);
            List list = null;
            if (text != null && StringsKt.c0(text, "\"", false, 2, (Object) null)) {
                String str = text;
                int o02 = StringsKt.o0(str, "\"", 0, false, 6, (Object) null);
                int v02 = StringsKt.v0(str, "\"", 0, false, 6, (Object) null);
                Context context = appCompatTextView.getContext();
                Intrinsics.g(context, "getContext(...)");
                spannableString.setSpan(jg.a.c(context), o02, v02, 33);
                spannableString.setSpan(new StyleSpan(2), o02, v02, 33);
            }
            appCompatTextView.setText(spannableString);
            try {
                String color = explainBean.getColor();
                if (color != null) {
                    list = StringsKt.S0(color, new String[]{","}, false, 0, 6, (Object) null);
                }
                Drawable background = appCompatTextView.getBackground();
                Intrinsics.f(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                GradientDrawable gradientDrawable = (GradientDrawable) background;
                if (list == null || list.size() != 4) {
                    gradientDrawable.setColor(b.getColor(appCompatTextView.getContext(), R$color.bg_08));
                    appCompatTextView.setTextColor(b.getColor(appCompatTextView.getContext(), R$color.text_01));
                } else if (x.f50116a.a()) {
                    gradientDrawable.setColor(Color.parseColor((String) list.get(1)));
                    appCompatTextView.setTextColor(Color.parseColor((String) list.get(3)));
                } else {
                    gradientDrawable.setColor(Color.parseColor((String) list.get(0)));
                    appCompatTextView.setTextColor(Color.parseColor((String) list.get(2)));
                }
            } catch (Exception unused) {
                appCompatTextView.setBackground(b.getDrawable(appCompatTextView.getContext(), R$drawable.bg_post_title_tag));
                appCompatTextView.setTextColor(b.getColor(appCompatTextView.getContext(), R$color.text_12));
            }
        }
    }

    public int getItemCount() {
        return this.F.size();
    }
}
