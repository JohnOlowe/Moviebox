package com.transsion.ugcvideodetail.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.f;
import r6.g;
import r6.h;
import r6.i;
import r6.k;
import r6.l;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u0014B/\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/transsion/ugcvideodetail/adapter/a;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;", "Lr6/i;", "Lr6/l;", "Lcom/transsion/ugcvideodetail/fragment/UGCImmVideoDetailFragment;", "fragment", "", "trackId", "previousTrackId", "previousPageVideoId", "<init>", "(Lcom/transsion/ugcvideodetail/fragment/UGCImmVideoDetailFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "G", "a", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class a extends BaseProviderMultiAdapter<UGCImmVideo> implements i, l {
    public static final C0765a G = new C0765a((DefaultConstructorMarker) null);
    public static final int H = 1;

    /* renamed from: com.transsion.ugcvideodetail.adapter.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0765a {
        public /* synthetic */ C0765a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0765a() {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(uGCImmVideoDetailFragment, str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3);
    }

    /* access modifiers changed from: protected */
    public int N1(List<UGCImmVideo> list, int i11) {
        Intrinsics.h(list, "data");
        return 1;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    public /* bridge */ /* synthetic */ g f(BaseQuickAdapter baseQuickAdapter) {
        return k.a(this, baseQuickAdapter);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, String str, String str2, String str3) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        Intrinsics.h(uGCImmVideoDetailFragment, "fragment");
        Intrinsics.h(str, "trackId");
        F1(new c(uGCImmVideoDetailFragment, str, str2, str3));
    }
}
