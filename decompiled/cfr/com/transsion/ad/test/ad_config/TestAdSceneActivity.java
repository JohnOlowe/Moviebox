/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.o;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.transsion.ad.scene.d;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_config.TestAdSceneActivity$a;
import com.transsion.ad.test.ad_config.TestAdSceneActivity$b;
import com.transsion.ad.test.ad_config.TestAdSceneActivity$onCreate$1$1;
import com.transsion.ad.test.ad_config.j;
import com.transsion.ad.test.ad_config.k;
import java.util.ArrayList;
import java.util.Locale;
import ji.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;

public final class TestAdSceneActivity
extends TestBaseActivity {
    private z a;
    private final TestAdSceneActivity$a b;

    public TestAdSceneActivity() {
        TestAdSceneActivity$a testAdSceneActivity$a;
        this.b = testAdSceneActivity$a = new TestAdSceneActivity$a();
    }

    public static /* synthetic */ void R(TestAdSceneActivity testAdSceneActivity, View view) {
        TestAdSceneActivity.W(testAdSceneActivity, view);
    }

    public static /* synthetic */ boolean T(TestAdSceneActivity testAdSceneActivity, TextView textView, int n8, KeyEvent keyEvent) {
        return TestAdSceneActivity.X(testAdSceneActivity, textView, n8, keyEvent);
    }

    public static final /* synthetic */ String U(TestAdSceneActivity testAdSceneActivity, String string2) {
        return testAdSceneActivity.V(string2);
    }

    private final String V(String object) {
        Object object2 = new GsonBuilder();
        object2 = ((GsonBuilder)object2).setPrettyPrinting().create();
        Class<Object> clazz = Object.class;
        try {
            object = ((Gson)object2).fromJson((String)object, clazz);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return "Invalid JSON String";
        }
        object = ((Gson)object2).toJson(object);
        object2 = "toJson(...)";
        Intrinsics.g(object, (String)object2);
        return object;
    }

    private static final void W(TestAdSceneActivity testAdSceneActivity, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(testAdSceneActivity);
        TestAdSceneActivity$onCreate$1$1 testAdSceneActivity$onCreate$1$1 = new TestAdSceneActivity$onCreate$1$1(testAdSceneActivity, null);
        i.d(lifecycleCoroutineScope, null, null, testAdSceneActivity$onCreate$1$1, 3, null);
    }

    private static final boolean X(TestAdSceneActivity object, TextView textView, int n8, KeyEvent object2) {
        int n9 = 3;
        if (n8 == n9) {
            IBinder iBinder;
            int n10;
            Object object3;
            block8: {
                if (textView == null || (object3 = textView.getText()) == null) {
                    object3 = "";
                }
                object2 = ((TestAdSceneActivity)object).b.getData().iterator();
                n10 = 0;
                while (true) {
                    boolean bl = object2.hasNext();
                    iBinder = null;
                    if (!bl) break;
                    String string2 = ((TestAdSceneActivity$b)object2.next()).a();
                    Object object4 = Locale.ROOT;
                    string2 = string2.toUpperCase((Locale)object4);
                    String string3 = "toUpperCase(...)";
                    Intrinsics.g(string2, string3);
                    String string4 = object3.toString();
                    object4 = string4.toUpperCase((Locale)object4);
                    Intrinsics.g(object4, string3);
                    int n11 = 2;
                    bl = StringsKt.c0(string2, (CharSequence)object4, false, n11, null);
                    if (!bl) {
                        ++n10;
                        continue;
                    }
                    break block8;
                    break;
                }
                n10 = -1;
            }
            if (n10 >= 0 && n10 < (n8 = ((BaseQuickAdapter)(object3 = ((TestAdSceneActivity)object).b)).getItemCount())) {
                object3 = ((TestAdSceneActivity)object).a;
                if (object3 == null) {
                    Intrinsics.z("binding");
                    n8 = 0;
                    object3 = null;
                }
                if ((object3 = ((z)object3).d.getLayoutManager()) != null) {
                    ((RecyclerView$m)object3).scrollToPosition(n10);
                }
            }
            object = ((Context)object).getSystemService("input_method");
            object3 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager";
            Intrinsics.f(object, (String)object3);
            object = (InputMethodManager)object;
            if (textView != null) {
                iBinder = textView.getWindowToken();
            }
            ((InputMethodManager)object).hideSoftInputFromWindow(iBinder, 0);
        }
        return true;
    }

    public String getLogTag() {
        return "ad_";
    }

    protected void onCreate(Bundle iterator) {
        super.onCreate((Bundle)((Object)iterator));
        iterator = z.c(this.getLayoutInflater());
        this.a = iterator;
        ArrayList<Object> arrayList = null;
        Object object = "binding";
        if (iterator == null) {
            Intrinsics.z((String)object);
            iterator = null;
        }
        iterator = ((z)((Object)iterator)).b();
        this.setContentView((View)((Object)iterator));
        iterator = this.a;
        if (iterator == null) {
            Intrinsics.z((String)object);
            iterator = null;
        }
        iterator = ((z)((Object)iterator)).b;
        Object object2 = new j(this);
        ((View)((Object)iterator)).setOnClickListener((View.OnClickListener)object2);
        iterator = this.a;
        if (iterator == null) {
            Intrinsics.z((String)object);
            iterator = null;
        }
        iterator = ((z)((Object)iterator)).c;
        object2 = new k(this);
        ((TextView)((Object)iterator)).setOnEditorActionListener((TextView.OnEditorActionListener)object2);
        iterator = d.a;
        object2 = ((d)((Object)iterator)).d();
        Object object3 = new StringBuilder();
        String string2 = "\u7248\u672c\u53f7 ";
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append((String)object2);
        object2 = ((StringBuilder)object3).toString();
        object3 = this.a;
        if (object3 == null) {
            Intrinsics.z((String)object);
            object3 = null;
        }
        object3 = ((z)object3).e;
        ((TextView)object3).setText((CharSequence)object2);
        object2 = this.a;
        if (object2 == null) {
            Intrinsics.z((String)object);
        } else {
            arrayList = object2;
        }
        arrayList = ((z)((Object)arrayList)).d;
        object = new LinearLayoutManager(this);
        ((RecyclerView)((Object)arrayList)).setLayoutManager((RecyclerView$m)object);
        object = this.b;
        ((RecyclerView)((Object)arrayList)).setAdapter((RecyclerView$Adapter)object);
        iterator = (JsonArray)o.d(((d)((Object)iterator)).c(), JsonArray.class);
        arrayList = new ArrayList<Object>();
        if (iterator != null) {
            boolean bl;
            iterator = iterator.iterator();
            while (bl = iterator.hasNext()) {
                object = ((JsonElement)iterator.next()).getAsJsonObject();
                if (object == null || (object3 = ((JsonObject)object).get("id")) == null || (object3 = ((JsonElement)object3).getAsString()) == null) {
                    object3 = "";
                }
                Intrinsics.e(object);
                object2 = new TestAdSceneActivity$b((String)object3, (JsonObject)object);
                arrayList.add(object2);
            }
        }
        this.b.n1(arrayList);
    }
}

