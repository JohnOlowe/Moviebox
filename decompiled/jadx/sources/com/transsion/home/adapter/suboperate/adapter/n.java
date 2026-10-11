package com.transsion.home.adapter.suboperate.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.BffCommonOpData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.web.api.WebConstants;
import ej.f;
import il.b;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 02\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00011B+\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b#\u0010$R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010(R\u0014\u0010-\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010(R\u0016\u0010/\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010(¨\u00062"}, d2 = {"Lcom/transsion/home/adapter/suboperate/adapter/n;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/bean/BffCommonOpData;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "layoutResId", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "tabId", "", "isTablet", "<init>", "(ILcom/transsion/home/bean/OperateItem;IZ)V", "item", "position", "", "D1", "(Lcom/transsion/home/bean/BffCommonOpData;I)V", "C1", "(Lcom/transsion/home/bean/BffCommonOpData;)Z", "newOperateItem", "E1", "(Lcom/transsion/home/bean/OperateItem;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "P", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "y0", "(Landroid/view/ViewGroup;I)Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/bean/BffCommonOpData;)V", "F", "Lcom/transsion/home/bean/OperateItem;", "G", "I", "H", "Z", "itemWidth", "J", "itemHeight", "K", "titleAreaHeight", "L", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class n extends BaseQuickAdapter {
    public static final a L = new a((DefaultConstructorMarker) null);
    public static final int M = 8;
    public static final int N = 100;
    private OperateItem F;
    private final int G;
    private final boolean H;
    private final int I;
    private final int J;
    private int K;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i11, OperateItem operateItem, int i12, boolean z10, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? R$layout.item_sub_post_list_card : i11, operateItem, i12, (i13 & 8) != 0 ? false : z10);
    }

    private final boolean C1(BffCommonOpData bffCommonOpData) {
        Integer postType = bffCommonOpData.getPostType();
        if (postType != null && postType.intValue() == 4) {
            return true;
        }
        return false;
    }

    private final void D1(BffCommonOpData bffCommonOpData, int i11) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "browse_post_list_item");
        hashMap.put("sequence", String.valueOf(i11));
        hashMap.put("tabId", String.valueOf(this.G));
        if (bffCommonOpData != null) {
            b.d(bffCommonOpData, hashMap);
        }
        b.a(this.F, hashMap);
        com.transsion.baselib.helper.a.f52514a.e(SubTabFragment.f54435u.a(this.G), hashMap);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, BffCommonOpData bffCommonOpData) {
        int i11;
        String str;
        String thumbnail;
        String str2;
        String thumbnail2;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(bffCommonOpData, WebConstants.FIELD_ITEM);
        if (this.I >= 10 && this.J >= 10) {
            String str3 = "";
            if (P(baseViewHolder.getBindingAdapterPosition()) == 100) {
                int i12 = this.J + this.K;
                ImageView imageView = (ImageView) baseViewHolder.getViewOrNull(R$id.main_op_movie_rank_image);
                if (imageView != null) {
                    Cover image = bffCommonOpData.getImage();
                    f.b m11 = f.f61182a.m(getContext());
                    if (image == null || (str2 = image.getUrl()) == null) {
                        str2 = str3;
                    }
                    f.b g11 = m11.g(str2);
                    if (!(image == null || (thumbnail2 = image.getThumbnail()) == null)) {
                        str3 = thumbnail2;
                    }
                    g11.l(str3).m(this.I).c(i12).d(imageView);
                    return;
                }
                return;
            }
            TextView textView = (TextView) baseViewHolder.getView(R$id.postTitle);
            View view = baseViewHolder.getView(R$id.videoPlay);
            if (C1(bffCommonOpData)) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            view.setVisibility(i11);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(R$id.postCover);
            imageView2.getLayoutParams().width = this.I;
            imageView2.getLayoutParams().height = this.J;
            textView.setMaxWidth(this.I);
            Cover image2 = bffCommonOpData.getImage();
            f.b m12 = f.f61182a.m(getContext());
            if (image2 == null || (str = image2.getUrl()) == null) {
                str = str3;
            }
            f.b g12 = m12.g(str);
            if (!(image2 == null || (thumbnail = image2.getThumbnail()) == null)) {
                str3 = thumbnail;
            }
            g12.l(str3).m(this.I).c(this.J).d(imageView2);
            textView.setText(bffCommonOpData.getContent());
            D1(bffCommonOpData, getData().indexOf(bffCommonOpData));
        }
    }

    public final void E1(OperateItem operateItem) {
        Intrinsics.h(operateItem, "newOperateItem");
        this.F = operateItem;
    }

    /* access modifiers changed from: protected */
    public int P(int i11) {
        String str;
        BffCommonOpData bffCommonOpData = (BffCommonOpData) f0(i11);
        if (i11 == getItemCount() - 1) {
            if (bffCommonOpData != null) {
                str = bffCommonOpData.getId();
            } else {
                str = null;
            }
            if (Intrinsics.c(str, "0")) {
                return 100;
            }
        }
        return super.P(i11);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.h(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        View findViewById = LayoutInflater.from(recyclerView.getContext()).inflate(R$layout.item_sub_post_list_card, recyclerView, false).findViewById(R$id.postTitle);
        findViewById.measure(View.MeasureSpec.makeMeasureSpec(this.I, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.K = findViewById.getMeasuredHeight();
    }

    /* access modifiers changed from: protected */
    public BaseViewHolder y0(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        if (i11 == 100) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_main_operation_movie_rank_more, viewGroup, false);
            int i12 = this.J + this.K;
            View findViewById = inflate.findViewById(R$id.main_op_movie_rank_image);
            if (findViewById != null) {
                findViewById.getLayoutParams().width = this.I;
                findViewById.getLayoutParams().height = i12;
            }
            View findViewById2 = inflate.findViewById(R$id.main_op_movie_rank_more_mask);
            if (findViewById2 != null) {
                findViewById2.getLayoutParams().width = this.I;
                findViewById2.getLayoutParams().height = i12;
            }
            Intrinsics.e(inflate);
            return new BaseViewHolder(inflate);
        }
        BaseViewHolder y02 = super.y0(viewGroup, i11);
        ImageView imageView = (ImageView) y02.getViewOrNull(R$id.postCover);
        if (imageView != null) {
            imageView.getLayoutParams().width = this.I;
            imageView.getLayoutParams().height = this.J;
        }
        return y02;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(int i11, OperateItem operateItem, int i12, boolean z10) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(operateItem, "operateItem");
        this.F = operateItem;
        this.G = i12;
        this.H = z10;
        this.K = a0.a(28.0f);
        int i13 = z10 ? 4 : 3;
        int a11 = a0.a((((float) (((a0.b((float) RangesKt.i(y.e(), y.c())) - 12) - (i13 * 8)) - 24)) * 1.0f) / ((float) i13));
        this.I = a11;
        this.J = (int) (((float) a11) * 1.39f);
    }
}
