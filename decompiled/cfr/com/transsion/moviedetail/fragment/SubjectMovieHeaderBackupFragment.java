/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import an.j;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import cn.t;
import com.blankj.utilcode.util.i;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.core.utils.e;
import com.transsion.moviedetail.activity.MoviePosterActivity;
import com.transsion.moviedetail.fragment.SubjectMovieHeaderBackupFragment$a;
import com.transsion.moviedetail.fragment.SubjectMovieHeaderBackupFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.moviedetail.fragment.SubjectMovieHeaderBackupFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.moviedetail.fragment.p2;
import com.transsion.moviedetail.fragment.q2;
import com.transsion.moviedetail.fragment.r2;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import ej.f;
import ej.f$a;
import ej.f$b;
import hj.b;
import java.util.Arrays;
import jg.c;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;

public final class SubjectMovieHeaderBackupFragment
extends BaseFragment {
    private final Lazy a;
    private final String b;
    private Subject c;
    private String d;
    private String e;

    public SubjectMovieHeaderBackupFragment() {
        Object object = Reflection.b(MovieDetailViewModel.class);
        SubjectMovieHeaderBackupFragment$special$$inlined$activityViewModels$default$1 subjectMovieHeaderBackupFragment$special$$inlined$activityViewModels$default$1 = new SubjectMovieHeaderBackupFragment$special$$inlined$activityViewModels$default$1(this);
        SubjectMovieHeaderBackupFragment$special$$inlined$activityViewModels$default$2 subjectMovieHeaderBackupFragment$special$$inlined$activityViewModels$default$2 = new SubjectMovieHeaderBackupFragment$special$$inlined$activityViewModels$default$2(this);
        this.a = object = FragmentViewModelLazyKt.a(this, (KClass)object, subjectMovieHeaderBackupFragment$special$$inlined$activityViewModels$default$1, subjectMovieHeaderBackupFragment$special$$inlined$activityViewModels$default$2);
        this.b = "SubjectMovieHeaderFragment";
    }

    public static /* synthetic */ void a0(SubjectMovieHeaderBackupFragment subjectMovieHeaderBackupFragment, View view) {
        SubjectMovieHeaderBackupFragment.j0(subjectMovieHeaderBackupFragment, view);
    }

    public static /* synthetic */ Unit b0(SubjectMovieHeaderBackupFragment subjectMovieHeaderBackupFragment, Pair pair) {
        return SubjectMovieHeaderBackupFragment.g0(subjectMovieHeaderBackupFragment, pair);
    }

    public static /* synthetic */ void c0(SubjectMovieHeaderBackupFragment subjectMovieHeaderBackupFragment, View view) {
        SubjectMovieHeaderBackupFragment.h0(subjectMovieHeaderBackupFragment, view);
    }

    private final String d0(int n8) {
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

    private final MovieDetailViewModel e0() {
        return (MovieDetailViewModel)this.a.getValue();
    }

    private static final Unit g0(SubjectMovieHeaderBackupFragment object, Pair object2) {
        Object object3 = (Subject)((Pair)object2).getSecond();
        Object object4 = lg.a.a;
        String string2 = ((SubjectMovieHeaderBackupFragment)object).b;
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "get movie detail data==";
        stringBuilder.append(string3);
        stringBuilder.append(object2);
        object2 = stringBuilder.toString();
        boolean bl = true;
        ((a$a)object4).c(string2, (String)object2, bl);
        if (object3 != null) {
            ((SubjectMovieHeaderBackupFragment)object).k0((Subject)object3);
            object2 = ((BaseFragment)object).getLogViewConfig();
            if (object2 != null) {
                ((b)object2).k(bl);
            }
            if ((object2 = ((BaseFragment)object).getLogViewConfig()) != null) {
                object4 = ((SubjectMovieHeaderBackupFragment)object).d;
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

    private static final void h0(SubjectMovieHeaderBackupFragment subjectMovieHeaderBackupFragment, View object) {
        Object object2 = subjectMovieHeaderBackupFragment.c;
        object = new j((Subject)object2);
        object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = j.class.getName();
        Intrinsics.g(string2, "getName(...)");
        ((FlowEventBus)object2).postEvent(string2, object, 0L);
        a a9 = com.transsion.baselib.helper.a.a;
        String string3 = subjectMovieHeaderBackupFragment.e;
        com.transsion.baselib.helper.a.j(a9, "subjectdetail", "movie_poster", "", string3, null, null, 48, null);
        object2 = subjectMovieHeaderBackupFragment.requireContext();
        object = new Intent((Context)object2, MoviePosterActivity.class);
        subjectMovieHeaderBackupFragment.startActivity((Intent)object);
    }

    private final void i0(String object) {
        int n8;
        Object object2 = this.e0();
        CharSequence charSequence = ((MovieDetailViewModel)object2).v((String)object);
        if (charSequence != null && (n8 = charSequence.length()) != 0) {
            object = (t)this.getMViewBinding();
            if (object != null && (object = ((t)object).h) != null) {
                jg.c.k((View)object);
            }
            if ((object = (t)this.getMViewBinding()) != null && (object = ((t)object).n) != null) {
                jg.c.k((View)object);
            }
            if ((object = (t)this.getMViewBinding()) != null && (object = ((t)object).n) != null) {
                ((TextView)object).setText(charSequence);
                TextPaint textPaint = ((TextView)object).getPaint();
                object = "getPaint(...)";
                Intrinsics.g(textPaint, (String)object);
                n8 = com.transsion.core.utils.e.f();
                int n9 = i.e(130.0f);
                int n10 = n8 - n9;
                n8 = Build.VERSION.SDK_INT;
                n9 = 23;
                if (n8 > n9) {
                    n8 = charSequence.length();
                    n9 = 0;
                    object2 = null;
                    object = StaticLayout.Builder.obtain(charSequence, 0, n8, textPaint, n10).build();
                } else {
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    boolean bl = true;
                    float f9 = 1.0f;
                    object = new StaticLayout(charSequence, textPaint, n10, alignment, f9, 0.0f, bl);
                }
                Intrinsics.e(object);
                n8 = ((StaticLayout)object).getLineCount();
                n9 = 1;
                if (n8 > n9) {
                    object = (t)this.getMViewBinding();
                    if (object != null && (object = ((t)object).m) != null) {
                        jg.c.k((View)object);
                    }
                    if ((object = (t)this.getMViewBinding()) != null && (object = ((t)object).m) != null) {
                        object2 = new r2(this);
                        ((View)object).setOnClickListener((View.OnClickListener)object2);
                    }
                } else {
                    object = (t)this.getMViewBinding();
                    if (object != null && (object = ((t)object).m) != null) {
                        jg.c.g((View)object);
                    }
                }
            }
            return;
        }
        object = (t)this.getMViewBinding();
        if (object != null && (object = ((t)object).n) != null) {
            jg.c.g((View)object);
        }
        if ((object = (t)this.getMViewBinding()) != null && (object = ((t)object).h) != null) {
            jg.c.g((View)object);
        }
        if ((object = (t)this.getMViewBinding()) != null && (object = ((t)object).m) != null) {
            jg.c.g((View)object);
        }
    }

    private static final void j0(SubjectMovieHeaderBackupFragment object, View object2) {
        object2 = (t)((BaseFragment)object).getMViewBinding();
        if (object2 != null && (object2 = ((t)object2).m) != null) {
            jg.c.g((View)object2);
        }
        if ((object = (t)((BaseFragment)object).getMViewBinding()) != null && (object = ((t)object).n) != null) {
            int n8 = 5;
            ((TextView)object).setMaxLines(n8);
        }
    }

    private final void k0(Subject object) {
        Object object2;
        int n8;
        Object object3;
        this.c = object;
        boolean bl = false;
        Object object4 = null;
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
        object3 = ((Subject)object).getSubjectType();
        n8 = g.a((Integer)object3);
        object2 = (t)this.getMViewBinding();
        if (object2 != null && (object2 = ((t)object2).d) != null) {
            ((AppCompatImageView)object2).setImageResource(n8);
        }
        if ((object3 = (t)this.getMViewBinding()) != null && (object3 = ((t)object3).k) != null) {
            object2 = ((Subject)object).getTitle();
            ((TextView)object3).setText((CharSequence)object2);
        }
        if ((object3 = this.c) != null) {
            object4 = ((Subject)object3).getSubtitles();
        }
        this.i0((String)object4);
        bl = ((Subject)object).isMusicType();
        n8 = 2;
        int n9 = 0;
        object2 = null;
        String string2 = " / ";
        if (bl) {
            object4 = (t)this.getMViewBinding();
            if (object4 != null && (object4 = ((t)object4).e) != null) {
                jg.c.g((View)object4);
            }
            if ((object4 = (t)this.getMViewBinding()) != null && (object4 = ((t)object4).g) != null) {
                jg.c.g((View)object4);
            }
            if ((object4 = (t)this.getMViewBinding()) != null && (object4 = ((t)object4).l) != null) {
                jg.c.g((View)object4);
            }
            if ((object4 = (t)this.getMViewBinding()) != null && (object4 = ((t)object4).h) != null) {
                jg.c.g((View)object4);
            }
            if ((object4 = (t)this.getMViewBinding()) != null && (object4 = ((t)object4).n) != null) {
                jg.c.g((View)object4);
            }
            object4 = new SpannableStringBuilder();
            String string3 = ((Subject)object).getCountryName();
            int n10 = TextUtils.isEmpty(string3);
            if (n10 == 0) {
                string3 = ((Subject)object).getCountryName();
                ((SpannableStringBuilder)object4).append(string3);
            } else {
                string3 = ((Subject)object).getLanguage();
                ((SpannableStringBuilder)object4).append(string3);
            }
            string3 = ((Subject)object).getGenre();
            n10 = TextUtils.isEmpty(string3);
            if (n10 == 0) {
                n10 = ((SpannableStringBuilder)object4).length();
                if (n10 > n8) {
                    ((SpannableStringBuilder)object4).append(string2);
                }
                object3 = ((Subject)object).getGenre();
                ((SpannableStringBuilder)object4).append((CharSequence)object3);
            }
            if ((object3 = ((Subject)object).getReleaseDate()) != null && (n10 = object3.length()) > 0) {
                ((SpannableStringBuilder)object4).append(string2);
                ((SpannableStringBuilder)object4).append((CharSequence)object3);
            }
            if ((object3 = ((Subject)object).getDuration()) != null) {
                n10 = object3.length();
                if (n10 > 0) {
                    int n11 = object4.length();
                    if (n11 > 0) {
                        ((SpannableStringBuilder)object4).append(string2);
                    }
                    ((SpannableStringBuilder)object4).append((CharSequence)object3);
                } else {
                    object3 = ((Subject)object).getDurationSeconds();
                    if (object3 != null) {
                        n8 = (Integer)object3;
                    } else {
                        n8 = 0;
                        object3 = null;
                    }
                    if (n8 > 0) {
                        ((SpannableStringBuilder)object4).append(string2);
                        object = ((Subject)object).getDurationSeconds();
                        if (object != null) {
                            n9 = (Integer)object;
                        }
                        object = this.d0(n9);
                        ((SpannableStringBuilder)object4).append((CharSequence)object);
                    }
                }
            }
            if ((object = (t)this.getMViewBinding()) != null && (object = ((t)object).j) != null) {
                ((TextView)object).setText((CharSequence)object4);
            }
        } else {
            int n12;
            Object object5;
            Object object6;
            object4 = (t)this.getMViewBinding();
            if (object4 != null && (object4 = ((t)object4).e) != null) {
                object6 = f.a;
                Object object7 = this.requireContext();
                Intrinsics.g(object7, "requireContext(...)");
                object6 = ((f$a)object6).m((Context)object7);
                object7 = ((Subject)object).getCover();
                object5 = "";
                if (object7 == null || (object7 = ((Cover)object7).getUrl()) == null) {
                    object7 = object5;
                }
                object6 = ((f$b)object6).g((String)object7);
                object7 = ((Subject)object).getCover();
                if (object7 != null && (object7 = ((Cover)object7).getThumbnail()) != null) {
                    object5 = object7;
                }
                object6 = ((f$b)object6).l((String)object5);
                ((f$b)object6).d((ImageView)object4);
            }
            object4 = new SpannableStringBuilder();
            object6 = ((Subject)object).getRestrictLevel();
            int n13 = 1;
            if (object6 != null) {
                n12 = object6.length();
                if (n12 > 0) {
                    n12 = n13;
                } else {
                    n12 = 0;
                    object5 = null;
                }
                if (n12 != 0) {
                    ((SpannableStringBuilder)object4).append(string2);
                    ((SpannableStringBuilder)object4).append((CharSequence)object6);
                }
            }
            if ((object6 = ((Subject)object).getReleaseDate()) != null) {
                n12 = object6.length();
                if (n12 > 0) {
                    n12 = n13;
                } else {
                    n12 = 0;
                    object5 = null;
                }
                if (n12 != 0) {
                    ((SpannableStringBuilder)object4).append(string2);
                    ((SpannableStringBuilder)object4).append((CharSequence)object6);
                }
            }
            if ((object6 = ((Subject)object).getDuration()) != null) {
                n12 = object6.length();
                if (n12 > 0) {
                    n12 = n13;
                } else {
                    n12 = 0;
                    object5 = null;
                }
                if (n12 != 0) {
                    n12 = object4.length();
                    if (n12 > 0) {
                        n9 = n13;
                    }
                    if (n9 != 0) {
                        ((SpannableStringBuilder)object4).append(string2);
                    }
                    ((SpannableStringBuilder)object4).append((CharSequence)object6);
                } else {
                    int n14;
                    object6 = ((Subject)object).getDurationSeconds();
                    if (object6 != null) {
                        n14 = (Integer)object6;
                    } else {
                        n14 = 0;
                        object6 = null;
                    }
                    if (n14 > 0) {
                        ((SpannableStringBuilder)object4).append(string2);
                        object6 = ((Subject)object).getDurationSeconds();
                        if (object6 != null) {
                            n9 = (Integer)object6;
                        }
                        object2 = this.d0(n9);
                        ((SpannableStringBuilder)object4).append((CharSequence)object2);
                    }
                }
            }
            if ((object2 = (t)this.getMViewBinding()) != null && (object2 = ((t)object2).o) != null) {
                ((TextView)object2).setText((CharSequence)object4);
            }
            object4 = new SpannableStringBuilder();
            object2 = ((Subject)object).getCountryName();
            n9 = TextUtils.isEmpty((CharSequence)object2);
            if (n9 == 0) {
                object2 = ((Subject)object).getCountryName();
                ((SpannableStringBuilder)object4).append((CharSequence)object2);
            }
            if ((n9 = (int)(TextUtils.isEmpty((CharSequence)(object2 = ((Subject)object).getGenre())) ? 1 : 0)) == 0) {
                n9 = ((SpannableStringBuilder)object4).length();
                if (n9 > n8) {
                    ((SpannableStringBuilder)object4).append(string2);
                }
                object3 = ((Subject)object).getGenre();
                ((SpannableStringBuilder)object4).append((CharSequence)object3);
            }
            if ((object3 = (t)this.getMViewBinding()) != null && (object3 = ((t)object3).j) != null) {
                ((TextView)object3).setText((CharSequence)object4);
            }
            if ((object4 = (t)this.getMViewBinding()) != null && (object4 = ((t)object4).l) != null) {
                object = ((Subject)object).getImdbRate();
                ((TextView)object4).setText((CharSequence)object);
            }
        }
    }

    public t f0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = t.c((LayoutInflater)object);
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
        object = this.e0().F();
        object2 = new p2(this);
        object3 = new SubjectMovieHeaderBackupFragment$a((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (t)this.getMViewBinding();
        if (object != null) {
            object = ((t)object).e;
            object2 = new q2(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public void lazyLoadData() {
    }
}

