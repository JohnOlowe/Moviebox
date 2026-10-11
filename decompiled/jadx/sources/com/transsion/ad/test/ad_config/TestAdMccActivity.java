package com.transsion.ad.test.ad_config;

import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.compose.foundation.e;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bh.a;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.MBridgeConstans;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.db.mcc.LocalMcc;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.web.api.WebConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ji.q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002!%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u0010\u001a\u00020\u00042\u0010\u0010\r\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/transsion/ad/test/ad_config/TestAdMccActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "initView", "a0", "", "iso", "f0", "(Ljava/lang/String;)V", "e0", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "adapter", "", "position", "g0", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;I)V", "Lcom/transsion/ad/test/ad_config/TestAdMccActivity$b;", "newEntity", "h0", "(Lcom/transsion/ad/test/ad_config/TestAdMccActivity$b;)V", "Lcom/transsion/ad/db/mcc/LocalMcc;", "localMcc", "i0", "(Lcom/transsion/ad/db/mcc/LocalMcc;)V", "getLogTag", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/transsion/ad/test/ad_config/TestAdMccActivity$a;", "a", "Lcom/transsion/ad/test/ad_config/TestAdMccActivity$a;", "nationalInformationAdapter", "Lji/q;", "b", "Lji/q;", "binding", "c", "I", "checkedPosition", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class TestAdMccActivity extends TestBaseActivity {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public a f51610a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public q f51611b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f51612c = -1;

    @SourceDebugExtension
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/ad/test/ad_config/TestAdMccActivity$a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/ad/test/ad_config/TestAdMccActivity$b;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ad/test/ad_config/TestAdMccActivity$b;)V", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class a extends BaseQuickAdapter {
        public a() {
            super(R$layout.test_item_national_information_layout, (List) null, 2, (DefaultConstructorMarker) null);
        }

        /* access modifiers changed from: protected */
        /* renamed from: B1 */
        public void F(BaseViewHolder baseViewHolder, b bVar) {
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(bVar, WebConstants.FIELD_ITEM);
            LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R$id.llRoot);
            if (bVar.b()) {
                linearLayout.setBackgroundColor(Color.parseColor("#10A84D"));
            } else {
                linearLayout.setBackgroundColor(Color.parseColor("#1A10A84D"));
            }
            int i11 = R$id.tvCountry;
            String country = bVar.a().getCountry();
            baseViewHolder.setText(i11, (CharSequence) "Country : " + country);
            int i12 = R$id.tvMcc;
            String mcc = bVar.a().getMcc();
            baseViewHolder.setText(i12, (CharSequence) "Mcc : " + mcc);
            int i13 = R$id.tvIso;
            String iso = bVar.a().getIso();
            baseViewHolder.setText(i13, (CharSequence) "Iso : " + iso);
            int i14 = R$id.tvCountryCode;
            String countryCode = bVar.a().getCountryCode();
            baseViewHolder.setText(i14, (CharSequence) "CountryCode : " + countryCode);
        }
    }

    /* compiled from: source */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private boolean f51613a;

        /* renamed from: b  reason: collision with root package name */
        private final LocalMcc f51614b;

        public b(boolean z10, LocalMcc localMcc) {
            Intrinsics.h(localMcc, "localMcc");
            this.f51613a = z10;
            this.f51614b = localMcc;
        }

        public final LocalMcc a() {
            return this.f51614b;
        }

        public final boolean b() {
            return this.f51613a;
        }

        public final void c(boolean z10) {
            this.f51613a = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f51613a == bVar.f51613a && Intrinsics.c(this.f51614b, bVar.f51614b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (e.a(this.f51613a) * 31) + this.f51614b.hashCode();
        }

        public String toString() {
            boolean z10 = this.f51613a;
            LocalMcc localMcc = this.f51614b;
            return "NationalInformationEntity(isChecked=" + z10 + ", localMcc=" + localMcc + ")";
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.l {
        c() {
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
        q qVar = this.f51611b;
        if (!(qVar == null || (button = qVar.f62188c) == null)) {
            button.setOnClickListener(new a(this));
        }
        q qVar2 = this.f51611b;
        if (qVar2 != null && (appCompatEditText = qVar2.f62189d) != null) {
            appCompatEditText.setOnEditorActionListener(new b(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void b0(TestAdMccActivity testAdMccActivity, View view) {
        ToastUtils.s("重置自定义数据", new Object[0]);
        testAdMccActivity.f51612c = -1;
        testAdMccActivity.h0((b) null);
        a aVar = testAdMccActivity.f51610a;
        if (aVar != null) {
            aVar.n1((Collection<Object>) null);
        }
        testAdMccActivity.e0();
    }

    /* access modifiers changed from: private */
    public static final boolean c0(TestAdMccActivity testAdMccActivity, TextView textView, int i11, KeyEvent keyEvent) {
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
        testAdMccActivity.f0(String.valueOf(charSequence));
        Object systemService = testAdMccActivity.getSystemService("input_method");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (textView != null) {
            iBinder = textView.getWindowToken();
        }
        inputMethodManager.hideSoftInputFromWindow(iBinder, 0);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void d0(TestAdMccActivity testAdMccActivity, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        testAdMccActivity.g0(baseQuickAdapter, i11);
    }

    private final void e0() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new TestAdMccActivity$loadData$1(this, (Continuation<? super TestAdMccActivity$loadData$1>) null), 3, (Object) null);
    }

    private final void f0(String str) {
        List<Object> data;
        q qVar;
        RecyclerView recyclerView;
        RecyclerView.m layoutManager;
        a aVar = this.f51610a;
        if (aVar != null && (data = aVar.getData()) != null) {
            Iterator<Object> it = data.iterator();
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i12 = -1;
                    break;
                } else if (Intrinsics.c(((b) it.next()).a().getIso(), str)) {
                    break;
                } else {
                    i12++;
                }
            }
            if (i12 >= 0) {
                a aVar2 = this.f51610a;
                if (aVar2 != null) {
                    i11 = aVar2.getItemCount();
                }
                if (i12 < i11 && (qVar = this.f51611b) != null && (recyclerView = qVar.f62191f) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                    layoutManager.scrollToPosition(i12);
                }
            }
        }
    }

    private final void g0(BaseQuickAdapter baseQuickAdapter, int i11) {
        Object obj;
        b bVar;
        LocalMcc localMcc;
        Object obj2;
        List<Object> data;
        List<Object> data2;
        b bVar2 = null;
        if (baseQuickAdapter == null || (data2 = baseQuickAdapter.getData()) == null) {
            obj = null;
        } else {
            obj = data2.get(i11);
        }
        if (obj instanceof b) {
            bVar = (b) obj;
        } else {
            bVar = null;
        }
        if (bVar != null) {
            bVar.c(true);
        }
        a aVar = this.f51610a;
        if (aVar != null) {
            aVar.notifyItemChanged(i11);
        }
        if (bVar != null) {
            localMcc = bVar.a();
        } else {
            localMcc = null;
        }
        i0(localMcc);
        h0(bVar);
        if (this.f51612c >= 0) {
            if (baseQuickAdapter == null || (data = baseQuickAdapter.getData()) == null) {
                obj2 = null;
            } else {
                obj2 = data.get(this.f51612c);
            }
            if (obj2 instanceof b) {
                bVar2 = (b) obj2;
            }
            if (bVar2 != null) {
                bVar2.c(false);
            }
            a aVar2 = this.f51610a;
            if (aVar2 != null) {
                aVar2.notifyItemChanged(this.f51612c);
            }
        }
        this.f51612c = i11;
    }

    private final void h0(b bVar) {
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
            if (bVar == null || (a14 = bVar.a()) == null || (str3 = a14.getMcc()) == null) {
                str3 = str4;
            }
            c11.putString("sp_code", str3);
        }
        MMKV c12 = aVar.c();
        if (c12 != null) {
            if (bVar == null || (a13 = bVar.a()) == null || (str2 = a13.getIso()) == null) {
                str2 = str4;
            }
            c12.putString("custom_local_iso", str2);
        }
        MMKV c13 = aVar.c();
        if (c13 != null) {
            if (bVar == null || (a12 = bVar.a()) == null || (str = a12.getCountry()) == null) {
                str = str4;
            }
            c13.putString("custom_local_country", str);
        }
        MMKV c14 = aVar.c();
        if (c14 != null) {
            if (!(bVar == null || (a11 = bVar.a()) == null || (countryCode = a11.getCountryCode()) == null)) {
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
        q qVar = this.f51611b;
        if (qVar != null && (button = qVar.f62187b) != null) {
            button.setText(str5);
        }
    }

    private final void initView() {
        RecyclerView recyclerView;
        q qVar = this.f51611b;
        if (qVar != null && (recyclerView = qVar.f62191f) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            a aVar = new a();
            aVar.w1(new c(this));
            this.f51610a = aVar;
            recyclerView.setAdapter(aVar);
            recyclerView.addItemDecoration(new c());
        }
    }

    public String getLogTag() {
        return "ad_";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        LinearLayout linearLayout;
        super.onCreate(bundle);
        q c11 = q.c(getLayoutInflater());
        this.f51611b = c11;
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
