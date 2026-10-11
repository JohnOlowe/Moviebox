package com.transsion.room.adapter;

import ak.k;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import bq.v;
import bq.w;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.view.RoomJoinAnimationView;
import com.tn.lib.view.RoomJoinStatus;
import com.tn.lib.widget.R$drawable;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$layout;
import com.transsion.room.R$string;
import com.transsion.room.api.RoomsViewType;
import com.transsion.web.api.WebConstants;
import dk.a;
import ej.f;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import oh.h;

@SourceDebugExtension
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\bH\u0014¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0014¢\u0006\u0004\b&\u0010'J-\u0010+\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H\u0014¢\u0006\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u0016\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00104¨\u0006>"}, d2 = {"Lcom/transsion/room/adapter/CommunityRoomsAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "Lcom/transsion/room/adapter/CommunityRoomsAdapter$RecommendRoomsItemVH;", "<init>", "()V", "Landroid/content/Context;", "context", "", "D1", "(Landroid/content/Context;)I", "holder", "", "hasJoin", "", "G1", "(Lcom/transsion/room/adapter/CommunityRoomsAdapter$RecommendRoomsItemVH;Z)V", "item", "", "newCount", "H1", "(Lcom/transsion/room/adapter/CommunityRoomsAdapter$RecommendRoomsItemVH;Lcom/transsion/moviedetailapi/bean/RoomItem;J)V", "isMatchParent", "J1", "(Z)V", "Lcom/transsion/room/api/RoomsViewType;", "type", "I1", "(Lcom/transsion/room/api/RoomsViewType;)V", "Landroid/view/View$OnClickListener;", "onClickListener", "E1", "(Landroid/content/Context;Landroid/view/View$OnClickListener;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "F1", "(Landroid/view/ViewGroup;I)Lcom/transsion/room/adapter/CommunityRoomsAdapter$RecommendRoomsItemVH;", "B1", "(Lcom/transsion/room/adapter/CommunityRoomsAdapter$RecommendRoomsItemVH;Lcom/transsion/moviedetailapi/bean/RoomItem;)V", "", "", "payloads", "C1", "(Lcom/transsion/room/adapter/CommunityRoomsAdapter$RecommendRoomsItemVH;Lcom/transsion/moviedetailapi/bean/RoomItem;Ljava/util/List;)V", "F", "I", "coverSize", "G", "Lcom/transsion/room/api/RoomsViewType;", "roomsViewType", "H", "Z", "Ljava/lang/Integer;", "itemWidth", "Lbq/w;", "J", "Lbq/w;", "footerBinding", "K", "initFooter", "RecommendRoomsItemVH", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CommunityRoomsAdapter extends BaseQuickAdapter {
    private final int F = a0.a(64.0f);
    private RoomsViewType G = RoomsViewType.TYPE_ROOM_HOME;
    private boolean H;
    private Integer I;
    private w J;
    private boolean K;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/transsion/room/adapter/CommunityRoomsAdapter$RecommendRoomsItemVH;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lbq/v;", "viewBinding", "<init>", "(Lbq/v;)V", "a", "Lbq/v;", "f", "()Lbq/v;", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class RecommendRoomsItemVH extends BaseViewHolder {

        /* renamed from: a  reason: collision with root package name */
        private final v f60230a;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public RecommendRoomsItemVH(bq.v r3) {
            /*
                r2 = this;
                java.lang.String r0 = "viewBinding"
                kotlin.jvm.internal.Intrinsics.h(r3, r0)
                androidx.constraintlayout.widget.ConstraintLayout r0 = r3.getRoot()
                java.lang.String r1 = "getRoot(...)"
                kotlin.jvm.internal.Intrinsics.g(r0, r1)
                r2.<init>(r0)
                r2.f60230a = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.adapter.CommunityRoomsAdapter.RecommendRoomsItemVH.<init>(bq.v):void");
        }

        public final v f() {
            return this.f60230a;
        }
    }

    public CommunityRoomsAdapter() {
        super(R$layout.item_recommend_rooms, (List) null, 2, (DefaultConstructorMarker) null);
    }

    private final int D1(Context context) {
        return (h.f34729a.e(context) - ((a.a(11.5f) * 4) + (a.b(12) * 2))) / 5;
    }

    private final void G1(RecommendRoomsItemVH recommendRoomsItemVH, boolean z10) {
        RoomJoinStatus roomJoinStatus;
        RoomJoinAnimationView roomJoinAnimationView = recommendRoomsItemVH.f().f50619h;
        if (z10) {
            roomJoinStatus = RoomJoinStatus.JOINED;
        } else {
            roomJoinStatus = RoomJoinStatus.JOIN;
        }
        roomJoinAnimationView.setStatus(roomJoinStatus);
    }

    private final void H1(RecommendRoomsItemVH recommendRoomsItemVH, RoomItem roomItem, long j11) {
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
                recommendRoomsItemVH.f().f50616e.setText(Utils.a().getString(R$string.x_new, new Object[]{str2}));
                recommendRoomsItemVH.f().f50616e.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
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
        recommendRoomsItemVH.f().f50616e.setText(str);
        recommendRoomsItemVH.f().f50616e.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ic_room_home_member, 0, 0, 0);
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
            Integer num = this.I;
            Intrinsics.e(num);
            i11 = num.intValue();
        }
        marginLayoutParams.width = i11;
        recommendRoomsItemVH.f().getRoot().setLayoutParams(marginLayoutParams);
        if (roomItem.getBuiltIn()) {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new CommunityRoomsAdapter$convert$1(roomItem, recommendRoomsItemVH, (Continuation<? super CommunityRoomsAdapter$convert$1>) null), 3, (Object) null);
        } else {
            String avatar = roomItem.getAvatar();
            if (avatar != null) {
                f.b c11 = f.f61182a.m(getContext()).g(avatar).m(this.F).c(this.F);
                ShapeableImageView shapeableImageView = recommendRoomsItemVH.f().f50614c;
                Intrinsics.g(shapeableImageView, "ivCover");
                c11.d(shapeableImageView);
            }
        }
        recommendRoomsItemVH.f().f50618g.setText(roomItem.getName());
        Long newPostCount = roomItem.getNewPostCount();
        if (newPostCount != null) {
            j11 = newPostCount.longValue();
        } else {
            j11 = 0;
        }
        H1(recommendRoomsItemVH, roomItem, j11);
        Collection tags2 = roomItem.getTags();
        if (!(tags2 == null || tags2.isEmpty() || (tags = roomItem.getTags()) == null || (str = (String) CollectionsKt.k0(tags)) == null)) {
            recommendRoomsItemVH.f().f50617f.setText(str);
        }
        Boolean hasJoin = roomItem.getHasJoin();
        if (hasJoin != null) {
            z10 = hasJoin.booleanValue();
        } else {
            z10 = false;
        }
        G1(recommendRoomsItemVH, z10);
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
                G1(recommendRoomsItemVH, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Long) {
                H1(recommendRoomsItemVH, roomItem, ((Number) obj).longValue());
            }
        }
    }

    public final void E1(Context context, View.OnClickListener onClickListener) {
        Intrinsics.h(context, "context");
        Intrinsics.h(onClickListener, "onClickListener");
        w c11 = w.c(LayoutInflater.from(context));
        this.J = c11;
        Intrinsics.e(c11);
        c11.getRoot().setOnClickListener(onClickListener);
        w wVar = this.J;
        Intrinsics.e(wVar);
        ConstraintLayout b11 = wVar.getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        t(b11, -1, 0);
    }

    /* access modifiers changed from: protected */
    /* renamed from: F1 */
    public RecommendRoomsItemVH y0(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        v c11 = v.c(LayoutInflater.from(getContext()), viewGroup, false);
        Intrinsics.g(c11, "inflate(...)");
        if (this.I == null) {
            this.I = Integer.valueOf(D1(getContext()));
        }
        ViewGroup.LayoutParams layoutParams = c11.getRoot().getLayoutParams();
        Integer num = this.I;
        Intrinsics.e(num);
        layoutParams.width = num.intValue();
        ViewGroup.LayoutParams layoutParams2 = c11.f50614c.getLayoutParams();
        Integer num2 = this.I;
        Intrinsics.e(num2);
        layoutParams2.height = num2.intValue();
        ViewGroup.LayoutParams layoutParams3 = c11.f50615d.getLayoutParams();
        Integer num3 = this.I;
        Intrinsics.e(num3);
        layoutParams3.height = num3.intValue();
        if (!this.K) {
            w wVar = this.J;
            if (wVar != null) {
                ViewGroup.LayoutParams layoutParams4 = wVar.getRoot().getLayoutParams();
                Integer num4 = this.I;
                Intrinsics.e(num4);
                layoutParams4.width = num4.intValue();
                ViewGroup.LayoutParams layoutParams5 = wVar.f50622c.getLayoutParams();
                Integer num5 = this.I;
                Intrinsics.e(num5);
                layoutParams5.height = num5.intValue();
            }
            this.K = true;
        }
        return new RecommendRoomsItemVH(c11);
    }

    public final void I1(RoomsViewType roomsViewType) {
        Intrinsics.h(roomsViewType, NativeComponentConstants.KEY_COMPONENT_TYPE);
        this.G = roomsViewType;
    }

    public final void J1(boolean z10) {
        this.H = z10;
    }
}
