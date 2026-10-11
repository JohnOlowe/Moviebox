package com.transsion.moviedetail.view;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.util.n;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.f;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/transsion/moviedetail/view/u;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/ResourcesSeason;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "<init>", "()V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/ResourcesSeason;)V", "", "", "payloads", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/ResourcesSeason;Ljava/util/List;)V", "", "F", "Ljava/lang/Integer;", "D1", "()Ljava/lang/Integer;", "E1", "(Ljava/lang/Integer;)V", "subjectType", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class u extends BaseQuickAdapter implements i {
    private Integer F = Integer.valueOf(SubjectType.MOVIE.getValue());

    public u() {
        super(R$layout.item_item_season_tab, (List) null, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, ResourcesSeason resourcesSeason) {
        String str;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(resourcesSeason, WebConstants.FIELD_ITEM);
        View view = baseViewHolder.itemView;
        Intrinsics.f(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        Integer num = this.F;
        int value = SubjectType.EDUCATION.getValue();
        if (num != null && num.intValue() == value) {
            str = "Unit " + resourcesSeason.getSe();
        } else {
            str = n.a(resourcesSeason.getSe());
        }
        textView.setText(str);
        textView.setSelected(resourcesSeason.isSelected());
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void G(BaseViewHolder baseViewHolder, ResourcesSeason resourcesSeason, List<? extends Object> list) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(resourcesSeason, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.G(baseViewHolder, resourcesSeason, list);
        if (!list.isEmpty()) {
            Object obj = list.get(list.size() - 1);
            if (obj instanceof Boolean) {
                View view = baseViewHolder.itemView;
                Intrinsics.f(view, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) view).setSelected(((Boolean) obj).booleanValue());
            }
        }
    }

    public final Integer D1() {
        return this.F;
    }

    public final void E1(Integer num) {
        this.F = num;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
