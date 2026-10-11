package com.transsion.room.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import bq.z;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.noober.background.view.BLTextView;
import com.transsion.moviedetailapi.bean.RoomFilter;
import com.transsion.room.R$layout;
import com.transsion.web.api.WebConstants;
import java.util.List;
import jg.a;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/transsion/room/adapter/RoomFilterTabListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/RoomFilter;", "Lcom/transsion/room/adapter/RoomFilterTabListAdapter$FilterTabListItemVH;", "<init>", "()V", "holder", "", "isSelected", "", "E1", "(Lcom/transsion/room/adapter/RoomFilterTabListAdapter$FilterTabListItemVH;Z)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "D1", "(Landroid/view/ViewGroup;I)Lcom/transsion/room/adapter/RoomFilterTabListAdapter$FilterTabListItemVH;", "item", "B1", "(Lcom/transsion/room/adapter/RoomFilterTabListAdapter$FilterTabListItemVH;Lcom/transsion/moviedetailapi/bean/RoomFilter;)V", "", "", "payloads", "C1", "(Lcom/transsion/room/adapter/RoomFilterTabListAdapter$FilterTabListItemVH;Lcom/transsion/moviedetailapi/bean/RoomFilter;Ljava/util/List;)V", "FilterTabListItemVH", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RoomFilterTabListAdapter extends BaseQuickAdapter {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/transsion/room/adapter/RoomFilterTabListAdapter$FilterTabListItemVH;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lbq/z;", "viewBinding", "<init>", "(Lbq/z;)V", "a", "Lbq/z;", "f", "()Lbq/z;", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class FilterTabListItemVH extends BaseViewHolder {

        /* renamed from: a  reason: collision with root package name */
        private final z f60233a;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public FilterTabListItemVH(bq.z r3) {
            /*
                r2 = this;
                java.lang.String r0 = "viewBinding"
                kotlin.jvm.internal.Intrinsics.h(r3, r0)
                com.noober.background.view.BLFrameLayout r0 = r3.getRoot()
                java.lang.String r1 = "getRoot(...)"
                kotlin.jvm.internal.Intrinsics.g(r0, r1)
                r2.<init>(r0)
                r2.f60233a = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.adapter.RoomFilterTabListAdapter.FilterTabListItemVH.<init>(bq.z):void");
        }

        public final z f() {
            return this.f60233a;
        }
    }

    public RoomFilterTabListAdapter() {
        super(R$layout.item_room_list_tab, (List) null, 2, (DefaultConstructorMarker) null);
    }

    private final void E1(FilterTabListItemVH filterTabListItemVH, boolean z10) {
        int i11;
        Typeface typeface;
        filterTabListItemVH.f().f50648b.setSelected(z10);
        filterTabListItemVH.f().f50649c.setSelected(z10);
        View view = filterTabListItemVH.f().f50650d;
        Intrinsics.g(view, "vSelected");
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        view.setVisibility(i11);
        BLTextView bLTextView = filterTabListItemVH.f().f50649c;
        if (z10) {
            Context context = filterTabListItemVH.itemView.getContext();
            Intrinsics.g(context, "getContext(...)");
            typeface = a.c(context);
        } else {
            Context context2 = filterTabListItemVH.itemView.getContext();
            Intrinsics.g(context2, "getContext(...)");
            typeface = a.d(context2);
        }
        bLTextView.setTypeface(typeface);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(FilterTabListItemVH filterTabListItemVH, RoomFilter roomFilter) {
        Intrinsics.h(filterTabListItemVH, "holder");
        Intrinsics.h(roomFilter, WebConstants.FIELD_ITEM);
        filterTabListItemVH.f().f50649c.setText(roomFilter.getTitle());
        E1(filterTabListItemVH, roomFilter.isSelected());
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void G(FilterTabListItemVH filterTabListItemVH, RoomFilter roomFilter, List<? extends Object> list) {
        Intrinsics.h(filterTabListItemVH, "holder");
        Intrinsics.h(roomFilter, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.G(filterTabListItemVH, roomFilter, list);
        if (!list.isEmpty()) {
            Object v02 = CollectionsKt.v0(list);
            if (v02 instanceof Boolean) {
                E1(filterTabListItemVH, ((Boolean) v02).booleanValue());
            }
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public FilterTabListItemVH y0(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        z c11 = z.c(LayoutInflater.from(getContext()), viewGroup, false);
        Intrinsics.g(c11, "inflate(...)");
        return new FilterTabListItemVH(c11);
    }
}
