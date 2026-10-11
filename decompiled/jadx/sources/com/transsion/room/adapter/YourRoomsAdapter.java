package com.transsion.room.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.view.BLTextView;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$layout;
import com.transsion.room.R$string;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/transsion/room/adapter/YourRoomsAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "Lcom/transsion/room/adapter/YourRoomsAdapter$YourRoomsItemVH;", "<init>", "()V", "holder", "", "newCount", "", "E1", "(Lcom/transsion/room/adapter/YourRoomsAdapter$YourRoomsItemVH;J)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "D1", "(Landroid/view/ViewGroup;I)Lcom/transsion/room/adapter/YourRoomsAdapter$YourRoomsItemVH;", "item", "B1", "(Lcom/transsion/room/adapter/YourRoomsAdapter$YourRoomsItemVH;Lcom/transsion/moviedetailapi/bean/RoomItem;)V", "", "", "payloads", "C1", "(Lcom/transsion/room/adapter/YourRoomsAdapter$YourRoomsItemVH;Lcom/transsion/moviedetailapi/bean/RoomItem;Ljava/util/List;)V", "F", "I", "coverSize", "YourRoomsItemVH", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class YourRoomsAdapter extends BaseQuickAdapter {
    private final int F = a0.a(78.0f);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/transsion/room/adapter/YourRoomsAdapter$YourRoomsItemVH;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lbq/a0;", "viewBinding", "<init>", "(Lbq/a0;)V", "a", "Lbq/a0;", "f", "()Lbq/a0;", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class YourRoomsItemVH extends BaseViewHolder {

        /* renamed from: a  reason: collision with root package name */
        private final bq.a0 f60236a;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public YourRoomsItemVH(bq.a0 r3) {
            /*
                r2 = this;
                java.lang.String r0 = "viewBinding"
                kotlin.jvm.internal.Intrinsics.h(r3, r0)
                androidx.constraintlayout.widget.ConstraintLayout r0 = r3.getRoot()
                java.lang.String r1 = "getRoot(...)"
                kotlin.jvm.internal.Intrinsics.g(r0, r1)
                r2.<init>(r0)
                r2.f60236a = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.adapter.YourRoomsAdapter.YourRoomsItemVH.<init>(bq.a0):void");
        }

        public final bq.a0 f() {
            return this.f60236a;
        }
    }

    public YourRoomsAdapter() {
        super(R$layout.item_your_rooms, (List) null, 2, (DefaultConstructorMarker) null);
    }

    private final void E1(YourRoomsItemVH yourRoomsItemVH, long j11) {
        boolean z10;
        int i11;
        String str;
        BLTextView bLTextView = yourRoomsItemVH.f().f50455d;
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
        yourRoomsItemVH.f().f50455d.setText(Utils.a().getString(R$string.x_new, new Object[]{str}));
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(YourRoomsItemVH yourRoomsItemVH, RoomItem roomItem) {
        long j11;
        Intrinsics.h(yourRoomsItemVH, "holder");
        Intrinsics.h(roomItem, WebConstants.FIELD_ITEM);
        String avatar = roomItem.getAvatar();
        if (avatar != null) {
            f.b c11 = f.f61182a.m(getContext()).g(avatar).m(this.F).c(this.F);
            ShapeableImageView shapeableImageView = yourRoomsItemVH.f().f50453b;
            Intrinsics.g(shapeableImageView, "ivCover");
            c11.d(shapeableImageView);
        }
        yourRoomsItemVH.f().f50454c.setText(roomItem.getName());
        Long newPostCount = roomItem.getNewPostCount();
        if (newPostCount != null) {
            j11 = newPostCount.longValue();
        } else {
            j11 = 0;
        }
        E1(yourRoomsItemVH, j11);
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void G(YourRoomsItemVH yourRoomsItemVH, RoomItem roomItem, List<? extends Object> list) {
        Intrinsics.h(yourRoomsItemVH, "holder");
        Intrinsics.h(roomItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.G(yourRoomsItemVH, roomItem, list);
        if (!list.isEmpty()) {
            Object v02 = CollectionsKt.v0(list);
            if (v02 instanceof Long) {
                E1(yourRoomsItemVH, ((Number) v02).longValue());
            }
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public YourRoomsItemVH y0(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        bq.a0 c11 = bq.a0.c(LayoutInflater.from(getContext()), viewGroup, false);
        Intrinsics.g(c11, "inflate(...)");
        return new YourRoomsItemVH(c11);
    }
}
