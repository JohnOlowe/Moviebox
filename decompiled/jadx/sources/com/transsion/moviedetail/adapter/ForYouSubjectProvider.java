package com.transsion.moviedetail.adapter;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetailapi.SubjectLayoutStyle;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.LayoutStyle;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import ej.f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
final class ForYouSubjectProvider extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final Subject f55845e;

    /* renamed from: f  reason: collision with root package name */
    private final int f55846f;

    /* renamed from: g  reason: collision with root package name */
    private final int f55847g;

    /* renamed from: h  reason: collision with root package name */
    private final float f55848h;

    /* renamed from: i  reason: collision with root package name */
    private final float f55849i;

    public ForYouSubjectProvider(Subject subject, int i11) {
        this.f55845e = subject;
        this.f55846f = i11;
        int e11 = y.e();
        this.f55847g = e11;
        float a11 = ((float) (e11 - a0.a((float) (((i11 - 1) * 8) + 24)))) / ((float) i11);
        this.f55848h = a11;
        this.f55849i = (a11 * 149.0f) / 107.0f;
    }

    public int l() {
        return 1002;
    }

    public int m() {
        String str;
        LayoutStyle style;
        Subject subject = this.f55845e;
        if (subject != null) {
            Integer subjectType = subject.getSubjectType();
            int value = SubjectType.MUSIC.getValue();
            if (subjectType != null && subjectType.intValue() == value) {
                return R$layout.movie_detail_item_for_you_hor;
            }
        }
        Subject subject2 = this.f55845e;
        if (subject2 == null || (style = subject2.getStyle()) == null) {
            str = null;
        } else {
            str = style.getShape();
        }
        if (Intrinsics.c(str, SubjectLayoutStyle.Horizontal.getValue())) {
            return R$layout.movie_detail_item_for_you_hor;
        }
        if (Intrinsics.c(str, SubjectLayoutStyle.Square.getValue())) {
            return R$layout.movie_detail_item_for_you_square;
        }
        return R$layout.movie_detail_item_for_you;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, Subject subject) {
        boolean z10;
        String str;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
        ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
        int i11 = 0;
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) layoutParams).c(false);
        }
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.iv_cover);
        if (shapeableImageView != null) {
            String str2 = null;
            if (subject.getBuiltIn()) {
                t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new ForYouSubjectProvider$convert$1$1(subject, shapeableImageView, (Continuation<? super ForYouSubjectProvider$convert$1$1>) null), 3, (Object) null);
            } else {
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                Cover cover = subject.getCover();
                if (cover != null) {
                    str2 = cover.getUrl();
                }
                f.b c11 = m11.g(str2).m((int) this.f55848h).c((int) this.f55849i);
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
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_for_you_corner);
        textView.setText(subject.getCorner());
        String corner = subject.getCorner();
        if (corner == null || corner.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i11 = 8;
        }
        textView.setVisibility(i11);
    }
}
