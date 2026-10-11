package com.transsion.home.adapter.hashtag;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.hashtag.model.HashTagItem;
import com.transsion.home.hashtag.model.HashTagItemType;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import dl.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.f;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0019B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/transsion/home/adapter/hashtag/a;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/home/hashtag/model/HashTagItem;", "Lr6/i;", "Lcom/transsion/home/adapter/hashtag/a$a;", "callbacks", "Lhl/b;", "listExposureHelper", "<init>", "(Lcom/transsion/home/adapter/hashtag/a$a;Lhl/b;)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "G", "Lcom/transsion/home/adapter/hashtag/a$a;", "H", "Lhl/b;", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class a extends BaseProviderMultiAdapter<HashTagItem> implements i {
    public static final int I = 8;
    private final C0677a G;
    private final hl.b H;

    /* renamed from: com.transsion.home.adapter.hashtag.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public interface C0677a {
        void a(UGCVideo uGCVideo, int i11);

        void b(UGCVideoHashTag uGCVideoHashTag);
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f53394a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.transsion.home.hashtag.model.HashTagItemType[] r0 = com.transsion.home.hashtag.model.HashTagItemType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.home.hashtag.model.HashTagItemType r1 = com.transsion.home.hashtag.model.HashTagItemType.TAGS     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.home.hashtag.model.HashTagItemType r1 = com.transsion.home.hashtag.model.HashTagItemType.HASHTAG_CARD     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f53394a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.hashtag.a.b.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(C0677a aVar, hl.b bVar) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        Intrinsics.h(aVar, "callbacks");
        this.G = aVar;
        this.H = bVar;
        F1(new d(aVar));
        F1(new dl.b(aVar));
    }

    /* renamed from: B0 */
    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        hl.b bVar;
        Intrinsics.h(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        int bindingAdapterPosition = baseViewHolder.getBindingAdapterPosition();
        RecyclerView.m layoutManager = getRecyclerView().getLayoutManager();
        if ((layoutManager instanceof GridLayoutManager) && (bVar = this.H) != null) {
            bVar.h((LinearLayoutManager) layoutManager, bindingAdapterPosition, true);
        }
    }

    /* access modifiers changed from: protected */
    public int N1(List<HashTagItem> list, int i11) {
        Intrinsics.h(list, "data");
        int i12 = b.f53394a[list.get(i11).getType().ordinal()];
        if (i12 == 1) {
            return HashTagItemType.TAGS.ordinal();
        }
        if (i12 == 2) {
            return HashTagItemType.HASHTAG_CARD.ordinal();
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
