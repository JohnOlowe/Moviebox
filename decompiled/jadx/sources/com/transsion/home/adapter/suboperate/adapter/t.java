package com.transsion.home.adapter.suboperate.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.baseui.R$mipmap;
import com.transsion.edcation.CourseManager;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import wk.a;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\u000b2\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010 \u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR*\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010!¨\u0006#"}, d2 = {"Lcom/transsion/home/adapter/suboperate/adapter/t;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/Subject;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "layoutResId", "tabId", "<init>", "(II)V", "holder", "seenStatus", "", "G1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;I)V", "item", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/Subject;)V", "", "", "payloads", "D1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/Subject;Ljava/util/List;)V", "Lkotlin/Function2;", "listener", "F1", "(Lkotlin/jvm/functions/Function2;)V", "F", "I", "", "G", "perWidth", "H", "perHeight", "Lkotlin/jvm/functions/Function2;", "onConvert", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class t extends BaseQuickAdapter {
    public static final int J = 8;
    private final int F;
    private final float G;
    private final float H;
    private Function2<? super Integer, ? super Subject, Unit> I;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? R$layout.item_sub_operation_ranking_education : i11, i12);
    }

    /* access modifiers changed from: private */
    public static final void E1(Subject subject, t tVar, View view) {
        CourseManager.v(CourseManager.f53240a, subject, (Boolean) null, 2, (Object) null);
        a.b(subject, SubTabFragment.f54435u.a(tVar.F), "opt_ranking");
    }

    private final void G1(BaseViewHolder baseViewHolder, int i11) {
        int i12;
        if (i11 == 1) {
            i12 = R$mipmap.ic_added;
        } else {
            i12 = R$mipmap.ic_add;
        }
        baseViewHolder.setImageResource(R$id.sub_operation_ranking_education_add_icon, i12);
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, Subject subject) {
        String str;
        int i11;
        String thumbnail;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
        baseViewHolder.setText(R$id.sub_operation_ranking_education_title, (CharSequence) subject.getTitle());
        baseViewHolder.setText(R$id.sub_operation_ranking_education_tag, (CharSequence) a.b(getContext(), subject));
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.sub_operation_ranking_education_cover);
        imageView.getLayoutParams().height = (int) this.H;
        f.a aVar = f.f61182a;
        Context context = imageView.getContext();
        Intrinsics.g(context, "getContext(...)");
        f.b m11 = aVar.m(context);
        Cover cover = subject.getCover();
        String str2 = "";
        if (cover == null || (str = cover.getUrl()) == null) {
            str = str2;
        }
        f.b m12 = m11.g(str).m((int) this.G);
        Cover cover2 = subject.getCover();
        if (!(cover2 == null || (thumbnail = cover2.getThumbnail()) == null)) {
            str2 = thumbnail;
        }
        m12.l(str2).d(imageView);
        ((ImageView) baseViewHolder.getView(R$id.sub_operation_ranking_education_add_icon)).setOnClickListener(new s(subject, this));
        Integer seenStatus = subject.getSeenStatus();
        if (seenStatus != null) {
            i11 = seenStatus.intValue();
        } else {
            i11 = 0;
        }
        G1(baseViewHolder, i11);
        Function2<? super Integer, ? super Subject, Unit> function2 = this.I;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(g0(subject)), subject);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public void G(BaseViewHolder baseViewHolder, Subject subject, List<? extends Object> list) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        if (!list.isEmpty()) {
            Object obj = list.get(list.size() - 1);
            if (obj instanceof Integer) {
                G1(baseViewHolder, ((Number) obj).intValue());
            }
        }
    }

    public final void F1(Function2<? super Integer, ? super Subject, Unit> function2) {
        Intrinsics.h(function2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.I = function2;
    }

    public t(int i11, int i12) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
        this.F = i12;
        float e11 = ((float) (y.e() - a0.a(32.0f))) / 2.0f;
        this.G = e11;
        this.H = (e11 * 9.0f) / ((float) 16);
    }
}
