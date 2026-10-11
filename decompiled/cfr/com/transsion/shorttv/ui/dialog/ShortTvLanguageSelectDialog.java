/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsCompat$Type;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.R$style;
import com.transsion.shorttv.base.dialog.BaseViewBindingDialog;
import com.transsion.shorttv.base.widget.NpaLinearLayoutManager;
import com.transsion.shorttv.bean.DubsInfo;
import com.transsion.shorttv.bean.DubsInfoData;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.adapter.k;
import com.transsion.shorttv.ui.dialog.ShortTvLanguageSelectDialog$a;
import com.transsion.shorttv.ui.dialog.ShortTvLanguageSelectDialog$bindingInflater$1;
import com.transsion.shorttv.ui.dialog.ShortTvLanguageSelectDialog$special$$inlined$activityViewModels$default$1;
import com.transsion.shorttv.ui.dialog.ShortTvLanguageSelectDialog$special$$inlined$activityViewModels$default$2;
import com.transsion.shorttv.ui.dialog.l;
import com.transsion.shorttv.ui.dialog.m;
import com.transsion.shorttv.ui.dialog.n;
import com.transsion.shorttv.ui.dialog.o;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import ds.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;
import ms.t;
import ts.b;
import ws.a;
import z0.c;

public final class ShortTvLanguageSelectDialog
extends BaseViewBindingDialog {
    public static final ShortTvLanguageSelectDialog$a i;
    private final String c;
    private final Lazy d;
    private final Lazy e;
    private k f;
    private Function1 g;
    private int h;

    static {
        ShortTvLanguageSelectDialog$a shortTvLanguageSelectDialog$a;
        i = shortTvLanguageSelectDialog$a = new ShortTvLanguageSelectDialog$a(null);
    }

    public ShortTvLanguageSelectDialog() {
        this.c = "ShortTvLanguageSelectDialog";
        Object object = Reflection.b(ShortTvViewModel.class);
        Lambda lambda = new ShortTvLanguageSelectDialog$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new ShortTvLanguageSelectDialog$special$$inlined$activityViewModels$default$2(this);
        this.d = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        object = Reflection.b(a.class);
        super(this);
        super(this);
        this.e = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
    }

    private final void A0(View view) {
        o o8 = new o(this, view);
        view.post(o8);
    }

    private static final void B0(ShortTvLanguageSelectDialog object, View view) {
        object = ((Fragment)object).getResources().getDisplayMetrics();
        float f9 = ((DisplayMetrics)object).heightPixels;
        float f10 = 0.7f;
        int n8 = (int)(f9 *= f10);
        int n9 = view.getMeasuredHeight();
        if (n9 > n8) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = n8;
            } else {
                n9 = 0;
                f10 = 0.0f;
                layoutParams = null;
            }
            view.setLayoutParams(layoutParams);
        }
    }

    private final void initView() {
        int n8;
        int n9;
        Object object;
        Object object2 = (t)this.m0();
        if (object2 != null && (object2 = ((t)object2).b) != null) {
            object = new l(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((n9 = this.h) == (n8 = 1)) {
            object2 = (t)this.m0();
            if (object2 != null && (object2 = ((t)object2).e) != null) {
                n8 = R$string.short_tv_audio;
                object = this.getString(n8);
                ((TextView)object2).setText((CharSequence)object);
            }
        } else {
            n8 = 2;
            if (n9 == n8 && (object2 = (t)this.m0()) != null && (object2 = ((t)object2).e) != null) {
                n8 = R$string.short_tv_subtitles;
                object = this.getString(n8);
                ((TextView)object2).setText((CharSequence)object);
            }
        }
        object2 = new k();
        object = new m(this);
        ((BaseQuickAdapter)object2).w1((p6.d)object);
        this.f = object2;
        object2 = (t)this.m0();
        if (object2 != null && (object2 = ((t)object2).d) != null) {
            Context context = ((View)object2).getContext();
            object = new NpaLinearLayoutManager(context);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            object = this.f;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
    }

    public static /* synthetic */ WindowInsetsCompat n0(View view, WindowInsetsCompat windowInsetsCompat) {
        return ShortTvLanguageSelectDialog.s0(view, windowInsetsCompat);
    }

    public static /* synthetic */ void o0(ShortTvLanguageSelectDialog shortTvLanguageSelectDialog, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTvLanguageSelectDialog.z0(shortTvLanguageSelectDialog, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void p0(ShortTvLanguageSelectDialog shortTvLanguageSelectDialog, View view) {
        ShortTvLanguageSelectDialog.B0(shortTvLanguageSelectDialog, view);
    }

    public static /* synthetic */ void q0(ShortTvLanguageSelectDialog shortTvLanguageSelectDialog, View view) {
        ShortTvLanguageSelectDialog.y0(shortTvLanguageSelectDialog, view);
    }

    private final void r0(View view) {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 35;
        if (n8 >= n9) {
            n n10 = new n();
            ViewCompat.setOnApplyWindowInsetsListener(view, n10);
        }
    }

    private static final WindowInsetsCompat s0(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.h(view, "v");
        Intrinsics.h(windowInsetsCompat, "insets");
        int n8 = WindowInsetsCompat$Type.navigationBars();
        c c9 = windowInsetsCompat.getInsets(n8);
        n8 = c9.d;
        if (n8 > 0) {
            int n9 = view.getPaddingLeft();
            int n10 = view.getPaddingTop();
            int n11 = view.getPaddingRight();
            view.setPadding(n9, n10, n11, n8);
        }
        return windowInsetsCompat;
    }

    private final a t0() {
        return (a)this.e.getValue();
    }

    private final ShortTvViewModel u0() {
        return (ShortTvViewModel)this.d.getValue();
    }

    private final void v0() {
        int n8;
        int n9;
        DubsInfoData dubsInfoData = (DubsInfoData)this.u0().Z().f();
        Object object = (Subject)this.u0().H0().f();
        String string2 = this.u0().Y();
        if (string2 == null) {
            string2 = object != null ? ((Subject)object).getSubjectId() : null;
        }
        if ((n9 = this.h) == (n8 = 1)) {
            boolean bl;
            if (dubsInfoData != null && (object = (Collection)dubsInfoData.getDubs()) != null && !(bl = object.isEmpty())) {
                this.w0(dubsInfoData, string2);
            } else {
                this.dismissAllowingStateLoss();
            }
        } else {
            Collection collection;
            n8 = 2;
            if (n9 == n8) {
                this.x0((Subject)object);
            } else if (dubsInfoData != null && (collection = (Collection)dubsInfoData.getDubs()) != null && (n9 = (int)(collection.isEmpty() ? 1 : 0)) == 0) {
                this.w0(dubsInfoData, string2);
            } else {
                this.x0((Subject)object);
            }
        }
    }

    private final void w0(DubsInfoData object, String string2) {
        int n8;
        String string3;
        Object object2;
        Object object3;
        ArrayList<Object> arrayList;
        object = ((DubsInfoData)object).getDubs();
        Integer n9 = null;
        if (object != null) {
            object = (Iterable)object;
            int n10 = CollectionsKt.v((Iterable)object, 10);
            arrayList = new ArrayList<Object>(n10);
            object = object.iterator();
            while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                object2 = object3 = object.next();
                object2 = (DubsInfo)object3;
                int n11 = 15;
                string3 = null;
                n8 = 0;
                object3 = DubsInfo.copy$default((DubsInfo)object2, null, null, null, false, n11, null);
                object2 = ((DubsInfo)object3).getSubjectId();
                boolean bl = Intrinsics.c(object2, string2);
                ((DubsInfo)object3).setSelected(bl);
                arrayList.add(object3);
            }
        } else {
            arrayList = null;
        }
        object3 = lg.a.a;
        object2 = this.c;
        if (arrayList != null) {
            int n12 = arrayList.size();
            n9 = n12;
        }
        object = new StringBuilder();
        string2 = "initDubsData, size:";
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(n9);
        string3 = ((StringBuilder)object).toString();
        n8 = 4;
        a$a.f((a$a)object3, (String)object2, string3, false, n8, null);
        object = this.f;
        if (object != null) {
            ((BaseQuickAdapter)object).n1(arrayList);
        }
    }

    private final void x0(Subject object) {
        int n8;
        DubsInfo dubsInfo;
        String string2;
        int n9;
        String string3;
        Object object2;
        boolean bl2;
        Object object3;
        Object object4;
        int n10;
        Object object5;
        int n11;
        int n12;
        ArrayList<DubsInfo> arrayList;
        Object object6;
        block26: {
            block27: {
                block28: {
                    object6 = (List)this.t0().d().f();
                    arrayList = new ArrayList<DubsInfo>();
                    n12 = this.h;
                    n11 = 1;
                    object5 = null;
                    n10 = 2;
                    if (n12 != n10) break block26;
                    n12 = 0;
                    object4 = null;
                    if (object6 == null) break block27;
                    object3 = object6;
                    object3 = (Iterable)object6;
                    bl2 = object3 instanceof Collection;
                    if (!bl2) break block28;
                    object2 = object3;
                    object2 = (Collection)object3;
                    bl2 = object2.isEmpty();
                    if (bl2) break block27;
                }
                object3 = ((Iterable)object3).iterator();
                while (bl2 = object3.hasNext()) {
                    object2 = (b)object3.next();
                    bl2 = ((b)object2).d();
                    if (!bl2) continue;
                    n12 = n11;
                    break;
                }
            }
            if (object != null) {
                object2 = object3 = ((Subject)object).getSubjectId();
            } else {
                bl2 = false;
                object2 = null;
            }
            int bl = R$string.short_tv_subtitles_off;
            string3 = this.getString(bl);
            n9 = 8;
            string2 = "off";
            object3 = dubsInfo;
            dubsInfo = new DubsInfo((String)object2, string3, string2, false, n9, null);
            dubsInfo.setSubtitle(n11 != 0);
            dubsInfo.setSelected((n12 ^= n11) != 0);
            dubsInfo.setSubInfo(null);
            arrayList.add(dubsInfo);
        }
        if (object6 != null) {
            object6 = ((Iterable)object6).iterator();
            while (n12 = (int)(object6.hasNext() ? 1 : 0)) {
                object4 = (b)object6.next();
                if (object != null) {
                    object2 = object3 = ((Subject)object).getSubjectId();
                } else {
                    bl2 = false;
                    object2 = null;
                }
                string3 = ((b)object4).a().getLanName();
                string2 = ((b)object4).a().getLan();
                n9 = 8;
                object3 = dubsInfo;
                dubsInfo = new DubsInfo((String)object2, string3, string2, false, n9, null);
                dubsInfo.setSubtitle(n11 != 0);
                boolean bl = ((b)object4).d();
                dubsInfo.setSelected(bl);
                dubsInfo.setSubInfo((b)object4);
                arrayList.add(dubsInfo);
            }
        }
        if ((n8 = this.h) == n10) {
            Object object7;
            Object object8;
            int n13;
            object = this.t0().c();
            if (object != null && (n13 = Intrinsics.c(object, object6 = "OFF")) == 0) {
                block25: {
                    object6 = arrayList.iterator();
                    while (n12 = (int)(object6.hasNext() ? 1 : 0)) {
                        object8 = object4 = object6.next();
                        object8 = ((DubsInfo)object4).getSubInfo();
                        if (object8 != null && (object8 = ((b)object8).a()) != null) {
                            object8 = ((SubtitleDownloadTable)object8).getId();
                        } else {
                            n11 = 0;
                            object8 = null;
                        }
                        if (!(n11 = Intrinsics.c(object8, object))) continue;
                        break block25;
                    }
                    n12 = 0;
                    object4 = null;
                }
                object4 = (DubsInfo)object4;
            } else {
                n12 = 0;
                object4 = null;
            }
            object6 = arrayList.iterator();
            while (n11 = object6.hasNext()) {
                object8 = object6.next();
                object7 = object8;
                object7 = ((DubsInfo)object8).getLanCode();
                n10 = Intrinsics.c(object7, object3 = "off");
                if (!n10) continue;
                object5 = object8;
                break;
            }
            object5 = (DubsInfo)object5;
            object6 = new ArrayList();
            arrayList = arrayList.iterator();
            while (n11 = arrayList.hasNext()) {
                object8 = arrayList.next();
                object7 = object8;
                object7 = (DubsInfo)object8;
                boolean bl = Intrinsics.c(object7, object4);
                if (bl || (n10 = Intrinsics.c(object7, object5))) continue;
                object6.add(object8);
            }
            arrayList = new ArrayList<DubsInfo>();
            if (object4 != null) {
                arrayList.add((DubsInfo)object4);
            }
            if (object5 != null) {
                arrayList.add((DubsInfo)object5);
            }
            arrayList.addAll((Collection<DubsInfo>)object6);
            object7 = lg.a.a;
            object3 = this.c;
            n13 = arrayList.size();
            object4 = new StringBuilder();
            object8 = "initSubtitleData, sorted size:";
            ((StringBuilder)object4).append((String)object8);
            ((StringBuilder)object4).append(n13);
            object6 = ", initialId:";
            ((StringBuilder)object4).append((String)object6);
            ((StringBuilder)object4).append((String)object);
            object2 = ((StringBuilder)object4).toString();
            int n14 = 4;
            string3 = null;
            a$a.f(object7, (String)object3, (String)object2, false, n14, null);
            object = this.f;
            if (object != null) {
                ((BaseQuickAdapter)object).n1(arrayList);
            }
        } else {
            object4 = lg.a.a;
            String string4 = this.c;
            n8 = arrayList.size();
            object6 = new StringBuilder();
            ((StringBuilder)object6).append("initSubtitleData, size:");
            ((StringBuilder)object6).append(n8);
            object5 = ((StringBuilder)object6).toString();
            int n15 = 4;
            bl2 = false;
            object2 = null;
            n10 = 0;
            Object var20_25 = null;
            a$a.f((a$a)object4, string4, (String)object5, false, n15, null);
            object = this.f;
            if (object != null) {
                ((BaseQuickAdapter)object).n1(arrayList);
            }
        }
    }

    private static final void y0(ShortTvLanguageSelectDialog shortTvLanguageSelectDialog, View view) {
        shortTvLanguageSelectDialog.dismissAllowingStateLoss();
    }

    private static final void z0(ShortTvLanguageSelectDialog shortTvLanguageSelectDialog, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(object2, "view");
        Object object3 = ds.d.a;
        int n9 = ((View)object2).getId();
        long l8 = 1000L;
        n9 = ((d)object3).a(n9, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        n9 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof DubsInfo;
        if ((object = n9 != 0 ? (DubsInfo)object : null) == null) {
            a$a.f(lg.a.a, "ShortTvLan", "item\u4e3a\u7a7a\uff1f", false, 4, null);
            shortTvLanguageSelectDialog.dismissAllowingStateLoss();
            return;
        }
        n9 = ((DubsInfo)object).isSelected() ? 1 : 0;
        if (n9 != 0) {
            a$a.f(lg.a.a, "ShortTvLan", "\u5df2\u9009\u4e2d \u76f4\u63a5\u5173\u95ed\u5f39\u7a97", false, 4, null);
            shortTvLanguageSelectDialog.dismissAllowingStateLoss();
            return;
        }
        a$a a$a = lg.a.a;
        object2 = ((DubsInfo)object).getLanName();
        StringBuilder stringBuilder = new StringBuilder();
        object3 = "\u9009\u4e2d :";
        stringBuilder.append((String)object3);
        stringBuilder.append((String)object2);
        String string2 = stringBuilder.toString();
        int n10 = 4;
        String string3 = "ShortTvLan";
        a$a.f(a$a, string3, string2, false, n10, null);
        object2 = shortTvLanguageSelectDialog.g;
        if (object2 != null) {
            object2.invoke(object);
        }
        shortTvLanguageSelectDialog.dismissAllowingStateLoss();
    }

    public final void C0(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.g = function1;
    }

    public final void D0(int n8) {
        this.h = n8;
    }

    public Function3 l0() {
        return ShortTvLanguageSelectDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.ShortTvBottomDialogTheme;
        this.setStyle(0, n8);
    }

    public Dialog onCreateDialog(Bundle object) {
        object = super.onCreateDialog((Bundle)object);
        Intrinsics.g(object, "onCreateDialog(...)");
        Window window = ((Dialog)object).getWindow();
        if (window != null) {
            int n8 = R$style.ShortTvBottomDialogAnimation;
            window.setWindowAnimations(n8);
            window.setGravity(80);
            n8 = 0;
            window.setDimAmount(0.0f);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            layoutParams.width = -1;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        return object;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.initView();
        this.v0();
        this.A0(view);
        this.r0(view);
    }
}

