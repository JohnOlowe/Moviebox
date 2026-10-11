package com.transsion.usercenter.laboratory;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bh.a;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.db.mcc.LocalMcc;
import fw.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import uh.b;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u0010\u001a\u00020\u00042\u0010\u0010\r\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/transsion/usercenter/laboratory/MccActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "", "initView", "a0", "", "iso", "f0", "(Ljava/lang/String;)V", "e0", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "adapter", "", "position", "g0", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;I)V", "Lcom/transsion/usercenter/laboratory/g1;", "newEntity", "h0", "(Lcom/transsion/usercenter/laboratory/g1;)V", "Lcom/transsion/ad/db/mcc/LocalMcc;", "localMcc", "i0", "(Lcom/transsion/ad/db/mcc/LocalMcc;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/transsion/usercenter/laboratory/f1;", "a", "Lcom/transsion/usercenter/laboratory/f1;", "nationalInformationAdapter", "Lfw/h;", "b", "Lfw/h;", "binding", "c", "I", "checkedPosition", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class MccActivity extends AppCompatActivity {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public f1 f68944a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public h f68945b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f68946c = -1;

    /* compiled from: source */
    public static final class a extends RecyclerView.l {
        a() {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            super.getItemOffsets(rect, view, recyclerView, yVar);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (recyclerView.getAdapter() != null && childAdapterPosition == 0) {
                rect.top = a0.a(8.0f);
            }
            rect.bottom = a0.a(16.0f);
        }
    }

    private final void a0() {
        AppCompatEditText appCompatEditText;
        Button button;
        h hVar = this.f68945b;
        if (!(hVar == null || (button = hVar.f73294c) == null)) {
            button.setOnClickListener(new d1(this));
        }
        h hVar2 = this.f68945b;
        if (hVar2 != null && (appCompatEditText = hVar2.f73295d) != null) {
            appCompatEditText.setOnEditorActionListener(new e1(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void b0(MccActivity mccActivity, View view) {
        b.f35468a.e("重置自定义数据");
        mccActivity.f68946c = -1;
        mccActivity.h0((g1) null);
        f1 f1Var = mccActivity.f68944a;
        if (f1Var != null) {
            f1Var.n1((Collection<Object>) null);
        }
        mccActivity.e0();
    }

    /* access modifiers changed from: private */
    public static final boolean c0(MccActivity mccActivity, TextView textView, int i11, KeyEvent keyEvent) {
        CharSequence charSequence;
        if (i11 != 3) {
            return true;
        }
        IBinder iBinder = null;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        mccActivity.f0(String.valueOf(charSequence));
        Object systemService = mccActivity.getSystemService("input_method");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (textView != null) {
            iBinder = textView.getWindowToken();
        }
        inputMethodManager.hideSoftInputFromWindow(iBinder, 0);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void d0(MccActivity mccActivity, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        mccActivity.g0(baseQuickAdapter, i11);
    }

    private final void e0() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new MccActivity$loadData$1(this, (Continuation<? super MccActivity$loadData$1>) null), 3, (Object) null);
    }

    private final void f0(String str) {
        List<Object> data;
        h hVar;
        RecyclerView recyclerView;
        RecyclerView.m layoutManager;
        f1 f1Var = this.f68944a;
        if (f1Var != null && (data = f1Var.getData()) != null) {
            Iterator<Object> it = data.iterator();
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i12 = -1;
                    break;
                } else if (Intrinsics.c(((g1) it.next()).a().getIso(), str)) {
                    break;
                } else {
                    i12++;
                }
            }
            if (i12 >= 0) {
                f1 f1Var2 = this.f68944a;
                if (f1Var2 != null) {
                    i11 = f1Var2.getItemCount();
                }
                if (i12 < i11 && (hVar = this.f68945b) != null && (recyclerView = hVar.f73297f) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                    layoutManager.scrollToPosition(i12);
                }
            }
        }
    }

    private final void g0(BaseQuickAdapter baseQuickAdapter, int i11) {
        Object obj;
        g1 g1Var;
        LocalMcc localMcc;
        Object obj2;
        List<Object> data;
        List<Object> data2;
        g1 g1Var2 = null;
        if (baseQuickAdapter == null || (data2 = baseQuickAdapter.getData()) == null) {
            obj = null;
        } else {
            obj = data2.get(i11);
        }
        if (obj instanceof g1) {
            g1Var = (g1) obj;
        } else {
            g1Var = null;
        }
        if (g1Var != null) {
            g1Var.c(true);
        }
        f1 f1Var = this.f68944a;
        if (f1Var != null) {
            f1Var.notifyItemChanged(i11);
        }
        if (g1Var != null) {
            localMcc = g1Var.a();
        } else {
            localMcc = null;
        }
        i0(localMcc);
        h0(g1Var);
        if (this.f68946c >= 0) {
            if (baseQuickAdapter == null || (data = baseQuickAdapter.getData()) == null) {
                obj2 = null;
            } else {
                obj2 = data.get(this.f68946c);
            }
            if (obj2 instanceof g1) {
                g1Var2 = (g1) obj2;
            }
            if (g1Var2 != null) {
                g1Var2.c(false);
            }
            f1 f1Var2 = this.f68944a;
            if (f1Var2 != null) {
                f1Var2.notifyItemChanged(this.f68946c);
            }
        }
        this.f68946c = i11;
    }

    private final void h0(g1 g1Var) {
        LocalMcc a11;
        String countryCode;
        String str;
        LocalMcc a12;
        String str2;
        LocalMcc a13;
        String str3;
        LocalMcc a14;
        a.C0195a aVar = bh.a.f21717a;
        MMKV c11 = aVar.c();
        String str4 = "";
        if (c11 != null) {
            if (g1Var == null || (a14 = g1Var.a()) == null || (str3 = a14.getMcc()) == null) {
                str3 = str4;
            }
            c11.putString("sp_code", str3);
        }
        MMKV c12 = aVar.c();
        if (c12 != null) {
            if (g1Var == null || (a13 = g1Var.a()) == null || (str2 = a13.getIso()) == null) {
                str2 = str4;
            }
            c12.putString("custom_local_iso", str2);
        }
        MMKV c13 = aVar.c();
        if (c13 != null) {
            if (g1Var == null || (a12 = g1Var.a()) == null || (str = a12.getCountry()) == null) {
                str = str4;
            }
            c13.putString("custom_local_country", str);
        }
        MMKV c14 = aVar.c();
        if (c14 != null) {
            if (!(g1Var == null || (a11 = g1Var.a()) == null || (countryCode = a11.getCountryCode()) == null)) {
                str4 = countryCode;
            }
            c14.putString("custom_country_code", str4);
        }
    }

    /* access modifiers changed from: private */
    public final void i0(LocalMcc localMcc) {
        String str;
        String str2;
        String str3;
        Button button;
        String str4 = null;
        if (localMcc != null) {
            str = localMcc.getCountry();
        } else {
            str = null;
        }
        if (localMcc != null) {
            str2 = localMcc.getMcc();
        } else {
            str2 = null;
        }
        if (localMcc != null) {
            str3 = localMcc.getIso();
        } else {
            str3 = null;
        }
        if (localMcc != null) {
            str4 = localMcc.getCountryCode();
        }
        String str5 = "Country : + " + str + " -- Mcc : " + str2 + " -- Iso : " + str3 + " -- CountryCode : " + str4;
        h hVar = this.f68945b;
        if (hVar != null && (button = hVar.f73293b) != null) {
            button.setText(str5);
        }
    }

    private final void initView() {
        RecyclerView recyclerView;
        h hVar = this.f68945b;
        if (hVar != null && (recyclerView = hVar.f73297f) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            f1 f1Var = new f1();
            f1Var.w1(new c1(this));
            this.f68944a = f1Var;
            recyclerView.setAdapter(f1Var);
            recyclerView.addItemDecoration(new a());
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        LinearLayout linearLayout;
        super.onCreate(bundle);
        h c11 = h.c(getLayoutInflater());
        this.f68945b = c11;
        if (c11 != null) {
            linearLayout = c11.getRoot();
        } else {
            linearLayout = null;
        }
        setContentView((View) linearLayout);
        initView();
        a0();
        e0();
    }
}
