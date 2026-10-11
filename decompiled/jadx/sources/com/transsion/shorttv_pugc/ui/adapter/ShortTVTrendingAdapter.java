package com.transsion.shorttv_pugc.ui.adapter;

import android.content.Context;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.web.api.WebConstants;
import et.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import r6.f;
import r6.i;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\r*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\r*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0014\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/adapter/ShortTVTrendingAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/shorttv_pugc/bean/Subject;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "pageName", "", "isDownloadBtn", "<init>", "(Ljava/lang/String;Z)V", "Landroidx/appcompat/widget/AppCompatImageView;", "item", "", "C1", "(Landroidx/appcompat/widget/AppCompatImageView;Lcom/transsion/shorttv_pugc/bean/Subject;)V", "D1", "holder", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/shorttv_pugc/bean/Subject;)V", "baseQuickAdapter", "Lr6/f;", "b", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;)Lr6/f;", "F", "Ljava/lang/String;", "G", "Z", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTVTrendingAdapter extends BaseQuickAdapter implements i {
    private final String F;
    private final boolean G;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTVTrendingAdapter(String str, boolean z10) {
        super(R$layout.pugc_short_tv_item_trending, (List) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(str, "pageName");
        this.F = str;
        this.G = z10;
    }

    private final void C1(AppCompatImageView appCompatImageView, Subject subject) {
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new ShortTVTrendingAdapter$loadBuiltInCover$1(subject, appCompatImageView, (Continuation<? super ShortTVTrendingAdapter$loadBuiltInCover$1>) null), 3, (Object) null);
    }

    private final void D1(AppCompatImageView appCompatImageView, Subject subject) {
        String str;
        String str2;
        String thumbnail;
        String url;
        b.a aVar = b.f72960a;
        Context context = appCompatImageView.getContext();
        Intrinsics.g(context, "getContext(...)");
        Cover cover = subject.getCover();
        if (cover == null || (url = cover.getUrl()) == null) {
            str = "";
        } else {
            str = url;
        }
        int i11 = R$color.short_tv_module_04;
        Cover cover2 = subject.getCover();
        if (cover2 == null || (thumbnail = cover2.getThumbnail()) == null) {
            str2 = "";
        } else {
            str2 = thumbnail;
        }
        b.a.m(aVar, context, appCompatImageView, str, i11, 0, false, str2, false, false, false, false, false, 0, 8112, (Object) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, Subject subject) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
    }

    public f b(BaseQuickAdapter baseQuickAdapter) {
        Intrinsics.h(baseQuickAdapter, "baseQuickAdapter");
        return new f(baseQuickAdapter);
    }
}
