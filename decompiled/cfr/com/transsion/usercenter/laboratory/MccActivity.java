/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import bh.a;
import bh.a$a;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.db.mcc.LocalMcc;
import com.transsion.usercenter.laboratory.MccActivity$a;
import com.transsion.usercenter.laboratory.MccActivity$loadData$1;
import com.transsion.usercenter.laboratory.c1;
import com.transsion.usercenter.laboratory.d1;
import com.transsion.usercenter.laboratory.e1;
import com.transsion.usercenter.laboratory.f1;
import com.transsion.usercenter.laboratory.g1;
import fw.h;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import uh.b;

public final class MccActivity
extends AppCompatActivity {
    private f1 a;
    private h b;
    private int c = -1;

    public static /* synthetic */ void R(MccActivity mccActivity, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        MccActivity.d0(mccActivity, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ boolean T(MccActivity mccActivity, TextView textView, int n8, KeyEvent keyEvent) {
        return MccActivity.c0(mccActivity, textView, n8, keyEvent);
    }

    public static /* synthetic */ void U(MccActivity mccActivity, View view) {
        MccActivity.b0(mccActivity, view);
    }

    public static final /* synthetic */ h V(MccActivity mccActivity) {
        return mccActivity.b;
    }

    public static final /* synthetic */ int W(MccActivity mccActivity) {
        return mccActivity.c;
    }

    public static final /* synthetic */ f1 X(MccActivity mccActivity) {
        return mccActivity.a;
    }

    public static final /* synthetic */ void Y(MccActivity mccActivity, int n8) {
        mccActivity.c = n8;
    }

    public static final /* synthetic */ void Z(MccActivity mccActivity, LocalMcc localMcc) {
        mccActivity.i0(localMcc);
    }

    private final void a0() {
        Object object;
        Object object2 = this.b;
        if (object2 != null && (object2 = ((h)object2).c) != null) {
            object = new d1(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = this.b) != null && (object2 = ((h)object2).d) != null) {
            object = new e1(this);
            ((TextView)object2).setOnEditorActionListener((TextView.OnEditorActionListener)object);
        }
    }

    private static final void b0(MccActivity mccActivity, View view) {
        uh.b.a.e("\u91cd\u7f6e\u81ea\u5b9a\u4e49\u6570\u636e");
        mccActivity.c = -1;
        mccActivity.h0(null);
        f1 f12 = mccActivity.a;
        if (f12 != null) {
            f12.n1(null);
        }
        mccActivity.e0();
    }

    private static final boolean c0(MccActivity object, TextView textView, int n8, KeyEvent object2) {
        int n9 = 3;
        if (n8 == n9) {
            n8 = 0;
            IBinder iBinder = null;
            if (textView != null) {
                object2 = textView.getText();
            } else {
                n9 = 0;
                object2 = null;
            }
            object2 = String.valueOf(object2);
            ((MccActivity)object).f0((String)object2);
            object = ((Context)object).getSystemService("input_method");
            object2 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager";
            Intrinsics.f(object, (String)object2);
            object = (InputMethodManager)object;
            if (textView != null) {
                iBinder = textView.getWindowToken();
            }
            textView = null;
            ((InputMethodManager)object).hideSoftInputFromWindow(iBinder, 0);
        }
        return true;
    }

    private static final void d0(MccActivity mccActivity, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "view");
        mccActivity.g0(baseQuickAdapter, n8);
    }

    private final void e0() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        MccActivity$loadData$1 mccActivity$loadData$1 = new MccActivity$loadData$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, mccActivity$loadData$1, 3, null);
    }

    private final void f0(String object) {
        Object object2 = this.a;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            int n8;
            int n9;
            block6: {
                boolean bl;
                object2 = object2.iterator();
                n9 = 0;
                n8 = 0;
                while (bl = object2.hasNext()) {
                    String string2 = ((g1)object2.next()).a().getIso();
                    bl = Intrinsics.c(string2, object);
                    if (!bl) {
                        ++n8;
                        continue;
                    }
                    break block6;
                }
                n8 = -1;
            }
            if (n8 >= 0) {
                object = this.a;
                if (object != null) {
                    n9 = ((BaseQuickAdapter)object).getItemCount();
                }
                if (n8 < n9 && (object = this.b) != null && (object = ((h)object).f) != null && (object = ((RecyclerView)object).getLayoutManager()) != null) {
                    ((RecyclerView$m)object).scrollToPosition(n8);
                }
            }
        }
    }

    private final void g0(BaseQuickAdapter object, int n8) {
        Object object2;
        int n9;
        Object object3;
        int n10 = 0;
        Object object4 = null;
        if (object != null && (object3 = ((BaseQuickAdapter)object).getData()) != null) {
            object3 = object3.get(n8);
        } else {
            n9 = 0;
            object3 = null;
        }
        boolean bl = object3 instanceof g1;
        if (bl) {
            object3 = (g1)object3;
        } else {
            n9 = 0;
            object3 = null;
        }
        if (object3 != null) {
            bl = true;
            ((g1)object3).c(bl);
        }
        if ((object2 = this.a) != null) {
            ((RecyclerView$Adapter)object2).notifyItemChanged(n8);
        }
        if (object3 != null) {
            object2 = ((g1)object3).a();
        } else {
            bl = false;
            object2 = null;
        }
        this.i0((LocalMcc)object2);
        this.h0((g1)object3);
        n9 = this.c;
        if (n9 >= 0) {
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                n9 = this.c;
                object = object.get(n9);
            } else {
                object = null;
            }
            n9 = object instanceof g1;
            if (n9 != 0) {
                object4 = object;
                object4 = (g1)object;
            }
            if (object4 != null) {
                object = null;
                ((g1)object4).c(false);
            }
            if ((object = this.a) != null) {
                n10 = this.c;
                ((RecyclerView$Adapter)object).notifyItemChanged(n10);
            }
        }
        this.c = n8;
    }

    private final void h0(g1 object) {
        String string2;
        Object object2;
        Object object3 = bh.a.a;
        MMKV mMKV = ((a$a)object3).c();
        Object object4 = "";
        if (mMKV != null) {
            if (object == null || (object2 = ((g1)object).a()) == null || (object2 = ((LocalMcc)object2).getMcc()) == null) {
                object2 = object4;
            }
            string2 = "sp_code";
            mMKV.putString(string2, (String)object2);
        }
        if ((mMKV = ((a$a)object3).c()) != null) {
            if (object == null || (object2 = ((g1)object).a()) == null || (object2 = ((LocalMcc)object2).getIso()) == null) {
                object2 = object4;
            }
            string2 = "custom_local_iso";
            mMKV.putString(string2, (String)object2);
        }
        if ((mMKV = ((a$a)object3).c()) != null) {
            if (object == null || (object2 = ((g1)object).a()) == null || (object2 = ((LocalMcc)object2).getCountry()) == null) {
                object2 = object4;
            }
            string2 = "custom_local_country";
            mMKV.putString(string2, (String)object2);
        }
        if ((object3 = ((a$a)object3).c()) != null) {
            if (object != null && (object = ((g1)object).a()) != null && (object = ((LocalMcc)object).getCountryCode()) != null) {
                object4 = object;
            }
            object = "custom_country_code";
            ((MMKV)object3).putString((String)object, (String)object4);
        }
    }

    private final void i0(LocalMcc object) {
        Object object2 = null;
        String string2 = object != null ? ((LocalMcc)object).getCountry() : null;
        String string3 = object != null ? ((LocalMcc)object).getMcc() : null;
        String string4 = object != null ? ((LocalMcc)object).getIso() : null;
        if (object != null) {
            object2 = ((LocalMcc)object).getCountryCode();
        }
        object = new StringBuilder();
        String string5 = "Country : + ";
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(" -- Mcc : ");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(" -- Iso : ");
        ((StringBuilder)object).append(string4);
        string2 = " -- CountryCode : ";
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append((String)object2);
        object = ((StringBuilder)object).toString();
        object2 = this.b;
        if (object2 != null && (object2 = ((h)object2).b) != null) {
            ((TextView)object2).setText((CharSequence)object);
        }
    }

    private final void initView() {
        Object object = this.b;
        if (object != null && (object = ((h)object).f) != null) {
            Object object2 = new LinearLayoutManager(this);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = new f1();
            c1 c12 = new c1(this);
            ((BaseQuickAdapter)object2).w1(c12);
            this.a = object2;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            object2 = new MccActivity$a();
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
        }
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.b = object = h.c(this.getLayoutInflater());
        object = object != null ? ((h)object).b() : null;
        this.setContentView((View)object);
        this.initView();
        this.a0();
        this.e0();
    }
}

