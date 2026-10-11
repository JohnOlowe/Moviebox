package com.transsion.search.fragment.hot.adapter;

import ak.h;
import ak.k;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$string;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.bean.GroupInfo;
import com.transsion.search.widget.d;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r6.i;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/transsion/search/fragment/hot/adapter/c;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/search/bean/GroupInfo;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "parentCategory", "", "parentIndex", "sugSource", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "groupInfo", "", "E1", "(Lcom/transsion/search/bean/GroupInfo;)V", "holder", "item", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/search/bean/GroupInfo;)V", "F", "Ljava/lang/String;", "G", "I", "H", "", "Z", "mIsLowDevice", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class c extends BaseQuickAdapter implements i {
    private final String F;
    private final int G;
    private final String H;
    private final boolean I = h.f50099a.a();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(String str, int i11, String str2) {
        super(R$layout.provider_result_group, (List) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(str, "parentCategory");
        Intrinsics.h(str2, "sugSource");
        this.F = str;
        this.G = i11;
        this.H = str2;
    }

    /* access modifiers changed from: private */
    public static final void D1(c cVar, GroupInfo groupInfo, View view) {
        cVar.E1(groupInfo);
    }

    private final void E1(GroupInfo groupInfo) {
        d.f61074a.m(groupInfo, g0(groupInfo), this.F, this.G, this.I, this.H);
        if (getContext() instanceof Activity) {
            Context context = getContext();
            Intrinsics.f(context, "null cannot be cast to non-null type android.app.Activity");
            if (KeyboardUtils.g((Activity) context)) {
                Context context2 = getContext();
                Intrinsics.f(context2, "null cannot be cast to non-null type android.app.Activity");
                KeyboardUtils.d((Activity) context2);
            }
        }
        Navigator.x(TheRouter.c("/room/detail").K("id", groupInfo.getGroupId()), getContext(), (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, GroupInfo groupInfo) {
        int i11;
        String str;
        int i12;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(groupInfo, WebConstants.FIELD_ITEM);
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.search_result_provider_group_cover);
        ViewGroup.LayoutParams layoutParams = shapeableImageView.getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        oh.h hVar = oh.h.f34729a;
        Context context = shapeableImageView.getContext();
        Intrinsics.g(context, "getContext(...)");
        bVar.setMarginStart(hVar.a(context, 12.0f));
        shapeableImageView.setLayoutParams(bVar);
        f.b m11 = f.f61182a.m(getContext());
        String url = groupInfo.getCover().getUrl();
        String str2 = "";
        if (url == null) {
            url = str2;
        }
        f.b g11 = m11.g(url);
        String thumbnail = groupInfo.getCover().getThumbnail();
        if (thumbnail != null) {
            str2 = thumbnail;
        }
        g11.l(str2).m(a0.a(50.0f)).d(shapeableImageView);
        int g02 = g0(groupInfo);
        if (g02 == 0) {
            i11 = R$drawable.bg_hot_subject_no1;
        } else if (g02 == 1) {
            i11 = R$drawable.bg_hot_subject_no2;
        } else if (g02 != 2) {
            i11 = R$drawable.bg_hot_subject_no4;
        } else {
            i11 = R$drawable.bg_hot_subject_no3;
        }
        baseViewHolder.setVisible(R$id.search_result_provider_group_index_text, true);
        baseViewHolder.setBackgroundResource(R$id.search_result_provider_group_index_text, i11);
        baseViewHolder.setText(R$id.search_result_provider_group_index_text, (CharSequence) String.valueOf(g02 + 1));
        baseViewHolder.setText(R$id.search_result_provider_group_title, (CharSequence) groupInfo.getName());
        Long userCount = groupInfo.getUserCount();
        if (userCount != null) {
            str = k.d(userCount.longValue());
        } else {
            str = null;
        }
        Context context2 = getContext();
        int i13 = R$string.members;
        if (str == null) {
            str = "0";
        }
        String string = context2.getString(i13, new Object[]{str});
        Intrinsics.g(string, "getString(...)");
        baseViewHolder.setText(R$id.search_result_provider_group_member, (CharSequence) string);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        List<String> tags = groupInfo.getTags();
        if (tags != null) {
            int i14 = 0;
            for (Object next : tags) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    CollectionsKt.u();
                }
                spannableStringBuilder.append((String) next);
                List<String> tags2 = groupInfo.getTags();
                if (tags2 != null) {
                    i12 = tags2.size();
                } else {
                    i12 = 0;
                }
                if (i14 < i12 - 1) {
                    spannableStringBuilder.append("￼");
                    spannableStringBuilder.setSpan(com.transsion.search.f.b(getContext()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                i14 = i15;
            }
        }
        if (spannableStringBuilder.length() > 0) {
            baseViewHolder.setText(R$id.search_result_provider_group_des, (CharSequence) spannableStringBuilder);
            baseViewHolder.setVisible(R$id.search_result_provider_group_des, true);
        } else {
            baseViewHolder.setGone(R$id.search_result_provider_group_des, true);
        }
        baseViewHolder.setVisible(R$id.search_result_provider_group_arrow, false);
        baseViewHolder.itemView.setOnClickListener(new b(this, groupInfo));
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return r6.h.a(this, baseQuickAdapter);
    }
}
