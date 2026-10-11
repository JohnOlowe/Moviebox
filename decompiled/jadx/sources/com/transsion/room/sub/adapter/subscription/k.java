package com.transsion.room.sub.adapter.subscription;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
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
import com.tn.lib.widget.R$string;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.q;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.sub.bean.subscription.ItemTrending;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoInteractiveInfo;
import com.transsion.web.api.WebConstants;
import com.transsion.wrapperad.R$color;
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

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002+,B)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0014\u001a\u00020\u00122\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/transsion/room/sub/adapter/subscription/k;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/room/sub/bean/subscription/ItemTrending;", "Lr6/i;", "", "data", "Lsj/b;", "listExposureHelper", "", "showNumberTh", "<init>", "(Ljava/util/List;Lsj/b;Z)V", "Lcom/transsion/room/sub/adapter/subscription/a;", "itemClickListener", "", "Q1", "(Lcom/transsion/room/sub/adapter/subscription/a;)V", "", "", "position", "N1", "(Ljava/util/List;I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "z0", "(Landroid/view/ViewGroup;I)Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "G", "Lsj/b;", "H", "Z", "Landroid/widget/ImageView;", "I", "Landroid/widget/ImageView;", "mLikeImg", "J", "Lcom/transsion/room/sub/adapter/subscription/a;", "clickListener", "K", "a", "b", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class k extends BaseProviderMultiAdapter<ItemTrending> implements i {
    public static final a K = new a((DefaultConstructorMarker) null);
    private static final String L = "SubscriptionFeedAdapter";
    public static final int M = 1;
    private final sj.b G;
    private final boolean H;
    private ImageView I;
    private a J;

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
        private final sj.b f60528e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f60529f;

        /* renamed from: g  reason: collision with root package name */
        private final String f60530g = "/subscription/subscription";

        /* renamed from: h  reason: collision with root package name */
        private a f60531h;

        public b(sj.b bVar, boolean z10) {
            this.f60528e = bVar;
            this.f60529f = z10;
        }

        /* access modifiers changed from: private */
        public static final void G(b bVar, ItemTrending itemTrending, Ref.IntRef intRef, View view) {
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.no_network_toast);
                return;
            }
            a aVar = bVar.f60531h;
            if (aVar != null) {
                aVar.D(itemTrending.getContent().getVideo());
            }
            bVar.N(WebConstants.FIELD_ITEM, itemTrending, intRef.element);
        }

        /* access modifiers changed from: private */
        public static final void H(Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, BaseViewHolder baseViewHolder, b bVar, Ref.ObjectRef objectRef2, ItemTrending itemTrending, Ref.IntRef intRef, View view) {
            T t11;
            T t12;
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.no_network_toast);
                return;
            }
            boolean z10 = !booleanRef.element;
            booleanRef.element = z10;
            String str = null;
            if (z10) {
                Integer num = (Integer) objectRef.element;
                if (num != null) {
                    t12 = Integer.valueOf(num.intValue() + 1);
                } else {
                    t12 = null;
                }
                objectRef.element = t12;
            } else {
                Integer num2 = (Integer) objectRef.element;
                if (num2 != null) {
                    t11 = Integer.valueOf(num2.intValue() - 1);
                } else {
                    t11 = null;
                }
                objectRef.element = t11;
            }
            Integer num3 = (Integer) objectRef.element;
            if (num3 != null && num3.intValue() < 0) {
                objectRef.element = 0;
            }
            baseViewHolder.setText(R$id.likeText, (CharSequence) String.valueOf(objectRef.element));
            bVar.P(booleanRef.element, (AppCompatTextView) objectRef2.element);
            a.C0299a.f(lg.a.f27369a, k.L, "like 点击后状态 " + booleanRef.element, false, 4, (Object) null);
            a aVar = bVar.f60531h;
            if (aVar != null) {
                boolean z11 = booleanRef.element;
                UGCVideo video = itemTrending.getContent().getVideo();
                if (video != null) {
                    str = video.getUgcVideoId();
                }
                aVar.u(z11, String.valueOf(str));
            }
            bVar.N("like", itemTrending, intRef.element);
        }

        /* access modifiers changed from: private */
        public static final void I(b bVar, ItemTrending itemTrending, Ref.IntRef intRef, View view) {
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.no_network_toast);
                return;
            }
            a aVar = bVar.f60531h;
            if (aVar != null) {
                aVar.r(itemTrending.getContent().getVideo());
            }
            bVar.N("comment", itemTrending, intRef.element);
        }

        /* access modifiers changed from: private */
        public static final void J(b bVar, ItemTrending itemTrending, View view) {
            String str;
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.no_network_toast);
                return;
            }
            a aVar = bVar.f60531h;
            if (aVar != null) {
                UGCVideo video = itemTrending.getContent().getVideo();
                String str2 = null;
                if (video != null) {
                    str = video.getUgcVideoId();
                } else {
                    str = null;
                }
                UGCVideo video2 = itemTrending.getContent().getVideo();
                if (video2 != null) {
                    str2 = video2.getTitle();
                }
                aVar.H(str, str2);
            }
        }

        /* access modifiers changed from: private */
        public static final void K(b bVar, ItemTrending itemTrending, View view) {
            String str;
            UGCVideoCreator creator;
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.no_network_toast);
                return;
            }
            a aVar = bVar.f60531h;
            if (aVar != null) {
                UGCVideo video = itemTrending.getContent().getVideo();
                if (video == null || (creator = video.getCreator()) == null) {
                    str = null;
                } else {
                    str = creator.getUid();
                }
                aVar.b(str);
            }
        }

        /* access modifiers changed from: private */
        public static final void L(b bVar, ItemTrending itemTrending, Ref.IntRef intRef, View view) {
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.no_network_toast);
                return;
            }
            a aVar = bVar.f60531h;
            if (aVar != null) {
                aVar.D(itemTrending.getContent().getVideo());
            }
            bVar.N(WebConstants.FIELD_ITEM, itemTrending, intRef.element);
        }

        /* access modifiers changed from: private */
        public static final void M(b bVar, ItemTrending itemTrending, Ref.IntRef intRef, View view) {
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.no_network_toast);
                return;
            }
            a aVar = bVar.f60531h;
            if (aVar != null) {
                aVar.D(itemTrending.getContent().getVideo());
            }
            bVar.N(WebConstants.FIELD_ITEM, itemTrending, intRef.element);
        }

        private final void N(String str, ItemTrending itemTrending, int i11) {
            String str2;
            String str3;
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", str);
            UGCVideo video = itemTrending.getContent().getVideo();
            String str4 = null;
            if (video != null) {
                str2 = video.getOps();
            } else {
                str2 = null;
            }
            hashMap.put("ops", String.valueOf(str2));
            UGCVideo video2 = itemTrending.getContent().getVideo();
            if (video2 != null) {
                str3 = video2.getUgcVideoId();
            } else {
                str3 = null;
            }
            hashMap.put("content_id", String.valueOf(str3));
            hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
            UGCVideo video3 = itemTrending.getContent().getVideo();
            if (video3 != null) {
                str4 = video3.getSubjectId();
            }
            hashMap.put("refer_subject_id", String.valueOf(str4));
            hashMap.put("content_type", "ugc_video");
            com.transsion.baselib.helper.a.f52514a.b(this.f60530g, hashMap);
        }

        /* renamed from: F */
        public void b(BaseViewHolder baseViewHolder, ItemTrending itemTrending) {
            String str;
            Integer num;
            String str2;
            boolean z10;
            List list;
            String str3;
            boolean z11;
            T t11;
            UGCVideoInteractiveInfo interactiveInfo;
            UGCVideoInteractiveInfo interactiveInfo2;
            UGCVideoInteractiveInfo interactiveInfo3;
            String str4;
            Long l11;
            String str5;
            Long duration;
            String str6;
            UGCVideoCreator creator;
            String str7;
            String str8;
            Cover cover;
            Cover cover2;
            BaseViewHolder baseViewHolder2 = baseViewHolder;
            ItemTrending itemTrending2 = itemTrending;
            Intrinsics.h(baseViewHolder2, "holder");
            Intrinsics.h(itemTrending2, "feedItem");
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = baseViewHolder.getBindingAdapterPosition();
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder2.getViewOrNull(R$id.cover_image);
            String str9 = null;
            if (shapeableImageView != null) {
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                UGCVideo video = itemTrending.getContent().getVideo();
                if (video == null || (cover2 = video.getCover()) == null) {
                    str7 = null;
                } else {
                    str7 = cover2.getUrl();
                }
                f.b g11 = m11.g(str7);
                UGCVideo video2 = itemTrending.getContent().getVideo();
                if (video2 == null || (cover = video2.getCover()) == null || (str8 = cover.getThumbnail()) == null) {
                    str8 = "";
                }
                g11.l(str8).d(shapeableImageView);
                shapeableImageView.setOnClickListener(new l(this, itemTrending2, intRef));
            }
            UGCVideo video3 = itemTrending.getContent().getVideo();
            if (video3 != null) {
                str = video3.getCorner();
            } else {
                str = null;
            }
            if (str == null) {
                CornerTextView cornerTextView = (CornerTextView) baseViewHolder2.getViewOrNull(R$id.languageTag);
                if (cornerTextView != null) {
                    cornerTextView.setVisibility(4);
                }
            } else {
                baseViewHolder2.setText(R$id.languageTag, (CharSequence) str);
            }
            ShapeableImageView shapeableImageView2 = (ShapeableImageView) baseViewHolder2.getViewOrNull(R$id.publisherAvatar);
            if (shapeableImageView2 != null) {
                f.a aVar2 = f.f61182a;
                Context context2 = shapeableImageView2.getContext();
                Intrinsics.g(context2, "getContext(...)");
                f.b m12 = aVar2.m(context2);
                UGCVideo video4 = itemTrending.getContent().getVideo();
                if (video4 == null || (creator = video4.getCreator()) == null) {
                    str6 = null;
                } else {
                    str6 = creator.getAvatar();
                }
                m12.g(str6).i(R$color.white_20).d(shapeableImageView2);
                shapeableImageView2.setOnClickListener(new m(this, itemTrending2));
            }
            UGCVideo video5 = itemTrending.getContent().getVideo();
            ImageView imageView = (ImageView) baseViewHolder2.getViewOrNull(R$id.trending_grid_type_icon);
            if (!(imageView == null || video5 == null)) {
                UGCVideoTypeKt.i(imageView, video5, (Integer) null, 4, (Object) null);
            }
            int i11 = R$id.trending_grid_time_text;
            UGCVideo video6 = itemTrending.getContent().getVideo();
            if (video6 == null || (duration = video6.getDuration()) == null) {
                num = null;
            } else {
                num = Integer.valueOf((int) duration.longValue());
            }
            baseViewHolder2.setText(i11, (CharSequence) TimeUtilKt.a(num));
            int i12 = R$id.videoTitle;
            UGCVideo video7 = itemTrending.getContent().getVideo();
            if (video7 != null) {
                str2 = video7.getTitle();
            } else {
                str2 = null;
            }
            baseViewHolder2.setText(i12, (CharSequence) str2);
            TextView textView = (TextView) baseViewHolder2.getViewOrNull(R$id.videoTitle);
            if (textView != null) {
                textView.setOnClickListener(new n(this, itemTrending2, intRef));
            }
            TextView textView2 = (TextView) baseViewHolder2.getViewOrNull(R$id.videoInfo);
            if (textView2 != null) {
                textView2.setOnClickListener(new o(this, itemTrending2, intRef));
            }
            UGCVideo video8 = itemTrending.getContent().getVideo();
            if (video8 != null) {
                z10 = video8.isVerticalImmStyle();
            } else {
                z10 = false;
            }
            if (z10) {
                String string = Utils.a().getString(com.transsion.baseui.R$string.ugc_video_shorts);
                UGCVideo video9 = itemTrending.getContent().getVideo();
                if (video9 != null) {
                    str5 = video9.getWatchNum();
                } else {
                    str5 = null;
                }
                list = CollectionsKt.q("special_#shorts_icon", string, j.c(str5, k()));
            } else {
                UGCVideo video10 = itemTrending.getContent().getVideo();
                if (video10 != null) {
                    str4 = video10.getWatchNum();
                } else {
                    str4 = null;
                }
                String c11 = j.c(str4, k());
                UGCVideo video11 = itemTrending.getContent().getVideo();
                if (video11 != null) {
                    l11 = video11.getPublishTime();
                } else {
                    l11 = null;
                }
                Intrinsics.e(l11);
                list = CollectionsKt.q(c11, TimeUtilKt.k(l11.longValue()));
            }
            baseViewHolder2.setText(R$id.videoInfo, (CharSequence) q.e(list, k()));
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = baseViewHolder2.getView(R$id.likeText);
            UGCVideo video12 = itemTrending.getContent().getVideo();
            if (video12 == null || (interactiveInfo3 = video12.getInteractiveInfo()) == null) {
                str3 = null;
            } else {
                str3 = interactiveInfo3.getLikeNum();
            }
            a.C0299a aVar3 = lg.a.f27369a;
            a.C0299a.f(aVar3, k.L, "likeNumber的数量: " + str3, false, 4, (Object) null);
            UGCVideo video13 = itemTrending.getContent().getVideo();
            if (video13 == null || (interactiveInfo2 = video13.getInteractiveInfo()) == null) {
                z11 = false;
            } else {
                z11 = Intrinsics.c(interactiveInfo2.getHasLike(), Boolean.TRUE);
            }
            P(z11, (AppCompatTextView) objectRef.element);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = z11;
            a.C0299a.f(aVar3, k.L, "like 初始状态 " + z11, false, 4, (Object) null);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            if (str3 != null) {
                t11 = Integer.valueOf(Integer.parseInt(str3));
            } else {
                t11 = null;
            }
            objectRef2.element = t11;
            if (t11 != null && t11.intValue() < 0) {
                objectRef2.element = 0;
            }
            baseViewHolder2.setText(R$id.likeText, (CharSequence) String.valueOf(objectRef2.element));
            ((AppCompatTextView) objectRef.element).setOnClickListener(new p(booleanRef, objectRef2, baseViewHolder, this, objectRef, itemTrending, intRef));
            int i13 = R$id.commentImg;
            UGCVideo video14 = itemTrending.getContent().getVideo();
            if (!(video14 == null || (interactiveInfo = video14.getInteractiveInfo()) == null)) {
                str9 = interactiveInfo.getCommentNum();
            }
            baseViewHolder2.setText(i13, (CharSequence) str9);
            ((AppCompatTextView) baseViewHolder2.getView(R$id.commentImg)).setOnClickListener(new q(this, itemTrending2, intRef));
            ((AppCompatTextView) baseViewHolder2.getView(R$id.shareImg)).setOnClickListener(new r(this, itemTrending2));
        }

        public final void O(a aVar) {
            this.f60531h = aVar;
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
    public /* synthetic */ k(List list, sj.b bVar, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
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
    public int N1(List<ItemTrending> list, int i11) {
        Intrinsics.h(list, "data");
        return 1;
    }

    public final void Q1(a aVar) {
        this.J = aVar;
        b bVar = new b(this.G, this.H);
        bVar.O(this.J);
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
    public k(List<ItemTrending> list, sj.b bVar, boolean z10) {
        super(list);
        Intrinsics.h(list, "data");
        this.G = bVar;
        this.H = z10;
    }
}
