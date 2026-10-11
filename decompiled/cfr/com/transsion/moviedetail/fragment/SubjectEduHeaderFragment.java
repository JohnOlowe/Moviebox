/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import cn.q;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.dialog.SubjectEduInfoMoreDetailDialog;
import com.transsion.moviedetail.fragment.SubjectEduHeaderFragment$a;
import com.transsion.moviedetail.fragment.SubjectEduHeaderFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.moviedetail.fragment.SubjectEduHeaderFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.moviedetail.fragment.p1;
import com.transsion.moviedetail.fragment.q1;
import com.transsion.moviedetail.fragment.r1;
import com.transsion.moviedetail.view.CustomTextViewGroup;
import com.transsion.moviedetail.view.HeaderExtensionFragment;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import hj.b;
import java.io.Serializable;
import jg.c;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;

public final class SubjectEduHeaderFragment
extends BaseFragment {
    private final Lazy a;
    private final String b;
    private Subject c;
    private String d;
    private String e;
    private String f;
    private int g;
    private String h;
    private boolean i;
    private HeaderExtensionFragment j;

    public SubjectEduHeaderFragment() {
        Object object = Reflection.b(MovieDetailViewModel.class);
        SubjectEduHeaderFragment$special$$inlined$activityViewModels$default$1 subjectEduHeaderFragment$special$$inlined$activityViewModels$default$1 = new SubjectEduHeaderFragment$special$$inlined$activityViewModels$default$1(this);
        SubjectEduHeaderFragment$special$$inlined$activityViewModels$default$2 subjectEduHeaderFragment$special$$inlined$activityViewModels$default$2 = new SubjectEduHeaderFragment$special$$inlined$activityViewModels$default$2(this);
        this.a = object = FragmentViewModelLazyKt.a(this, (KClass)object, subjectEduHeaderFragment$special$$inlined$activityViewModels$default$1, subjectEduHeaderFragment$special$$inlined$activityViewModels$default$2);
        this.b = "SubjectEduHeaderFragment";
        this.f = "subjectdetail";
        this.g = 1;
    }

    public static /* synthetic */ Unit a0(SubjectEduHeaderFragment subjectEduHeaderFragment, Pair pair) {
        return SubjectEduHeaderFragment.f0(subjectEduHeaderFragment, pair);
    }

    public static /* synthetic */ Unit b0(SubjectEduHeaderFragment subjectEduHeaderFragment, Integer n8) {
        return SubjectEduHeaderFragment.g0(subjectEduHeaderFragment, n8);
    }

    public static /* synthetic */ void c0(SubjectEduHeaderFragment subjectEduHeaderFragment, View view) {
        SubjectEduHeaderFragment.h0(subjectEduHeaderFragment, view);
    }

    private final MovieDetailViewModel d0() {
        return (MovieDetailViewModel)this.a.getValue();
    }

    private static final Unit f0(SubjectEduHeaderFragment subjectEduHeaderFragment, Pair object) {
        Subject subject = (Subject)((Pair)object).getSecond();
        a$a a$a = lg.a.a;
        String string2 = subjectEduHeaderFragment.b;
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "get movie detail data==";
        stringBuilder.append(string3);
        stringBuilder.append(object);
        object = stringBuilder.toString();
        boolean bl = true;
        a$a.c(string2, (String)object, bl);
        if (subject != null && (object = subjectEduHeaderFragment.c) == null) {
            subjectEduHeaderFragment.j0(subject);
        }
        return Unit.a;
    }

    private static final Unit g0(SubjectEduHeaderFragment subjectEduHeaderFragment, Integer n8) {
        int n9;
        Intrinsics.e(n8);
        subjectEduHeaderFragment.g = n9 = n8.intValue();
        return Unit.a;
    }

    private static final void h0(SubjectEduHeaderFragment subjectEduHeaderFragment, View view) {
        Intrinsics.e(view);
        subjectEduHeaderFragment.i0(view);
    }

    private final void i0(View object) {
        int n8 = 0;
        Bundle bundle = null;
        int n9 = this.i;
        if (n9 != 0) {
            return;
        }
        Object object2 = com.transsion.baseui.util.c.a;
        int n10 = ((View)object).getId();
        long l8 = 1000L;
        if ((n10 = (int)(((com.transsion.baseui.util.c)object2).a(n10, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = lg.a.a;
        n9 = 2;
        Pair pair = null;
        Pair[] pairArray = "Open the right to view more detail";
        a$a.g((a$a)object, (String)pairArray, false, n9, null);
        object = this.getParentFragment();
        if (object != null) {
            object2 = new SubjectEduInfoMoreDetailDialog();
            pairArray = this.c;
            pair = TuplesKt.a("data_key_resource_detectors", pairArray);
            int n11 = 1;
            pairArray = new Pair[n11];
            pairArray[0] = pair;
            bundle = androidx.core.os.d.b(pairArray);
            ((Fragment)object2).setArguments(bundle);
            n8 = R$id.fl_bottom_dialog_container;
            ((BaseBottomDialogFragment)object2).n0((Fragment)object, n8);
        }
    }

    private final void j0(Subject object) {
        boolean bl;
        int n8;
        Object object2;
        Object object3;
        Object object4;
        int n9;
        Object object5;
        int n10 = 1;
        this.c = object;
        if (object != null) {
            object5 = ((Subject)object).getOps();
        } else {
            n9 = 0;
            object5 = null;
        }
        if ((object5 == null || (n9 = object5.length()) == 0) && (object5 = this.c) != null) {
            object4 = this.d;
            ((Subject)object5).setOps((String)object4);
        }
        if ((object5 = this.getLogViewConfig()) != null) {
            ((b)object5).k(n10 != 0);
        }
        if ((object5 = this.getLogViewConfig()) != null) {
            object4 = this.d;
            ((b)object5).n((String)object4);
        }
        if ((object5 = this.getLogViewConfig()) != null && (object5 = ((b)object5).g()) != null) {
            object4 = ((Subject)object).getSubjectId();
            if (object4 == null) {
                object4 = "";
            }
            object3 = "subject_id";
            object5.put(object3, object4);
        }
        if ((object5 = this.getLogViewConfig()) != null && (object5 = ((b)object5).g()) != null) {
            object4 = String.valueOf(((Subject)object).getHasResource());
            object3 = "has_resource";
            object5.put(object3, object4);
        }
        if ((object5 = (q)this.getMViewBinding()) != null && (object5 = ((q)object5).j) != null) {
            object4 = ((Subject)object).getTitle();
            ((TextView)object5).setText((CharSequence)object4);
        }
        if ((object5 = ((Subject)object).getDescription()) != null && (n9 = object5.length()) > 0) {
            object5 = (q)this.getMViewBinding();
            if (object5 != null && (object5 = ((q)object5).f) != null) {
                object4 = ((Subject)object).getDescription();
                ((TextView)object5).setText((CharSequence)object4);
            }
            if ((object5 = (q)this.getMViewBinding()) != null && (object5 = ((q)object5).f) != null) {
                jg.c.k((View)object5);
            }
        } else {
            object5 = (q)this.getMViewBinding();
            if (object5 != null && (object5 = ((q)object5).f) != null) {
                jg.c.g((View)object5);
            }
        }
        object5 = ((Subject)object).getSubjectType();
        n9 = com.transsion.moviedetailapi.g.a((Integer)object5);
        object4 = (q)this.getMViewBinding();
        if (object4 != null && (object4 = ((q)object4).c) != null) {
            ((AppCompatImageView)object4).setImageResource(n9);
        }
        if ((object5 = ((Subject)object).getCategory()) != null && (object4 = (q)this.getMViewBinding()) != null && (object4 = ((q)object4).e) != null) {
            ((CustomTextViewGroup)object4).setText((String)object5);
        }
        if ((object5 = ((Subject)object).getGenre()) != null && (object4 = (q)this.getMViewBinding()) != null && (object4 = ((q)object4).h) != null) {
            ((CustomTextViewGroup)object4).setText((String)object5);
        }
        if ((object5 = a.a(this.c)) != null && (object4 = (q)this.getMViewBinding()) != null && (object4 = ((q)object4).g) != null) {
            ((CustomTextViewGroup)object4).setText((String)object5);
        }
        if ((object5 = this.getContext()) != null) {
            int n11 = R$string.movie_detail_students;
            long l8 = (object = ((Subject)object).getViewers()) != null ? (Long)object : 0L;
            object = l8;
            object2 = new Object[n10];
            n8 = 0;
            object3 = null;
            object2[0] = object;
            object = ((Context)object5).getString(n11, (Object[])object2);
            if (object != null && (object2 = (q)this.getMViewBinding()) != null && (object2 = ((q)object2).k) != null) {
                ((CustomTextViewGroup)object2).setText((String)object);
            }
        }
        if (bl = this.i) {
            object = (q)this.getMViewBinding();
            if (object != null && (object = ((q)object).b) != null) {
                jg.c.g((View)object);
            }
        } else {
            object = this.j;
            if (object == null) {
                object = this.getChildFragmentManager();
                Intrinsics.g(object, "getChildFragmentManager(...)");
                object = ((FragmentManager)object).p();
                Intrinsics.g(object, "beginTransaction()");
                object2 = new HeaderExtensionFragment();
                object5 = new Bundle();
                object3 = this.c;
                ((Bundle)object5).putSerializable("data_key_resource_detectors", (Serializable)object3);
                object3 = this.h;
                ((BaseBundle)object5).putString("module_name", (String)object3);
                n8 = this.g;
                ((BaseBundle)object5).putInt("season", n8);
                object3 = this.d;
                ((BaseBundle)object5).putString("ops", (String)object3);
                object4 = "page_from";
                object3 = this.f;
                ((BaseBundle)object5).putString((String)object4, (String)object3);
                ((Fragment)object2).setArguments((Bundle)object5);
                n9 = R$id.extension_container;
                ((w)object).s(n9, (Fragment)object2);
                this.j = object2;
                ((w)object).j();
            }
        }
    }

    public q e0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = q.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    /*
     * WARNING - void declaration
     */
    public void initData(View object, Bundle object2) {
        boolean bl;
        void var4_14;
        void var4_9;
        String string2;
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        super.initData((View)object, (Bundle)object2);
        object = this.getArguments();
        object2 = null;
        if (object != null) {
            object3 = "data_key_resource_detectors";
            object = ((Bundle)object).getSerializable((String)object3);
        } else {
            boolean n8 = false;
            object = null;
        }
        boolean bl2 = object instanceof Subject;
        if (bl2) {
            object = (Subject)object;
        } else {
            boolean bl3 = false;
            object = null;
        }
        this.c = object;
        object = this.getArguments();
        object3 = "ops";
        if (object != null) {
            object = ((BaseBundle)object).getString((String)object3);
        } else {
            boolean bl4 = false;
            object = null;
        }
        this.d = (String)object;
        object = this.getArguments();
        SubjectEduHeaderFragment$a subjectEduHeaderFragment$a = null;
        if (object != null) {
            string2 = "is_Intercept_detail";
            boolean bl5 = ((BaseBundle)object).getBoolean(string2);
        } else {
            boolean bl6 = false;
            object = null;
        }
        this.i = var4_9;
        object = this.getArguments();
        if (object != null) {
            string2 = "id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            boolean bl7 = false;
            object = null;
        }
        this.e = (String)object;
        object = this.getArguments();
        if (object != null) {
            string2 = "module_name";
            object = ((BaseBundle)object).getString(string2);
        } else {
            boolean bl8 = false;
            object = null;
        }
        this.h = (String)object;
        object = this.getArguments();
        if (object != null) {
            string2 = "season";
            int n8 = ((BaseBundle)object).getInt(string2);
        } else {
            boolean bl9 = true;
        }
        this.g = var4_14;
        object = this.getArguments();
        if (object != null) {
            object2 = ((BaseBundle)object).getString((String)object3);
        }
        this.d = (String)object2;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "page_from"))) == null) {
            object = "subjectdetail";
        }
        this.f = object;
        object = this.c;
        if (object != null) {
            Intrinsics.e(object);
            this.j0((Subject)object);
        }
        if ((bl = this.i) && (object = (q)this.getMViewBinding()) != null && (object = ((q)object).j) != null) {
            ((AppCompatTextView)object).setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        object = this.d0();
        object2 = ((MovieDetailViewModel)object).F();
        object3 = new p1(this);
        subjectEduHeaderFragment$a = new SubjectEduHeaderFragment$a((Function1)object3);
        ((LiveData)object2).j(this, subjectEduHeaderFragment$a);
        object = ((MovieDetailViewModel)object).K();
        object2 = new q1(this);
        object3 = new SubjectEduHeaderFragment$a((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        object = (q)this.getMViewBinding();
        if (object != null && (object = ((q)object).l) != null) {
            object2 = new r1(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
    }

    public void lazyLoadData() {
    }
}

