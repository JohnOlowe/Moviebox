package com.transsion.home.tv;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import com.transsion.home.tv.adapter.l;
import com.transsion.home.tv.bean.CountryItem;
import gl.i;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR0\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010&8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001c\u00104\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R.\u0010B\u001a\u001c\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u00010>\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020\u00020<8VX\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/transsion/home/tv/TvCountrySelectDialog;", "Lcom/transsion/baseui/dialog/BaseViewBindingDialog;", "Lgl/i;", "<init>", "()V", "", "z0", "binding", "C0", "(Lgl/i;)V", "E0", "A0", "", "query", "", "Lcom/transsion/home/tv/bean/CountryItem;", "v0", "(Ljava/lang/String;)Ljava/util/List;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lkotlin/Function1;", "d", "Lkotlin/jvm/functions/Function1;", "getOnCountrySelected", "()Lkotlin/jvm/functions/Function1;", "x0", "(Lkotlin/jvm/functions/Function1;)V", "onCountrySelected", "Lkotlin/Function0;", "e", "Lkotlin/jvm/functions/Function0;", "getOnDialogDismiss", "()Lkotlin/jvm/functions/Function0;", "y0", "(Lkotlin/jvm/functions/Function0;)V", "onDialogDismiss", "Lcom/transsion/home/tv/adapter/l;", "f", "Lcom/transsion/home/tv/adapter/l;", "adapter", "g", "Ljava/util/List;", "allCountries", "", "h", "I", "dialogHeight", "i", "Ljava/lang/String;", "selectedCountryCode", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "n0", "()Lkotlin/jvm/functions/Function3;", "bindingInflater", "j", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TvCountrySelectDialog extends BaseViewBindingDialog<i> {

    /* renamed from: j  reason: collision with root package name */
    public static final a f54659j = new a((DefaultConstructorMarker) null);

    /* renamed from: k  reason: collision with root package name */
    public static final int f54660k = 8;

    /* renamed from: d  reason: collision with root package name */
    private Function1 f54661d;

    /* renamed from: e  reason: collision with root package name */
    private Function0 f54662e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final l f54663f = new l();

    /* renamed from: g  reason: collision with root package name */
    private List f54664g = CollectionsKt.l();

    /* renamed from: h  reason: collision with root package name */
    private int f54665h;

    /* renamed from: i  reason: collision with root package name */
    private String f54666i;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TvCountrySelectDialog a(List list, int i11, String str) {
            Intrinsics.h(list, "countries");
            TvCountrySelectDialog tvCountrySelectDialog = new TvCountrySelectDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("arg_countries", new ArrayList(list));
            bundle.putInt("arg_height", i11);
            bundle.putString("arg_selected_code", str);
            tvCountrySelectDialog.setArguments(bundle);
            return tvCountrySelectDialog;
        }

        private a() {
        }
    }

    private final void A0(i iVar) {
        RecyclerView recyclerView = iVar.f61423g;
        Intrinsics.g(recyclerView, "rvCountries");
        ViewCompat.setOnApplyWindowInsetsListener(iVar.getRoot(), new e(recyclerView, recyclerView.getPaddingBottom()));
        ViewCompat.requestApplyInsets(iVar.getRoot());
    }

    /* access modifiers changed from: private */
    public static final WindowInsetsCompat B0(RecyclerView recyclerView, int i11, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.h(view, "<unused var>");
        Intrinsics.h(windowInsetsCompat, "insets");
        recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), i11 + windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars()).f21406d);
        return windowInsetsCompat;
    }

    private final void C0(i iVar) {
        RecyclerView recyclerView = iVar.f61423g;
        recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
        recyclerView.setItemAnimator((RecyclerView.j) null);
        recyclerView.setAdapter(this.f54663f);
        recyclerView.setClipToPadding(true);
        this.f54663f.D1(this.f54666i);
        this.f54663f.n1(this.f54664g);
        this.f54663f.w1(new d(this));
    }

    /* access modifiers changed from: private */
    public static final void D0(TvCountrySelectDialog tvCountrySelectDialog, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        CountryItem countryItem = (CountryItem) tvCountrySelectDialog.f54663f.f0(i11);
        if (countryItem != null) {
            a.C0299a aVar = lg.a.f27369a;
            String countryName = countryItem.getCountryName();
            aVar.c("TvCountrySelectDialog", "country selected: " + countryName, false);
            Function1 function1 = tvCountrySelectDialog.f54661d;
            if (function1 != null) {
                function1.invoke(countryItem);
            }
            tvCountrySelectDialog.dismissAllowingStateLoss();
        }
    }

    private final void E0(i iVar) {
        iVar.f61418b.addTextChangedListener(new b(iVar, this));
        iVar.f61420d.setOnClickListener(new c(iVar));
    }

    /* access modifiers changed from: private */
    public static final void F0(i iVar, View view) {
        iVar.f61418b.setText("");
    }

    /* access modifiers changed from: private */
    public final List v0(String str) {
        String str2;
        String str3;
        if (str.length() == 0) {
            return this.f54664g;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.g(lowerCase, "toLowerCase(...)");
        ArrayList arrayList = new ArrayList();
        for (Object next : this.f54664g) {
            CountryItem countryItem = (CountryItem) next;
            String countryName = countryItem.getCountryName();
            if (countryName != null) {
                str2 = countryName.toLowerCase(Locale.ROOT);
                Intrinsics.g(str2, "toLowerCase(...)");
            } else {
                str2 = null;
            }
            String str4 = "";
            if (str2 == null) {
                str2 = str4;
            }
            String countryCode = countryItem.getCountryCode();
            if (countryCode != null) {
                str3 = countryCode.toLowerCase(Locale.ROOT);
                Intrinsics.g(str3, "toLowerCase(...)");
            } else {
                str3 = null;
            }
            if (str3 != null) {
                str4 = str3;
            }
            if (StringsKt.W(str2, lowerCase, false, 2, (Object) null) || Intrinsics.c(str2, lowerCase) || StringsKt.W(str4, lowerCase, false, 2, (Object) null) || Intrinsics.c(str4, lowerCase)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final void w0(TvCountrySelectDialog tvCountrySelectDialog, View view) {
        tvCountrySelectDialog.dismissAllowingStateLoss();
    }

    private final void z0() {
        Dialog dialog;
        Window window;
        if (this.f54665h > 0 && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, this.f54665h);
            window.setGravity(80);
        }
    }

    public Function3 n0() {
        return TvCountrySelectDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        setStyle(0, R$style.BottomDialogTheme);
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            List parcelableArrayList = arguments.getParcelableArrayList("arg_countries");
            if (parcelableArrayList == null) {
                parcelableArrayList = CollectionsKt.l();
            }
            this.f54664g = parcelableArrayList;
            this.f54665h = arguments.getInt("arg_height", 0);
            this.f54666i = arguments.getString("arg_selected_code");
        }
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        Function0 function0 = this.f54662e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        i iVar = (i) o0();
        if (iVar != null) {
            z0();
            C0(iVar);
            A0(iVar);
            E0(iVar);
            iVar.f61421e.setOnClickListener(new b(this));
        }
    }

    public final void x0(Function1 function1) {
        this.f54661d = function1;
    }

    public final void y0(Function0 function0) {
        this.f54662e = function0;
    }

    /* compiled from: source */
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f54667a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TvCountrySelectDialog f54668b;

        b(i iVar, TvCountrySelectDialog tvCountrySelectDialog) {
            this.f54667a = iVar;
            this.f54668b = tvCountrySelectDialog;
        }

        public void afterTextChanged(Editable editable) {
            String str;
            int i11;
            if (editable != null) {
                str = editable.toString();
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            String obj = StringsKt.n1(str).toString();
            ImageView imageView = this.f54667a.f61420d;
            if (obj.length() == 0) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            imageView.setVisibility(i11);
            this.f54668b.f54663f.n1(this.f54668b.v0(obj));
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
