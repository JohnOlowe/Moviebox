package com.transsion.shorttv.ui.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.ui.adapter.provider.ShortTvListSubjectProvider;
import com.transsion.shorttv.ui.adapter.provider.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r6.f;
import r6.i;
import xs.a;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/transsion/shorttv/ui/adapter/h;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lxs/a;", "Lr6/i;", "", "pageName", "", "isDownloadBtn", "<init>", "(Ljava/lang/String;Z)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "Q1", "()I", "G", "Ljava/lang/String;", "R1", "()Ljava/lang/String;", "H", "Z", "S1", "()Z", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class h extends BaseProviderMultiAdapter<a> implements i {
    private final String G;
    private final boolean H;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(String str, boolean z10) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        Intrinsics.h(str, "pageName");
        this.G = str;
        this.H = z10;
        F1(new com.transsion.shorttv.ui.adapter.provider.a(str));
        F1(new ShortTvListSubjectProvider(str, z10));
        F1(new b());
    }

    /* access modifiers changed from: protected */
    public int N1(List<a> list, int i11) {
        Intrinsics.h(list, "data");
        a aVar = (a) CollectionsKt.l0(list, i11);
        if (aVar != null) {
            return aVar.d();
        }
        return -1;
    }

    public final int Q1() {
        ArrayList arrayList = new ArrayList();
        for (Object next : getData()) {
            if (((a) next).d() == 0) {
                arrayList.add(next);
            }
        }
        return arrayList.size();
    }

    public final String R1() {
        return this.G;
    }

    public final boolean S1() {
        return this.H;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return r6.h.a(this, baseQuickAdapter);
    }
}
