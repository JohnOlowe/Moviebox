package com.transsion.search_pugc.fragment.group.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import r6.f;
import r6.h;
import r6.i;
import zq.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/transsion/search_pugc/fragment/group/adapter/c;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/baselib/db/video/VideoDetailPlayBean;", "Lr6/i;", "", "datas", "<init>", "(Ljava/util/List;)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class c extends BaseProviderMultiAdapter<VideoDetailPlayBean> implements i {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(List<VideoDetailPlayBean> list) {
        super(list);
        Intrinsics.h(list, "datas");
        F1(new a());
    }

    /* access modifiers changed from: protected */
    public int N1(List<VideoDetailPlayBean> list, int i11) {
        Intrinsics.h(list, "data");
        return 1;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
