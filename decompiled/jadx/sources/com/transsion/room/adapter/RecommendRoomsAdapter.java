package com.transsion.room.adapter;

import ak.k;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import bq.x;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.view.BLView;
import com.tn.lib.view.RoomJoinAnimationView;
import com.tn.lib.view.RoomJoinStatus;
import com.tn.lib.widget.R$drawable;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$layout;
import com.transsion.room.R$string;
import com.transsion.room.api.RoomsViewType;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010#\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0014¢\u0006\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\u0011\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/transsion/room/adapter/RecommendRoomsAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "Lcom/transsion/room/adapter/RecommendRoomsAdapter$RecommendRoomsItemVH;", "<init>", "()V", "holder", "", "hasJoin", "", "E1", "(Lcom/transsion/room/adapter/RecommendRoomsAdapter$RecommendRoomsItemVH;Z)V", "item", "", "newCount", "F1", "(Lcom/transsion/room/adapter/RecommendRoomsAdapter$RecommendRoomsItemVH;Lcom/transsion/moviedetailapi/bean/RoomItem;J)V", "isMatchParent", "H1", "(Z)V", "Lcom/transsion/room/api/RoomsViewType;", "type", "G1", "(Lcom/transsion/room/api/RoomsViewType;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "D1", "(Landroid/view/ViewGroup;I)Lcom/transsion/room/adapter/RecommendRoomsAdapter$RecommendRoomsItemVH;", "B1", "(Lcom/transsion/room/adapter/RecommendRoomsAdapter$RecommendRoomsItemVH;Lcom/transsion/moviedetailapi/bean/RoomItem;)V", "", "", "payloads", "C1", "(Lcom/transsion/room/adapter/RecommendRoomsAdapter$RecommendRoomsItemVH;Lcom/transsion/moviedetailapi/bean/RoomItem;Ljava/util/List;)V", "F", "I", "coverSize", "G", "Lcom/transsion/room/api/RoomsViewType;", "roomsViewType", "H", "Z", "RecommendRoomsItemVH", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RecommendRoomsAdapter extends BaseQuickAdapter {
    private final int F = a0.a(30.0f);
    private RoomsViewType G = RoomsViewType.TYPE_ROOM_HOME;
    private boolean H;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/transsion/room/adapter/RecommendRoomsAdapter$RecommendRoomsItemVH;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lbq/x;", "viewBinding", "<init>", "(Lbq/x;)V", "a", "Lbq/x;", "f", "()Lbq/x;", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class RecommendRoomsItemVH extends BaseViewHolder {

        /* renamed from: a  reason: collision with root package name */
        private final x f60231a;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public RecommendRoomsItemVH(bq.x r3) {
            /*
                r2 = this;
                java.lang.String r0 = "viewBinding"
                kotlin.jvm.internal.Intrinsics.h(r3, r0)
                androidx.constraintlayout.widget.ConstraintLayout r0 = r3.getRoot()
                java.lang.String r1 = "getRoot(...)"
                kotlin.jvm.internal.Intrinsics.g(r0, r1)
                r2.<init>(r0)
                r2.f60231a = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.adapter.RecommendRoomsAdapter.RecommendRoomsItemVH.<init>(bq.x):void");
        }

        public final x f() {
            return this.f60231a;
        }
    }

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f60232a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.transsion.room.api.RoomsViewType[] r0 = com.transsion.room.api.RoomsViewType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.room.api.RoomsViewType r1 = com.transsion.room.api.RoomsViewType.TYPE_ROOM_HOME     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.room.api.RoomsViewType r1 = com.transsion.room.api.RoomsViewType.TYPE_TRENDING     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.room.api.RoomsViewType r1 = com.transsion.room.api.RoomsViewType.TYPE_SUBJECT_DETAIL     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f60232a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.adapter.RecommendRoomsAdapter.a.<clinit>():void");
        }
    }

    public RecommendRoomsAdapter() {
        super(R$layout.item_recommend_rooms, (List) null, 2, (DefaultConstructorMarker) null);
    }

    private final void E1(RecommendRoomsItemVH recommendRoomsItemVH, boolean z10) {
        RoomJoinStatus roomJoinStatus;
        RoomJoinAnimationView roomJoinAnimationView = recommendRoomsItemVH.f().f50631h;
        if (z10) {
            roomJoinStatus = RoomJoinStatus.JOINED;
        } else {
            roomJoinStatus = RoomJoinStatus.JOIN;
        }
        roomJoinAnimationView.setStatus(roomJoinStatus);
    }

    private final void F1(RecommendRoomsItemVH recommendRoomsItemVH, RoomItem roomItem, long j11) {
        String str;
        long j12;
        String str2;
        if (this.G != RoomsViewType.TYPE_ROOM_HOME) {
            Long newPostCount = roomItem.getNewPostCount();
            if (newPostCount != null) {
                j12 = newPostCount.longValue();
            } else {
                j12 = 0;
            }
            if (j12 > 0) {
                if (j11 > 99) {
                    str2 = "99+";
                } else {
                    str2 = String.valueOf(j11);
                }
                recommendRoomsItemVH.f().f50628e.setText(Utils.a().getString(R$string.x_new, new Object[]{str2}));
                recommendRoomsItemVH.f().f50628e.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                return;
            }
        }
        if (roomItem.getUserCount() != null) {
            Long userCount = roomItem.getUserCount();
            Intrinsics.e(userCount);
            str = k.d(userCount.longValue());
        } else {
            str = "0";
        }
        recommendRoomsItemVH.f().f50628e.setText(str);
        recommendRoomsItemVH.f().f50628e.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ic_room_member, 0, 0, 0);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(RecommendRoomsItemVH recommendRoomsItemVH, RoomItem roomItem) {
        int i11;
        long j11;
        boolean z10;
        List<String> tags;
        String str;
        Intrinsics.h(recommendRoomsItemVH, "holder");
        Intrinsics.h(roomItem, WebConstants.FIELD_ITEM);
        ViewGroup.LayoutParams layoutParams = recommendRoomsItemVH.f().getRoot().getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (this.H) {
            i11 = -1;
        } else {
            i11 = dk.a.b(104);
        }
        marginLayoutParams.width = i11;
        recommendRoomsItemVH.f().getRoot().setLayoutParams(marginLayoutParams);
        String avatar = roomItem.getAvatar();
        if (avatar != null) {
            f.a aVar = f.f61182a;
            f.b a11 = aVar.m(getContext()).g(avatar).m(this.F).c(this.F).a(30);
            ShapeableImageView shapeableImageView = recommendRoomsItemVH.f().f50627d;
            Intrinsics.g(shapeableImageView, "ivCoverBg");
            a11.d(shapeableImageView);
            f.b c11 = aVar.m(getContext()).g(avatar).m(this.F).c(this.F);
            ShapeableImageView shapeableImageView2 = recommendRoomsItemVH.f().f50626c;
            Intrinsics.g(shapeableImageView2, "ivCover");
            c11.d(shapeableImageView2);
        }
        recommendRoomsItemVH.f().f50630g.setText(roomItem.getName());
        Long newPostCount = roomItem.getNewPostCount();
        if (newPostCount != null) {
            j11 = newPostCount.longValue();
        } else {
            j11 = 0;
        }
        F1(recommendRoomsItemVH, roomItem, j11);
        Collection tags2 = roomItem.getTags();
        if (!(tags2 == null || tags2.isEmpty() || (tags = roomItem.getTags()) == null || (str = (String) CollectionsKt.k0(tags)) == null)) {
            recommendRoomsItemVH.f().f50629f.setText(str);
        }
        Boolean hasJoin = roomItem.getHasJoin();
        if (hasJoin != null) {
            z10 = hasJoin.booleanValue();
        } else {
            z10 = false;
        }
        E1(recommendRoomsItemVH, z10);
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void G(RecommendRoomsItemVH recommendRoomsItemVH, RoomItem roomItem, List<? extends Object> list) {
        Intrinsics.h(recommendRoomsItemVH, "holder");
        Intrinsics.h(roomItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.G(recommendRoomsItemVH, roomItem, list);
        if (!list.isEmpty()) {
            Object obj = list.get(list.size() - 1);
            if (obj instanceof Boolean) {
                E1(recommendRoomsItemVH, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Long) {
                F1(recommendRoomsItemVH, roomItem, ((Number) obj).longValue());
            }
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public RecommendRoomsItemVH y0(ViewGroup viewGroup, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.h(viewGroup, "parent");
        int i12 = 0;
        x c11 = x.c(LayoutInflater.from(getContext()), viewGroup, false);
        Intrinsics.g(c11, "inflate(...)");
        int i13 = a.f60232a[this.G.ordinal()];
        boolean z10 = true;
        if (i13 == 1) {
            c11.f50630g.setTextSize(13.0f);
            c11.f50629f.setTextSize(13.0f);
            c11.f50628e.setTextSize(13.0f);
        } else if (i13 == 2 || i13 == 3) {
            c11.f50630g.setTextSize(12.0f);
            c11.f50629f.setTextSize(11.0f);
            c11.f50628e.setTextSize(11.0f);
            ViewGroup.LayoutParams layoutParams = c11.f50625b.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.width = -1;
            }
            c11.f50625b.setLayoutParams(marginLayoutParams);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        BLView bLView = c11.f50632i;
        Intrinsics.g(bLView, "vStroke");
        if (this.G != RoomsViewType.TYPE_ROOM_HOME) {
            z10 = false;
        }
        if (!z10) {
            i12 = 8;
        }
        bLView.setVisibility(i12);
        return new RecommendRoomsItemVH(c11);
    }

    public final void G1(RoomsViewType roomsViewType) {
        Intrinsics.h(roomsViewType, NativeComponentConstants.KEY_COMPONENT_TYPE);
        this.G = roomsViewType;
    }

    public final void H1(boolean z10) {
        this.H = z10;
    }
}
