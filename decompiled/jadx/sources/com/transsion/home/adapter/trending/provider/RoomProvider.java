package com.transsion.home.adapter.trending.provider;

import ak.k;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.TnTextView;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.exposure.ExposureType;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RoomEntranceResponse;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.viewmodel.TrendingViewModel;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.room.helper.l;
import com.transsion.web.api.WebConstants;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import ej.f;
import gl.h0;
import gl.i0;
import hj.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import lg.a;

/* compiled from: source */
public final class RoomProvider extends BaseItemProvider {

    /* renamed from: p  reason: collision with root package name */
    public static final a f53793p = new a((DefaultConstructorMarker) null);

    /* renamed from: q  reason: collision with root package name */
    public static final int f53794q = 8;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public static final String f53795r = "TrendingRoom";
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public static final String f53796s = "Trending";
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final String f53797t = "room_home_recommend";
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public static final ConfigBean f53798u = sm.f.f2508c.a().c("room_entrance_enable", true);

    /* renamed from: e  reason: collision with root package name */
    private final BaseHomeSubFragment f53799e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final TrendingViewModel f53800f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f53801g;

    /* renamed from: h  reason: collision with root package name */
    private sj.b f53802h;

    /* renamed from: i  reason: collision with root package name */
    private sj.b f53803i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final String f53804j = i.f61672a.i();

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f53805k = LazyKt.b(new r());

    /* renamed from: l  reason: collision with root package name */
    private final e f53806l = new e();

    /* renamed from: m  reason: collision with root package name */
    private final d f53807m = new d(this);

    /* renamed from: n  reason: collision with root package name */
    private final Lazy f53808n = LazyKt.b(new s());

    /* renamed from: o  reason: collision with root package name */
    private final Lazy f53809o = LazyKt.b(new t());

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u000f\u0010B\u001b\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/transsion/home/adapter/trending/provider/RoomProvider$PostAdapter;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "", "pageFrom", "Laq/i;", "trendingRoomsViewModel", "<init>", "(Ljava/lang/String;Laq/i;)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "PostItemProvider", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class PostAdapter extends BaseProviderMultiAdapter<PostSubjectItem> {
        public static final int G = 8;

        /* compiled from: source */
        public static final class PostItemProvider extends BaseItemProvider {

            /* renamed from: e  reason: collision with root package name */
            private final String f53810e;

            /* renamed from: f  reason: collision with root package name */
            private final aq.i f53811f;

            /* renamed from: g  reason: collision with root package name */
            private final int f53812g = a0.a((((float) (a0.b((float) RangesKt.i(y.e(), y.c())) - 60)) * 1.0f) / ((float) 3));

            /* renamed from: h  reason: collision with root package name */
            private final int f53813h = dk.a.b(112);

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/transsion/home/adapter/trending/provider/RoomProvider$PostAdapter$PostItemProvider$PostItemVH;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lgl/i0;", "viewBinding", "<init>", "(Lgl/i0;)V", "a", "Lgl/i0;", "f", "()Lgl/i0;", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
            /* compiled from: source */
            public static final class PostItemVH extends BaseViewHolder {

                /* renamed from: a  reason: collision with root package name */
                private final i0 f53814a;

