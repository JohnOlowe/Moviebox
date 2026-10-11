package com.transsion.home.adapter.suboperate.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.edcation.CourseManager;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$mipmap;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingListItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import ej.f;
import il.b;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rl.h;
import wk.a;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\n\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010 J\u001f\u0010$\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0002H\u0014¢\u0006\u0004\b$\u0010%J-\u0010)\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00022\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0014¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u0010.¨\u00061"}, d2 = {"Lcom/transsion/home/adapter/suboperate/adapter/q;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/bean/RankingListItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "layoutResId", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "tabId", "<init>", "(ILcom/transsion/home/bean/OperateItem;I)V", "Landroid/content/Context;", "context", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "Landroid/view/ViewGroup;", "parent", "position", "Landroid/view/View;", "H1", "(Landroid/content/Context;Lcom/transsion/moviedetailapi/bean/Subject;Landroid/view/ViewGroup;I)Landroid/view/View;", "Landroid/widget/ImageView;", "imageView", "seenStatus", "", "L1", "(Landroid/widget/ImageView;I)V", "pos", "G1", "(I)I", "rankListItem", "J1", "(Lcom/transsion/home/bean/RankingListItem;I)V", "K1", "holder", "item", "D1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/bean/RankingListItem;)V", "", "", "payloads", "E1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/bean/RankingListItem;Ljava/util/List;)V", "F", "Lcom/transsion/home/bean/OperateItem;", "G", "I", "H", "perWidth", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class q extends BaseQuickAdapter {
    public static final int I = 8;
    private final OperateItem F;
    private final int G;
    private final int H;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(int i11, OperateItem operateItem, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? R$layout.item_provider_ranklist : i11, operateItem, i12);
    }

    /* access modifiers changed from: private */
    public static final void F1(Subject subject, q qVar, RankingListItem rankingListItem, int i11, View view) {
        h.f(subject, "opt_ranking_list");
        qVar.K1(rankingListItem, i11);
    }

    private final int G1(int i11) {
        if (i11 == 0) {
            return R$mipmap.ic_rank_01;
        }
        if (i11 == 1) {
            return R$mipmap.ic_rank_02;
        }
        if (i11 != 2) {
            return R$mipmap.ic_rank_defalut;
        }
        return R$mipmap.ic_rank_03;
    }

    private final View H1(Context context, Subject subject, ViewGroup viewGroup, int i11) {
        String str;
        String str2;
        int i12 = 0;
        View inflate = LayoutInflater.from(context).inflate(R$layout.item_provider_ranklist_items, viewGroup, false);
        View findViewById = inflate.findViewById(R$id.sub_operation_rankinglist_cover);
        Intrinsics.g(findViewById, "findViewById(...)");
        ShapeableImageView shapeableImageView = (ShapeableImageView) findViewById;
        f.b m11 = f.f61182a.m(context);
        Cover cover = subject.getCover();
        if (cover == null || (str = cover.getUrl()) == null) {
            str = "";
        }
        m11.g(str).d(shapeableImageView);
        ((TextView) inflate.findViewById(R$id.sub_operation_rankinglist_title)).setText(subject.getTitle());
        ((TextView) inflate.findViewById(R$id.sub_operation_rankinglist_tag)).setText(a.b(context, subject));
        ImageView imageView = (ImageView) inflate.findViewById(R$id.sub_operation_rankinglist_add_icon);
        if (imageView != null) {
            imageView.setOnClickListener(new p(subject, this));
        }
        Intrinsics.e(imageView);
        Integer seenStatus = subject.getSeenStatus();
        if (seenStatus != null) {
            i12 = seenStatus.intValue();
        }
        L1(imageView, i12);
        AppCompatImageView appCompatImageView = (AppCompatImageView) inflate.findViewById(R$id.sub_operation_rankinglist_rank);
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(G1(i11));
        }
        TextView textView = (TextView) inflate.findViewById(R$id.sub_operation_rankinglist_text);
        if (i11 > 2) {
            if (i11 < 9) {
                str2 = "0" + (i11 + 1);
            } else {
                str2 = String.valueOf(i11 + 1);
            }
            textView.setText(str2);
        } else {
            textView.setText("");
        }
        Intrinsics.e(inflate);
        return inflate;
    }

    /* access modifiers changed from: private */
    public static final void I1(Subject subject, q qVar, View view) {
        CourseManager.v(CourseManager.f53240a, subject, (Boolean) null, 2, (Object) null);
        a.b(subject, SubTabFragment.f54435u.a(qVar.G), "opt_banner");
    }

    private final void J1(RankingListItem rankingListItem, int i11) {
        Subject subject;
        List<Subject> subjects = rankingListItem.getSubjects();
        Integer num = null;
        if (subjects != null) {
            subject = subjects.get(i11);
        } else {
            subject = null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "browse_rank_list_item");
        hashMap.put("sequence", String.valueOf(i11));
        if (subject != null) {
            num = subject.getSubjectType();
        }
        hashMap.put("subject_type", String.valueOf(num));
        hashMap.put("tabId", String.valueOf(this.G));
        String title = rankingListItem.getTitle();
        if (title == null) {
            title = "";
        }
        hashMap.put("groupTitle", title);
        b.a(this.F, hashMap);
        if (subject != null) {
            b.e(subject, hashMap);
        }
        com.transsion.baselib.helper.a.f52514a.e(SubTabFragment.f54435u.a(this.G), hashMap);
    }

    private final void K1(RankingListItem rankingListItem, int i11) {
        Subject subject;
        List<Subject> subjects = rankingListItem.getSubjects();
        Integer num = null;
        if (subjects != null) {
            subject = subjects.get(i11);
        } else {
            subject = null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "click_rank_list_item");
        hashMap.put("sequence", String.valueOf(i11));
        if (subject != null) {
            num = subject.getSubjectType();
        }
        hashMap.put("subject_type", String.valueOf(num));
        hashMap.put("tabId", String.valueOf(this.G));
        String title = rankingListItem.getTitle();
        if (title == null) {
            title = "";
        }
        hashMap.put("groupTitle", title);
        b.a(this.F, hashMap);
        if (subject != null) {
            b.e(subject, hashMap);
        }
        com.transsion.baselib.helper.a.f52514a.b(SubTabFragment.f54435u.a(this.G), hashMap);
    }

    private final void L1(ImageView imageView, int i11) {
        int i12;
        if (i11 == 1) {
            i12 = com.transsion.baseui.R$mipmap.ic_added;
        } else {
            i12 = com.transsion.baseui.R$mipmap.ic_add;
        }
        imageView.setImageResource(i12);
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public void F(BaseViewHolder baseViewHolder, RankingListItem rankingListItem) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(rankingListItem, WebConstants.FIELD_ITEM);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R$id.sub_operation_rankinglist_root);
        linearLayout.removeAllViews();
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.width = this.H;
        linearLayout.setLayoutParams(layoutParams);
        List<Subject> subjects = rankingListItem.getSubjects();
        if (subjects != null) {
            int i11 = 0;
            for (Object next : subjects) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                Subject subject = (Subject) next;
                View H1 = H1(getContext(), subject, linearLayout, i11);
                linearLayout.addView(H1);
                H1.setOnClickListener(new o(subject, this, rankingListItem, i11));
                J1(rankingListItem, i11);
                i11 = i12;
            }
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public void G(BaseViewHolder baseViewHolder, RankingListItem rankingListItem, List<? extends Object> list) {
        int i11;
        Integer seenStatus;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(rankingListItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.G(baseViewHolder, rankingListItem, list);
        int i12 = 0;
        Subject subject = (Subject) list.get(0);
        List<Subject> subjects = rankingListItem.getSubjects();
        if (subjects != null) {
            i11 = CollectionsKt.n0(subjects, subject);
        } else {
            i11 = -1;
        }
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R$id.sub_operation_rankinglist_root);
        if (i11 >= 0 && i11 < linearLayout.getChildCount()) {
            ImageView imageView = (ImageView) linearLayout.getChildAt(i11).findViewById(R$id.sub_operation_rankinglist_add_icon);
            Intrinsics.e(imageView);
            if (!(subject == null || (seenStatus = subject.getSeenStatus()) == null)) {
                i12 = seenStatus.intValue();
            }
            L1(imageView, i12);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q(int i11, OperateItem operateItem, int i12) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(operateItem, "operateItem");
        this.F = operateItem;
        this.G = i12;
        this.H = Math.min(y.e(), y.c()) - a0.a(54.0f);
    }
}
