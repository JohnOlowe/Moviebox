package com.transsion.home.adapter.suboperate.adapter;

import ak.k;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$drawable;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B3\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010!\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001eR\u0014\u0010#\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001e¨\u0006$"}, d2 = {"Lcom/transsion/home/adapter/suboperate/adapter/NewStyleRankContentAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/Subject;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "layoutResId", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "tabId", "", "isHorizontal", "isTablet", "<init>", "(ILcom/transsion/home/bean/OperateItem;IZZ)V", "position", "P", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "y0", "(Landroid/view/ViewGroup;I)Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/Subject;)V", "F", "Lcom/transsion/home/bean/OperateItem;", "G", "I", "H", "itemWidth", "itemHeight", "J", "descHeight", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class NewStyleRankContentAdapter extends BaseQuickAdapter {
    public static final int K = 8;
    private final OperateItem F;
    private final int G;
    private final int H;
    private final int I;
    private final int J;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NewStyleRankContentAdapter(int i11, OperateItem operateItem, int i12, boolean z10, boolean z11, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? R$layout.home_item_new_style_rank_content : i11, operateItem, i12, z10, z11);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, Subject subject) {
        Integer requireMemberType;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.main_op_movie_rank_image);
        String str6 = "";
        if (shapeableImageView != null) {
            if (subject.getBuiltIn()) {
                t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new NewStyleRankContentAdapter$convert$1$1(subject, shapeableImageView, (Continuation<? super NewStyleRankContentAdapter$convert$1$1>) null), 3, (Object) null);
            } else {
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                Cover cover = subject.getCover();
                if (cover == null || (str4 = cover.getUrl()) == null) {
                    str4 = str6;
                }
                f.b g11 = m11.g(str4);
                Cover cover2 = subject.getCover();
                if (cover2 == null || (str5 = cover2.getThumbnail()) == null) {
                    str5 = str6;
                }
                g11.l(str5).i(R$mipmap.ic_img_placeholder).m(this.H).c(this.I + this.J).d(shapeableImageView);
            }
            if (!(shapeableImageView.getLayoutParams().width == this.H && shapeableImageView.getLayoutParams().height == this.I + this.J)) {
                shapeableImageView.getLayoutParams().width = this.H;
                shapeableImageView.getLayoutParams().height = this.I + this.J;
            }
        }
        ShapeableImageView shapeableImageView2 = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.mainOpMovieRankImage);
        if (shapeableImageView2 != null) {
            if (subject.getBuiltIn()) {
                t1 unused2 = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new NewStyleRankContentAdapter$convert$2$1(subject, shapeableImageView2, (Continuation<? super NewStyleRankContentAdapter$convert$2$1>) null), 3, (Object) null);
            } else {
                f.a aVar2 = f.f61182a;
                Context context2 = shapeableImageView2.getContext();
                Intrinsics.g(context2, "getContext(...)");
                f.b m12 = aVar2.m(context2);
                Cover cover3 = subject.getCover();
                if (cover3 == null || (str2 = cover3.getUrl()) == null) {
                    str2 = str6;
                }
                f.b g12 = m12.g(str2);
                Cover cover4 = subject.getCover();
                if (cover4 == null || (str3 = cover4.getThumbnail()) == null) {
                    str3 = str6;
                }
                g12.l(str3).i(R$mipmap.ic_img_placeholder).m(this.H).c(this.I).d(shapeableImageView2);
            }
            if (!(shapeableImageView2.getLayoutParams().width == this.H && shapeableImageView2.getLayoutParams().height == this.I)) {
                shapeableImageView2.getLayoutParams().width = this.H;
                shapeableImageView2.getLayoutParams().height = this.I;
            }
        }
        if (P(k.e(getData(), subject)) != 100) {
            TextView textView = (TextView) baseViewHolder.getViewOrNull(R$id.main_op_movie_rank_title);
            if (textView != null) {
                textView.setText(subject.getTitle());
                textView.setMaxWidth(this.H);
            }
            ((TextView) baseViewHolder.getView(R$id.tvRank)).setText(String.valueOf(baseViewHolder.getBindingAdapterPosition() + 1));
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_vip_type);
            VipInfo vipInfo = subject.getVipInfo();
            if (vipInfo == null || (requireMemberType = vipInfo.getRequireMemberType()) == null || requireMemberType.intValue() != 1) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                RequestManager with = Glide.with(getContext());
                VipInfo vipInfo2 = subject.getVipInfo();
                if (vipInfo2 == null || (str = vipInfo2.getMemberIcon()) == null) {
                    str = str6;
                }
                Intrinsics.e(((RequestBuilder) with.load(str).placeholder(R$drawable.icon_subject_premium)).into(imageView));
            }
            TextView textView2 = (TextView) baseViewHolder.getView(R$id.main_op_movie_rank_corner);
            String corner = subject.getCorner();
            if (corner != null) {
                str6 = corner;
            }
            if (str6.length() > 0) {
                textView2.setVisibility(0);
                textView2.setText(str6);
                return;
            }
            textView2.setVisibility(8);
        }
    }

    /* access modifiers changed from: protected */
    public int P(int i11) {
        if (i11 == getItemCount() - 1) {
            return 100;
        }
        return super.P(i11);
    }

    /* access modifiers changed from: protected */
    public BaseViewHolder y0(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        if (i11 == 100) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_main_operation_movie_rank_more, viewGroup, false);
            View findViewById = inflate.findViewById(R$id.main_op_movie_rank_image);
            if (findViewById != null) {
                findViewById.getLayoutParams().width = this.H;
                findViewById.getLayoutParams().height = this.I + this.J;
            }
            View findViewById2 = inflate.findViewById(R$id.main_op_movie_rank_more_mask);
            findViewById2.getLayoutParams().width = this.H;
            findViewById2.getLayoutParams().height = this.I + this.J;
            Intrinsics.e(inflate);
            return new BaseViewHolder(inflate);
        }
        BaseViewHolder y02 = super.y0(viewGroup, i11);
        ShapeableImageView shapeableImageView = (ShapeableImageView) y02.getViewOrNull(R$id.mainOpMovieRankImage);
        if (shapeableImageView != null) {
            shapeableImageView.getLayoutParams().width = this.H;
            shapeableImageView.getLayoutParams().height = this.I;
        }
        return y02;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NewStyleRankContentAdapter(int i11, OperateItem operateItem, int i12, boolean z10, boolean z11) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
        int i13 = 2;
        this.F = operateItem;
        this.G = i12;
        i13 = !z10 ? z11 ? 4 : 3 : i13;
        float f11 = z10 ? 0.56f : 1.39f;
        int a11 = a0.a((((float) (((a0.b((float) RangesKt.i(y.e(), y.c())) - 12) - (i13 * 8)) - 24)) * 1.0f) / ((float) i13));
        this.H = a11;
        this.I = (int) (((float) a11) * f11);
        this.J = a0.a(27.0f);
    }
}