                /* JADX WARNING: Illegal instructions before constructor call */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public PostItemVH(gl.i0 r3) {
                    /*
                        r2 = this;
                        java.lang.String r0 = "viewBinding"
                        kotlin.jvm.internal.Intrinsics.h(r3, r0)
                        com.noober.background.view.BLConstraintLayout r0 = r3.b()
                        java.lang.String r1 = "getRoot(...)"
                        kotlin.jvm.internal.Intrinsics.g(r0, r1)
                        r2.<init>(r0)
                        r2.f53814a = r3
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.trending.provider.RoomProvider.PostAdapter.PostItemProvider.PostItemVH.<init>(gl.i0):void");
                }

                public final i0 f() {
                    return this.f53814a;
                }
            }

            public PostItemProvider(String str, aq.i iVar) {
                Intrinsics.h(iVar, "trendingRoomsViewModel");
                this.f53810e = str;
                this.f53811f = iVar;
            }

            /* access modifiers changed from: private */
            public static final void B(PostItemProvider postItemProvider, PostSubjectItem postSubjectItem, PostItemVH postItemVH, View view) {
                postItemProvider.E(postSubjectItem, postItemVH.getAdapterPosition());
            }

            /* access modifiers changed from: private */
            public static final void C(PostSubjectItem postSubjectItem, View view) {
                String str;
                Group group = postSubjectItem.getGroup();
                if (group != null) {
                    str = group.getGroupId();
                } else {
                    str = null;
                }
                Navigator.x(TheRouter.c("/room/detail").K("id", str).z("need_start_room_home", false), view.getContext(), (bg.c) null, 2, (Object) null);
                l.f60486a.c(RoomProvider.f53796s, RoomProvider.f53797t, postSubjectItem);
            }

            private final void E(PostSubjectItem postSubjectItem, int i11) {
                com.transsion.postdetail.helper.a.z(com.transsion.postdetail.helper.a.f57755a, this.f53810e, RoomProvider.f53796s, "", i11, WebConstants.FIELD_ITEM, postSubjectItem, (String) null, 64, (Object) null);
                aq.h.k(aq.h.f50200a, postSubjectItem, postSubjectItem.getOps(), RoomProvider.f53796s, false, 8, (Object) null);
            }

            /* renamed from: A */
            public void b(BaseViewHolder baseViewHolder, PostSubjectItem postSubjectItem) {
                String str;
                int i11;
                String str2;
                Pair pair;
                int i12;
                String avatar;
                CharSequence charSequence;
                String str3;
                String str4;
                Cover cover;
                FirstFrame firstFrame;
                Cover cover2;
                String str5;
                String str6;
                List<Image> image;
                Image image2;
                List<Image> image3;
                Image image4;
                Intrinsics.h(baseViewHolder, "helper");
                Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
                PostItemVH postItemVH = (PostItemVH) baseViewHolder;
                postItemVH.itemView.setOnClickListener(new x(this, postSubjectItem, postItemVH));
                AppCompatImageView appCompatImageView = postItemVH.f().f61431e;
                Intrinsics.g(appCompatImageView, "ivVideoPlay");
                Media media = postSubjectItem.getMedia();
                String str7 = null;
                if (media != null) {
                    str = media.getMediaType();
                } else {
                    str = null;
                }
                MediaType mediaType = MediaType.VIDEO;
                int i13 = 8;
                if (Intrinsics.c(str, mediaType.getValue())) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                appCompatImageView.setVisibility(i11);
                Media media2 = postSubjectItem.getMedia();
                if (media2 != null) {
                    str2 = media2.getMediaType();
                } else {
                    str2 = null;
                }
                String str8 = "";
                if (Intrinsics.c(str2, MediaType.IMAGE.getValue())) {
                    Media media3 = postSubjectItem.getMedia();
                    if (media3 == null || (image3 = media3.getImage()) == null || (image4 = (Image) CollectionsKt.k0(image3)) == null) {
                        str5 = null;
                    } else {
                        str5 = image4.getUrl();
                    }
                    Media media4 = postSubjectItem.getMedia();
                    if (media4 == null || (image = media4.getImage()) == null || (image2 = (Image) CollectionsKt.k0(image)) == null) {
                        str6 = null;
                    } else {
                        str6 = image2.getThumbnail();
                    }
                    pair = new Pair(str5, str6);
                } else if (Intrinsics.c(str2, mediaType.getValue())) {
                    Media media5 = postSubjectItem.getMedia();
                    if (media5 == null || (cover2 = media5.getCover()) == null || (str3 = cover2.getUrl()) == null) {
                        Media media6 = postSubjectItem.getMedia();
                        if (media6 == null || (firstFrame = media6.getFirstFrame()) == null) {
                            str3 = null;
                        } else {
                            str3 = firstFrame.getUrl();
                        }
                    }
                    Media media7 = postSubjectItem.getMedia();
                    if (media7 == null || (cover = media7.getCover()) == null || (str4 = cover.getThumbnail()) == null) {
                        str4 = str8;
                    }
                    pair = new Pair(str3, str4);
                } else {
                    pair = null;
                }
                if (pair == null || (charSequence = (CharSequence) pair.getFirst()) == null || charSequence.length() == 0) {
                    ShapeableImageView shapeableImageView = postItemVH.f().f61429c;
                    Intrinsics.g(shapeableImageView, "ivCover");
                    jg.c.g(shapeableImageView);
                } else {
                    ShapeableImageView shapeableImageView2 = postItemVH.f().f61429c;
                    Intrinsics.g(shapeableImageView2, "ivCover");
                    jg.c.k(shapeableImageView2);
                    f.b m11 = ej.f.f61182a.m(k());
                    Object first = pair.getFirst();
                    Intrinsics.e(first);
                    f.b g11 = m11.g((String) first);
                    String str9 = (String) pair.getSecond();
                    if (str9 == null) {
                        str9 = str8;
                    }
                    f.b l11 = g11.l(str9);
                    ShapeableImageView shapeableImageView3 = postItemVH.f().f61429c;
                    Intrinsics.g(shapeableImageView3, "ivCover");
                    l11.d(shapeableImageView3);
                }
                a aVar = RoomProvider.f53793p;
                if (!aVar.a()) {
                    TnTextView tnTextView = postItemVH.f().f61432f;
                    Group group = postSubjectItem.getGroup();
                    if (group != null) {
                        str7 = group.getName();
                    }
                    tnTextView.setText(str7);
                    f.b m12 = ej.f.f61182a.m(k());
                    Group group2 = postSubjectItem.getGroup();
                    if (!(group2 == null || (avatar = group2.getAvatar()) == null)) {
                        str8 = avatar;
                    }
                    f.b c11 = m12.g(str8).m(dk.a.b(24)).c(dk.a.b(24));
                    ShapeableImageView shapeableImageView4 = postItemVH.f().f61430d;
                    Intrinsics.g(shapeableImageView4, "ivRoomCover");
                    c11.d(shapeableImageView4);
                    postItemVH.f().f61433g.setOnClickListener(new y(postSubjectItem));
                }
                androidx.constraintlayout.widget.Group group3 = postItemVH.f().f61428b;
                if (!aVar.a()) {
                    i13 = 0;
                }
                group3.setVisibility(i13);
                ViewGroup.LayoutParams layoutParams = postItemVH.f().b().getLayoutParams();
                if (aVar.a()) {
                    i12 = 182;
                } else {
                    i12 = 168;
                }
                layoutParams.height = dk.a.b(i12);
            }

            /* renamed from: D */
            public PostItemVH r(ViewGroup viewGroup, int i11) {
                Intrinsics.h(viewGroup, "parent");
                i0 c11 = i0.c(LayoutInflater.from(k()), viewGroup, false);
                Intrinsics.g(c11, "inflate(...)");
                c11.b().getLayoutParams().width = this.f53812g;
                return new PostItemVH(c11);
            }

            public int l() {
                return 1;
            }

            public int m() {
                return R$layout.item_adapter_room_entrance_post;
            }
        }

