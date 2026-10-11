package com.transsion.home.adapter.operateUGC.provider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import aq.h;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.tmc.integration.constants.IntegrationConstants;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RoomEntranceResponse;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.viewmodel.TrendingUGCViewModel;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.web.api.WebConstants;
import gl.k0;
import hj.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class RoomUGCProvider extends BaseItemProvider {

    /* renamed from: h  reason: collision with root package name */
    public static final a f53433h = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    public static final int f53434i = 8;

    /* renamed from: e  reason: collision with root package name */
    private final int f53435e;

    /* renamed from: f  reason: collision with root package name */
    private final BaseHomeSubFragment f53436f;

    /* renamed from: g  reason: collision with root package name */
    private final TrendingUGCViewModel f53437g;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\f\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/transsion/home/adapter/operateUGC/provider/RoomUGCProvider$PostAdapter;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "", "tabId", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "<init>", "(ILcom/transsion/home/bean/OperateItem;)V", "", "data", "position", "N1", "(Ljava/util/List;I)I", "G", "I", "PostItemProvider", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class PostAdapter extends BaseProviderMultiAdapter<PostSubjectItem> {
        public static final int H = 8;
        private final int G;

        /* compiled from: source */
        public static final class PostItemProvider extends BaseItemProvider {

            /* renamed from: e  reason: collision with root package name */
            private final int f53438e;

            /* renamed from: f  reason: collision with root package name */
            private final OperateItem f53439f;

            /* renamed from: g  reason: collision with root package name */
            private final int f53440g;

            /* renamed from: h  reason: collision with root package name */
            private final int f53441h;

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/transsion/home/adapter/operateUGC/provider/RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lgl/k0;", "viewBinding", "<init>", "(Lgl/k0;)V", "a", "Lgl/k0;", "f", "()Lgl/k0;", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
            /* compiled from: source */
            public static final class PostItemVH extends BaseViewHolder {

                /* renamed from: a  reason: collision with root package name */
                private final k0 f53442a;

                /* JADX WARNING: Illegal instructions before constructor call */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public PostItemVH(gl.k0 r3) {
                    /*
                        r2 = this;
                        java.lang.String r0 = "viewBinding"
                        kotlin.jvm.internal.Intrinsics.h(r3, r0)
                        com.noober.background.view.BLConstraintLayout r0 = r3.getRoot()
                        java.lang.String r1 = "getRoot(...)"
                        kotlin.jvm.internal.Intrinsics.g(r0, r1)
                        r2.<init>(r0)
                        r2.f53442a = r3
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider.PostAdapter.PostItemProvider.PostItemVH.<init>(gl.k0):void");
                }

                public final k0 f() {
                    return this.f53442a;
                }
            }

            public PostItemProvider(int i11, OperateItem operateItem) {
                this.f53438e = i11;
                this.f53439f = operateItem;
                int e11 = (y.e() - dk.a.b(40)) / 3;
                this.f53440g = e11;
                this.f53441h = (e11 * 150) / 107;
            }

            /* access modifiers changed from: private */
            public static final void A(PostItemProvider postItemProvider, PostSubjectItem postSubjectItem, PostItemVH postItemVH, View view) {
                postItemProvider.C(postSubjectItem, postItemVH.getAdapterPosition());
            }

            private final void C(PostSubjectItem postSubjectItem, int i11) {
                D(i11, this.f53439f, postSubjectItem);
                h.k(h.f50200a, postSubjectItem, postSubjectItem.getOps(), "UgcTrending", false, 8, (Object) null);
            }

            private final void D(int i11, OperateItem operateItem, PostSubjectItem postSubjectItem) {
                String str;
                String str2;
                String str3;
                String str4;
                String str5;
                String str6;
                String ops;
                Integer subjectType;
                String postId = postSubjectItem.getPostId();
                String str7 = "";
                if (postId == null) {
                    postId = str7;
                }
                Pair a11 = TuplesKt.a("post_id", postId);
                Pair a12 = TuplesKt.a(RequestParameters.POSITION, String.valueOf(i11));
                Pair a13 = TuplesKt.a("module_name", WebConstants.FIELD_ITEM);
                Pair a14 = TuplesKt.a("is_cache_post", String.valueOf(postSubjectItem.isRoomCache()));
                User user = postSubjectItem.getUser();
                if (user == null || (str = user.getUserId()) == null) {
                    str = str7;
                }
                Pair a15 = TuplesKt.a("user_id", str);
                Group group = postSubjectItem.getGroup();
                if (group == null || (str2 = group.getGroupId()) == null) {
                    str2 = str7;
                }
                Pair a16 = TuplesKt.a("group_id", str2);
                Subject subject = postSubjectItem.getSubject();
                if (subject == null || (str3 = subject.getSubjectId()) == null) {
                    str3 = str7;
                }
                Pair a17 = TuplesKt.a("subject_id", str3);
                Subject subject2 = postSubjectItem.getSubject();
                if (subject2 == null || (subjectType = subject2.getSubjectType()) == null || (str4 = subjectType.toString()) == null) {
                    str4 = str7;
                }
                Pair a18 = TuplesKt.a("subject_type", str4);
                if (postSubjectItem.getBuiltIn()) {
                    str5 = "1";
                } else {
                    str5 = "0";
                }
                Pair a19 = TuplesKt.a("builtin", str5);
                Media media = postSubjectItem.getMedia();
                if (media == null || (str6 = media.getMediaType()) == null) {
                    str6 = MediaType.TEXT.getValue();
                }
                Pair a20 = TuplesKt.a("post_media_type", str6);
                Pair a21 = TuplesKt.a("tabId", String.valueOf(this.f53438e));
                if (operateItem == null || (ops = operateItem.getOps()) == null) {
                    String ops2 = postSubjectItem.getOps();
                    if (ops2 != null) {
                        str7 = ops2;
                    }
                } else {
                    str7 = ops;
                }
                Map m11 = MapsKt.m(a11, a12, a13, a14, a15, a16, a17, a18, a19, a20, a21, TuplesKt.a("ops", str7));
                if (operateItem != null) {
                    il.b.a(operateItem, m11);
                }
                i.f61672a.p("UgcTrending", m11);
            }

            /* renamed from: B */
            public PostItemVH r(ViewGroup viewGroup, int i11) {
                Intrinsics.h(viewGroup, "parent");
                k0 c11 = k0.c(LayoutInflater.from(k()), viewGroup, false);
                Intrinsics.g(c11, "inflate(...)");
                ShapeableImageView shapeableImageView = c11.f61459b;
                Intrinsics.g(shapeableImageView, "ivCover");
                ViewGroup.LayoutParams layoutParams = shapeableImageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = this.f53441h;
                    shapeableImageView.setLayoutParams(layoutParams);
                    return new PostItemVH(c11);
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }

            public int l() {
                return 1;
            }

            public int m() {
                return R$layout.item_ugc_vertical_content;
            }

            /* JADX WARNING: type inference failed for: r2v8, types: [java.lang.String] */
            /* JADX WARNING: type inference failed for: r3v20, types: [java.lang.String] */
            /* JADX WARNING: type inference failed for: r2v12, types: [java.lang.String] */
            /* JADX WARNING: Multi-variable type inference failed */
            /* JADX WARNING: Removed duplicated region for block: B:65:0x0119  */
            /* JADX WARNING: Removed duplicated region for block: B:76:0x014b  */
            /* JADX WARNING: Unknown variable types count: 1 */
            /* renamed from: z */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void b(com.chad.library.adapter.base.viewholder.BaseViewHolder r6, com.transsion.moviedetailapi.bean.PostSubjectItem r7) {
                /*
                    r5 = this;
                    java.lang.String r0 = "helper"
                    kotlin.jvm.internal.Intrinsics.h(r6, r0)
                    java.lang.String r0 = "item"
                    kotlin.jvm.internal.Intrinsics.h(r7, r0)
                    com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH r6 = (com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider.PostAdapter.PostItemProvider.PostItemVH) r6
                    android.view.View r0 = r6.itemView
                    com.transsion.home.adapter.operateUGC.provider.b0 r1 = new com.transsion.home.adapter.operateUGC.provider.b0
                    r1.<init>(r5, r7, r6)
                    r0.setOnClickListener(r1)
                    java.lang.String r0 = r7.getContent()
                    java.lang.String r1 = ""
                    if (r0 == 0) goto L_0x002a
                    int r0 = r0.length()
                    if (r0 != 0) goto L_0x0025
                    goto L_0x002a
                L_0x0025:
                    java.lang.String r0 = r7.getContent()
                    goto L_0x0031
                L_0x002a:
                    java.lang.String r0 = r7.getTitle()
                    if (r0 != 0) goto L_0x0031
                    r0 = r1
                L_0x0031:
                    gl.k0 r2 = r6.f()
                    com.tn.lib.widget.TnTextView r2 = r2.f61462e
                    r2.setText(r0)
                    com.transsion.moviedetailapi.bean.Media r0 = r7.getMedia()
                    r2 = 0
                    if (r0 == 0) goto L_0x0046
                    java.lang.String r0 = r0.getMediaType()
                    goto L_0x0047
                L_0x0046:
                    r0 = r2
                L_0x0047:
                    com.transsion.moviedetailapi.bean.MediaType r3 = com.transsion.moviedetailapi.bean.MediaType.IMAGE
                    java.lang.String r3 = r3.getValue()
                    boolean r3 = kotlin.jvm.internal.Intrinsics.c(r0, r3)
                    if (r3 == 0) goto L_0x008c
                    kotlin.Pair r0 = new kotlin.Pair
                    com.transsion.moviedetailapi.bean.Media r3 = r7.getMedia()
                    if (r3 == 0) goto L_0x006e
                    java.util.List r3 = r3.getImage()
                    if (r3 == 0) goto L_0x006e
                    java.lang.Object r3 = kotlin.collections.CollectionsKt.k0(r3)
                    com.transsion.moviedetailapi.bean.Image r3 = (com.transsion.moviedetailapi.bean.Image) r3
                    if (r3 == 0) goto L_0x006e
                    java.lang.String r3 = r3.getUrl()
                    goto L_0x006f
                L_0x006e:
                    r3 = r2
                L_0x006f:
                    com.transsion.moviedetailapi.bean.Media r4 = r7.getMedia()
                    if (r4 == 0) goto L_0x0087
                    java.util.List r4 = r4.getImage()
                    if (r4 == 0) goto L_0x0087
                    java.lang.Object r4 = kotlin.collections.CollectionsKt.k0(r4)
                    com.transsion.moviedetailapi.bean.Image r4 = (com.transsion.moviedetailapi.bean.Image) r4
                    if (r4 == 0) goto L_0x0087
                    java.lang.String r2 = r4.getThumbnail()
                L_0x0087:
                    r0.<init>(r3, r2)
                L_0x008a:
                    r2 = r0
                    goto L_0x00d6
                L_0x008c:
                    com.transsion.moviedetailapi.bean.MediaType r3 = com.transsion.moviedetailapi.bean.MediaType.VIDEO
                    java.lang.String r3 = r3.getValue()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r3)
                    if (r0 == 0) goto L_0x00d6
                    kotlin.Pair r0 = new kotlin.Pair
                    com.transsion.moviedetailapi.bean.Media r3 = r7.getMedia()
                    if (r3 == 0) goto L_0x00af
                    com.transsion.moviedetailapi.bean.Cover r3 = r3.getCover()
                    if (r3 == 0) goto L_0x00af
                    java.lang.String r3 = r3.getUrl()
                    if (r3 != 0) goto L_0x00ad
                    goto L_0x00af
                L_0x00ad:
                    r2 = r3
                    goto L_0x00bf
                L_0x00af:
                    com.transsion.moviedetailapi.bean.Media r3 = r7.getMedia()
                    if (r3 == 0) goto L_0x00bf
                    com.transsion.moviedetailapi.bean.FirstFrame r3 = r3.getFirstFrame()
                    if (r3 == 0) goto L_0x00bf
                    java.lang.String r2 = r3.getUrl()
                L_0x00bf:
                    com.transsion.moviedetailapi.bean.Media r3 = r7.getMedia()
                    if (r3 == 0) goto L_0x00d1
                    com.transsion.moviedetailapi.bean.Cover r3 = r3.getCover()
                    if (r3 == 0) goto L_0x00d1
                    java.lang.String r3 = r3.getThumbnail()
                    if (r3 != 0) goto L_0x00d2
                L_0x00d1:
                    r3 = r1
                L_0x00d2:
                    r0.<init>(r2, r3)
                    goto L_0x008a
                L_0x00d6:
                    ej.f$a r0 = ej.f.f61182a
                    android.content.Context r3 = r5.k()
                    ej.f$b r0 = r0.m(r3)
                    if (r2 == 0) goto L_0x00ea
                    java.lang.Object r3 = r2.getFirst()
                    java.lang.String r3 = (java.lang.String) r3
                    if (r3 != 0) goto L_0x00eb
                L_0x00ea:
                    r3 = r1
                L_0x00eb:
                    ej.f$b r0 = r0.g(r3)
                    int r3 = r5.f53440g
                    ej.f$b r0 = r0.m(r3)
                    if (r2 == 0) goto L_0x0101
                    java.lang.Object r2 = r2.getSecond()
                    java.lang.String r2 = (java.lang.String) r2
                    if (r2 != 0) goto L_0x0100
                    goto L_0x0101
                L_0x0100:
                    r1 = r2
                L_0x0101:
                    ej.f$b r0 = r0.l(r1)
                    gl.k0 r1 = r6.f()
                    com.google.android.material.imageview.ShapeableImageView r1 = r1.f61459b
                    java.lang.String r2 = "ivCover"
                    kotlin.jvm.internal.Intrinsics.g(r1, r2)
                    r0.d(r1)
                    boolean r0 = r7.isVideo()
                    if (r0 == 0) goto L_0x014b
                    com.transsion.moviedetailapi.bean.Media r7 = r7.getMedia()
                    if (r7 == 0) goto L_0x0138
                    java.util.List r7 = r7.getVideo()
                    if (r7 == 0) goto L_0x0138
                    java.lang.Object r7 = kotlin.collections.CollectionsKt.k0(r7)
                    com.transsion.moviedetailapi.bean.Video r7 = (com.transsion.moviedetailapi.bean.Video) r7
                    if (r7 == 0) goto L_0x0138
                    java.lang.Integer r7 = r7.getDuration()
                    if (r7 == 0) goto L_0x0138
                    int r7 = r7.intValue()
                    goto L_0x0139
                L_0x0138:
                    r7 = 0
                L_0x0139:
                    gl.k0 r6 = r6.f()
                    com.noober.background.view.BLTextView r6 = r6.f61461d
                    java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
                    java.lang.String r7 = com.transsion.baseui.util.TimeUtilKt.a(r7)
                    r6.setText(r7)
                    goto L_0x015e
                L_0x014b:
                    gl.k0 r6 = r6.f()
                    com.noober.background.view.BLTextView r6 = r6.f61461d
                    android.app.Application r7 = com.blankj.utilcode.util.Utils.a()
                    int r0 = com.transsion.home.R$string.pic
                    java.lang.String r7 = r7.getString(r0)
                    r6.setText(r7)
                L_0x015e:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider.PostAdapter.PostItemProvider.b(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.moviedetailapi.bean.PostSubjectItem):void");
            }
        }

        public PostAdapter(int i11, OperateItem operateItem) {
            super((List) null, 1, (DefaultConstructorMarker) null);
            this.G = i11;
            F1(new PostItemProvider(i11, operateItem));
        }

        /* access modifiers changed from: protected */
        public int N1(List<PostSubjectItem> list, int i11) {
            Intrinsics.h(list, "data");
            if (list.get(i11).isMore()) {
                return 2;
            }
            return 1;
        }
    }

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f53443a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f53443a = function1;
        }

        public final Function a() {
            return this.f53443a;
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
            this.f53443a.invoke(obj);
        }
    }

    public RoomUGCProvider(int i11, BaseHomeSubFragment baseHomeSubFragment, TrendingUGCViewModel trendingUGCViewModel) {
        Intrinsics.h(baseHomeSubFragment, "fragment");
        this.f53435e = i11;
        this.f53436f = baseHomeSubFragment;
        this.f53437g = trendingUGCViewModel;
    }

    /* access modifiers changed from: private */
    public static final Unit D(RoomUGCProvider roomUGCProvider, OperateItem operateItem) {
        roomUGCProvider.I(operateItem);
        h.i(h.f50200a, (String) null, (String) null, "UgcTrending", false, 11, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void E(Function0 function0, View view) {
        function0.invoke();
    }

    /* access modifiers changed from: private */
    public static final void F(Function0 function0, View view) {
        function0.invoke();
    }

    /* access modifiers changed from: private */
    public static final Unit G(OperateItem operateItem, BaseViewHolder baseViewHolder, PostAdapter postAdapter, RoomUGCProvider roomUGCProvider, RoomEntranceResponse roomEntranceResponse) {
        operateItem.setTitle(roomEntranceResponse.getTitle());
        baseViewHolder.setText(R$id.tvProviderVerticalTitle, (CharSequence) roomEntranceResponse.getTitle());
        Collection posts = roomEntranceResponse.getPosts();
        if (posts == null || posts.isEmpty()) {
            View view = baseViewHolder.itemView;
            Intrinsics.g(view, "itemView");
            c.g(view);
        } else {
            View view2 = baseViewHolder.itemView;
            Intrinsics.g(view2, "itemView");
            c.k(view2);
            ArrayList arrayList = new ArrayList();
            List<PostSubjectItem> posts2 = roomEntranceResponse.getPosts();
            Intrinsics.e(posts2);
            arrayList.addAll(posts2);
            postAdapter.n1(arrayList);
            int i11 = 0;
            for (Object next : arrayList) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                roomUGCProvider.J(i11, operateItem, (PostSubjectItem) next);
                i11 = i12;
            }
        }
        return Unit.f74408a;
    }

    private final void H(OperateItem operateItem) {
        Integer num;
        List<Object> data;
        Pair a11 = TuplesKt.a("module_name", IntegrationConstants.NAVIGATION_BAR_ALL_ACTION);
        BaseProviderMultiAdapter g11 = g();
        if (g11 == null || (data = g11.getData()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(data.indexOf(operateItem));
        }
        Pair a12 = TuplesKt.a(RequestParameters.POSITION, String.valueOf(num));
        Pair a13 = TuplesKt.a("tabId", String.valueOf(this.f53435e));
        String title = operateItem.getTitle();
        if (title == null) {
            title = "";
        }
        Map m11 = MapsKt.m(a11, a12, a13, TuplesKt.a(CampaignEx.JSON_KEY_TITLE, title));
        il.b.a(operateItem, m11);
        i.f61672a.D("UgcTrending", m11);
    }

    private final void I(OperateItem operateItem) {
        Integer num;
        List<Object> data;
        Pair a11 = TuplesKt.a("module_name", IntegrationConstants.NAVIGATION_BAR_ALL_ACTION);
        BaseProviderMultiAdapter g11 = g();
        if (g11 == null || (data = g11.getData()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(data.indexOf(operateItem));
        }
        Pair a12 = TuplesKt.a(RequestParameters.POSITION, String.valueOf(num));
        Pair a13 = TuplesKt.a("tabId", String.valueOf(this.f53435e));
        String title = operateItem.getTitle();
        if (title == null) {
            title = "";
        }
        Map m11 = MapsKt.m(a11, a12, a13, TuplesKt.a(CampaignEx.JSON_KEY_TITLE, title));
        il.b.a(operateItem, m11);
        i.f61672a.p("UgcTrending", m11);
    }

    private final void J(int i11, OperateItem operateItem, PostSubjectItem postSubjectItem) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String ops;
        Integer subjectType;
        String postId = postSubjectItem.getPostId();
        String str7 = "";
        if (postId == null) {
            postId = str7;
        }
        Pair a11 = TuplesKt.a("post_id", postId);
        Pair a12 = TuplesKt.a(RequestParameters.POSITION, String.valueOf(i11));
        Pair a13 = TuplesKt.a("module_name", WebConstants.FIELD_ITEM);
        Pair a14 = TuplesKt.a("is_cache_post", String.valueOf(postSubjectItem.isRoomCache()));
        User user = postSubjectItem.getUser();
        if (user == null || (str = user.getUserId()) == null) {
            str = str7;
        }
        Pair a15 = TuplesKt.a("user_id", str);
        Group group = postSubjectItem.getGroup();
        if (group == null || (str2 = group.getGroupId()) == null) {
            str2 = str7;
        }
        Pair a16 = TuplesKt.a("group_id", str2);
        Subject subject = postSubjectItem.getSubject();
        if (subject == null || (str3 = subject.getSubjectId()) == null) {
            str3 = str7;
        }
        Pair a17 = TuplesKt.a("subject_id", str3);
        Subject subject2 = postSubjectItem.getSubject();
        if (subject2 == null || (subjectType = subject2.getSubjectType()) == null || (str4 = subjectType.toString()) == null) {
            str4 = str7;
        }
        Pair a18 = TuplesKt.a("subject_type", str4);
        if (postSubjectItem.getBuiltIn()) {
            str5 = "1";
        } else {
            str5 = "0";
        }
        Pair a19 = TuplesKt.a("builtin", str5);
        Media media = postSubjectItem.getMedia();
        if (media == null || (str6 = media.getMediaType()) == null) {
            str6 = MediaType.TEXT.getValue();
        }
        Pair a20 = TuplesKt.a("post_media_type", str6);
        Pair a21 = TuplesKt.a("tabId", String.valueOf(this.f53435e));
        if (operateItem == null || (ops = operateItem.getOps()) == null) {
            String ops2 = postSubjectItem.getOps();
            if (ops2 != null) {
                str7 = ops2;
            }
        } else {
            str7 = ops;
        }
        Map m11 = MapsKt.m(a11, a12, a13, a14, a15, a16, a17, a18, a19, a20, a21, TuplesKt.a("ops", str7));
        if (operateItem != null) {
            il.b.a(operateItem, m11);
        }
        i.f61672a.D("UgcTrending", m11);
    }

    /* renamed from: C */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        b0 B;
        b0 B2;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        x xVar = new x(this, operateItem);
        ((TextView) baseViewHolder.getView(R$id.tvProviderVerticalTitle)).setOnClickListener(new y(xVar));
        ((TextView) baseViewHolder.getView(R$id.tvProviderVerticalMore)).setOnClickListener(new z(xVar));
        H(operateItem);
        String title = operateItem.getTitle();
        if (!(title == null || title.length() == 0)) {
            ((TextView) baseViewHolder.getView(R$id.tvProviderVerticalTitle)).setText(operateItem.getTitle());
        }
        PostAdapter postAdapter = new PostAdapter(this.f53435e, operateItem);
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.rvProviderVerticalPost);
        recyclerView.setLayoutManager(new NpaGridLayoutManager(recyclerView.getContext(), 3));
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new ig.a(dk.a.b(8), 0, 0, 0));
        }
        recyclerView.setAdapter(postAdapter);
        TrendingUGCViewModel trendingUGCViewModel = this.f53437g;
        if (!(trendingUGCViewModel == null || (B2 = trendingUGCViewModel.B()) == null)) {
            B2.p(this.f53436f);
        }
        TrendingUGCViewModel trendingUGCViewModel2 = this.f53437g;
        if (trendingUGCViewModel2 != null && (B = trendingUGCViewModel2.B()) != null) {
            B.j(this.f53436f, new b(new a0(operateItem, baseViewHolder, postAdapter, this)));
        }
    }

    public int l() {
        return PostItemType.ROOM.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_vertical_content;
    }
}
