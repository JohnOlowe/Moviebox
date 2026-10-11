package com.transsion.postdetail.ui.adapter;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bp.h;
import bp.k;
import bp.m;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import r6.i;
import sj.b;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/transsion/postdetail/ui/adapter/f;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "Lr6/i;", "", "list", "Lsj/b;", "exposureHelper", "<init>", "(Ljava/util/List;Lsj/b;)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "G", "Ljava/util/List;", "R1", "()Ljava/util/List;", "H", "Lsj/b;", "Q1", "()Lsj/b;", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class f extends BaseProviderMultiAdapter<PostSubjectItem> implements i {
    private final List<PostSubjectItem> G;
    private final b H;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(List<PostSubjectItem> list, b bVar) {
        super(list);
        Intrinsics.h(list, "list");
        this.G = list;
        this.H = bVar;
        F1(new h());
        F1(new m());
        F1(new k());
        F1(new bp.f());
    }

    /* renamed from: B0 */
    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        int adapterPosition = baseViewHolder.getAdapterPosition();
        b bVar = this.H;
        if (bVar != null) {
            RecyclerView.m layoutManager = getRecyclerView().getLayoutManager();
            Intrinsics.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            b.j(bVar, (LinearLayoutManager) layoutManager, adapterPosition, true, false, 8, (Object) null);
        }
    }

    /* access modifiers changed from: protected */
    public int N1(List<PostSubjectItem> list, int i11) {
        String str;
        Intrinsics.h(list, "data");
        if (list.get(i11).getNonAdDelegate() != null) {
            return MediaType.POST_DETAIL_FOR_YOU_NATIVE_AD.ordinal();
        }
        Media media = list.get(i11).getMedia();
        if (media != null) {
            str = media.getMediaType();
        } else {
            str = null;
        }
        if (Intrinsics.c(str, MediaType.TEXT.getValue())) {
            return MediaType.IMAGE.ordinal();
        }
        MediaType mediaType = MediaType.IMAGE;
        if (Intrinsics.c(str, mediaType.getValue())) {
            return mediaType.ordinal();
        }
        MediaType mediaType2 = MediaType.AUDIO;
        if (Intrinsics.c(str, mediaType2.getValue())) {
            return mediaType2.ordinal();
        }
        MediaType mediaType3 = MediaType.VIDEO;
        if (Intrinsics.c(str, mediaType3.getValue())) {
            return mediaType3.ordinal();
        }
        return mediaType.ordinal();
    }

    public final b Q1() {
        return this.H;
    }

    public final List<PostSubjectItem> R1() {
        return this.G;
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return r6.h.a(this, baseQuickAdapter);
    }
}
