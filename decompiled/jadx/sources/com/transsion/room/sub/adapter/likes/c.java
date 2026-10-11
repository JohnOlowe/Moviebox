package com.transsion.room.sub.adapter.likes;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.view.CornerTextView;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.q;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import lg.a;
import nh.m;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\"#B)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Lcom/transsion/room/sub/adapter/likes/c;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "Lr6/i;", "", "data", "Lsj/b;", "exposureHelper", "", "showNumberTh", "<init>", "(Ljava/util/List;Lsj/b;Z)V", "", "", "position", "N1", "(Ljava/util/List;I)I", "Lcom/transsion/room/sub/adapter/likes/a;", "itemClickListener", "", "Q1", "(Lcom/transsion/room/sub/adapter/likes/a;)V", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "G", "Lsj/b;", "H", "Z", "I", "Lcom/transsion/room/sub/adapter/likes/a;", "clickListener", "J", "a", "b", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class c extends BaseProviderMultiAdapter<UGCVideo> implements i {
    public static final a J = new a((DefaultConstructorMarker) null);
    private static final String K = "UgcLikesFeedAdapter";
    public static final int L = 1;
    private final sj.b G;
    private final boolean H;
    private a I;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends BaseItemProvider {

        /* renamed from: e  reason: collision with root package name */
        private final sj.b f60496e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f60497f;

        /* renamed from: g  reason: collision with root package name */
        private a f60498g;

        public b(sj.b bVar, boolean z10) {
            this.f60496e = bVar;
            this.f60497f = z10;
        }

        /* access modifiers changed from: private */
        public static final void A(b bVar, UGCVideo uGCVideo, Ref.IntRef intRef, View view) {
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.no_network_toast);
                return;
            }
            a aVar = bVar.f60498g;
            if (aVar != null) {
                aVar.a(uGCVideo);
            }
            bVar.B(WebConstants.FIELD_ITEM, uGCVideo, intRef.element);
        }

        private final void B(String str, UGCVideo uGCVideo, int i11) {
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", str);
            hashMap.put("ops", String.valueOf(uGCVideo.getOps()));
            hashMap.put("content_id", String.valueOf(uGCVideo.getUgcVideoId()));
            hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
            hashMap.put("refer_subject_id", String.valueOf(uGCVideo.getSubjectId()));
            hashMap.put("content_type", "ugc_video");
            com.transsion.baselib.helper.a.f52514a.b("/ugc/likes", hashMap);
        }

        public final void C(a aVar) {
            this.f60498g = aVar;
        }

        public int l() {
            return 1;
        }

        public int m() {
            return R$layout.fragment_likes_item_waterfall_feed;
        }

        /* renamed from: z */
        public void b(BaseViewHolder baseViewHolder, UGCVideo uGCVideo) {
            List list;
            String str;
            String str2;
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(uGCVideo, "feedItem");
            a.C0299a.f(lg.a.f27369a, c.K, "convert", false, 4, (Object) null);
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = baseViewHolder.getBindingAdapterPosition();
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.coverImage);
            Integer num = null;
            if (shapeableImageView != null) {
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                Cover cover = uGCVideo.getCover();
                if (cover != null) {
                    str = cover.getUrl();
                } else {
                    str = null;
                }
                f.b g11 = m11.g(str);
                Cover cover2 = uGCVideo.getCover();
                if (cover2 == null || (str2 = cover2.getThumbnail()) == null) {
                    str2 = "";
                }
                g11.l(str2).d(shapeableImageView);
                shapeableImageView.setOnClickListener(new d(this, uGCVideo, intRef));
            }
            String corner = uGCVideo.getCorner();
            if (corner == null) {
                CornerTextView cornerTextView = (CornerTextView) baseViewHolder.getViewOrNull(R$id.languageTag);
                if (cornerTextView != null) {
                    cornerTextView.setVisibility(4);
                }
            } else {
                baseViewHolder.setText(R$id.languageTag, (CharSequence) corner);
            }
            ImageView imageView = (ImageView) baseViewHolder.getViewOrNull(R$id.trending_grid_type_icon);
            if (imageView != null) {
                UGCVideoTypeKt.i(imageView, uGCVideo, (Integer) null, 4, (Object) null);
            }
            int i11 = R$id.trending_grid_time_text;
            Long duration = uGCVideo.getDuration();
            if (duration != null) {
                num = Integer.valueOf((int) duration.longValue());
            }
            baseViewHolder.setText(i11, (CharSequence) TimeUtilKt.a(num));
            baseViewHolder.setText(R$id.videoTitle, (CharSequence) uGCVideo.getTitle());
            if (uGCVideo.isVerticalImmStyle()) {
                list = CollectionsKt.q("special_#shorts_icon", Utils.a().getString(com.transsion.baseui.R$string.ugc_video_shorts), j.c(uGCVideo.getWatchNum(), k()));
            } else {
                list = CollectionsKt.q(j.c(uGCVideo.getWatchNum(), k()), TimeUtilKt.l(String.valueOf(uGCVideo.getPublishTime())));
            }
            baseViewHolder.setText(R$id.videoInfo, (CharSequence) q.e(list, k()));
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(List list, sj.b bVar, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, bVar, (i11 & 4) != 0 ? false : z10);
    }

    /* renamed from: B0 */
    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        int bindingAdapterPosition = baseViewHolder.getBindingAdapterPosition();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("曝光的位置position11: ");
        sb2.append(bindingAdapterPosition);
        sj.b bVar = this.G;
        if (bVar != null) {
            RecyclerView.m layoutManager = getRecyclerView().getLayoutManager();
            Intrinsics.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
            sj.b.j(bVar, (StaggeredGridLayoutManager) layoutManager, bindingAdapterPosition, true, false, 8, (Object) null);
        }
    }

    /* access modifiers changed from: protected */
    public int N1(List<? extends UGCVideo> list, int i11) {
        Intrinsics.h(list, "data");
        return 1;
    }

    public final void Q1(a aVar) {
        this.I = aVar;
        b bVar = new b(this.G, this.H);
        bVar.C(this.I);
        F1(bVar);
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(List<UGCVideo> list, sj.b bVar, boolean z10) {
        super(list);
        Intrinsics.h(list, "data");
        this.G = bVar;
        this.H = z10;
        F1(new b(bVar, z10));
    }
}
