/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.os.BaseBundle;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import cn.q;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetail.fragment.SubjectMusicHeaderBackupFragment$a;
import com.transsion.moviedetail.fragment.SubjectMusicHeaderBackupFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.moviedetail.fragment.SubjectMusicHeaderBackupFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.moviedetail.fragment.x2;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.Subject;
import hj.b;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a;
import lg.a$a;

public final class SubjectMusicHeaderBackupFragment
extends BaseFragment {
    private final Lazy a;
    private final String b;
    private Subject c;
    private String d;
    private String e;

    public SubjectMusicHeaderBackupFragment() {
        Object object = Reflection.b(MovieDetailViewModel.class);
        SubjectMusicHeaderBackupFragment$special$$inlined$activityViewModels$default$1 subjectMusicHeaderBackupFragment$special$$inlined$activityViewModels$default$1 = new SubjectMusicHeaderBackupFragment$special$$inlined$activityViewModels$default$1(this);
        SubjectMusicHeaderBackupFragment$special$$inlined$activityViewModels$default$2 subjectMusicHeaderBackupFragment$special$$inlined$activityViewModels$default$2 = new SubjectMusicHeaderBackupFragment$special$$inlined$activityViewModels$default$2(this);
        this.a = object = FragmentViewModelLazyKt.a(this, (KClass)object, subjectMusicHeaderBackupFragment$special$$inlined$activityViewModels$default$1, subjectMusicHeaderBackupFragment$special$$inlined$activityViewModels$default$2);
        this.b = "SubjectMusicHeaderFragment";
    }

    public static /* synthetic */ Unit a0(SubjectMusicHeaderBackupFragment subjectMusicHeaderBackupFragment, Pair pair) {
        return SubjectMusicHeaderBackupFragment.e0(subjectMusicHeaderBackupFragment, pair);
    }

    private final String b0(int n8) {
        int n9 = n8 / 3600;
        n8 = n8 % 3600 / 60;
        Integer n10 = n9;
        Object object = Integer.valueOf(n8);
        int n11 = 2;
        Object[] objectArray = new Object[n11];
        objectArray[0] = n10;
        objectArray[1] = object;
        object = Arrays.copyOf(objectArray, n11);
        object = String.format("%02dh%02dm", object);
        Intrinsics.g(object, "format(...)");
        return object;
    }

    private final MovieDetailViewModel c0() {
        return (MovieDetailViewModel)this.a.getValue();
    }

    private static final Unit e0(SubjectMusicHeaderBackupFragment object, Pair object2) {
        Object object3 = (Subject)((Pair)object2).getSecond();
        Object object4 = lg.a.a;
        String string2 = ((SubjectMusicHeaderBackupFragment)object).b;
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "get movie detail data==";
        stringBuilder.append(string3);
        stringBuilder.append(object2);
        object2 = stringBuilder.toString();
        boolean bl = true;
        ((a$a)object4).c(string2, (String)object2, bl);
        if (object3 != null) {
            ((SubjectMusicHeaderBackupFragment)object).f0((Subject)object3);
            object2 = ((BaseFragment)object).getLogViewConfig();
            if (object2 != null) {
                ((b)object2).k(bl);
            }
            if ((object2 = ((BaseFragment)object).getLogViewConfig()) != null) {
                object4 = ((SubjectMusicHeaderBackupFragment)object).d;
                ((b)object2).n((String)object4);
            }
            if ((object2 = ((BaseFragment)object).getLogViewConfig()) != null && (object2 = ((b)object2).g()) != null) {
                object4 = ((Subject)object3).getSubjectId();
                if (object4 == null) {
                    object4 = "";
                }
                string2 = "subject_id";
                object2.put(string2, object4);
            }
            if ((object = ((BaseFragment)object).getLogViewConfig()) != null && (object = ((b)object).g()) != null) {
                object2 = String.valueOf(((Subject)object3).getHasResource());
                object3 = "has_resource";
                object.put(object3, object2);
            }
        }
        return Unit.a;
    }

    private final void f0(Subject object) {
        Object object2;
        int n8;
        Object object3;
        this.c = object;
        if (object != null) {
            object3 = ((Subject)object).getOps();
        } else {
            n8 = 0;
            object3 = null;
        }
        if ((object3 == null || (n8 = object3.length()) == 0) && (object3 = this.c) != null) {
            object2 = this.d;
            ((Subject)object3).setOps((String)object2);
        }
        if ((object3 = (q)this.getMViewBinding()) != null && (object3 = ((q)object3).j) != null) {
            object2 = ((Subject)object).getTitle();
            ((TextView)object3).setText((CharSequence)object2);
        }
        object3 = new SpannableStringBuilder();
        object2 = ((Subject)object).getCountryName();
        int n9 = TextUtils.isEmpty((CharSequence)object2);
        if (n9 == 0) {
            object2 = ((Subject)object).getCountryName();
            ((SpannableStringBuilder)object3).append((CharSequence)object2);
        }
        object2 = ((Subject)object).getGenre();
        n9 = TextUtils.isEmpty((CharSequence)object2);
        int n10 = 2;
        String string2 = " / ";
        if (n9 == 0) {
            n9 = ((SpannableStringBuilder)object3).length();
            if (n9 > n10) {
                ((SpannableStringBuilder)object3).append(string2);
            }
            object2 = ((Subject)object).getGenre();
            ((SpannableStringBuilder)object3).append((CharSequence)object2);
        }
        if ((n9 = (int)(TextUtils.isEmpty((CharSequence)(object2 = ((Subject)object).getReleaseDate())) ? 1 : 0)) == 0) {
            n9 = ((SpannableStringBuilder)object3).length();
            if (n9 > n10) {
                ((SpannableStringBuilder)object3).append(string2);
            }
            object2 = ((Subject)object).getReleaseDate();
            ((SpannableStringBuilder)object3).append((CharSequence)object2);
        }
        if ((object2 = ((Subject)object).getDuration()) != null) {
            n10 = object2.length();
            if (n10 > 0) {
                int n11 = object3.length();
                if (n11 > 0) {
                    ((SpannableStringBuilder)object3).append(string2);
                }
                ((SpannableStringBuilder)object3).append((CharSequence)object2);
            } else {
                object2 = ((Subject)object).getDurationSeconds();
                n10 = 0;
                if (object2 != null) {
                    n9 = (Integer)object2;
                } else {
                    n9 = 0;
                    object2 = null;
                }
                if (n9 > 0) {
                    ((SpannableStringBuilder)object3).append(string2);
                    object = ((Subject)object).getDurationSeconds();
                    if (object != null) {
                        n10 = (Integer)object;
                    }
                    object = this.b0(n10);
                    ((SpannableStringBuilder)object3).append((CharSequence)object);
                }
            }
        }
    }

    public q d0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = q.c((LayoutInflater)object);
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
        this.d = object;
        object = this.getArguments();
        if (object != null) {
            object2 = ((BaseBundle)object).getString("id");
        }
        this.e = object2;
        object = this.c0().F();
        object2 = new x2(this);
        object3 = new SubjectMusicHeaderBackupFragment$a((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (q)this.getMViewBinding();
        if (object != null && (object = ((q)object).f) != null) {
            int n8 = 8;
            ((View)object).setVisibility(n8);
        }
    }

    public void lazyLoadData() {
    }
}

