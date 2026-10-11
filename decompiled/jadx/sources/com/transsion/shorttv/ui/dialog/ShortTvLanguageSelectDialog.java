package com.transsion.shorttv.ui.dialog;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.R$style;
import com.transsion.shorttv.base.dialog.BaseViewBindingDialog;
import com.transsion.shorttv.base.widget.NpaLinearLayoutManager;
import com.transsion.shorttv.bean.DubsInfo;
import com.transsion.shorttv.bean.DubsInfoData;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.adapter.k;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import ds.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import ms.t;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 F2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0004J!\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001e\u001a\u00020\u00072\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00070\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020$2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b%\u0010&J!\u0010'\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u000f8\u0002XD¢\u0006\u0006\n\u0004\b)\u0010*R\u001b\u00101\u001a\u00020,8BX\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001b\u00106\u001a\u0002028BX\u0002¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R$\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R.\u0010E\u001a\u001c\u0012\u0004\u0012\u00020@\u0012\u0006\u0012\u0004\u0018\u00010A\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u00020?8VX\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006H"}, d2 = {"Lcom/transsion/shorttv/ui/dialog/ShortTvLanguageSelectDialog;", "Lcom/transsion/shorttv/base/dialog/BaseViewBindingDialog;", "Lms/t;", "<init>", "()V", "Landroid/view/View;", "view", "", "A0", "(Landroid/view/View;)V", "r0", "initView", "v0", "Lcom/transsion/shorttv/bean/DubsInfoData;", "dubsInfo", "", "currentSubjectId", "w0", "(Lcom/transsion/shorttv/bean/DubsInfoData;Ljava/lang/String;)V", "Lcom/transsion/shorttv/bean/Subject;", "subject", "x0", "(Lcom/transsion/shorttv/bean/Subject;)V", "", "type", "D0", "(I)V", "Lkotlin/Function1;", "Lcom/transsion/shorttv/bean/DubsInfo;", "callback", "C0", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "c", "Ljava/lang/String;", "TAG", "Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;", "d", "Lkotlin/Lazy;", "u0", "()Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;", "shortTvViewModel", "Lws/a;", "e", "t0", "()Lws/a;", "shortTvSubViewModel", "Lcom/transsion/shorttv/ui/adapter/k;", "f", "Lcom/transsion/shorttv/ui/adapter/k;", "selectAdapter", "g", "Lkotlin/jvm/functions/Function1;", "h", "I", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "l0", "()Lkotlin/jvm/functions/Function3;", "bindingInflater", "i", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvLanguageSelectDialog extends BaseViewBindingDialog<t> {

    /* renamed from: i  reason: collision with root package name */
    public static final a f65445i = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private final String f65446c = "ShortTvLanguageSelectDialog";

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f65447d = FragmentViewModelLazyKt.a(this, Reflection.b(ShortTvViewModel.class), new ShortTvLanguageSelectDialog$special$$inlined$activityViewModels$default$1(this), new ShortTvLanguageSelectDialog$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f65448e = FragmentViewModelLazyKt.a(this, Reflection.b(ws.a.class), new ShortTvLanguageSelectDialog$special$$inlined$activityViewModels$default$3(this), new ShortTvLanguageSelectDialog$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: f  reason: collision with root package name */
    private k f65449f;

    /* renamed from: g  reason: collision with root package name */
    private Function1 f65450g;

    /* renamed from: h  reason: collision with root package name */
    private int f65451h;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void A0(View view) {
        view.post(new o(this, view));
    }

    /* access modifiers changed from: private */
    public static final void B0(ShortTvLanguageSelectDialog shortTvLanguageSelectDialog, View view) {
        int i11 = (int) (((float) shortTvLanguageSelectDialog.getResources().getDisplayMetrics().heightPixels) * 0.7f);
        if (view.getMeasuredHeight() > i11) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i11;
            } else {
                layoutParams = null;
            }
            view.setLayoutParams(layoutParams);
        }
    }

    private final void initView() {
        RecyclerView recyclerView;
        t tVar;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatImageView appCompatImageView;
        t tVar2 = (t) m0();
        if (!(tVar2 == null || (appCompatImageView = tVar2.f75930b) == null)) {
            appCompatImageView.setOnClickListener(new l(this));
        }
        int i11 = this.f65451h;
        if (i11 == 1) {
            t tVar3 = (t) m0();
            if (!(tVar3 == null || (appCompatTextView2 = tVar3.f75933e) == null)) {
                appCompatTextView2.setText(getString(R$string.short_tv_audio));
            }
        } else if (!(i11 != 2 || (tVar = (t) m0()) == null || (appCompatTextView = tVar.f75933e) == null)) {
            appCompatTextView.setText(getString(R$string.short_tv_subtitles));
        }
        k kVar = new k();
        kVar.w1(new m(this));
        this.f65449f = kVar;
        t tVar4 = (t) m0();
        if (tVar4 != null && (recyclerView = tVar4.f75932d) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.f65449f);
        }
    }

    private final void r0(View view) {
        if (Build.VERSION.SDK_INT >= 35) {
            ViewCompat.setOnApplyWindowInsetsListener(view, new n());
        }
    }

    /* access modifiers changed from: private */
    public static final WindowInsetsCompat s0(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.h(view, "v");
        Intrinsics.h(windowInsetsCompat, "insets");
        int i11 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars()).f21406d;
        if (i11 > 0) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i11);
        }
        return windowInsetsCompat;
    }

    private final ws.a t0() {
        return (ws.a) this.f65448e.getValue();
    }

    private final ShortTvViewModel u0() {
        return (ShortTvViewModel) this.f65447d.getValue();
    }

    private final void v0() {
        Collection dubs;
        Collection dubs2;
        DubsInfoData dubsInfoData = (DubsInfoData) u0().Z().f();
        Subject subject = (Subject) u0().H0().f();
        String Y = u0().Y();
        if (Y == null) {
            if (subject != null) {
                Y = subject.getSubjectId();
            } else {
                Y = null;
            }
        }
        int i11 = this.f65451h;
        if (i11 == 1) {
            if (dubsInfoData == null || (dubs2 = dubsInfoData.getDubs()) == null || dubs2.isEmpty()) {
                dismissAllowingStateLoss();
            } else {
                w0(dubsInfoData, Y);
            }
        } else if (i11 == 2) {
            x0(subject);
        } else if (dubsInfoData == null || (dubs = dubsInfoData.getDubs()) == null || dubs.isEmpty()) {
            x0(subject);
        } else {
            w0(dubsInfoData, Y);
        }
    }

    private final void w0(DubsInfoData dubsInfoData, String str) {
        ArrayList arrayList;
        List<DubsInfo> dubs = dubsInfoData.getDubs();
        Integer num = null;
        if (dubs != null) {
            Iterable<DubsInfo> iterable = dubs;
            arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
            for (DubsInfo copy$default : iterable) {
                DubsInfo copy$default2 = DubsInfo.copy$default(copy$default, (String) null, (String) null, (String) null, false, 15, (Object) null);
                copy$default2.setSelected(Intrinsics.c(copy$default2.getSubjectId(), str));
                arrayList.add(copy$default2);
            }
        } else {
            arrayList = null;
        }
        a.C0299a aVar = lg.a.f27369a;
        String str2 = this.f65446c;
        if (arrayList != null) {
            num = Integer.valueOf(arrayList.size());
        }
        a.C0299a.f(aVar, str2, "initDubsData, size:" + num, false, 4, (Object) null);
        k kVar = this.f65449f;
        if (kVar != null) {
            kVar.n1(arrayList);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: com.transsion.shorttv.bean.DubsInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: com.transsion.shorttv.bean.DubsInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: com.transsion.shorttv.bean.DubsInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: com.transsion.shorttv.bean.DubsInfo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void x0(com.transsion.shorttv.bean.Subject r15) {
        /*
            r14 = this;
            ws.a r0 = r14.t0()
            androidx.lifecycle.b0 r0 = r0.d()
            java.lang.Object r0 = r0.f()
            java.util.List r0 = (java.util.List) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r2 = r14.f65451h
            r3 = 1
            r4 = 0
            r5 = 2
            if (r2 != r5) goto L_0x006d
            r2 = 0
            if (r0 == 0) goto L_0x0045
            r6 = r0
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r7 = r6 instanceof java.util.Collection
            if (r7 == 0) goto L_0x002e
            r7 = r6
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L_0x002e
            goto L_0x0045
        L_0x002e:
            java.util.Iterator r6 = r6.iterator()
        L_0x0032:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0045
            java.lang.Object r7 = r6.next()
            ts.b r7 = (ts.b) r7
            boolean r7 = r7.d()
            if (r7 == 0) goto L_0x0032
            r2 = r3
        L_0x0045:
            com.transsion.shorttv.bean.DubsInfo r13 = new com.transsion.shorttv.bean.DubsInfo
            if (r15 == 0) goto L_0x004f
            java.lang.String r6 = r15.getSubjectId()
            r7 = r6
            goto L_0x0050
        L_0x004f:
            r7 = r4
        L_0x0050:
            int r6 = com.transsion.shorttv.R$string.short_tv_subtitles_off
            java.lang.String r8 = r14.getString(r6)
            r11 = 8
            r12 = 0
            java.lang.String r9 = "off"
            r10 = 0
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r13.setSubtitle(r3)
            r2 = r2 ^ r3
            r13.setSelected(r2)
            r13.setSubInfo(r4)
            r1.add(r13)
        L_0x006d:
            if (r0 == 0) goto L_0x00b5
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0075:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00b5
            java.lang.Object r2 = r0.next()
            ts.b r2 = (ts.b) r2
            com.transsion.shorttv.bean.DubsInfo r13 = new com.transsion.shorttv.bean.DubsInfo
            if (r15 == 0) goto L_0x008b
            java.lang.String r6 = r15.getSubjectId()
            r7 = r6
            goto L_0x008c
        L_0x008b:
            r7 = r4
        L_0x008c:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r6 = r2.a()
            java.lang.String r8 = r6.getLanName()
            com.transsion.subtitle_download.db.SubtitleDownloadTable r6 = r2.a()
            java.lang.String r9 = r6.getLan()
            r11 = 8
            r12 = 0
            r10 = 0
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r13.setSubtitle(r3)
            boolean r6 = r2.d()
            r13.setSelected(r6)
            r13.setSubInfo(r2)
            r1.add(r13)
            goto L_0x0075
        L_0x00b5:
            int r15 = r14.f65451h
            if (r15 != r5) goto L_0x0181
            ws.a r15 = r14.t0()
            java.lang.String r15 = r15.c()
            if (r15 == 0) goto L_0x00f9
            java.lang.String r0 = "OFF"
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r15, r0)
            if (r0 != 0) goto L_0x00f9
            java.util.Iterator r0 = r1.iterator()
        L_0x00cf:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00f5
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.transsion.shorttv.bean.DubsInfo r3 = (com.transsion.shorttv.bean.DubsInfo) r3
            ts.b r3 = r3.getSubInfo()
            if (r3 == 0) goto L_0x00ed
            com.transsion.subtitle_download.db.SubtitleDownloadTable r3 = r3.a()
            if (r3 == 0) goto L_0x00ed
            java.lang.String r3 = r3.getId()
            goto L_0x00ee
        L_0x00ed:
            r3 = r4
        L_0x00ee:
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r15)
            if (r3 == 0) goto L_0x00cf
            goto L_0x00f6
        L_0x00f5:
            r2 = r4
        L_0x00f6:
            com.transsion.shorttv.bean.DubsInfo r2 = (com.transsion.shorttv.bean.DubsInfo) r2
            goto L_0x00fa
        L_0x00f9:
            r2 = r4
        L_0x00fa:
            java.util.Iterator r0 = r1.iterator()
        L_0x00fe:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0118
            java.lang.Object r3 = r0.next()
            r5 = r3
            com.transsion.shorttv.bean.DubsInfo r5 = (com.transsion.shorttv.bean.DubsInfo) r5
            java.lang.String r5 = r5.getLanCode()
            java.lang.String r6 = "off"
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r6)
            if (r5 == 0) goto L_0x00fe
            r4 = r3
        L_0x0118:
            com.transsion.shorttv.bean.DubsInfo r4 = (com.transsion.shorttv.bean.DubsInfo) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x0123:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0140
            java.lang.Object r3 = r1.next()
            r5 = r3
            com.transsion.shorttv.bean.DubsInfo r5 = (com.transsion.shorttv.bean.DubsInfo) r5
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r5, r2)
            if (r6 != 0) goto L_0x0123
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r4)
            if (r5 != 0) goto L_0x0123
            r0.add(r3)
            goto L_0x0123
        L_0x0140:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r2 == 0) goto L_0x014a
            r1.add(r2)
        L_0x014a:
            if (r4 == 0) goto L_0x014f
            r1.add(r4)
        L_0x014f:
            r1.addAll(r0)
            lg.a$a r5 = lg.a.f27369a
            java.lang.String r6 = r14.f65446c
            int r0 = r1.size()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "initSubtitleData, sorted size:"
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = ", initialId:"
            r2.append(r0)
            r2.append(r15)
            java.lang.String r7 = r2.toString()
            r9 = 4
            r10 = 0
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            com.transsion.shorttv.ui.adapter.k r15 = r14.f65449f
            if (r15 == 0) goto L_0x01a7
            r15.n1(r1)
            goto L_0x01a7
        L_0x0181:
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r3 = r14.f65446c
            int r15 = r1.size()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = "initSubtitleData, size:"
            r0.append(r4)
            r0.append(r15)
            java.lang.String r4 = r0.toString()
            r6 = 4
            r7 = 0
            r5 = 0
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)
            com.transsion.shorttv.ui.adapter.k r15 = r14.f65449f
            if (r15 == 0) goto L_0x01a7
            r15.n1(r1)
        L_0x01a7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.dialog.ShortTvLanguageSelectDialog.x0(com.transsion.shorttv.bean.Subject):void");
    }

    /* access modifiers changed from: private */
    public static final void y0(ShortTvLanguageSelectDialog shortTvLanguageSelectDialog, View view) {
        shortTvLanguageSelectDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void z0(ShortTvLanguageSelectDialog shortTvLanguageSelectDialog, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        DubsInfo dubsInfo;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!d.f72915a.a(view.getId(), 1000)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof DubsInfo) {
                dubsInfo = (DubsInfo) item;
            } else {
                dubsInfo = null;
            }
            if (dubsInfo == null) {
                a.C0299a.f(lg.a.f27369a, "ShortTvLan", "item为空？", false, 4, (Object) null);
                shortTvLanguageSelectDialog.dismissAllowingStateLoss();
            } else if (dubsInfo.isSelected()) {
                a.C0299a.f(lg.a.f27369a, "ShortTvLan", "已选中 直接关闭弹窗", false, 4, (Object) null);
                shortTvLanguageSelectDialog.dismissAllowingStateLoss();
            } else {
                a.C0299a aVar = lg.a.f27369a;
                String lanName = dubsInfo.getLanName();
                a.C0299a.f(aVar, "ShortTvLan", "选中 :" + lanName, false, 4, (Object) null);
                Function1 function1 = shortTvLanguageSelectDialog.f65450g;
                if (function1 != null) {
                    function1.invoke(dubsInfo);
                }
                shortTvLanguageSelectDialog.dismissAllowingStateLoss();
            }
        }
    }

    public final void C0(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.f65450g = function1;
    }

    public final void D0(int i11) {
        this.f65451h = i11;
    }

    public Function3 l0() {
        return ShortTvLanguageSelectDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.ShortTvBottomDialogTheme);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.g(onCreateDialog, "onCreateDialog(...)");
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.ShortTvBottomDialogAnimation);
            window.setGravity(80);
            window.setDimAmount(0.0f);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = -1;
            window.setBackgroundDrawable((Drawable) null);
            window.setAttributes(attributes);
        }
        return onCreateDialog;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        initView();
        v0();
        A0(view);
        r0(view);
    }
}
