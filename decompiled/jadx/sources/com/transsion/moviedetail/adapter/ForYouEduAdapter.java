package com.transsion.moviedetail.adapter;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.edcation.CourseManager;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\rJ-\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015¨\u0006\u001d"}, d2 = {"Lcom/transsion/moviedetail/adapter/ForYouEduAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/Subject;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "data", "<init>", "(Ljava/util/List;)V", "holder", "item", "", "E1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/Subject;)V", "C1", "", "", "payloads", "D1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/Subject;Ljava/util/List;)V", "", "F", "I", "width", "", "G", "coverW", "H", "coverH", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ForYouEduAdapter extends BaseQuickAdapter implements i {
    private final int F;
    private final float G;
    private final float H;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ForYouEduAdapter(List<Subject> list) {
        super(R$layout.movie_detail_item_for_you_edu, list);
        Intrinsics.h(list, "data");
        int e11 = y.e();
        this.F = e11;
        float a11 = ((float) (e11 - a0.a(40.0f))) / 3.0f;
        this.G = a11;
        this.H = (a11 * 149.0f) / 107.0f;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0016, code lost:
        if (r0.intValue() == 1) goto L_0x001a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void E1(com.chad.library.adapter.base.viewholder.BaseViewHolder r3, com.transsion.moviedetailapi.bean.Subject r4) {
        /*
            r2 = this;
            int r0 = com.transsion.moviedetail.R$id.ivAdd
            android.view.View r3 = r3.getViewOrNull(r0)
            androidx.appcompat.widget.AppCompatImageView r3 = (androidx.appcompat.widget.AppCompatImageView) r3
            if (r3 == 0) goto L_0x0025
            java.lang.Integer r0 = r4.getSeenStatus()
            if (r0 != 0) goto L_0x0011
            goto L_0x0019
        L_0x0011:
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L_0x0019
            goto L_0x001a
        L_0x0019:
            r1 = 0
        L_0x001a:
            r3.setSelected(r1)
            com.transsion.moviedetail.adapter.d r0 = new com.transsion.moviedetail.adapter.d
            r0.<init>(r4)
            r3.setOnClickListener(r0)
        L_0x0025:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.adapter.ForYouEduAdapter.E1(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.moviedetailapi.bean.Subject):void");
    }

    /* access modifiers changed from: private */
    public static final void F1(Subject subject, View view) {
        CourseManager.v(CourseManager.f53240a, subject, (Boolean) null, 2, (Object) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, Subject subject) {
        String str;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.iv_cover);
        if (shapeableImageView != null) {
            String str2 = null;
            if (subject.getBuiltIn()) {
                t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new ForYouEduAdapter$convert$1$1(subject, shapeableImageView, (Continuation<? super ForYouEduAdapter$convert$1$1>) null), 3, (Object) null);
            } else {
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                Cover cover = subject.getCover();
                if (cover != null) {
                    str2 = cover.getUrl();
                }
                f.b c11 = m11.g(str2).m((int) this.G).c((int) this.H);
                Cover cover2 = subject.getCover();
                if (cover2 == null || (str = cover2.getThumbnail()) == null) {
                    str = "";
                }
                c11.l(str).d(shapeableImageView);
            }
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tv_title);
        if (appCompatTextView != null) {
            appCompatTextView.setText(subject.getTitle());
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tvTag);
        if (appCompatTextView2 != null) {
            Context context2 = appCompatTextView2.getContext();
            Intrinsics.g(context2, "getContext(...)");
            appCompatTextView2.setText(a.b(context2, subject));
        }
        E1(baseViewHolder, subject);
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public void G(BaseViewHolder baseViewHolder, Subject subject, List<? extends Object> list) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        if (!list.isEmpty() && (list.get(list.size() - 1) instanceof Integer)) {
            E1(baseViewHolder, subject);
        }
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
