package com.transsion.room.adapter;

import ak.k;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.b;
import bq.y;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.view.BLTextView;
import com.noober.background.view.BLView;
import com.tn.lib.view.RoomJoinAnimationView;
import com.tn.lib.view.RoomJoinStatus;
import com.tn.lib.widget.R$color;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$layout;
import com.transsion.room.R$string;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ph.c;
import r6.h;
import r6.i;

@SourceDebugExtension
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u00010B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010!\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b#\u0010\u000fJ-\u0010'\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00022\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0014¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/transsion/room/adapter/RoomListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "Lcom/transsion/room/adapter/RoomListAdapter$RoomListItemVH;", "Lr6/i;", "Lcom/transsion/room/adapter/RoomListFrom;", "roomListFrom", "", "isSelectRoom", "<init>", "(Lcom/transsion/room/adapter/RoomListFrom;Z)V", "holder", "item", "", "J1", "(Lcom/transsion/room/adapter/RoomListAdapter$RoomListItemVH;Lcom/transsion/moviedetailapi/bean/RoomItem;)V", "F1", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "latestPosts", "H1", "(Lcom/transsion/room/adapter/RoomListAdapter$RoomListItemVH;Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "I1", "hasJoin", "E1", "(Lcom/transsion/room/adapter/RoomListAdapter$RoomListItemVH;Z)V", "", "newCount", "G1", "(Lcom/transsion/room/adapter/RoomListAdapter$RoomListItemVH;J)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "D1", "(Landroid/view/ViewGroup;I)Lcom/transsion/room/adapter/RoomListAdapter$RoomListItemVH;", "B1", "", "", "payloads", "C1", "(Lcom/transsion/room/adapter/RoomListAdapter$RoomListItemVH;Lcom/transsion/moviedetailapi/bean/RoomItem;Ljava/util/List;)V", "F", "Lcom/transsion/room/adapter/RoomListFrom;", "G", "Z", "H", "I", "coverSize", "RoomListItemVH", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RoomListAdapter extends BaseQuickAdapter implements i {
    private final RoomListFrom F;
    private final boolean G;
    private final int H = a0.a(52.0f);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/transsion/room/adapter/RoomListAdapter$RoomListItemVH;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lbq/y;", "viewBinding", "<init>", "(Lbq/y;)V", "a", "Lbq/y;", "f", "()Lbq/y;", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class RoomListItemVH extends BaseViewHolder {

        /* renamed from: a  reason: collision with root package name */
        private final y f60234a;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public RoomListItemVH(bq.y r3) {
            /*
                r2 = this;
                java.lang.String r0 = "viewBinding"
                kotlin.jvm.internal.Intrinsics.h(r3, r0)
                androidx.constraintlayout.widget.ConstraintLayout r0 = r3.getRoot()
                java.lang.String r1 = "getRoot(...)"
                kotlin.jvm.internal.Intrinsics.g(r0, r1)
                r2.<init>(r0)
                r2.f60234a = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.adapter.RoomListAdapter.RoomListItemVH.<init>(bq.y):void");
        }

        public final y f() {
            return this.f60234a;
        }
    }

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f60235a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.transsion.room.adapter.RoomListFrom[] r0 = com.transsion.room.adapter.RoomListFrom.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.room.adapter.RoomListFrom r1 = com.transsion.room.adapter.RoomListFrom.MY_ROOM     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.room.adapter.RoomListFrom r1 = com.transsion.room.adapter.RoomListFrom.ROOM_LIST     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f60235a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.adapter.RoomListAdapter.a.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RoomListAdapter(RoomListFrom roomListFrom, boolean z10) {
        super(R$layout.item_room_list, (List) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(roomListFrom, "roomListFrom");
        this.F = roomListFrom;
        this.G = z10;
    }

    private final void E1(RoomListItemVH roomListItemVH, boolean z10) {
        RoomJoinStatus roomJoinStatus;
        RoomJoinAnimationView roomJoinAnimationView = roomListItemVH.f().f50644l;
        if (z10) {
            roomJoinStatus = RoomJoinStatus.JOINED;
        } else {
            roomJoinStatus = RoomJoinStatus.JOIN;
        }
        roomJoinAnimationView.setStatus(roomJoinStatus);
    }

    private final void F1(RoomListItemVH roomListItemVH, RoomItem roomItem) {
        PostSubjectItem postSubjectItem;
        String str;
        List<PostSubjectItem> latestPosts = roomItem.getLatestPosts();
        String str2 = null;
        if (latestPosts != null) {
            postSubjectItem = (PostSubjectItem) CollectionsKt.k0(latestPosts);
        } else {
            postSubjectItem = null;
        }
        if (postSubjectItem == null) {
            Group group = roomListItemVH.f().f50635c;
            Intrinsics.g(group, "groupNewPost");
            c.g(group);
            return;
        }
        Group group2 = roomListItemVH.f().f50635c;
        Intrinsics.g(group2, "groupNewPost");
        c.k(group2);
        String content = postSubjectItem.getContent();
        if (content == null || content.length() == 0) {
            str = postSubjectItem.getTitle();
        } else {
            str = postSubjectItem.getContent();
        }
        AppCompatTextView appCompatTextView = roomListItemVH.f().f50641i;
        if (str == null || str.length() == 0) {
            str = Utils.a().getString(R$string.New_post);
        }
        appCompatTextView.setText(str);
        Media media = postSubjectItem.getMedia();
        if (media != null) {
            str2 = media.getMediaType();
        }
        if (Intrinsics.c(str2, MediaType.VIDEO.getValue())) {
            I1(roomListItemVH, postSubjectItem);
        } else if (Intrinsics.c(str2, MediaType.IMAGE.getValue())) {
            H1(roomListItemVH, postSubjectItem);
        } else {
            FrameLayout b11 = roomListItemVH.f().f50638f.getRoot();
            Intrinsics.g(b11, "getRoot(...)");
            c.g(b11);
            FrameLayout b12 = roomListItemVH.f().f50637e.getRoot();
            Intrinsics.g(b12, "getRoot(...)");
            c.g(b12);
        }
    }

    private final void G1(RoomListItemVH roomListItemVH, long j11) {
        boolean z10;
        int i11;
        String str;
        BLTextView bLTextView = roomListItemVH.f().f50640h;
        Intrinsics.g(bLTextView, "tvNewCount");
        if (j11 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        bLTextView.setVisibility(i11);
        if (j11 > 99) {
            str = "99+";
        } else {
            str = String.valueOf(j11);
        }
        roomListItemVH.f().f50640h.setText(Utils.a().getString(R$string.x_new, new Object[]{str}));
    }

    private final void H1(RoomListItemVH roomListItemVH, PostSubjectItem postSubjectItem) {
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        ShapeableImageView shapeableImageView;
        List<Image> image;
        List<Image> image2;
        Media media = postSubjectItem.getMedia();
        int i13 = 0;
        if (media == null || (image2 = media.getImage()) == null) {
            i11 = 0;
        } else {
            i11 = image2.size();
        }
        List<Image> list = null;
        if (i11 > 2) {
            Media media2 = postSubjectItem.getMedia();
            if (!(media2 == null || (image = media2.getImage()) == null)) {
                list = image.subList(0, 2);
            }
        } else {
            Media media3 = postSubjectItem.getMedia();
            if (media3 != null) {
                list = media3.getImage();
            }
        }
        Collection collection = list;
        boolean z12 = true;
        if (collection == null || collection.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            FrameLayout b11 = roomListItemVH.f().f50637e.getRoot();
            Intrinsics.g(b11, "getRoot(...)");
            c.g(b11);
            return;
        }
        FrameLayout b12 = roomListItemVH.f().f50637e.getRoot();
        Intrinsics.g(b12, "getRoot(...)");
        c.k(b12);
        ShapeableImageView shapeableImageView2 = roomListItemVH.f().f50637e.f50462c;
        Intrinsics.g(shapeableImageView2, "ivPostCover2");
        if (list.size() > 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        int i14 = 8;
        if (z11) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        shapeableImageView2.setVisibility(i12);
        BLView bLView = roomListItemVH.f().f50637e.f50463d;
        Intrinsics.g(bLView, "vPostBg");
        if (list.size() <= 1) {
            z12 = false;
        }
        if (z12) {
            i14 = 0;
        }
        bLView.setVisibility(i14);
        for (Object next : list) {
            int i15 = i13 + 1;
            if (i13 < 0) {
                CollectionsKt.u();
            }
            Image image3 = (Image) next;
            if (i13 == 0) {
                shapeableImageView = roomListItemVH.f().f50637e.f50461b;
            } else {
                shapeableImageView = roomListItemVH.f().f50637e.f50462c;
            }
            Intrinsics.e(shapeableImageView);
            String url = image3.getUrl();
            if (url != null) {
                f.f61182a.m(getContext()).g(url).m(this.H).c(this.H).d(shapeableImageView);
            }
            i13 = i15;
        }
    }

    private final void I1(RoomListItemVH roomListItemVH, PostSubjectItem postSubjectItem) {
        String str;
        FirstFrame firstFrame;
        Cover cover;
        Media media = postSubjectItem.getMedia();
        if (media == null || (cover = media.getCover()) == null || (str = cover.getUrl()) == null) {
            Media media2 = postSubjectItem.getMedia();
            if (media2 == null || (firstFrame = media2.getFirstFrame()) == null) {
                str = null;
            } else {
                str = firstFrame.getUrl();
            }
        }
        if (str == null || str.length() == 0) {
            FrameLayout b11 = roomListItemVH.f().f50638f.getRoot();
            Intrinsics.g(b11, "getRoot(...)");
            c.g(b11);
            return;
        }
        FrameLayout b12 = roomListItemVH.f().f50638f.getRoot();
        Intrinsics.g(b12, "getRoot(...)");
        c.k(b12);
        f.b c11 = f.f61182a.m(getContext()).g(str).m(this.H).c(this.H);
        ShapeableImageView shapeableImageView = roomListItemVH.f().f50638f.f50467b;
        Intrinsics.g(shapeableImageView, "ivPostCover");
        c11.d(shapeableImageView);
    }

    private final void J1(RoomListItemVH roomListItemVH, RoomItem roomItem) {
        E1(roomListItemVH, Intrinsics.c(roomItem.getHasJoin(), Boolean.TRUE));
        RoomJoinAnimationView roomJoinAnimationView = roomListItemVH.f().f50644l;
        Intrinsics.g(roomJoinAnimationView, "vJoin");
        c.k(roomJoinAnimationView);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(RoomListItemVH roomListItemVH, RoomItem roomItem) {
        long j11;
        String str;
        String str2;
        int i11;
        List<String> list;
        Intrinsics.h(roomListItemVH, "holder");
        Intrinsics.h(roomItem, WebConstants.FIELD_ITEM);
        String avatar = roomItem.getAvatar();
        if (avatar != null) {
            f.b c11 = f.f61182a.m(getContext()).g(avatar).m(this.H).c(this.H);
            ShapeableImageView shapeableImageView = roomListItemVH.f().f50636d;
            Intrinsics.g(shapeableImageView, "ivCover");
            c11.d(shapeableImageView);
        }
        if (this.G) {
            roomListItemVH.f().f50643k.setMaxLines(2);
            AppCompatTextView appCompatTextView = roomListItemVH.f().f50639g;
            Intrinsics.g(appCompatTextView, "tvMember");
            c.g(appCompatTextView);
            AppCompatTextView appCompatTextView2 = roomListItemVH.f().f50642j;
            Intrinsics.g(appCompatTextView2, "tvTag");
            c.g(appCompatTextView2);
            Group group = roomListItemVH.f().f50635c;
            Intrinsics.g(group, "groupNewPost");
            c.g(group);
            roomListItemVH.f().f50643k.setText(roomItem.getName());
            return;
        }
        Long newPostCount = roomItem.getNewPostCount();
        long j12 = 0;
        if (newPostCount != null) {
            j11 = newPostCount.longValue();
        } else {
            j11 = 0;
        }
        G1(roomListItemVH, j11);
        roomListItemVH.f().f50643k.setText(roomItem.getName());
        if (roomItem.getUserCount() != null) {
            Long userCount = roomItem.getUserCount();
            Intrinsics.e(userCount);
            str = k.d(userCount.longValue());
        } else {
            str = "0";
        }
        AppCompatTextView appCompatTextView3 = roomListItemVH.f().f50639g;
        Long userCount2 = roomItem.getUserCount();
        if (userCount2 != null) {
            j12 = userCount2.longValue();
        }
        if (j12 == 1) {
            str2 = Utils.a().getString(R$string.one_members);
        } else {
            str2 = Utils.a().getString(R$string.x_members, new Object[]{str});
        }
        appCompatTextView3.setText(str2);
        c.a e11 = ph.c.e();
        List<String> tags = roomItem.getTags();
        if (tags != null) {
            i11 = tags.size();
        } else {
            i11 = 0;
        }
        if (i11 > 3) {
            List<String> tags2 = roomItem.getTags();
            if (tags2 != null) {
                list = tags2.subList(0, 3);
            } else {
                list = null;
            }
        } else {
            list = roomItem.getTags();
        }
        if (list != null) {
            boolean z10 = true;
            for (String str3 : list) {
                if (!z10) {
                    e11.e("丨").c(b.getColor(Utils.a(), R$color.white_20));
                }
                e11.e(str3).c(b.getColor(Utils.a(), R$color.white_60));
                z10 = false;
            }
        }
        roomListItemVH.f().f50642j.setText(e11.b());
        int i12 = a.f60235a[this.F.ordinal()];
        if (i12 == 1) {
            RoomJoinAnimationView roomJoinAnimationView = roomListItemVH.f().f50644l;
            Intrinsics.g(roomJoinAnimationView, "vJoin");
            jg.c.g(roomJoinAnimationView);
            F1(roomListItemVH, roomItem);
        } else if (i12 == 2) {
            Group group2 = roomListItemVH.f().f50635c;
            Intrinsics.g(group2, "groupNewPost");
            jg.c.g(group2);
            J1(roomListItemVH, roomItem);
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void G(RoomListItemVH roomListItemVH, RoomItem roomItem, List<? extends Object> list) {
        Intrinsics.h(roomListItemVH, "holder");
        Intrinsics.h(roomItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.G(roomListItemVH, roomItem, list);
        if (!list.isEmpty()) {
            Object v02 = CollectionsKt.v0(list);
            if (v02 instanceof Boolean) {
                E1(roomListItemVH, ((Boolean) v02).booleanValue());
            } else if (v02 instanceof Long) {
                G1(roomListItemVH, ((Number) v02).longValue());
            }
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public RoomListItemVH y0(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        y c11 = y.c(LayoutInflater.from(getContext()), viewGroup, false);
        Intrinsics.g(c11, "inflate(...)");
        return new RoomListItemVH(c11);
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
