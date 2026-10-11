/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.transsion.subtitle.a;
import com.transsion.subtitle.fragment.SubtitleBaseFragment;
import com.transsion.subtitle.fragment.a0;
import com.transsion.subtitle.fragment.b0;
import com.transsion.subtitle.fragment.c0;
import com.transsion.subtitle.fragment.d0;
import com.transsion.subtitle.helper.j;
import com.transsion.subtitle.view.SubtitleSyncAdjustView;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import fu.h;
import hu.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleSyncAdjustFragment
extends SubtitleBaseFragment {
    private j g;
    private j h;
    private b i;

    public static /* synthetic */ void f0(SubtitleSyncAdjustFragment subtitleSyncAdjustFragment, View view) {
        SubtitleSyncAdjustFragment.k0(subtitleSyncAdjustFragment, view);
    }

    public static /* synthetic */ Unit g0(SubtitleSyncAdjustFragment subtitleSyncAdjustFragment, eu.a a9, long l8) {
        return SubtitleSyncAdjustFragment.o0(subtitleSyncAdjustFragment, a9, l8);
    }

    public static /* synthetic */ Unit h0(SubtitleSyncAdjustFragment subtitleSyncAdjustFragment, eu.a a9, long l8) {
        return SubtitleSyncAdjustFragment.p0(subtitleSyncAdjustFragment, a9, l8);
    }

    public static /* synthetic */ Unit i0(SubtitleSyncAdjustFragment subtitleSyncAdjustFragment, eu.a a9, long l8) {
        return SubtitleSyncAdjustFragment.q0(subtitleSyncAdjustFragment, a9, l8);
    }

    private static final void k0(SubtitleSyncAdjustFragment object, View object2) {
        if ((object = ((SubtitleBaseFragment)object).b0()) != null && (object = ((SubtitleDownloadViewModel)object).h()) != null) {
            object2 = "SELECT_SUBTITLE";
            ((androidx.lifecycle.b0)object).q(object2);
        }
    }

    private final void l0() {
        boolean bl;
        ArrayList<eu.a> arrayList = new ArrayList<eu.a>();
        Object object = this.i;
        if (object == null || (object = object.j()) == null) {
            object = CollectionsKt.l();
        }
        object = ((Iterable)object).iterator();
        while (bl = object.hasNext()) {
            eu.a a9 = (eu.a)object.next();
            boolean bl2 = a9.f();
            if (!bl2) continue;
            arrayList.add(a9);
        }
        this.n0(arrayList);
    }

    private final void n0(List object) {
        Object object2 = a.a;
        Object object3 = SubtitleSyncAdjustFragment.class.getSimpleName();
        int n8 = object.size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append(" --> showSyncAdjustLayout() --> list.size = ");
        stringBuilder.append(n8);
        object3 = stringBuilder.toString();
        ((a)object2).a((String)object3);
        object2 = (h)this.getMViewBinding();
        int n9 = 8;
        if (object2 != null && (object2 = ((h)object2).f) != null) {
            ((View)object2).setVisibility(n9);
        }
        if ((object2 = (h)this.getMViewBinding()) != null && (object2 = ((h)object2).e) != null) {
            ((View)object2).setVisibility(n9);
        }
        int n10 = object.size();
        n8 = 1;
        stringBuilder = null;
        if (n10 == n8) {
            object = (eu.a)object.get(0);
            object2 = (h)this.getMViewBinding();
            if (object2 != null && (object2 = ((h)object2).f) != null) {
                ((View)object2).setVisibility(0);
                String string2 = "";
                ((SubtitleSyncAdjustView)object2).setTitle(string2);
                object2 = this.g;
                if (object2 != null) {
                    ((j)object2).r((eu.a)object);
                }
                if ((object = this.g) != null) {
                    object2 = new b0(this);
                    ((j)object).q((Function2)object2);
                }
            }
            if ((object = (h)this.getMViewBinding()) != null && (object = ((h)object).c) != null) {
                ((View)object).setVisibility(n9);
            }
        } else {
            object2 = (h)this.getMViewBinding();
            if (object2 != null && (object2 = ((h)object2).c) != null) {
                ((View)object2).setVisibility(0);
            }
            object = ((Iterable)object).iterator();
            while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                String string3;
                StringBuilder stringBuilder2;
                Object object4;
                object2 = (eu.a)object.next();
                object3 = ((eu.a)object2).a();
                n9 = TextUtils.equals((CharSequence)object3, (CharSequence)(object4 = "1st")) ? 1 : 0;
                if (n9 != 0 && (object3 = (h)this.getMViewBinding()) != null && (object3 = ((h)object3).f) != null) {
                    ((View)object3).setVisibility(0);
                    object4 = ((eu.a)object2).b().getName();
                    stringBuilder2 = new StringBuilder();
                    string3 = "1st ";
                    stringBuilder2.append(string3);
                    stringBuilder2.append((String)object4);
                    object4 = stringBuilder2.toString();
                    ((SubtitleSyncAdjustView)object3).setTitle((String)object4);
                    object3 = this.g;
                    if (object3 != null) {
                        ((j)object3).r((eu.a)object2);
                    }
                    if ((object3 = this.g) != null) {
                        object4 = new c0(this);
                        ((j)object3).q((Function2)object4);
                    }
                }
                if ((n9 = (int)(TextUtils.equals((CharSequence)(object3 = ((eu.a)object2).a()), (CharSequence)(object4 = "2nd")) ? 1 : 0)) == 0 || (object3 = (h)this.getMViewBinding()) == null || (object3 = ((h)object3).e) == null) continue;
                ((View)object3).setVisibility(0);
                object4 = ((eu.a)object2).b().getName();
                stringBuilder2 = new StringBuilder();
                string3 = "2nd ";
                stringBuilder2.append(string3);
                stringBuilder2.append((String)object4);
                object4 = stringBuilder2.toString();
                ((SubtitleSyncAdjustView)object3).setTitle((String)object4);
                object3 = this.h;
                if (object3 != null) {
                    ((j)object3).r((eu.a)object2);
                }
                if ((object2 = this.h) == null) continue;
                object3 = new d0(this);
                ((j)object2).q((Function2)object3);
            }
        }
    }

    private static final Unit o0(SubtitleSyncAdjustFragment object, eu.a a9, long l8) {
        object = ((SubtitleSyncAdjustFragment)object).i;
        if (object != null) {
            object.d(a9, l8);
        }
        return Unit.a;
    }

    private static final Unit p0(SubtitleSyncAdjustFragment object, eu.a a9, long l8) {
        object = ((SubtitleSyncAdjustFragment)object).i;
        if (object != null) {
            object.d(a9, l8);
        }
        return Unit.a;
    }

    private static final Unit q0(SubtitleSyncAdjustFragment object, eu.a a9, long l8) {
        object = ((SubtitleSyncAdjustFragment)object).i;
        if (object != null) {
            object.d(a9, l8);
        }
        return Unit.a;
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (h)this.getMViewBinding();
        if (object != null && (object = ((h)object).b) != null) {
            object2 = new a0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        object2 = (object2 = (h)this.getMViewBinding()) != null ? ((h)object2).f : null;
        object = new j((ViewGroup)object2);
        ((j)object).o(null);
        this.g = object;
        object2 = (h)this.getMViewBinding();
        object2 = object2 != null ? ((h)object2).e : null;
        object = new j((ViewGroup)object2);
        ((j)object).o(null);
        this.h = object;
    }

    public h j0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = fu.h.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void lazyLoadData() {
        this.l0();
    }

    public final void m0(b b9) {
        this.i = b9;
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        if (!bl) {
            this.l0();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.e0("dialog_subtitle_sync_adjust");
    }
}