        /* compiled from: source */
        public static final class a extends BaseItemProvider {

            /* renamed from: e  reason: collision with root package name */
            private final String f53815e;

            /* renamed from: f  reason: collision with root package name */
            private final int f53816f;

            public a() {
                this((String) null, 1, (DefaultConstructorMarker) null);
            }

            /* access modifiers changed from: private */
            public static final void A(a aVar, BaseViewHolder baseViewHolder, PostSubjectItem postSubjectItem, View view) {
                com.transsion.postdetail.helper.a.z(com.transsion.postdetail.helper.a.f57755a, aVar.f53815e, RoomProvider.f53796s, "", baseViewHolder.getBindingAdapterPosition(), WebConstants.FIELD_ITEM, postSubjectItem, (String) null, 64, (Object) null);
                i.f61672a.p(RoomProvider.f53796s, MapsKt.m(TuplesKt.a(WebConstants.PAGE_FROM, aVar.f53815e), TuplesKt.a("module_name", "item_post_more")));
                aq.h.i(aq.h.f50200a, (String) null, (String) null, RoomProvider.f53796s, false, 11, (Object) null);
            }

            public int l() {
                return 2;
            }

            public int m() {
                return R$layout.item_adapter_room_entrance_post_more;
            }

            public BaseViewHolder r(ViewGroup viewGroup, int i11) {
                Intrinsics.h(viewGroup, "parent");
                BaseViewHolder r11 = super.r(viewGroup, i11);
                r11.itemView.getLayoutParams().width = this.f53816f;
                return r11;
            }

