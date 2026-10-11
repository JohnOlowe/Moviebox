package com.transsion.room.adapter;

import ab.n;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baseui.util.a;
import com.transsion.baseui.widget.PileLayout;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$drawable;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.R$string;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/transsion/room/adapter/d;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "dataList", "<init>", "(Ljava/util/List;)V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/RoomItem;)V", "", "F", "I", "C1", "()I", "sz", "Lab/n;", "G", "Lab/n;", "shapeModel", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class d extends BaseQuickAdapter implements i {
    private final int F = a0.a(20.0f);
    private n G;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(List<RoomItem> list) {
        super(R$layout.adapter_hot_room, list);
        Intrinsics.h(list, "dataList");
        n m11 = n.a().q(0, 20.0f).p(n.f35878m).m();
        Intrinsics.g(m11, "build(...)");
        this.G = m11;
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, RoomItem roomItem) {
        String str;
        int i11;
        String str2;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(roomItem, WebConstants.FIELD_ITEM);
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.iv_cover);
        String avatar = roomItem.getAvatar();
        if (avatar != null) {
            f.f61182a.m(getContext()).g(avatar).m(a0.a(48.0f)).c(a0.a(48.0f)).d(shapeableImageView);
        }
        baseViewHolder.setText(R$id.tv_name, (CharSequence) roomItem.getName());
        baseViewHolder.setText(R$id.tv_desc, (CharSequence) roomItem.getDescription());
        int i12 = R$id.tv_focus_num;
        Long postCount = roomItem.getPostCount();
        if (postCount != null) {
            str = postCount.toString();
        } else {
            str = null;
        }
        baseViewHolder.setText(i12, (CharSequence) str + getContext().getResources().getString(R$string.str_checkin));
        PileLayout pileLayout = (PileLayout) baseViewHolder.getView(R$id.pl_member_ic);
        pileLayout.removeAllViews();
        List<String> memberAvatars = roomItem.getMemberAvatars();
        if (memberAvatars != null) {
            i11 = memberAvatars.size();
        } else {
            i11 = 0;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            List<String> memberAvatars2 = roomItem.getMemberAvatars();
            if (memberAvatars2 != null) {
                str2 = memberAvatars2.get(i13);
            } else {
                str2 = null;
            }
            ShapeableImageView shapeableImageView2 = new ShapeableImageView(getContext());
            shapeableImageView2.setStrokeWidth(a.f52697a.a(getContext(), 1.0f));
            shapeableImageView2.setStrokeColor(b.getColorStateList(getContext(), 17170443));
            shapeableImageView2.setShapeAppearanceModel(this.G);
            if (str2 != null) {
                f.f61182a.m(getContext()).g(str2).m(this.F).c(this.F).i(R$drawable.ic_avatar_default).d(shapeableImageView2);
            }
            int i14 = this.F;
            pileLayout.addView(shapeableImageView2, i14, i14);
        }
        HashMap hashMap = new HashMap();
        String groupId = roomItem.getGroupId();
        if (groupId == null) {
            groupId = "";
        }
        hashMap.put("group_id", groupId);
        hashMap.put("sequence", String.valueOf(g0(roomItem)));
        com.transsion.baselib.helper.a.f52514a.a("rooms", hashMap);
    }

    public final int C1() {
        return this.F;
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
