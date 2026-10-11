package com.transsion.home.fragment.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.flexbox.FlexboxLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.GradeGroup;
import com.transsion.home.bean.GradeItem;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$style;
import gl.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002<=B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\nJ#\u0010\u0011\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004R2\u0010'\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010.\u001a\b\u0018\u00010+R\u00020\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010)R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u0010)R.\u0010:\u001a\u001c\u0012\u0004\u0012\u000205\u0012\u0006\u0012\u0004\u0018\u000106\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u0002048VX\u0004¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006>"}, d2 = {"Lcom/transsion/home/fragment/dialog/GradeSelectDialog;", "Lcom/transsion/baseui/dialog/BaseViewBindingDialog;", "Lgl/g;", "<init>", "()V", "", "A0", "", "moduleName", "w0", "(Ljava/lang/String;)V", "id", "z0", "", "Lcom/transsion/home/bean/GradeGroup;", "gradeList", "pageName", "x0", "(Ljava/util/List;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lkotlin/Function1;", "Lcom/transsion/home/bean/GradeItem;", "d", "Lkotlin/jvm/functions/Function1;", "getOnGradeSelected", "()Lkotlin/jvm/functions/Function1;", "y0", "(Lkotlin/jvm/functions/Function1;)V", "onGradeSelected", "e", "Ljava/lang/String;", "selectedGradeId", "Lcom/transsion/home/fragment/dialog/GradeSelectDialog$b;", "f", "Lcom/transsion/home/fragment/dialog/GradeSelectDialog$b;", "gradeAdapter", "g", "GRADE_NAME", "h", "Ljava/util/List;", "i", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "n0", "()Lkotlin/jvm/functions/Function3;", "bindingInflater", "j", "a", "b", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class GradeSelectDialog extends BaseViewBindingDialog<g> {

    /* renamed from: j  reason: collision with root package name */
    public static final a f54011j = new a((DefaultConstructorMarker) null);

    /* renamed from: k  reason: collision with root package name */
    public static final int f54012k = 8;

    /* renamed from: d  reason: collision with root package name */
    private Function1 f54013d;

    /* renamed from: e  reason: collision with root package name */
    private String f54014e = "UN_GRADE";

    /* renamed from: f  reason: collision with root package name */
    private b f54015f;

    /* renamed from: g  reason: collision with root package name */
    private String f54016g = "grade_select";

    /* renamed from: h  reason: collision with root package name */
    private List f54017h;

    /* renamed from: i  reason: collision with root package name */
    private String f54018i;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @SourceDebugExtension
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B3\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\u00020\b*\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\"\u0010#R\"\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010-\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00048\u0006@BX\u000e¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u0010/R\u0014\u00102\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u0014\u00104\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u0010/R\u0014\u00107\u001a\u0002058\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u0010$¨\u00068"}, d2 = {"Lcom/transsion/home/fragment/dialog/GradeSelectDialog$b;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/bean/GradeGroup;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "initialSelectedId", "Lkotlin/Function1;", "Lcom/transsion/home/bean/GradeItem;", "", "onGradeClick", "Lkotlin/Function0;", "onDismiss", "<init>", "(Lcom/transsion/home/fragment/dialog/GradeSelectDialog;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "ctx", "gradeItem", "Lcom/transsion/baseui/widget/GradientTextView;", "F1", "(Landroid/content/Context;Lcom/transsion/home/bean/GradeItem;)Lcom/transsion/baseui/widget/GradientTextView;", "context", "", "selected", "D1", "(Lcom/transsion/baseui/widget/GradientTextView;Landroid/content/Context;Z)V", "Lcom/tn/lib/widget/TnTextView;", "btn", "isSelected", "C1", "(Lcom/tn/lib/widget/TnTextView;Z)V", "I1", "(Lcom/transsion/home/bean/GradeItem;)V", "holder", "item", "E1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/bean/GradeGroup;)V", "F", "Lkotlin/jvm/functions/Function1;", "G", "Lkotlin/jvm/functions/Function0;", "value", "H", "Ljava/lang/String;", "H1", "()Ljava/lang/String;", "selectedGradeId", "", "I", "gap", "J", "btnWidth", "K", "btnHeight", "", "L", "cornerRadius", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    private final class b extends BaseQuickAdapter {
        private final Function1<GradeItem, Unit> F;
        private final Function0<Unit> G;
        private String H;
        private final int I;
        private final int J;
        private final int K = a0.a(44.0f);
        private final float L = ((float) a0.a(999.0f));
        final /* synthetic */ GradeSelectDialog M;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(GradeSelectDialog gradeSelectDialog, String str, Function1<? super GradeItem, Unit> function1, Function0<Unit> function0) {
            super(R$layout.item_grade_group, (List) null, 2, (DefaultConstructorMarker) null);
            Intrinsics.h(str, "initialSelectedId");
            Intrinsics.h(function1, "onGradeClick");
            Intrinsics.h(function0, "onDismiss");
            this.M = gradeSelectDialog;
            this.F = function1;
            this.G = function0;
            this.H = str;
            int a11 = a0.a(12.0f);
            this.I = a11;
            this.J = (y.e() - (a11 * 4)) / 3;
        }

        private final void C1(TnTextView tnTextView, boolean z10) {
            GradientDrawable gradientDrawable;
            Context context = tnTextView.getContext();
            float f11 = this.L;
            if (z10) {
                gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{androidx.core.content.b.getColor(context, R$color.brand_new_gradient_start_20), androidx.core.content.b.getColor(context, R$color.brand_new_gradient_end_20)});
                gradientDrawable.setCornerRadius(f11);
            } else {
                gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(f11);
                gradientDrawable.setColor(androidx.core.content.b.getColor(context, R$color.white_10));
            }
            tnTextView.setBackground(gradientDrawable);
            tnTextView.setTypeface(jg.a.c(getContext()));
        }

        private final void D1(GradientTextView gradientTextView, Context context, boolean z10) {
            int color = androidx.core.content.b.getColor(context, R$color.white_80);
            int color2 = androidx.core.content.b.getColor(context, R$color.brand_new_gradient_start);
            int color3 = androidx.core.content.b.getColor(context, R$color.brand_new_gradient_center);
            int color4 = androidx.core.content.b.getColor(context, R$color.brand_new_gradient_end);
            if (!z10) {
                color2 = color;
            }
            if (!z10) {
                color3 = color;
            }
            if (z10) {
                color = color4;
            }
            gradientTextView.setGradientColors(color2, color3, color);
        }

        private final GradientTextView F1(Context context, GradeItem gradeItem) {
            String str;
            String str2;
            GradientTextView gradientTextView = new GradientTextView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
            String str3 = null;
            if (gradeItem != null) {
                str = gradeItem.getName();
            } else {
                str = null;
            }
            gradientTextView.setText(str);
            gradientTextView.setTextSize(14.0f);
            gradientTextView.setGravity(17);
            FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(this.J, this.K);
            int i11 = this.I;
            layoutParams.setMargins(0, 0, i11, i11);
            gradientTextView.setLayoutParams(layoutParams);
            if (gradeItem != null) {
                str2 = gradeItem.getGrade();
            } else {
                str2 = null;
            }
            C1(gradientTextView, Intrinsics.c(str2, this.H));
            if (gradeItem != null) {
                str3 = gradeItem.getGrade();
            }
            D1(gradientTextView, context, Intrinsics.c(str3, this.H));
            gradientTextView.setOnClickListener(new h(this, gradeItem));
            return gradientTextView;
        }

        /* access modifiers changed from: private */
        public static final void G1(b bVar, GradeItem gradeItem, View view) {
            bVar.I1(gradeItem);
        }

        private final void I1(GradeItem gradeItem) {
            String str;
            String str2;
            String grade;
            if (gradeItem != null) {
                str = gradeItem.getGrade();
            } else {
                str = null;
            }
            if (Intrinsics.c(str, this.H)) {
                this.G.invoke();
                return;
            }
            String str3 = "";
            if (gradeItem == null || (str2 = gradeItem.getGrade()) == null) {
                str2 = str3;
            }
            this.H = str2;
            notifyDataSetChanged();
            this.F.invoke(gradeItem);
            GradeSelectDialog gradeSelectDialog = this.M;
            if (!(gradeItem == null || (grade = gradeItem.getGrade()) == null)) {
                str3 = grade;
            }
            gradeSelectDialog.w0(str3);
        }

        /* access modifiers changed from: protected */
        /* renamed from: E1 */
        public void F(BaseViewHolder baseViewHolder, GradeGroup gradeGroup) {
            RecyclerView.n nVar;
            int i11;
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(gradeGroup, WebConstants.FIELD_ITEM);
            ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
            if (layoutParams instanceof RecyclerView.n) {
                nVar = (RecyclerView.n) layoutParams;
            } else {
                nVar = null;
            }
            if (nVar != null) {
                if (baseViewHolder.getBindingAdapterPosition() == 0) {
                    i11 = 0;
                } else {
                    i11 = a0.a(20.0f);
                }
                nVar.topMargin = i11;
            }
            baseViewHolder.itemView.setLayoutParams(nVar);
            TnTextView tnTextView = (TnTextView) baseViewHolder.getView(R$id.tvGroupName);
            String title = gradeGroup.getTitle();
            if (title == null || title.length() == 0) {
                tnTextView.setVisibility(8);
            } else {
                tnTextView.setVisibility(0);
                tnTextView.setText(gradeGroup.getTitle());
            }
            FlexboxLayout flexboxLayout = (FlexboxLayout) baseViewHolder.getView(R$id.flexboxGrades);
            flexboxLayout.removeAllViews();
            List<GradeItem> grades = gradeGroup.getGrades();
            if (grades != null) {
                for (GradeItem F1 : grades) {
                    Context context = flexboxLayout.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    flexboxLayout.addView(F1(context, F1));
                }
            }
        }

        public final String H1() {
            return this.H;
        }
    }

    private final void A0() {
        RecyclerView recyclerView;
        this.f54015f = new b(this, this.f54014e, new f(this), new g(this));
        g gVar = (g) o0();
        if (!(gVar == null || (recyclerView = gVar.f61400e) == null)) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            recyclerView.setAdapter(this.f54015f);
        }
        Collection collection = this.f54017h;
        if (collection == null || collection.isEmpty()) {
            b bVar = this.f54015f;
            if (bVar != null) {
                bVar.n1(new ArrayList());
                return;
            }
            return;
        }
        b bVar2 = this.f54015f;
        if (bVar2 != null) {
            bVar2.n1(this.f54017h);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit B0(GradeSelectDialog gradeSelectDialog, GradeItem gradeItem) {
        Function1 function1 = gradeSelectDialog.f54013d;
        if (function1 != null) {
            function1.invoke(gradeItem);
        }
        gradeSelectDialog.dismissAllowingStateLoss();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit C0(GradeSelectDialog gradeSelectDialog) {
        gradeSelectDialog.dismissAllowingStateLoss();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void u0(GradeSelectDialog gradeSelectDialog, View view) {
        gradeSelectDialog.dismissAllowingStateLoss();
        gradeSelectDialog.w0("close");
    }

    /* access modifiers changed from: private */
    public static final void v0(GradeSelectDialog gradeSelectDialog, View view) {
        gradeSelectDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public final void w0(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", this.f54016g);
        hashMap.put("module_name", str);
        String str2 = this.f54018i;
        if (str2 != null) {
            com.transsion.baselib.helper.a.f52514a.b(str2, hashMap);
        }
    }

    public Function3 n0() {
        return GradeSelectDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.DownloadBottomDialogTheme);
        String str = this.f54018i;
        if (str != null) {
            com.transsion.baselib.helper.a.f52514a.c(str, this.f54016g);
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.g(onCreateDialog, "onCreateDialog(...)");
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(com.transsion.baseui.R$style.BaseBottomDialogAnimation);
            window.setGravity(80);
            window.setDimAmount(0.5f);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = -1;
            attributes.height = -1;
            window.setBackgroundDrawable((Drawable) null);
            window.setAttributes(attributes);
        }
        return onCreateDialog;
    }

    public void onDestroyView() {
        RecyclerView recyclerView;
        super.onDestroyView();
        g gVar = (g) o0();
        if (!(gVar == null || (recyclerView = gVar.f61400e) == null)) {
            recyclerView.setAdapter((RecyclerView.Adapter) null);
        }
        this.f54015f = null;
    }

    public void onViewCreated(View view, Bundle bundle) {
        FrameLayout b11;
        AppCompatImageView appCompatImageView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        g gVar = (g) o0();
        if (!(gVar == null || (appCompatImageView = gVar.f61399d) == null)) {
            appCompatImageView.setOnClickListener(new d(this));
        }
        g gVar2 = (g) o0();
        if (!(gVar2 == null || (b11 = gVar2.getRoot()) == null)) {
            b11.setOnClickListener(new e(this));
        }
        A0();
    }

    public final void x0(List list, String str) {
        Intrinsics.h(list, "gradeList");
        Intrinsics.h(str, "pageName");
        this.f54017h = list;
        this.f54018i = str;
    }

    public final void y0(Function1 function1) {
        this.f54013d = function1;
    }

    public final void z0(String str) {
        Intrinsics.h(str, "id");
        this.f54014e = str;
    }
}