            /* renamed from: z */
            public void b(BaseViewHolder baseViewHolder, PostSubjectItem postSubjectItem) {
                int i11;
                Intrinsics.h(baseViewHolder, "helper");
                Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
                baseViewHolder.itemView.setOnClickListener(new w(this, baseViewHolder, postSubjectItem));
                ViewGroup.LayoutParams layoutParams = baseViewHolder.getView(R$id.root_view).getLayoutParams();
                if (RoomProvider.f53793p.a()) {
                    i11 = 182;
                } else {
                    i11 = 168;
                }
                layoutParams.height = dk.a.b(i11);
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ a(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : str);
            }

            public a(String str) {
                this.f53815e = str;
                this.f53816f = a0.a((((float) (a0.b((float) RangesKt.i(y.e(), y.c())) - 60)) * 1.0f) / ((float) 3));
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ PostAdapter(String str, aq.i iVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, iVar);
        }

        /* access modifiers changed from: protected */
        public int N1(List<PostSubjectItem> list, int i11) {
            Intrinsics.h(list, "data");
            if (list.get(i11).isMore()) {
                return 2;
            }
            return 1;
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public PostAdapter(String str, aq.i iVar) {
            super((List) null, 1, (DefaultConstructorMarker) null);
            Intrinsics.h(iVar, "trendingRoomsViewModel");
            F1(new PostItemProvider(str, iVar));
            F1(new a(str));
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/transsion/home/adapter/trending/provider/RoomProvider$RoomAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "Lcom/transsion/home/adapter/trending/provider/RoomProvider$RoomAdapter$RoomItemVH;", "<init>", "()V", "Landroid/view/View;", "view", "item", "", "F1", "(Landroid/view/View;Lcom/transsion/moviedetailapi/bean/RoomItem;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "E1", "(Landroid/view/ViewGroup;I)Lcom/transsion/home/adapter/trending/provider/RoomProvider$RoomAdapter$RoomItemVH;", "holder", "C1", "(Lcom/transsion/home/adapter/trending/provider/RoomProvider$RoomAdapter$RoomItemVH;Lcom/transsion/moviedetailapi/bean/RoomItem;)V", "F", "I", "coverSize", "RoomItemVH", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class RoomAdapter extends BaseQuickAdapter {
        public static final int G = 8;
        private final int F = dk.a.b(52);

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/transsion/home/adapter/trending/provider/RoomProvider$RoomAdapter$RoomItemVH;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lgl/h0;", "viewBinding", "<init>", "(Lgl/h0;)V", "a", "Lgl/h0;", "f", "()Lgl/h0;", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        /* compiled from: source */
        public static final class RoomItemVH extends BaseViewHolder {

            /* renamed from: a  reason: collision with root package name */
            private final h0 f53817a;

            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public RoomItemVH(gl.h0 r3) {
                /*
                    r2 = this;
                    java.lang.String r0 = "viewBinding"
                    kotlin.jvm.internal.Intrinsics.h(r3, r0)
                    androidx.constraintlayout.widget.ConstraintLayout r0 = r3.getRoot()
                    java.lang.String r1 = "getRoot(...)"
                    kotlin.jvm.internal.Intrinsics.g(r0, r1)
                    r2.<init>(r0)
                    r2.f53817a = r3
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.trending.provider.RoomProvider.RoomAdapter.RoomItemVH.<init>(gl.h0):void");
            }

            public final h0 f() {
                return this.f53817a;
            }
        }

        public RoomAdapter() {
            super(R$layout.item_adapter_room_entrance_group, (List) null, 2, (DefaultConstructorMarker) null);
        }

        /* access modifiers changed from: private */
        public static final void D1(RoomAdapter roomAdapter, RoomItem roomItem, View view) {
            Intrinsics.e(view);
            roomAdapter.F1(view, roomItem);
        }

        private final void F1(View view, RoomItem roomItem) {
            roomItem.setNewPostCount(0L);
            l.f60486a.g(RoomProvider.f53796s, RoomProvider.f53797t, roomItem);
            Navigator.x(TheRouter.c("/room/detail").K("id", roomItem.getGroupId()).z("need_start_room_home", false), view.getContext(), (bg.c) null, 2, (Object) null);
        }

        /* access modifiers changed from: protected */
        /* renamed from: C1 */
        public void F(RoomItemVH roomItemVH, RoomItem roomItem) {
            String str;
            Intrinsics.h(roomItemVH, "holder");
            Intrinsics.h(roomItem, WebConstants.FIELD_ITEM);
            roomItemVH.itemView.setOnClickListener(new z(this, roomItem));
            roomItemVH.f().f61415e.setText(roomItem.getName());
            if (roomItem.getUserCount() != null) {
                Long userCount = roomItem.getUserCount();
                Intrinsics.e(userCount);
                str = k.d(userCount.longValue());
            } else {
                str = "0";
            }
            roomItemVH.f().f61414d.setText(str);
            String avatar = roomItem.getAvatar();
            if (avatar != null) {
                f.b c11 = ej.f.f61182a.m(getContext()).g(avatar).m(this.F).c(this.F);
                ShapeableImageView shapeableImageView = roomItemVH.f().f61413c;
                Intrinsics.g(shapeableImageView, "ivCover");
                c11.d(shapeableImageView);
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: E1 */
        public RoomItemVH y0(ViewGroup viewGroup, int i11) {
            Intrinsics.h(viewGroup, "parent");
            h0 c11 = h0.c(LayoutInflater.from(getContext()), viewGroup, false);
            Intrinsics.g(c11, "inflate(...)");
            return new RoomItemVH(c11);
        }
    }

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            String str;
            ConfigBean b11 = b();
            if (b11 != null) {
                str = b11.getValue();
            } else {
                str = null;
            }
            return Intrinsics.c(str, "true");
        }

        public final ConfigBean b() {
            return RoomProvider.f53798u;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomAdapter f53818a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RoomProvider f53819b;

        b(RoomAdapter roomAdapter, RoomProvider roomProvider) {
            this.f53818a = roomAdapter;
            this.f53819b = roomProvider;
        }

        public void a(int i11, long j11, View view) {
            RoomAdapter roomAdapter = this.f53818a;
            RoomProvider roomProvider = this.f53819b;
            try {
                Result.Companion companion = Result.Companion;
                a.C0299a aVar = lg.a.f27369a;
                String I = RoomProvider.f53795r;
                a.C0299a.r(aVar, I, new String[]{"1----------room report, position:" + i11 + ", duration:" + j11}, false, 4, (Object) null);
                RoomItem roomItem = (RoomItem) roomAdapter.f0(i11);
                if (roomItem != null) {
                    l.f60486a.i(roomProvider.f53804j, RoomProvider.f53796s, i11, j11, roomItem);
                }
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    /* compiled from: source */
    public static final class c implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PostAdapter f53820a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RoomProvider f53821b;

        c(PostAdapter postAdapter, RoomProvider roomProvider) {
            this.f53820a = postAdapter;
            this.f53821b = roomProvider;
        }

        public void a(int i11, long j11, View view) {
            int i12 = i11;
            PostAdapter postAdapter = this.f53820a;
            RoomProvider roomProvider = this.f53821b;
            try {
                Result.Companion companion = Result.Companion;
                a.C0299a aVar = lg.a.f27369a;
                String I = RoomProvider.f53795r;
                a.C0299a.f(aVar, I, "2-------post report, position:" + i12 + ", duration:" + j11, false, 4, (Object) null);
                PostSubjectItem postSubjectItem = (PostSubjectItem) postAdapter.f0(i12);
                if (postSubjectItem != null) {
                    if (!CollectionsKt.b0(roomProvider.N(), postSubjectItem.getPostId())) {
                        String postId = postSubjectItem.getPostId();
                        if (postId != null) {
                            roomProvider.N().add(postId);
                        }
                        com.transsion.postdetail.helper.a.x(com.transsion.postdetail.helper.a.f57755a, roomProvider.f53804j, RoomProvider.f53796s, "", i11, j11, postSubjectItem, (String) null, 64, (Object) null);
                    }
                }
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    /* compiled from: source */
    public static final class d implements dz.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomProvider f53822a;

        d(RoomProvider roomProvider) {
            this.f53822a = roomProvider;
        }

        public void onLogin(UserInfo userInfo) {
            Intrinsics.h(userInfo, "user");
            TrendingViewModel J = this.f53822a.f53800f;
            if (J != null) {
                J.T(false);
            }
        }

        public void onLogout() {
            TrendingViewModel J = this.f53822a.f53800f;
            if (J != null) {
                J.T(false);
            }
        }

        public void onUpdateUserInfo(UserInfo userInfo) {
            a.C0800a.c(this, userInfo);
        }
    }

    /* compiled from: source */
    public static final class e extends RecyclerView.r {
        e() {
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i11, i12);
        }
    }

    /* compiled from: source */
    public static final class f extends RecyclerView.s {
        f() {
            m(0, 10);
        }
    }

    /* compiled from: source */
    public static final class g extends RecyclerView.s {
        g() {
            m(0, 10);
        }
    }

    /* compiled from: source */
    static final class h implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f53823a;

        h(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f53823a = function1;
        }

        public final Function a() {
            return this.f53823a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f53823a.invoke(obj);
        }
    }

    public RoomProvider(BaseHomeSubFragment baseHomeSubFragment, TrendingViewModel trendingViewModel) {
        Intrinsics.h(baseHomeSubFragment, "fragment");
        this.f53799e = baseHomeSubFragment;
        this.f53800f = trendingViewModel;
        this.f53801g = FragmentViewModelLazyKt.a(baseHomeSubFragment, Reflection.b(aq.i.class), new RoomProvider$special$$inlined$activityViewModels$default$1(baseHomeSubFragment), new RoomProvider$special$$inlined$activityViewModels$default$2(baseHomeSubFragment));
    }

    /* access modifiers changed from: private */
    public static final Unit L(BaseViewHolder baseViewHolder, RecyclerView recyclerView, RoomAdapter roomAdapter, RecyclerView recyclerView2, PostAdapter postAdapter, RoomEntranceResponse roomEntranceResponse) {
        RecyclerView recyclerView3 = recyclerView;
        RecyclerView recyclerView4 = recyclerView2;
        baseViewHolder.setText(R$id.main_operation_room_title, (CharSequence) roomEntranceResponse.getTitle());
        Collection groups = roomEntranceResponse.getGroups();
        if (groups == null || groups.isEmpty() || !f53793p.a()) {
            recyclerView3.setVisibility(8);
        } else {
            recyclerView3.setVisibility(0);
            roomAdapter.n1(roomEntranceResponse.getGroups());
        }
        Collection posts = roomEntranceResponse.getPosts();
        if (posts == null || posts.isEmpty()) {
            recyclerView4.setVisibility(8);
        } else {
            recyclerView4.setVisibility(0);
            ArrayList arrayList = new ArrayList();
            List<PostSubjectItem> posts2 = roomEntranceResponse.getPosts();
            Intrinsics.e(posts2);
            arrayList.addAll(posts2);
            PostSubjectItem postSubjectItem = new PostSubjectItem((String) null, (String) null, (Group) null, (Boolean) null, (Boolean) null, (Link) null, (Media) null, (String) null, (Stat) null, (Integer) null, (Subject) null, (Integer) null, (String) null, (String) null, (User) null, (String) null, (String) null, (Integer) null, (String) null, false, (Float) null, (Float) null, (String) null, (String) null, false, (List) null, false, (BiddingNativeManager) null, false, false, false, false, (CommentBean) null, -1, 1, (DefaultConstructorMarker) null);
            postSubjectItem.setMore(true);
            arrayList.add(postSubjectItem);
            postAdapter.n1(arrayList);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void M(View view) {
        l lVar = l.f60486a;
        String str = f53796s;
        lVar.f(str, f53797t);
        aq.h.i(aq.h.f50200a, (String) null, (String) null, str, false, 11, (Object) null);
    }

    /* access modifiers changed from: private */
    public final HashSet N() {
        return (HashSet) this.f53805k.getValue();
    }

    private final f O() {
        return (f) this.f53809o.getValue();
    }

    private final g P() {
        return (g) this.f53808n.getValue();
    }

    private final aq.i Q() {
        return (aq.i) this.f53801g.getValue();
    }

    private final void R(RecyclerView recyclerView, RecyclerView recyclerView2, RoomAdapter roomAdapter, PostAdapter postAdapter) {
        recyclerView.clearOnScrollListeners();
        recyclerView2.clearOnScrollListeners();
        sj.b bVar = new sj.b(0.6f, new b(roomAdapter, this), false, 4, (DefaultConstructorMarker) null);
        bVar.n(1);
        ExposureType exposureType = ExposureType.NEST_HORIZONTAL;
        bVar.o(exposureType);
        RecyclerView recyclerView3 = recyclerView;
        recyclerView.addOnScrollListener(bVar);
        this.f53802h = bVar;
        sj.b bVar2 = new sj.b(0.6f, new c(postAdapter, this), false, 4, (DefaultConstructorMarker) null);
        bVar2.n(1);
        bVar2.o(exposureType);
        recyclerView2.addOnScrollListener(bVar2);
        this.f53803i = bVar2;
    }

    /* access modifiers changed from: private */
    public static final HashSet S() {
        return new HashSet();
    }

    /* access modifiers changed from: private */
    public static final f T() {
        return new f();
    }

    /* access modifiers changed from: private */
    public static final g U() {
        return new g();
    }

    /* renamed from: K */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        b0 W;
        b0 W2;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.main_operation_room_group_recycler);
        RecyclerView recyclerView2 = (RecyclerView) baseViewHolder.getView(R$id.main_operation_room_post_recycler);
        ((TextView) baseViewHolder.getView(R$id.main_operation_room_more_text)).setOnClickListener(new u());
        String title = operateItem.getTitle();
        if (!(title == null || title.length() == 0)) {
            ((TextView) baseViewHolder.getView(R$id.main_operation_room_title)).setText(operateItem.getTitle());
        }
        if (!Intrinsics.c(recyclerView.getRecycledViewPool(), P())) {
            recyclerView.setRecycledViewPool(P());
        }
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new ig.f(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f53799e.getContext(), 0, false);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        RoomAdapter roomAdapter = new RoomAdapter();
        recyclerView.setAdapter(roomAdapter);
        if (!Intrinsics.c(recyclerView2.getRecycledViewPool(), O())) {
            recyclerView2.setRecycledViewPool(O());
        }
        if (recyclerView2.getItemDecorationCount() == 0) {
            recyclerView2.addItemDecoration(new ig.f(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
        }
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this.f53799e.getContext(), 0, false);
        linearLayoutManager2.setItemPrefetchEnabled(true);
        recyclerView2.setLayoutManager(linearLayoutManager2);
        PostAdapter postAdapter = new PostAdapter(this.f53804j, Q());
        recyclerView2.setAdapter(postAdapter);
        R(recyclerView, recyclerView2, roomAdapter, postAdapter);
        TrendingViewModel trendingViewModel = this.f53800f;
        if (!(trendingViewModel == null || (W2 = trendingViewModel.W()) == null)) {
            W2.p(this.f53799e);
        }
        TrendingViewModel trendingViewModel2 = this.f53800f;
        if (trendingViewModel2 != null && (W = trendingViewModel2.W()) != null) {
            W.j(this.f53799e, new h(new v(baseViewHolder, recyclerView, roomAdapter, recyclerView2, postAdapter)));
        }
    }

    public int l() {
        return PostItemType.ROOM.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_room;
    }

    public BaseViewHolder r(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        return super.r(viewGroup, i11);
    }

    public void t(BaseViewHolder baseViewHolder) {
        Unit unit;
        RecyclerView recyclerView;
        Intrinsics.h(baseViewHolder, "holder");
        super.t(baseViewHolder);
        try {
            Result.Companion companion = Result.Companion;
            BaseProviderMultiAdapter g11 = g();
            if (g11 == null || (recyclerView = g11.getRecyclerView()) == null) {
                unit = null;
            } else {
                recyclerView.addOnScrollListener(this.f53806l);
                unit = Unit.f74408a;
            }
            Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public void u(BaseViewHolder baseViewHolder) {
        Unit unit;
        RecyclerView recyclerView;
        Intrinsics.h(baseViewHolder, "holder");
        super.u(baseViewHolder);
        a.C0299a.v(lg.a.f27369a, f53795r, "room onViewDetachedFromWindow", false, 4, (Object) null);
        sj.b bVar = this.f53802h;
        if (bVar != null) {
            bVar.f();
        }
        sj.b bVar2 = this.f53803i;
        if (bVar2 != null) {
            bVar2.f();
        }
        try {
            Result.Companion companion = Result.Companion;
            BaseProviderMultiAdapter g11 = g();
            if (g11 == null || (recyclerView = g11.getRecyclerView()) == null) {
                unit = null;
            } else {
                recyclerView.removeOnScrollListener(this.f53806l);
                unit = Unit.f74408a;
            }
            Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }
}
