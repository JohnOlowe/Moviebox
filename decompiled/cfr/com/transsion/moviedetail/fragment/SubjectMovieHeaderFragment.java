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
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import cn.s;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.dialog.SubjectInfoMoreDetailDialog;
import com.transsion.moviedetail.fragment.SubjectMovieHeaderFragment$a;
import com.transsion.moviedetail.fragment.SubjectMovieHeaderFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.moviedetail.fragment.SubjectMovieHeaderFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.moviedetail.fragment.s2;
import com.transsion.moviedetail.fragment.t2;
import com.transsion.moviedetail.fragment.u2;
import com.transsion.moviedetail.fragment.v2;
import com.transsion.moviedetail.fragment.w2;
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
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;

public final class SubjectMovieHeaderFragment
extends BaseFragment {
    private final Lazy a;
    private Subject b;
    private String c;
    private String d;
    private String e;
    private int f;
    private String g;
    private HeaderExtensionFragment h;

    public SubjectMovieHeaderFragment() {
        Object object = Reflection.b(MovieDetailViewModel.class);
        SubjectMovieHeaderFragment$special$$inlined$activityViewModels$default$1 subjectMovieHeaderFragment$special$$inlined$activityViewModels$default$1 = new SubjectMovieHeaderFragment$special$$inlined$activityViewModels$default$1(this);
        SubjectMovieHeaderFragment$special$$inlined$activityViewModels$default$2 subjectMovieHeaderFragment$special$$inlined$activityViewModels$default$2 = new SubjectMovieHeaderFragment$special$$inlined$activityViewModels$default$2(this);
        this.a = object = FragmentViewModelLazyKt.a(this, (KClass)object, subjectMovieHeaderFragment$special$$inlined$activityViewModels$default$1, subjectMovieHeaderFragment$special$$inlined$activityViewModels$default$2);
        this.e = "subjectdetail";
        this.f = 1;
    }

    public static /* synthetic */ Unit a0(SubjectMovieHeaderFragment subjectMovieHeaderFragment, Pair pair) {
        return SubjectMovieHeaderFragment.i0(subjectMovieHeaderFragment, pair);
    }

    public static /* synthetic */ Unit b0(SubjectMovieHeaderFragment subjectMovieHeaderFragment, Integer n8) {
        return SubjectMovieHeaderFragment.k0(subjectMovieHeaderFragment, n8);
    }

    public static /* synthetic */ Unit c0(SubjectMovieHeaderFragment subjectMovieHeaderFragment, Integer n8) {
        return SubjectMovieHeaderFragment.j0(subjectMovieHeaderFragment, n8);
    }

    public static /* synthetic */ void d0(SubjectMovieHeaderFragment subjectMovieHeaderFragment, View view) {
        SubjectMovieHeaderFragment.l0(subjectMovieHeaderFragment, view);
    }

    public static /* synthetic */ void e0(SubjectMovieHeaderFragment subjectMovieHeaderFragment, View view) {
        SubjectMovieHeaderFragment.m0(subjectMovieHeaderFragment, view);
    }

    private final String f0(String string2) {
        int n8;
        int n9 = string2.length();
        if (n9 >= (n8 = 4)) {
            n9 = 0;
            string2 = string2.substring(0, n8);
            String string3 = "substring(...)";
            Intrinsics.g(string2, string3);
        }
        return string2;
    }

    private final MovieDetailViewModel g0() {
        return (MovieDetailViewModel)this.a.getValue();
    }

    private static final Unit i0(SubjectMovieHeaderFragment object, Pair object2) {
        Object object3 = (Subject)((Pair)object2).getSecond();
        Object object4 = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        String string2 = "get movie detail data==";
        charSequence.append(string2);
        charSequence.append(object2);
        object2 = charSequence.toString();
        charSequence = "movie_detail";
        boolean bl = true;
        ((a$a)object4).c((String)charSequence, (String)object2, bl);
        if (object3 != null) {
            ((SubjectMovieHeaderFragment)object).q0((Subject)object3);
            object2 = ((BaseFragment)object).getLogViewConfig();
            if (object2 != null) {
                ((b)object2).k(bl);
            }
            if ((object2 = ((BaseFragment)object).getLogViewConfig()) != null && (object2 = ((b)object2).g()) != null) {
                object4 = ((Subject)object3).getSubjectId();
                if (object4 == null) {
                    object4 = "";
                }
                charSequence = "subject_id";
                object2.put(charSequence, object4);
            }
            if ((object = ((BaseFragment)object).getLogViewConfig()) != null && (object = ((b)object).g()) != null) {
                object2 = String.valueOf(((Subject)object3).getHasResource());
                object3 = "has_resource";
                object.put(object3, object2);
            }
        }
        return Unit.a;
    }

    private static final Unit j0(SubjectMovieHeaderFragment subjectMovieHeaderFragment, Integer n8) {
        int n9;
        Intrinsics.e(n8);
        subjectMovieHeaderFragment.f = n9 = n8.intValue();
        return Unit.a;
    }

    private static final Unit k0(SubjectMovieHeaderFragment subjectMovieHeaderFragment, Integer n8) {
        int n9;
        Intrinsics.e(n8);
        subjectMovieHeaderFragment.f = n9 = n8.intValue();
        subjectMovieHeaderFragment.hideLoading();
        return Unit.a;
    }

    private static final void l0(SubjectMovieHeaderFragment subjectMovieHeaderFragment, View view) {
        Intrinsics.e(view);
        subjectMovieHeaderFragment.n0(view);
    }

    private static final void m0(SubjectMovieHeaderFragment subjectMovieHeaderFragment, View view) {
        Intrinsics.e(view);
        subjectMovieHeaderFragment.n0(view);
    }

    private final void n0(View object) {
        int n8 = 0;
        Bundle bundle = null;
        int n9 = 2;
        Object object2 = com.transsion.baseui.util.c.a;
        int n10 = ((View)object).getId();
        long l8 = 1000L;
        if ((n10 = (int)(((com.transsion.baseui.util.c)object2).a(n10, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = lg.a.a;
        object2 = null;
        Object object3 = "Open the right to view more detail";
        a$a.g((a$a)object, (String)object3, false, n9, null);
        object = this.getParentFragment();
        if (object != null) {
            object2 = new SubjectInfoMoreDetailDialog();
            Serializable serializable = this.b;
            object3 = TuplesKt.a("data_key_resource_detectors", serializable);
            String string2 = this.e;
            serializable = TuplesKt.a("page_name", string2);
            Pair[] pairArray = new Pair[n9];
            pairArray[0] = object3;
            pairArray[1] = serializable;
            bundle = androidx.core.os.d.b(pairArray);
            ((Fragment)object2).setArguments(bundle);
            n8 = R$id.fl_bottom_dialog_container;
            ((BaseBottomDialogFragment)object2).n0((Fragment)object, n8);
        }
    }

    private final void o0(Integer n8) {
    }

    private final void p0(Integer n8) {
    }

    private final void q0(Subject object) {
        Object[] objectArray;
        Object object2;
        int n8;
        Object object3;
        Object object4 = null;
        this.b = object;
        int n9 = 0;
        Object object5 = null;
        if (object != null) {
            object3 = ((Subject)object).getOps();
        } else {
            n8 = 0;
            object3 = null;
        }
        if ((object3 == null || (n8 = object3.length()) == 0) && (object3 = this.b) != null) {
            object2 = this.c;
            ((Subject)object3).setOps((String)object2);
        }
        object3 = ((Subject)object).getSubjectType();
        n8 = com.transsion.moviedetailapi.g.a((Integer)object3);
        object2 = (s)this.getMViewBinding();
        if (object2 != null && (object2 = ((s)object2).c) != null) {
            ((AppCompatImageView)object2).setImageResource(n8);
        }
        if ((object3 = (s)this.getMViewBinding()) != null && (object3 = ((s)object3).g) != null) {
            object2 = ((Subject)object).getTitle();
            ((TextView)object3).setText((CharSequence)object2);
        }
        if ((n8 = (int)(((Subject)object).isTvType() ? 1 : 0)) != 0) {
            object3 = (s)this.getMViewBinding();
            if (object3 != null && (object3 = ((s)object3).l) != null) {
                jg.c.k((View)object3);
            }
            if ((object3 = ((Subject)object).getSeNum()) != null) {
                n8 = ((Number)object3).intValue();
                object2 = this.getContext();
                if (object2 != null) {
                    int n10 = R$string.movie_detail_seasons;
                    object3 = n8;
                    int n11 = 1;
                    objectArray = new Object[n11];
                    objectArray[0] = object3;
                    object3 = ((Context)object2).getString(n10, objectArray);
                } else {
                    n8 = 0;
                    object3 = null;
                }
                object2 = (s)this.getMViewBinding();
                if (object2 != null && (object2 = ((s)object2).l) != null) {
                    if (object3 == null) {
                        object3 = "";
                    }
                    ((CustomTextViewGroup)object2).setText((String)object3);
                }
            }
        } else {
            object3 = (s)this.getMViewBinding();
            if (object3 != null && (object3 = ((s)object3).l) != null) {
                jg.c.g((View)object3);
            }
        }
        n8 = ((Subject)object).isMusicType() ? 1 : 0;
        object2 = ",";
        if (n8 != 0) {
            Object object6;
            object3 = (s)this.getMViewBinding();
            if (object3 != null && (object3 = ((s)object3).d) != null) {
                jg.c.g((View)object3);
            }
            if ((object3 = (s)this.getMViewBinding()) != null && (object3 = ((s)object3).k) != null) {
                jg.c.g((View)object3);
            }
            if ((object3 = ((Subject)object).getCountryName()) != null && (object6 = (s)this.getMViewBinding()) != null && (object6 = ((s)object6).f) != null) {
                ((CustomTextViewGroup)object6).setText((String)object3);
            }
            if ((objectArray = ((Subject)object).getGenre()) != null) {
                String[] stringArray = new String[]{object2};
                int n12 = 6;
                object4 = ((Object)StringsKt.n1((String)StringsKt.S0((CharSequence)objectArray, stringArray, false, 0, n12, null).get(0))).toString();
                object3 = (s)this.getMViewBinding();
                if (object3 != null && (object3 = ((s)object3).n) != null) {
                    ((CustomTextViewGroup)object3).setText((String)object4);
                }
            }
            if ((object = ((Subject)object).getReleaseDate()) != null && (object4 = (s)this.getMViewBinding()) != null && (object4 = ((s)object4).m) != null) {
                object = this.f0((String)object);
                ((CustomTextViewGroup)object4).setText((String)object);
            }
        } else {
            Object object7;
            object3 = ((Subject)object).getRestrictLevel();
            if (object3 != null && (object7 = (s)this.getMViewBinding()) != null && (object7 = ((s)object7).i) != null) {
                ((CustomTextViewGroup)object7).setText((String)object3);
            }
            if ((object3 = ((Subject)object).getReleaseDate()) != null && (object7 = (s)this.getMViewBinding()) != null && (object7 = ((s)object7).m) != null) {
                object3 = this.f0((String)object3);
                ((CustomTextViewGroup)object7).setText((String)object3);
            }
            if ((object3 = ((Subject)object).getCountryName()) != null && (object7 = (s)this.getMViewBinding()) != null && (object7 = ((s)object7).f) != null) {
                ((CustomTextViewGroup)object7).setText((String)object3);
            }
            if ((objectArray = ((Subject)object).getGenre()) != null) {
                String[] stringArray = new String[]{object2};
                int n13 = 6;
                object4 = ((Object)StringsKt.n1((String)StringsKt.S0((CharSequence)objectArray, stringArray, false, 0, n13, null).get(0))).toString();
                object3 = (s)this.getMViewBinding();
                if (object3 != null && (object3 = ((s)object3).n) != null) {
                    ((CustomTextViewGroup)object3).setText((String)object4);
                }
            }
            if ((object4 = (s)this.getMViewBinding()) != null && (object4 = ((s)object4).k) != null) {
                object = ((Subject)object).getImdbRate();
                ((TextView)object4).setText((CharSequence)object);
            }
        }
        object = (object = this.b) != null ? ((Subject)object).getSeenStatus() : null;
        this.p0((Integer)object);
        object = this.b;
        if (object != null) {
            object5 = ((Subject)object).getSeenStatus();
        }
        this.o0((Integer)object5);
        object = this.h;
        if (object == null) {
            object = this.getChildFragmentManager();
            Intrinsics.g(object, "getChildFragmentManager(...)");
            object = ((FragmentManager)object).p();
            Intrinsics.g(object, "beginTransaction()");
            object4 = new HeaderExtensionFragment();
            object5 = new Bundle();
            object2 = this.b;
            ((Bundle)object5).putSerializable("data_key_resource_detectors", (Serializable)object2);
            object2 = this.g;
            ((BaseBundle)object5).putString("module_name", (String)object2);
            int n14 = this.f;
            ((BaseBundle)object5).putInt("season", n14);
            object2 = this.c;
            ((BaseBundle)object5).putString("ops", (String)object2);
            object3 = "page_from";
            object2 = this.e;
            ((BaseBundle)object5).putString((String)object3, (String)object2);
            ((Fragment)object4).setArguments((Bundle)object5);
            n9 = R$id.extension_container;
            ((w)object).s(n9, (Fragment)object4);
            this.h = object4;
            ((w)object).j();
        }
    }

    public s h0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = s.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initData(View object, Bundle object2) {
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        super.initData((View)object, (Bundle)object2);
        object = this.getArguments();
        object2 = null;
        if (object != null) {
            object3 = "ops";
            object = ((BaseBundle)object).getString((String)object3);
        } else {
            object = null;
        }
        this.c = object;
        object = this.getArguments();
        if (object != null) {
            object2 = ((BaseBundle)object).getString("id");
        }
        this.d = object2;
        object = this.g0();
        object2 = ((MovieDetailViewModel)object).F();
        object3 = new s2(this);
        SubjectMovieHeaderFragment$a subjectMovieHeaderFragment$a = new SubjectMovieHeaderFragment$a((Function1)object3);
        ((LiveData)object2).j(this, subjectMovieHeaderFragment$a);
        object = ((MovieDetailViewModel)object).K();
        object2 = new t2(this);
        object3 = new SubjectMovieHeaderFragment$a((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        object = this.g0().K();
        object2 = new u2(this);
        object3 = new SubjectMovieHeaderFragment$a((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (s)this.getMViewBinding();
        if (object != null) {
            object2 = ((s)object).g;
            v2 v22 = new v2(this);
            ((View)object2).setOnClickListener(v22);
            object = ((s)object).j;
            object2 = new w2(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public void lazyLoadData() {
    }

    public void onCreate(Bundle object) {
        int n8;
        String string2;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        String string3 = null;
        if (object != null) {
            string2 = "data_key_resource_detectors";
            object = ((Bundle)object).getSerializable(string2);
        } else {
            n8 = 0;
            object = null;
        }
        boolean bl = object instanceof Subject;
        if (bl) {
            object = (Subject)object;
        } else {
            n8 = 0;
            object = null;
        }
        this.b = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "module_name";
            object = ((BaseBundle)object).getString(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.g = (String)object;
        object = this.getArguments();
        if (object != null) {
            string2 = "season";
            n8 = ((BaseBundle)object).getInt(string2);
        } else {
            n8 = 1;
        }
        this.f = n8;
        object = this.getArguments();
        if (object != null) {
            string3 = ((BaseBundle)object).getString("ops");
        }
        this.c = string3;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string3 = "page_from")) == null) {
            object = "subjectdetail";
        }
        this.e = object;
    }
}

