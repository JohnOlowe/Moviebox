package com.transsion.postdetail.ui.adapter;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.recyclerview.widget.RecyclerView;
import aq.c;
import bp.r;
import bp.s;
import bp.t;
import bp.u;
import bp.v;
import bp.w;
import bp.z;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.room.api.IRoomApi;
import com.transsion.room.api.RoomsViewType;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.f;
import r6.h;
import sj.b;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003BA\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/transsion/postdetail/ui/adapter/i;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "Lr6/i;", "Landroid/content/Context;", "context", "Lcom/transsion/postdetail/ui/adapter/PostAdapterFrom;", "adapterFrom", "Lsj/b;", "exposureHelper", "", "pageName", "pageFrom", "Landroidx/lifecycle/LifecycleCoroutineScope;", "lifecycleScope", "<init>", "(Landroid/content/Context;Lcom/transsion/postdetail/ui/adapter/PostAdapterFrom;Lsj/b;Ljava/lang/String;Ljava/lang/String;Landroidx/lifecycle/LifecycleCoroutineScope;)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "G", "Lsj/b;", "Landroidx/recyclerview/widget/RecyclerView$s;", "H", "Landroidx/recyclerview/widget/RecyclerView$s;", "imageRecycledViewPool", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class i extends BaseProviderMultiAdapter<PostSubjectItem> implements r6.i {
    private final b G;
    private final RecyclerView.s H;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f58295a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.transsion.postdetail.ui.adapter.PostAdapterFrom[] r0 = com.transsion.postdetail.ui.adapter.PostAdapterFrom.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.postdetail.ui.adapter.PostAdapterFrom r1 = com.transsion.postdetail.ui.adapter.PostAdapterFrom.DEFAULT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.postdetail.ui.adapter.PostAdapterFrom r1 = com.transsion.postdetail.ui.adapter.PostAdapterFrom.NEARBY     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.postdetail.ui.adapter.PostAdapterFrom r1 = com.transsion.postdetail.ui.adapter.PostAdapterFrom.DETAIL     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.postdetail.ui.adapter.PostAdapterFrom r1 = com.transsion.postdetail.ui.adapter.PostAdapterFrom.STAGGERED     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f58295a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.adapter.i.a.<clinit>():void");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(Context context, PostAdapterFrom postAdapterFrom, b bVar, String str, String str2, LifecycleCoroutineScope lifecycleCoroutineScope, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, postAdapterFrom, bVar, str, str2, (i11 & 32) != 0 ? null : lifecycleCoroutineScope);
    }

    /* renamed from: B0 */
    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        int adapterPosition = baseViewHolder.getAdapterPosition();
        b bVar = this.G;
        if (bVar != null) {
            RecyclerView.m layoutManager = getRecyclerView().getLayoutManager();
            Intrinsics.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutManager");
            b.j(bVar, layoutManager, adapterPosition, true, false, 8, (Object) null);
        }
    }

    /* access modifiers changed from: protected */
    public int N1(List<PostSubjectItem> list, int i11) {
        Intrinsics.h(list, "data");
        PostSubjectItem postSubjectItem = list.get(i11);
        if (postSubjectItem.getNonAdDelegate() != null) {
            return MediaType.POST_DETAIL_FOR_YOU_NATIVE_AD.ordinal();
        }
        if (postSubjectItem.isRoomList()) {
            return MediaType.ROOM_LIST.ordinal();
        }
        if (postSubjectItem.isRoomCacheListStart()) {
            return MediaType.ROOM_CACHE_LIST_START.ordinal();
        }
        if (postSubjectItem.isRoomCacheListEnd()) {
            return MediaType.ROOM_CACHE_LIST_END.ordinal();
        }
        return MediaType.CONTENT_ALL.ordinal();
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(Context context, PostAdapterFrom postAdapterFrom, b bVar, String str, String str2, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
        Intrinsics.h(postAdapterFrom, "adapterFrom");
        c cVar = null;
        this.G = bVar;
        RecyclerView.s sVar = new RecyclerView.s();
        this.H = sVar;
        int i11 = a.f58295a[postAdapterFrom.ordinal()];
        if (i11 == 1) {
            F1(new u(str, str2, sVar));
        } else if (i11 == 2) {
            F1(new v(str, str2, sVar));
        } else if (i11 == 3) {
            F1(new t(str, str2, sVar));
        } else if (i11 == 4) {
            F1(new z(str, str2, sVar, context, lifecycleCoroutineScope));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (postAdapterFrom == PostAdapterFrom.NEARBY) {
            IRoomApi iRoomApi = (IRoomApi) TheRouter.d(IRoomApi.class, new Object[0]);
            cVar = iRoomApi != null ? iRoomApi.c(context, RoomsViewType.TYPE_ROOM_HOME) : cVar;
            if (cVar != null) {
                F1(new w(cVar));
            }
        }
        if (postAdapterFrom == PostAdapterFrom.DEFAULT) {
            F1(new s());
            F1(new r());
        }
    }
}
