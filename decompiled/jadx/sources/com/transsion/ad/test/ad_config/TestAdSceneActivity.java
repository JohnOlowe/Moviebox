package com.transsion.ad.test.ad_config;

import android.os.Bundle;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.o;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.scene.d;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import ji.z;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0010\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/transsion/ad/test/ad_config/TestAdSceneActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "json", "V", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "getLogTag", "()Ljava/lang/String;", "Lji/z;", "a", "Lji/z;", "binding", "Lcom/transsion/ad/test/ad_config/TestAdSceneActivity$a;", "b", "Lcom/transsion/ad/test/ad_config/TestAdSceneActivity$a;", "mAdPlanAdapter", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class TestAdSceneActivity extends TestBaseActivity {

    /* renamed from: a  reason: collision with root package name */
    private z f51619a;

    /* renamed from: b  reason: collision with root package name */
    private final a f51620b = new a();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/ad/test/ad_config/TestAdSceneActivity$a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/ad/test/ad_config/TestAdSceneActivity$b;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ad/test/ad_config/TestAdSceneActivity$b;)V", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class a extends BaseQuickAdapter {
        public a() {
            super(R$layout.test_item_ad_plan_layout, (List) null, 2, (DefaultConstructorMarker) null);
        }

        /* access modifiers changed from: protected */
        /* renamed from: B1 */
        public void F(BaseViewHolder baseViewHolder, b bVar) {
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(bVar, WebConstants.FIELD_ITEM);
            String json = new GsonBuilder().setPrettyPrinting().create().toJson((JsonElement) bVar.b());
            if (json == null) {
                json = "";
            }
            baseViewHolder.setText(R$id.tvConfig, (CharSequence) json);
        }
    }

    /* compiled from: source */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f51621a;

        /* renamed from: b  reason: collision with root package name */
        private final JsonObject f51622b;

        public b(String str, JsonObject jsonObject) {
            Intrinsics.h(str, "id");
            Intrinsics.h(jsonObject, "jsonObject");
            this.f51621a = str;
            this.f51622b = jsonObject;
        }

        public final String a() {
            return this.f51621a;
        }

        public final JsonObject b() {
            return this.f51622b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.c(this.f51621a, bVar.f51621a) && Intrinsics.c(this.f51622b, bVar.f51622b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.f51621a.hashCode() * 31) + this.f51622b.hashCode();
        }

        public String toString() {
            String str = this.f51621a;
            JsonObject jsonObject = this.f51622b;
            return "AdSceneBean(id=" + str + ", jsonObject=" + jsonObject + ")";
        }
    }

    /* access modifiers changed from: private */
    public final String V(String str) {
        Gson create = new GsonBuilder().setPrettyPrinting().create();
        try {
            String json = create.toJson(create.fromJson(str, Object.class));
            Intrinsics.g(json, "toJson(...)");
            return json;
        } catch (Exception e11) {
            e11.printStackTrace();
            return "Invalid JSON String";
        }
    }

    /* access modifiers changed from: private */
    public static final void W(TestAdSceneActivity testAdSceneActivity, View view) {
        t1 unused = k.d(v.a(testAdSceneActivity), (CoroutineContext) null, (CoroutineStart) null, new TestAdSceneActivity$onCreate$1$1(testAdSceneActivity, (Continuation<? super TestAdSceneActivity$onCreate$1$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final boolean X(TestAdSceneActivity testAdSceneActivity, TextView textView, int i11, KeyEvent keyEvent) {
        Object obj;
        IBinder iBinder;
        if (i11 != 3) {
            return true;
        }
        if (textView == null || (obj = textView.getText()) == null) {
            obj = "";
        }
        Iterator<Object> it = testAdSceneActivity.f51620b.getData().iterator();
        int i12 = 0;
        while (true) {
            iBinder = null;
            if (!it.hasNext()) {
                i12 = -1;
                break;
            }
            String a11 = ((b) it.next()).a();
            Locale locale = Locale.ROOT;
            String upperCase = a11.toUpperCase(locale);
            Intrinsics.g(upperCase, "toUpperCase(...)");
            String upperCase2 = obj.toString().toUpperCase(locale);
            Intrinsics.g(upperCase2, "toUpperCase(...)");
            if (StringsKt.c0(upperCase, upperCase2, false, 2, (Object) null)) {
                break;
            }
            i12++;
        }
        if (i12 >= 0 && i12 < testAdSceneActivity.f51620b.getItemCount()) {
            z zVar = testAdSceneActivity.f51619a;
            if (zVar == null) {
                Intrinsics.z("binding");
                zVar = null;
            }
            RecyclerView.m layoutManager = zVar.f62224d.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.scrollToPosition(i12);
            }
        }
        Object systemService = testAdSceneActivity.getSystemService("input_method");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (textView != null) {
            iBinder = textView.getWindowToken();
        }
        inputMethodManager.hideSoftInputFromWindow(iBinder, 0);
        return true;
    }

    public String getLogTag() {
        return "ad_";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        String str;
        JsonElement jsonElement;
        super.onCreate(bundle);
        z c11 = z.c(getLayoutInflater());
        this.f51619a = c11;
        z zVar = null;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        z zVar2 = this.f51619a;
        if (zVar2 == null) {
            Intrinsics.z("binding");
            zVar2 = null;
        }
        zVar2.f62222b.setOnClickListener(new j(this));
        z zVar3 = this.f51619a;
        if (zVar3 == null) {
            Intrinsics.z("binding");
            zVar3 = null;
        }
        zVar3.f62223c.setOnEditorActionListener(new k(this));
        d dVar = d.f51562a;
        String str2 = "版本号 " + dVar.d();
        z zVar4 = this.f51619a;
        if (zVar4 == null) {
            Intrinsics.z("binding");
            zVar4 = null;
        }
        zVar4.f62225e.setText(str2);
        z zVar5 = this.f51619a;
        if (zVar5 == null) {
            Intrinsics.z("binding");
        } else {
            zVar = zVar5;
        }
        RecyclerView recyclerView = zVar.f62224d;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(this.f51620b);
        JsonArray<JsonElement> jsonArray = (JsonArray) o.d(dVar.c(), JsonArray.class);
        ArrayList arrayList = new ArrayList();
        if (jsonArray != null) {
            for (JsonElement asJsonObject : jsonArray) {
                JsonObject asJsonObject2 = asJsonObject.getAsJsonObject();
                if (asJsonObject2 == null || (jsonElement = asJsonObject2.get("id")) == null || (str = jsonElement.getAsString()) == null) {
                    str = "";
                }
                Intrinsics.e(asJsonObject2);
                arrayList.add(new b(str, asJsonObject2));
            }
        }
        this.f51620b.n1(arrayList);
    }
}
