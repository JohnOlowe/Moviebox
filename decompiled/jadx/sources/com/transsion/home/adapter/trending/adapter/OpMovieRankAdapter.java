package com.transsion.home.adapter.trending.adapter;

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
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import ej.f;
import il.b;
import java.util.HashMap;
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
import rl.c;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B;\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010!R\u0014\u0010$\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006%"}, d2 = {"Lcom/transsion/home/adapter/trending/adapter/OpMovieRankAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/Subject;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "layoutResId", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "", "isSubTab", "tabId", "isHorizontal", "isTablet", "<init>", "(ILcom/transsion/home/bean/OperateItem;ZIZZ)V", "item", "pos", "", "C1", "(Lcom/transsion/moviedetailapi/bean/Subject;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "y0", "(Landroid/view/ViewGroup;I)Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/Subject;)V", "F", "Lcom/transsion/home/bean/OperateItem;", "G", "Z", "H", "I", "itemWidth", "J", "itemHeight", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class OpMovieRankAdapter extends BaseQuickAdapter {
    public static final int K = 8;
    private final OperateItem F;
    private final boolean G;
    private final int H;
    private final int I;
    private final int J;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OpMovieRankAdapter(int i11, OperateItem operateItem, boolean z10, int i12, boolean z11, boolean z12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? R$layout.item_main_operation_movie_rank : i11, operateItem, z10, i12, z11, z12);
    }

    private final void C1(Subject subject, int i11) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "browse_rank_item");
        hashMap.put("sequence", String.valueOf(i11));
        hashMap.put("tabId", String.valueOf(this.H));
        OperateItem operateItem = this.F;
        if (operateItem != null) {
            b.a(operateItem, hashMap);
        }
        b.e(subject, hashMap);
        a.f52514a.e(SubTabFragment.f54435u.a(this.H), hashMap);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, Subject subject) {
        Integer requireMemberType;
        String memberIcon;
        String str;
        String str2;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
        int e11 = k.e(getData(), subject);
        z(baseViewHolder, getItemViewType(e11));
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.main_op_movie_rank_image);
        String str3 = "";
        if (shapeableImageView != null) {
            if (subject.getBuiltIn()) {
                t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new OpMovieRankAdapter$convert$1$1(subject, shapeableImageView, (Continuation<? super OpMovieRankAdapter$convert$1$1>) null), 3, (Object) null);
            } else {
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                Cover cover = subject.getCover();
                if (cover == null || (str = cover.getUrl()) == null) {
                    str = str3;
                }
                f.b g11 = m11.g(str);
                Cover cover2 = subject.getCover();
                if (cover2 == null || (str2 = cover2.getThumbnail()) == null) {
                    str2 = str3;
                }
                g11.l(str2).i(R$mipmap.ic_img_placeholder).m(this.I).c(this.J).d(shapeableImageView);
            }
            if (!(shapeableImageView.getLayoutParams().width == this.I && shapeableImageView.getLayoutParams().height == this.J)) {
                shapeableImageView.getLayoutParams().width = this.I;
                shapeableImageView.getLayoutParams().height = this.J;
            }
        }
        if (P(e11) != 100) {
            TextView textView = (TextView) baseViewHolder.getViewOrNull(R$id.main_op_movie_rank_title);
            if (textView != null) {
                textView.setText(subject.getTitle());
                textView.setMaxWidth(this.I);
            }
            baseViewHolder.setText(R$id.main_op_movie_rank_corner, (CharSequence) subject.getCorner());
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_vip_type);
            VipInfo vipInfo = subject.getVipInfo();
            if (vipInfo == null || (requireMemberType = vipInfo.getRequireMemberType()) == null || requireMemberType.intValue() != 1) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                RequestManager with = Glide.with(getContext());
                VipInfo vipInfo2 = subject.getVipInfo();
                if (!(vipInfo2 == null || (memberIcon = vipInfo2.getMemberIcon()) == null)) {
                    str3 = memberIcon;
                }
                Intrinsics.e(((RequestBuilder) with.load(str3).placeholder(R$drawable.icon_subject_premium)).into(imageView));
            }
            if (this.G) {
                C1(subject, e11);
            } else {
                c.f63044a.g(subject, e11, this.F);
            }
        }
    }

    /* access modifiers changed from: protected */
    public BaseViewHolder y0(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        if (i11 == 100) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_main_operation_movie_rank_more, viewGroup, false);
            View findViewById = inflate.findViewById(R$id.main_op_movie_rank_image);
            if (findViewById != null) {
                findViewById.getLayoutParams().width = this.I;
                findViewById.getLayoutParams().height = this.J;
            }
            View findViewById2 = inflate.findViewById(R$id.main_op_movie_rank_more_mask);
            findViewById2.getLayoutParams().width = this.I;
            findViewById2.getLayoutParams().height = this.J;
            Intrinsics.e(inflate);
            return new BaseViewHolder(inflate);
        }
        BaseViewHolder y02 = super.y0(viewGroup, i11);
        ShapeableImageView shapeableImageView = (ShapeableImageView) y02.getViewOrNull(R$id.main_op_movie_rank_image);
        if (shapeableImageView != null) {
            shapeableImageView.getLayoutParams().width = this.I;
            shapeableImageView.getLayoutParams().height = this.J;
        }
        return y02;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OpMovieRankAdapter(int i11, OperateItem operateItem, boolean z10, int i12, boolean z11, boolean z12) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
        int i13 = 2;
        this.F = operateItem;
        this.G = z10;
        this.H = i12;
        i13 = !z11 ? z12 ? 4 : 3 : i13;
        float f11 = z11 ? 0.56f : 1.39f;
        int a11 = a0.a((((float) (((a0.b((float) RangesKt.i(y.e(), y.c())) - 12) - (i13 * 8)) - 24)) * 1.0f) / ((float) i13));
        this.I = a11;
        this.J = (int) (((float) a11) * f11);
    }
}
