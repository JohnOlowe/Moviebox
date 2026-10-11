package com.transsion.home.view.filter.linear;

import android.graphics.Typeface;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/transsion/home/view/filter/linear/a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Ltl/a;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "layoutResId", "", "datas", "<init>", "(ILjava/util/List;)V", "holder", "position", "", "w0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;I)V", "item", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ltl/a;)V", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class a extends BaseQuickAdapter {
    public static final int F = 8;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(int i11, List<tl.a> list) {
        super(i11, list);
        Intrinsics.h(list, "datas");
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, tl.a aVar) {
        Typeface typeface;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
        TextView textView = (TextView) baseViewHolder.getView(R$id.filter_item_name);
        textView.setText(aVar.a());
        if (aVar.d()) {
            textView.setBackgroundResource(R$drawable.bg_selected_filter_item);
            textView.setTextColor(b.getColor(textView.getContext(), R$color.text_01));
            typeface = Typeface.defaultFromStyle(1);
        } else {
            textView.setBackgroundResource(R$color.transparent);
            textView.setTextColor(b.getColor(textView.getContext(), R$color.text_02));
            typeface = Typeface.defaultFromStyle(0);
        }
        textView.setTypeface(typeface);
    }

    /* renamed from: w0 */
    public void onBindViewHolder(BaseViewHolder baseViewHolder, int i11) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onBindViewHolder(baseViewHolder, i11);
        ConstraintLayout constraintLayout = (ConstraintLayout) baseViewHolder.getView(R$id.root);
        int a11 = a0.a(6.0f);
        if (i11 == 0) {
            constraintLayout.setPaddingRelative(a0.a(12.0f), a11, 0, a11);
        } else if (i11 == getItemCount() - 1) {
            constraintLayout.setPaddingRelative(a0.a(10.0f), a11, a0.a(12.0f), a11);
        } else {
            constraintLayout.setPaddingRelative(a0.a(10.0f), a11, 0, a11);
        }
    }
}
