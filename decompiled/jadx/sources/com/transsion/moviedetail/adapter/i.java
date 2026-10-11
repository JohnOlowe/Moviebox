package com.transsion.moviedetail.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import aq.h;
import bg.c;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.tmc.integration.event.EventConstants;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.fragment.ForYouFragment;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.RoomEntranceResponse;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;

/* compiled from: source */
final class i extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final ForYouFragment f55862e;

    /* renamed from: f  reason: collision with root package name */
    private final String f55863f;

    /* renamed from: g  reason: collision with root package name */
    private final MovieDetailViewModel f55864g;

    /* renamed from: h  reason: collision with root package name */
    private final MovieDetailViewModel f55865h;

    @SourceDebugExtension
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/transsion/moviedetail/adapter/i$a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "pageName", "<init>", "(Ljava/lang/String;)V", "item", "", "position", "", "G1", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;I)V", "holder", "D1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "F", "Ljava/lang/String;", "G", "I", "coverSize", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class a extends BaseQuickAdapter {
        private final String F;
        private final int G = dk.a.b(112);

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(R$layout.movie_detail_item_for_you_post_item, (List) null, 2, (DefaultConstructorMarker) null);
            Intrinsics.h(str, "pageName");
            this.F = str;
        }

        /* access modifiers changed from: private */
        public static final void E1(PostSubjectItem postSubjectItem, BaseViewHolder baseViewHolder, a aVar, View view) {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String groupId;
            Integer subjectType;
            Group group = postSubjectItem.getGroup();
            if (group != null) {
                str = group.getGroupId();
            } else {
                str = null;
            }
            Navigator.x(TheRouter.c("/room/detail").K("id", str).z("need_start_room_home", false), baseViewHolder.itemView.getContext(), (c) null, 2, (Object) null);
            Pair a11 = TuplesKt.a(EventConstants.KEY_SOURCE, "for_you");
            Pair a12 = TuplesKt.a("module_name", "group");
            User user = postSubjectItem.getUser();
            String str6 = "";
            if (user == null || (str2 = user.getUserId()) == null) {
                str2 = str6;
            }
            Pair a13 = TuplesKt.a("user_id", str2);
            String postId = postSubjectItem.getPostId();
            if (postId == null) {
                postId = str6;
            }
            Pair a14 = TuplesKt.a("post_id", postId);
            Media media = postSubjectItem.getMedia();
            if (media == null || (str3 = media.getMediaType()) == null) {
                str3 = str6;
            }
            Pair a15 = TuplesKt.a("post_media_type", str3);
            Subject subject = postSubjectItem.getSubject();
            if (subject == null || (str4 = subject.getSubjectId()) == null) {
                str4 = str6;
            }
            Pair a16 = TuplesKt.a("subject_id", str4);
            Subject subject2 = postSubjectItem.getSubject();
            if (subject2 == null || (subjectType = subject2.getSubjectType()) == null || (str5 = subjectType.toString()) == null) {
                str5 = str6;
            }
            Pair a17 = TuplesKt.a("subject_type", str5);
            Pair a18 = TuplesKt.a("is_cache_post", String.valueOf(postSubjectItem.isRoomCache()));
            Group group2 = postSubjectItem.getGroup();
            if (!(group2 == null || (groupId = group2.getGroupId()) == null)) {
                str6 = groupId;
            }
            hj.i.f61672a.p(aVar.F, MapsKt.m(a11, a12, a13, a14, a15, a16, a17, a18, TuplesKt.a("group_id", str6), TuplesKt.a("ops", postSubjectItem.getOps())));
        }

        /* access modifiers changed from: private */
        public static final void F1(a aVar, PostSubjectItem postSubjectItem, BaseViewHolder baseViewHolder, View view) {
            aVar.G1(postSubjectItem, baseViewHolder.getBindingAdapterPosition());
        }

        private final void G1(PostSubjectItem postSubjectItem, int i11) {
            String str;
            String str2;
            String str3;
            String str4;
            Integer subjectType;
            String num;
            String postId = postSubjectItem.getPostId();
            if (postId != null) {
                String postId2 = postSubjectItem.getPostId();
                String str5 = "";
                if (postId2 == null) {
                    postId2 = str5;
                }
                Pair a11 = TuplesKt.a("post_id", postId2);
                Pair a12 = TuplesKt.a(RequestParameters.POSITION, String.valueOf(i11));
                Pair a13 = TuplesKt.a(EventConstants.KEY_SOURCE, "for_you");
                Pair a14 = TuplesKt.a("module_name", WebConstants.FIELD_ITEM);
                Pair a15 = TuplesKt.a("is_cache_post", String.valueOf(postSubjectItem.isRoomCache()));
                User user = postSubjectItem.getUser();
                if (user == null || (str = user.getUserId()) == null) {
                    str = str5;
                }
                Pair a16 = TuplesKt.a("user_id", str);
                Group group = postSubjectItem.getGroup();
                if (group == null || (str2 = group.getGroupId()) == null) {
                    str2 = str5;
                }
                Pair a17 = TuplesKt.a("group_id", str2);
                Subject subject = postSubjectItem.getSubject();
                if (subject == null || (str3 = subject.getSubjectId()) == null) {
                    str3 = str5;
                }
                Pair a18 = TuplesKt.a("subject_id", str3);
                Subject subject2 = postSubjectItem.getSubject();
                if (!(subject2 == null || (subjectType = subject2.getSubjectType()) == null || (num = subjectType.toString()) == null)) {
                    str5 = num;
                }
                Pair a19 = TuplesKt.a("subject_type", str5);
                Media media = postSubjectItem.getMedia();
                if (media == null || (str4 = media.getMediaType()) == null) {
                    str4 = MediaType.TEXT.getValue();
                }
                hj.i.f61672a.p(this.F, MapsKt.m(a11, a12, a13, a14, a15, a16, a17, a18, a19, TuplesKt.a("post_media_type", str4), TuplesKt.a("ops", postSubjectItem.getOps())));
                h.f50200a.h(postId, postSubjectItem.getOps(), this.F, true);
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: D1 */
        public void F(BaseViewHolder baseViewHolder, PostSubjectItem postSubjectItem) {
            String str;
            Pair pair;
            String str2;
            int i11;
            String avatar;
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
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
            Media media = postSubjectItem.getMedia();
            String str7 = null;
            if (media != null) {
                str = media.getMediaType();
            } else {
                str = null;
            }
            String str8 = "";
            if (Intrinsics.c(str, MediaType.IMAGE.getValue())) {
                Media media2 = postSubjectItem.getMedia();
                if (media2 == null || (image3 = media2.getImage()) == null || (image4 = (Image) CollectionsKt.k0(image3)) == null) {
                    str5 = null;
                } else {
                    str5 = image4.getUrl();
                }
                Media media3 = postSubjectItem.getMedia();
                if (media3 == null || (image = media3.getImage()) == null || (image2 = (Image) CollectionsKt.k0(image)) == null) {
                    str6 = null;
                } else {
                    str6 = image2.getThumbnail();
                }
                pair = new Pair(str5, str6);
            } else if (Intrinsics.c(str, MediaType.VIDEO.getValue())) {
                Media media4 = postSubjectItem.getMedia();
                if (media4 == null || (cover2 = media4.getCover()) == null || (str3 = cover2.getUrl()) == null) {
                    Media media5 = postSubjectItem.getMedia();
                    if (media5 == null || (firstFrame = media5.getFirstFrame()) == null) {
                        str3 = null;
                    } else {
                        str3 = firstFrame.getUrl();
                    }
                }
                Media media6 = postSubjectItem.getMedia();
                if (media6 == null || (cover = media6.getCover()) == null || (str4 = cover.getThumbnail()) == null) {
                    str4 = str8;
                }
                pair = new Pair(str3, str4);
            } else {
                pair = null;
            }
            if (pair != null) {
                f.b m11 = f.f61182a.m(getContext());
                String str9 = (String) pair.getFirst();
                if (str9 == null) {
                    str9 = str8;
                }
                f.b c11 = m11.g(str9).m(this.G).c(this.G);
                String str10 = (String) pair.getSecond();
                if (str10 == null) {
                    str10 = str8;
                }
                c11.l(str10).d((ImageView) baseViewHolder.getView(R$id.ivCover));
            }
            View view = baseViewHolder.getView(R$id.ivVideoPlay);
            Media media7 = postSubjectItem.getMedia();
            if (media7 != null) {
                str2 = media7.getMediaType();
            } else {
                str2 = null;
            }
            if (Intrinsics.c(str2, MediaType.VIDEO.getValue())) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            view.setVisibility(i11);
            TextView textView = (TextView) baseViewHolder.getView(R$id.tvRoomTitle);
            Group group = postSubjectItem.getGroup();
            if (group != null) {
                str7 = group.getName();
            }
            textView.setText(str7);
            f.b m12 = f.f61182a.m(getContext());
            Group group2 = postSubjectItem.getGroup();
            if (!(group2 == null || (avatar = group2.getAvatar()) == null)) {
                str8 = avatar;
            }
            m12.g(str8).m(dk.a.b(24)).c(dk.a.b(24)).d((ImageView) baseViewHolder.getView(R$id.ivRoomCover));
            baseViewHolder.getView(R$id.vRoomInfo).setOnClickListener(new g(postSubjectItem, baseViewHolder, this));
            baseViewHolder.itemView.setOnClickListener(new h(this, postSubjectItem, baseViewHolder));
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f55866a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f55866a = function1;
        }

        public final Function a() {
            return this.f55866a;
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
            this.f55866a.invoke(obj);
        }
    }

    public i(ForYouFragment forYouFragment, String str, MovieDetailViewModel movieDetailViewModel) {
        Intrinsics.h(forYouFragment, "fragment");
        Intrinsics.h(str, "pageName");
        Intrinsics.h(movieDetailViewModel, "movieDetailViewModel");
        this.f55862e = forYouFragment;
        this.f55863f = str;
        this.f55864g = movieDetailViewModel;
        this.f55865h = movieDetailViewModel;
    }

    /* access modifiers changed from: private */
    public static final Unit B(BaseViewHolder baseViewHolder, a aVar, i iVar, RoomEntranceResponse roomEntranceResponse) {
        String str;
        List<PostSubjectItem> list;
        List<PostSubjectItem> posts;
        a.C0299a.f(lg.a.f27369a, "MovieDetailViewModel", "ForYouFragment 推荐帖子-开始渲染", false, 4, (Object) null);
        int i11 = R$id.tvTitle;
        List<PostSubjectItem> list2 = null;
        if (roomEntranceResponse != null) {
            str = roomEntranceResponse.getTitle();
        } else {
            str = null;
        }
        baseViewHolder.setText(i11, (CharSequence) str);
        if (roomEntranceResponse != null) {
            list = roomEntranceResponse.getPosts();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            if (roomEntranceResponse != null) {
                list2 = roomEntranceResponse.getPosts();
            }
            aVar.n1(list2);
            if (!(roomEntranceResponse == null || (posts = roomEntranceResponse.getPosts()) == null)) {
                int i12 = 0;
                for (Object next : posts) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.u();
                    }
                    PostSubjectItem postSubjectItem = (PostSubjectItem) next;
                    Pair a11 = TuplesKt.a(EventConstants.KEY_SOURCE, "for_you");
                    String postId = postSubjectItem.getPostId();
                    if (postId == null) {
                        postId = "";
                    }
                    hj.i.f61672a.D(iVar.f55863f, MapsKt.m(a11, TuplesKt.a("post_id", postId), TuplesKt.a(RequestParameters.POSITION, String.valueOf(i12)), TuplesKt.a("module_name", WebConstants.FIELD_ITEM), TuplesKt.a("ops", postSubjectItem.getOps())));
                    i12 = i13;
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void C(i iVar, View view) {
        hj.i.f61672a.p(iVar.f55863f, MapsKt.m(TuplesKt.a(EventConstants.KEY_SOURCE, "for_you"), TuplesKt.a("module_name", "explore")));
        h.i(h.f50200a, (String) null, (String) null, iVar.f55863f, true, 3, (Object) null);
    }

    /* renamed from: A */
    public void b(BaseViewHolder baseViewHolder, Subject subject) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
        a.C0299a.f(lg.a.f27369a, "MovieDetailViewModel", "ForYouFragment 推荐帖子 item convert ", false, 4, (Object) null);
        ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) layoutParams).c(true);
        }
        a aVar = new a(this.f55863f);
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.recyclerView);
        recyclerView.addItemDecoration(new ig.a(dk.a.b(6), 0, 0, 0));
        recyclerView.setLayoutManager(new NpaGridLayoutManager(recyclerView.getContext(), 3));
        recyclerView.setAdapter(aVar);
        this.f55865h.I().j(this.f55862e, new b(new e(baseViewHolder, aVar, this)));
        ((TextView) baseViewHolder.getView(R$id.tvMore)).setOnClickListener(new f(this));
    }

    public int l() {
        return c.I;
    }

    public int m() {
        return R$layout.movie_detail_item_for_you_recommend_posts;
    }
}
