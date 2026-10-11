package com.transsnet.downloader.adapter;

import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.db.download.DownloadBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ly.h;
import r6.f;
import r6.i;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/transsnet/downloader/adapter/x0;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/baselib/db/download/DownloadBean;", "Lr6/i;", "", "dataList", "<init>", "(Ljava/util/List;)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "", "G", "Z", "isSmallScreen", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class x0 extends BaseProviderMultiAdapter<DownloadBean> implements i {
    private final boolean G;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public x0(List<DownloadBean> list) {
        super(CollectionsKt.U0(list));
        boolean z10;
        float f11;
        Intrinsics.h(list, "dataList");
        if (((double) (((float) a0.a(120.0f)) / ((float) y.e()))) >= 0.35d) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.G = z10;
        if (z10) {
            f11 = 11.0f;
        } else {
            f11 = 12.0f;
        }
        F1(new h(f11));
    }

    /* access modifiers changed from: protected */
    public int N1(List<? extends DownloadBean> list, int i11) {
        Intrinsics.h(list, "data");
        return 0;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return r6.h.a(this, baseQuickAdapter);
    }
}
