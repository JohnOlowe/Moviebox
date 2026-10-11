package com.transsion.search_pugc.fragment.group.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.h;
import com.transsion.publish.api.GroupBean;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0011\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0018\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/transsion/search_pugc/fragment/group/adapter/a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/publish/api/GroupBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "layoutResId", "<init>", "(I)V", "item", "sequence", "", "E1", "(Lcom/transsion/publish/api/GroupBean;I)V", "holder", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/publish/api/GroupBean;)V", "F", "I", "D1", "()I", "width", "G", "C1", "height", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class a extends BaseQuickAdapter implements i {
    private final int F;
    private final int G;

    public a() {
        this(0, 1, (DefaultConstructorMarker) null);
    }

    private final void E1(GroupBean groupBean, int i11) {
        HashMap hashMap = new HashMap();
        String groupId = groupBean.getGroupId();
        String str = "";
        if (groupId == null) {
            groupId = str;
        }
        hashMap.put("group_id", groupId);
        hashMap.put("sequence", String.valueOf(i11));
        String ops = groupBean.getOps();
        if (ops != null) {
            str = ops;
        }
        hashMap.put("ops", str);
        com.transsion.baselib.helper.a.f52514a.a("searchresult", hashMap);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, GroupBean groupBean) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(groupBean, WebConstants.FIELD_ITEM);
        baseViewHolder.setText(R$id.tv_name, (CharSequence) groupBean.getName());
        int i11 = R$id.tv_des;
        String a11 = h.f52710a.a(groupBean.getUserCount());
        baseViewHolder.setText(i11, (CharSequence) a11 + " checkin");
        baseViewHolder.setVisible(R$id.iv_select, groupBean.getSelect());
        Context context = baseViewHolder.itemView.getContext();
        ImageView imageView = (ImageView) baseViewHolder.itemView.findViewById(R$id.iv_avatar);
        String avatar = groupBean.getAvatar();
        if (avatar != null) {
            f.a aVar = f.f61182a;
            Intrinsics.e(context);
            f.b c11 = aVar.m(context).g(avatar).i(R$color.cl34_ff).m(this.F).c(this.G);
            Intrinsics.e(imageView);
            c11.d(imageView);
        }
        E1(groupBean, g0(groupBean));
    }

    public final int C1() {
        return this.G;
    }

    public final int D1() {
        return this.F;
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return r6.h.a(this, baseQuickAdapter);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? R$layout.item_search_group : i11);
    }

    public a(int i11) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
        this.F = a0.a(48.0f);
        this.G = a0.a(48.0f);
    }
}
