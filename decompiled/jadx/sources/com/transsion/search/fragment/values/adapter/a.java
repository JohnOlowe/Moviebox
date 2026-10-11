package com.transsion.search.fragment.values.adapter;

import android.content.Context;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.search.bean.SearchSubject;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oq.d;
import r6.f;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/transsion/search/fragment/values/adapter/a;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/search/bean/SearchSubject;", "Lr6/i;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class a extends BaseProviderMultiAdapter<SearchSubject> implements i {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
        F1(new d(context));
        F1(new oq.a());
    }

    /* access modifiers changed from: protected */
    public int N1(List<SearchSubject> list, int i11) {
        Intrinsics.h(list, "data");
        return list.get(i11).getViewType();
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
