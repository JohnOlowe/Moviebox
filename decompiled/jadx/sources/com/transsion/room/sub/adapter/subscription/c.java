package com.transsion.room.sub.adapter.subscription;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.view.CornerTextView;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.q;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.R$string;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoInteractiveInfo;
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

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002'(B)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0014\u001a\u00020\u00122\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006)"}, d2 = {"Lcom/transsion/room/sub/adapter/subscription/c;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "Lr6/i;", "", "data", "Lsj/b;", "listExposureHelper", "", "showNumberTh", "<init>", "(Ljava/util/List;Lsj/b;Z)V", "Lcom/transsion/room/sub/adapter/subscription/a;", "itemClickListener", "", "Q1", "(Lcom/transsion/room/sub/adapter/subscription/a;)V", "", "", "position", "N1", "(Ljava/util/List;I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "z0", "(Landroid/view/ViewGroup;I)Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "G", "Lsj/b;", "H", "Z", "I", "Lcom/transsion/room/sub/adapter/subscription/a;", "clickListener", "J", "a", "b", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class c extends BaseProviderMultiAdapter<UGCVideo> implements i {
    public static final a J = new a((DefaultConstructorMarker) null);
    private static final String K = "SubscriptionFeedAdapter";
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
        private final sj.b f60502e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f60503f;

        /* renamed from: g  reason: collision with root package name */
        private a f60504g;

        public b(sj.b bVar, boolean z10) {
            this.f60502e = bVar;
            this.f60503f = z10;
        }

        /* access modifiers changed from: private */
        public static final void G(b bVar, UGCVideo uGCVideo, Ref.IntRef intRef, View view) {
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.base_net_err);
                return;
            }
            a aVar = bVar.f60504g;
            if (aVar != null) {
                aVar.a(uGCVideo);
            }
            bVar.N(WebConstants.FIELD_ITEM, uGCVideo, intRef.element);
        }

        /* access modifiers changed from: private */
        public static final void H(Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, BaseViewHolder baseViewHolder, b bVar, Ref.ObjectRef objectRef2, UGCVideo uGCVideo, Ref.IntRef intRef, View view) {
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_toast);
                return;
            }
            boolean z10 = !booleanRef.element;
            booleanRef.element = z10;
            T t11 = null;
            if (z10) {
                Integer num = (Integer) objectRef.element;
                if (num != null) {
                    t11 = Integer.valueOf(num.intValue() + 1);
                }
                objectRef.element = t11;
            } else {
                Integer num2 = (Integer) objectRef.element;
                if (num2 != null) {
                    t11 = Integer.valueOf(num2.intValue() - 1);
                }
                objectRef.element = t11;
            }
            Integer num3 = (Integer) objectRef.element;
            if (num3 != null && num3.intValue() < 0) {
                objectRef.element = 0;
            }
            baseViewHolder.setText(R$id.likeText, (CharSequence) String.valueOf(objectRef.element));
            bVar.P(booleanRef.element, (AppCompatTextView) objectRef2.element);
            a.C0299a.f(lg.a.f27369a, c.K, "like 点击后状态 " + booleanRef.element, false, 4, (Object) null);
            a aVar = bVar.f60504g;
            if (aVar != null) {
                aVar.u(booleanRef.element, String.valueOf(uGCVideo.getUgcVideoId()));
            }
            bVar.N("like", uGCVideo, intRef.element);
        }

        /* access modifiers changed from: private */
        public static final void I(b bVar, UGCVideo uGCVideo, Ref.IntRef intRef, View view) {
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_toast);
                return;
            }
            a aVar = bVar.f60504g;
            if (aVar != null) {
                aVar.r(uGCVideo);
            }
            bVar.N("comment", uGCVideo, intRef.element);
        }

        /* access modifiers changed from: private */
        public static final void J(b bVar, UGCVideo uGCVideo, View view) {
            a aVar;
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_toast);
            } else if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500) && (aVar = bVar.f60504g) != null) {
                aVar.H(uGCVideo.getUgcVideoId(), uGCVideo.getTitle());
            }
        }

        /* access modifiers changed from: private */
        public static final void K(b bVar, UGCVideo uGCVideo, View view) {
            String str;
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.base_net_err);
                return;
            }
            a aVar = bVar.f60504g;
            if (aVar != null) {
                UGCVideoCreator creator = uGCVideo.getCreator();
                if (creator != null) {
                    str = creator.getUid();
                } else {
                    str = null;
                }
                aVar.b(str);
            }
        }

        /* access modifiers changed from: private */
        public static final void L(b bVar, UGCVideo uGCVideo, Ref.IntRef intRef, View view) {
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.base_net_err);
                return;
            }
            a aVar = bVar.f60504g;
            if (aVar != null) {
                aVar.a(uGCVideo);
            }
            bVar.N(WebConstants.FIELD_ITEM, uGCVideo, intRef.element);
        }

        /* access modifiers changed from: private */
        public static final void M(b bVar, UGCVideo uGCVideo, Ref.IntRef intRef, View view) {
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.base_net_err);
                return;
            }
            a aVar = bVar.f60504g;
            if (aVar != null) {
                aVar.a(uGCVideo);
            }
            bVar.N(WebConstants.FIELD_ITEM, uGCVideo, intRef.element);
        }

        private final void N(String str, UGCVideo uGCVideo, int i11) {
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", str);
            hashMap.put("ops", String.valueOf(uGCVideo.getOps()));
            hashMap.put("content_id", String.valueOf(uGCVideo.getUgcVideoId()));
            hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
            hashMap.put("refer_subject_id", String.valueOf(uGCVideo.getSubjectId()));
            hashMap.put("content_type", "ugc_video");
            com.transsion.baselib.helper.a.f52514a.b("/subscription/subscription", hashMap);
        }

        /* renamed from: F */
        public void b(BaseViewHolder baseViewHolder, UGCVideo uGCVideo) {
            Integer num;
            List list;
            String str;
            boolean z10;
            T t11;
            String str2;
            String thumbnail;
            String str3;
            String str4;
            BaseViewHolder baseViewHolder2 = baseViewHolder;
            UGCVideo uGCVideo2 = uGCVideo;
            Intrinsics.h(baseViewHolder2, "holder");
            Intrinsics.h(uGCVideo2, "feedItem");
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = baseViewHolder.getBindingAdapterPosition();
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder2.getViewOrNull(R$id.cover_image);
            String str5 = "";
            String str6 = null;
            if (shapeableImageView != null) {
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                Cover cover = uGCVideo.getCover();
                if (cover != null) {
                    str3 = cover.getUrl();
                } else {
                    str3 = null;
                }
                f.b g11 = m11.g(str3);
                Cover cover2 = uGCVideo.getCover();
                if (cover2 == null || (str4 = cover2.getThumbnail()) == null) {
                    str4 = str5;
                }
                g11.l(str4).d(shapeableImageView);
                shapeableImageView.setOnClickListener(new d(this, uGCVideo2, intRef));
            }
            String corner = uGCVideo.getCorner();
            if (corner == null) {
                CornerTextView cornerTextView = (CornerTextView) baseViewHolder2.getViewOrNull(R$id.languageTag);
                if (cornerTextView != null) {
                    cornerTextView.setVisibility(4);
                }
            } else {
                baseViewHolder2.setText(R$id.languageTag, (CharSequence) corner);
            }
            ShapeableImageView shapeableImageView2 = (ShapeableImageView) baseViewHolder2.getViewOrNull(R$id.publisherAvatar);
            if (shapeableImageView2 != null) {
                f.a aVar2 = f.f61182a;
                Context context2 = shapeableImageView2.getContext();
                Intrinsics.g(context2, "getContext(...)");
                f.b m12 = aVar2.m(context2);
                UGCVideoCreator creator = uGCVideo.getCreator();
                if (creator != null) {
                    str2 = creator.getAvatar();
                } else {
                    str2 = null;
                }
                f.b g12 = m12.g(str2);
                Cover cover3 = uGCVideo.getCover();
                if (!(cover3 == null || (thumbnail = cover3.getThumbnail()) == null)) {
                    str5 = thumbnail;
                }
                g12.l(str5).d(shapeableImageView2);
                shapeableImageView2.setOnClickListener(new e(this, uGCVideo2));
            }
            ImageView imageView = (ImageView) baseViewHolder2.getViewOrNull(R$id.trending_grid_type_icon);
            if (imageView != null) {
                UGCVideoTypeKt.i(imageView, uGCVideo2, (Integer) null, 4, (Object) null);
            }
            int i11 = R$id.trending_grid_time_text;
            Long duration = uGCVideo.getDuration();
            if (duration != null) {
                num = Integer.valueOf((int) duration.longValue());
            } else {
                num = null;
            }
            baseViewHolder2.setText(i11, (CharSequence) TimeUtilKt.a(num));
            baseViewHolder2.setText(R$id.videoTitle, (CharSequence) uGCVideo.getTitle());
            TextView textView = (TextView) baseViewHolder2.getViewOrNull(R$id.videoTitle);
            if (textView != null) {
                textView.setOnClickListener(new f(this, uGCVideo2, intRef));
            }
            TextView textView2 = (TextView) baseViewHolder2.getViewOrNull(R$id.videoInfo);
            if (textView2 != null) {
                textView2.setOnClickListener(new g(this, uGCVideo2, intRef));
            }
            if (uGCVideo.isVerticalImmStyle()) {
                list = CollectionsKt.q("special_#shorts_icon", Utils.a().getString(com.transsion.baseui.R$string.ugc_video_shorts), j.c(uGCVideo.getWatchNum(), k()));
            } else {
                String c11 = j.c(uGCVideo.getWatchNum(), k());
                Long publishTime = uGCVideo.getPublishTime();
                Intrinsics.e(publishTime);
                list = CollectionsKt.q(c11, TimeUtilKt.k(publishTime.longValue()));
            }
            baseViewHolder2.setText(R$id.videoInfo, (CharSequence) q.e(list, k()));
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = baseViewHolder2.getView(R$id.likeText);
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) baseViewHolder2.getView(R$id.likeLayout);
            UGCVideoInteractiveInfo interactiveInfo = uGCVideo.getInteractiveInfo();
            if (interactiveInfo != null) {
                str = interactiveInfo.getLikeNum();
            } else {
                str = null;
            }
            a.C0299a aVar3 = lg.a.f27369a;
            a.C0299a.f(aVar3, c.K, "likeNumber的数量: " + str, false, 4, (Object) null);
            UGCVideoInteractiveInfo interactiveInfo2 = uGCVideo.getInteractiveInfo();
            if (interactiveInfo2 != null) {
                z10 = Intrinsics.c(interactiveInfo2.getHasLike(), Boolean.TRUE);
            } else {
                z10 = false;
            }
            P(z10, (AppCompatTextView) objectRef.element);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = z10;
            a.C0299a.f(aVar3, c.K, "like 初始状态 " + z10, false, 4, (Object) null);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            if (str != null) {
                t11 = Integer.valueOf(Integer.parseInt(str));
            } else {
                t11 = null;
            }
            objectRef2.element = t11;
            if (t11 != null && t11.intValue() < 0) {
                objectRef2.element = 0;
            }
            baseViewHolder2.setText(R$id.likeText, (CharSequence) String.valueOf(objectRef2.element));
            linearLayoutCompat.setOnClickListener(new h(booleanRef, objectRef2, baseViewHolder, this, objectRef, uGCVideo, intRef));
            int i12 = R$id.commentImg;
            UGCVideoInteractiveInfo interactiveInfo3 = uGCVideo.getInteractiveInfo();
            if (interactiveInfo3 != null) {
                str6 = interactiveInfo3.getCommentNum();
            }
            baseViewHolder2.setText(i12, (CharSequence) str6);
            ((LinearLayoutCompat) baseViewHolder2.getView(R$id.commentLayout)).setOnClickListener(new i(this, uGCVideo2, intRef));
            ((LinearLayoutCompat) baseViewHolder2.getView(R$id.shareLayout)).setOnClickListener(new j(this, uGCVideo2));
        }

        public final void O(a aVar) {
            this.f60504g = aVar;
        }

        public final void P(boolean z10, AppCompatTextView appCompatTextView) {
            int i11;
            Intrinsics.h(appCompatTextView, "imageLikes");
            if (z10) {
                i11 = R$drawable.base_ic_ugc_post_like_selected;
            } else {
                i11 = R$drawable.base_ic_ugc_post_like;
            }
            appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(androidx.core.content.b.getDrawable(k(), i11), (Drawable) null, (Drawable) null, (Drawable) null);
        }

        public int l() {
            return 1;
        }

        public int m() {
            return R$layout.item_feed;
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
        sj.b bVar = this.G;
        if (bVar != null) {
            RecyclerView.m layoutManager = getRecyclerView().getLayoutManager();
            Intrinsics.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            sj.b.j(bVar, (LinearLayoutManager) layoutManager, bindingAdapterPosition, true, false, 8, (Object) null);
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
        bVar.O(this.I);
        F1(bVar);
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    /* renamed from: z0 */
    public BaseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        return super.onCreateViewHolder(viewGroup, i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(List<UGCVideo> list, sj.b bVar, boolean z10) {
        super(list);
        Intrinsics.h(list, "data");
        this.G = bVar;
        this.H = z10;
    }
}
