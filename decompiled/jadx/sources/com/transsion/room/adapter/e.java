package com.transsion.room.adapter;

import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baselib.helper.a;
import com.transsion.moviedetailapi.bean.RoomItem;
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

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/transsion/room/adapter/e;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "dataList", "<init>", "(Ljava/util/List;)V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/RoomItem;)V", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class e extends BaseQuickAdapter implements i {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(List<RoomItem> list) {
        super(R$layout.adapter_personal_room, list);
        Intrinsics.h(list, "dataList");
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, RoomItem roomItem) {
        String str;
        long j11;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(roomItem, WebConstants.FIELD_ITEM);
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.iv_cover);
        String avatar = roomItem.getAvatar();
        if (avatar != null) {
            f.f61182a.m(getContext()).g(avatar).m(a0.a(46.0f)).c(a0.a(46.0f)).d(shapeableImageView);
        }
        baseViewHolder.setText(R$id.tv_name, (CharSequence) roomItem.getName());
        int i11 = R$id.tv_focus_num;
        Long userCount = roomItem.getUserCount();
        if (userCount != null) {
            str = userCount.toString();
        } else {
            str = null;
        }
        baseViewHolder.setText(i11, (CharSequence) str + getContext().getString(R$string.check_in));
        Long newPostCount = roomItem.getNewPostCount();
        if (newPostCount != null) {
            j11 = newPostCount.longValue();
        } else {
            j11 = 0;
        }
        baseViewHolder.setVisible(R$id.tv_post_num, true);
        if (j11 <= 0) {
            baseViewHolder.setVisible(R$id.tv_post_num, false);
        } else if (j11 > 99) {
            baseViewHolder.setText(R$id.tv_post_num, (CharSequence) "99+");
        } else {
            baseViewHolder.setText(R$id.tv_post_num, (CharSequence) String.valueOf(j11));
        }
        HashMap hashMap = new HashMap();
        String groupId = roomItem.getGroupId();
        if (groupId == null) {
            groupId = "";
        }
        hashMap.put("group_id", groupId);
        hashMap.put("sequence", String.valueOf(g0(roomItem)));
        a.f52514a.a("rooms", hashMap);
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
