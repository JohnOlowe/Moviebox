package com.transsion.home.adapter.suboperate.adapter;

import ak.k;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.h;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.helper.b;
import com.transsion.gslb.Utils;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$mipmap;
import com.transsion.home.bean.FilterItem;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 *2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001+B+\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0014¢\u0006\u0004\b \u0010!R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010'¨\u0006,"}, d2 = {"Lcom/transsion/home/adapter/suboperate/adapter/SubFilterAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/bean/FilterItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "layoutResId", "tabId", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "", "isTablet", "<init>", "(ILjava/lang/Integer;Lcom/transsion/home/bean/OperateItem;Z)V", "", "color", "Landroid/graphics/drawable/GradientDrawable;", "E1", "(Ljava/lang/String;)Landroid/graphics/drawable/GradientDrawable;", "item", "position", "", "G1", "(Lcom/transsion/home/bean/FilterItem;I)V", "F1", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "z0", "(Landroid/view/ViewGroup;I)Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/bean/FilterItem;)V", "F", "Ljava/lang/Integer;", "G", "Lcom/transsion/home/bean/OperateItem;", "H", "I", "itemWidth", "itemHeight", "J", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubFilterAdapter extends BaseQuickAdapter {
    public static final a J = new a((DefaultConstructorMarker) null);
    public static final int K = 8;
    public static final int L = 23;
    public static final int M = 3;
    public static final int N = 0;
    public static final int O = 1;
    private final Integer F;
    private final OperateItem G;
    private final int H;
    private final int I;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SubFilterAdapter(int i11, Integer num, OperateItem operateItem, boolean z10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? R$layout.item_sub_operation_filter_item : i11, num, operateItem, z10);
    }

    /* access modifiers changed from: private */
    public static final void D1(FilterItem filterItem, SubFilterAdapter subFilterAdapter, View view) {
        Uri g11 = b.f52516a.g(Uri.parse(filterItem.getDeepLink()));
        if (g11 != null) {
            k.o(g11);
        }
        subFilterAdapter.G1(filterItem, subFilterAdapter.getData().indexOf(filterItem));
    }

    private final GradientDrawable E1(String str) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(0);
        String str2 = str;
        gradientDrawable.setColors(new int[]{Color.parseColor(StringsKt.Q(str2, Utils.SEPARATOR, "#ff", false, 4, (Object) null)), Color.parseColor(StringsKt.Q(str2, Utils.SEPARATOR, "#ff", false, 4, (Object) null)), Color.parseColor(StringsKt.Q(str, Utils.SEPARATOR, "#00", false, 4, (Object) null))});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        return gradientDrawable;
    }

    private final void F1(FilterItem filterItem, int i11) {
        String str;
        int i12;
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "browse_filter");
        if (filterItem == null || (str = filterItem.getTitle()) == null) {
            str = "";
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, str);
        hashMap.put("sequence", String.valueOf(i11));
        hashMap.put("tabId", String.valueOf(this.F));
        il.b.a(this.G, hashMap);
        com.transsion.baselib.helper.a aVar = com.transsion.baselib.helper.a.f52514a;
        SubTabFragment.a aVar2 = SubTabFragment.f54435u;
        Integer num = this.F;
        if (num != null) {
            i12 = num.intValue();
        } else {
            i12 = 1;
        }
        aVar.e(aVar2.a(i12), hashMap);
    }

    private final void G1(FilterItem filterItem, int i11) {
        String str;
        int i12;
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "click_filter");
        if (filterItem == null || (str = filterItem.getTitle()) == null) {
            str = "";
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, str);
        hashMap.put("sequence", String.valueOf(i11));
        hashMap.put("tabId", String.valueOf(this.F));
        il.b.a(this.G, hashMap);
        com.transsion.baselib.helper.a aVar = com.transsion.baselib.helper.a.f52514a;
        SubTabFragment.a aVar2 = SubTabFragment.f54435u;
        Integer num = this.F;
        if (num != null) {
            i12 = num.intValue();
        } else {
            i12 = 1;
        }
        aVar.f(aVar2.a(i12), hashMap);
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, FilterItem filterItem) {
        ConstraintLayout.b bVar;
        Integer num;
        String str;
        String thumbnail;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(filterItem, WebConstants.FIELD_ITEM);
        TnTextView tnTextView = (TnTextView) baseViewHolder.getView(R$id.sub_operation_filter_title);
        ViewGroup.LayoutParams layoutParams = tnTextView.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            bVar = (ConstraintLayout.b) layoutParams;
        } else {
            bVar = null;
        }
        if (filterItem.isAll()) {
            tnTextView.setGravity(17);
            tnTextView.setTextAlignment(4);
            if (bVar != null) {
                bVar.setMarginStart(0);
            }
        } else {
            tnTextView.setGravity(8388627);
            tnTextView.setTextAlignment(5);
            if (bVar != null) {
                bVar.setMarginStart(a0.a(8.0f));
            }
        }
        tnTextView.setLayoutParams(bVar);
        if (!filterItem.isAll()) {
            String title = filterItem.getTitle();
            String str2 = "";
            if (title == null) {
                title = str2;
            }
            tnTextView.setText(title);
            tnTextView.setTextColor(h.a(R$color.white_80));
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.sub_operation_filter_icon);
            if (filterItem.getBuiltIn()) {
                t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SubFilterAdapter$convert$1(filterItem, imageView, (Continuation<? super SubFilterAdapter$convert$1>) null), 3, (Object) null);
            } else {
                f.b m11 = f.f61182a.m(getContext());
                Cover image = filterItem.getImage();
                if (image == null || (str = image.getUrl()) == null) {
                    str = str2;
                }
                f.b g11 = m11.g(str);
                Cover image2 = filterItem.getImage();
                if (!(image2 == null || (thumbnail = image2.getThumbnail()) == null)) {
                    str2 = thumbnail;
                }
                g11.l(str2).m(this.H).c(this.I).d(imageView);
            }
        } else {
            tnTextView.setTextById(R$string.all);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(R$id.sub_operation_filter_icon);
            Integer num2 = this.F;
            if ((num2 != null && num2.intValue() == 23) || ((num = this.F) != null && num.intValue() == 3)) {
                imageView2.setImageResource(R$mipmap.bg_op_filter_kids);
                tnTextView.setVisibility(4);
            } else {
                imageView2.setImageResource(R$mipmap.bg_op_filter_all);
            }
        }
        baseViewHolder.itemView.setOnClickListener(new k(filterItem, this));
        F1(filterItem, getData().indexOf(filterItem));
    }

    public int getItemViewType(int i11) {
        FilterItem filterItem = (FilterItem) CollectionsKt.l0(getData(), i11);
        int i12 = 0;
        if (filterItem != null && filterItem.isAll()) {
            i12 = 1;
        }
        return i12 ^ 1;
    }

    /* renamed from: z0 */
    public BaseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        int i12;
        Intrinsics.h(viewGroup, "parent");
        BaseViewHolder z02 = super.onCreateViewHolder(viewGroup, i11);
        ViewGroup.LayoutParams layoutParams = z02.itemView.getLayoutParams();
        if (i11 == 0) {
            i12 = a0.a(40.0f);
        } else {
            i12 = this.H;
        }
        layoutParams.width = i12;
        z02.itemView.getLayoutParams().height = this.I;
        return z02;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SubFilterAdapter(int i11, Integer num, OperateItem operateItem, boolean z10) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(operateItem, "operateItem");
        this.F = num;
        this.G = operateItem;
        int i12 = z10 ? 6 : 3;
        this.H = a0.a((((float) (((a0.b((float) Math.min(y.e(), y.c())) - 12) - (i12 * 8)) - 12)) * 1.0f) / ((float) i12));
        this.I = a0.a(40.0f);
    }
}
