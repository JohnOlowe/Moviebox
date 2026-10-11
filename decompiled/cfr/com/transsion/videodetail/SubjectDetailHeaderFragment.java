/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.dialog.SubjectInfoMoreDetailDialog;
import com.transsion.moviedetail.view.CustomTextViewGroup;
import com.transsion.moviedetail.view.HeaderExtensionFragment;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import com.transsion.ninegridview.preview.ImagePreviewActivity$a;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import com.transsion.videodetail.R$id;
import com.transsion.videodetail.SubjectDetailHeaderFragment$a;
import com.transsion.videodetail.SubjectDetailHeaderFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.videodetail.SubjectDetailHeaderFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.videodetail.VideoDetailViewModel;
import com.transsion.videodetail.d0;
import com.transsion.videodetail.e0;
import com.transsion.videodetail.f0;
import com.transsion.videodetail.g0;
import com.transsion.videodetail.h0;
import com.transsion.videodetail.i0;
import ej.f;
import ej.f$a;
import ej.f$b;
import hj.b;
import java.io.Serializable;
import java.util.List;
import java.util.NoSuchElementException;
import jg.c;
import jx.h;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import lg.a$a;

public final class SubjectDetailHeaderFragment
extends BaseFragment {
    private final Lazy a;
    private final Lazy b;
    private Subject c;
    private String d;
    private String e;
    private String f;
    private int g;
    private String h;
    private boolean i;
    private boolean j;
    private boolean k;
    private HeaderExtensionFragment l;

    public SubjectDetailHeaderFragment() {
        Object object = Reflection.b(MovieDetailViewModel.class);
        Lambda lambda = new SubjectDetailHeaderFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new SubjectDetailHeaderFragment$special$$inlined$activityViewModels$default$2(this);
        this.a = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        object = Reflection.b(VideoDetailViewModel.class);
        super(this);
        super(this);
        this.b = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        this.f = "stream_detail";
        this.g = 1;
    }

    public static /* synthetic */ void a0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, ShapeableImageView shapeableImageView, View view) {
        SubjectDetailHeaderFragment.q0(subjectDetailHeaderFragment, shapeableImageView, view);
    }

    public static /* synthetic */ Unit b0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, Pair pair) {
        return SubjectDetailHeaderFragment.l0(subjectDetailHeaderFragment, pair);
    }

    public static /* synthetic */ Unit c0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, Integer n8) {
        return SubjectDetailHeaderFragment.o0(subjectDetailHeaderFragment, n8);
    }

    public static /* synthetic */ Unit d0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, Integer n8) {
        return SubjectDetailHeaderFragment.m0(subjectDetailHeaderFragment, n8);
    }

    public static /* synthetic */ void e0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, View view) {
        SubjectDetailHeaderFragment.r0(subjectDetailHeaderFragment, view);
    }

    public static /* synthetic */ Unit f0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, ResourcesSeasonList resourcesSeasonList) {
        return SubjectDetailHeaderFragment.n0(subjectDetailHeaderFragment, resourcesSeasonList);
    }

    private final String g0(String string2) {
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

    private final MovieDetailViewModel h0() {
        return (MovieDetailViewModel)this.a.getValue();
    }

    private final VideoDetailViewModel i0() {
        return (VideoDetailViewModel)this.b.getValue();
    }

    private final void k0(ResourcesSeasonList object) {
        int n8;
        int n9;
        block6: {
            block4: {
                block5: {
                    int n10;
                    Object object2;
                    if (object != null && (object2 = ((ResourcesSeasonList)object).getSeasons()) != null && (n9 = object2.isEmpty()) == (n10 = 1)) {
                        return;
                    }
                    if (object == null || (object = ((ResourcesSeasonList)object).getSeasons()) == null) break block4;
                    n9 = (object = ((Iterable)object).iterator()).hasNext() ? 1 : 0;
                    if (n9 == 0) break block5;
                    object2 = object.next();
                    n10 = object.hasNext() ? 1 : 0;
                    if (n10 != 0) {
                        boolean bl;
                        Object object3 = object2;
                        object3 = (ResourcesSeason)object2;
                        n10 = ((ResourcesSeason)object3).getSe();
                        do {
                            Object e9 = object.next();
                            Object object4 = e9;
                            object4 = (ResourcesSeason)e9;
                            int n11 = ((ResourcesSeason)object4).getSe();
                            if (n10 <= n11) continue;
                            object2 = e9;
                            n10 = n11;
                        } while (bl = object.hasNext());
                    }
                    object2 = (ResourcesSeason)object2;
                    if (object2 == null) break block4;
                    n8 = ((ResourcesSeason)object2).getSe();
                    break block6;
                }
                object = new NoSuchElementException();
                throw object;
            }
            n8 = this.g;
        }
        n9 = this.g;
        if (n9 < n8) {
            this.g = n8;
        }
    }

    private static final Unit l0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, Pair object) {
        Subject subject = (Subject)((Pair)object).getSecond();
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("get movie detail data==");
        stringBuilder.append(object);
        object = stringBuilder.toString();
        boolean bl = true;
        String string2 = "videoDetail";
        a$a.c(string2, (String)object, bl);
        if (subject != null) {
            subjectDetailHeaderFragment.v0(subject);
        }
        return Unit.a;
    }

    private static final Unit m0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, Integer n8) {
        int n9;
        Intrinsics.e(n8);
        subjectDetailHeaderFragment.g = n9 = n8.intValue();
        return Unit.a;
    }

    private static final Unit n0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, ResourcesSeasonList resourcesSeasonList) {
        subjectDetailHeaderFragment.k0(resourcesSeasonList);
        subjectDetailHeaderFragment.hideLoading();
        return Unit.a;
    }

    private static final Unit o0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, Integer n8) {
        int n9;
        Intrinsics.e(n8);
        subjectDetailHeaderFragment.g = n9 = n8.intValue();
        return Unit.a;
    }

    private final void p0() {
        boolean bl;
        Object object;
        boolean bl2 = this.k;
        if (bl2 && ((object = this.c) == null || (bl2 = ((Subject)object).isFamilyModeIntercept()) != (bl = true))) {
            return;
        }
        object = (h)this.getMViewBinding();
        if (object != null && (object = ((h)object).b) != null) {
            jg.c.g((View)object);
        }
        if ((object = (h)this.getMViewBinding()) != null && (object = ((h)object).d) != null) {
            Object object2 = ej.f.a;
            Object object3 = this.requireContext();
            Intrinsics.g(object3, "requireContext(...)");
            object2 = ((f$a)object2).m((Context)object3);
            object3 = this.c;
            Object object4 = "";
            if (object3 == null || (object3 = ((Subject)object3).getCover()) == null || (object3 = ((Cover)object3).getUrl()) == null) {
                object3 = object4;
            }
            object2 = ((f$b)object2).g((String)object3);
            object3 = this.c;
            if (object3 != null && (object3 = ((Subject)object3).getCover()) != null && (object3 = ((Cover)object3).getThumbnail()) != null) {
                object4 = object3;
            }
            ((f$b)object2).l((String)object4).d((ImageView)object);
            object2 = new i0(this, (ShapeableImageView)object);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    private static final void q0(SubjectDetailHeaderFragment object, ShapeableImageView object2, View view) {
        object = object.c;
        if (object != null && (object = object.getCover()) != null) {
            int n8;
            float f9;
            Object object3 = com.transsion.baselib.helper.a.a;
            int n9 = 60;
            com.transsion.baselib.helper.a.j((a)object3, "movie_poster", "preview", null, null, null, null, n9, null);
            object3 = new ImageInfo();
            Object object4 = object.getUrl();
            ((ImageInfo)object3).bigImageUrl = object4;
            object4 = object.getThumbnail();
            ((ImageInfo)object3).thumbnailUrl = object4;
            object4 = object.getHeight();
            float f10 = 0.0f;
            if (object4 != null) {
                int n10 = (Integer)object4;
                f9 = n10;
            } else {
                boolean bl = false;
                object4 = null;
                f9 = 0.0f;
            }
            ((ImageInfo)object3).imageViewHeight = f9;
            object = object.getWidth();
            if (object != null) {
                n8 = object.intValue();
                f10 = n8;
            }
            ((ImageInfo)object3).imageViewWidth = f10;
            n8 = 1;
            object = new ImageInfo[n8];
            object[0] = object3;
            object = CollectionsKt.q(object);
            object3 = ImagePreviewActivity.Companion;
            object2 = ((View)object2).getContext();
            object4 = "getContext(...)";
            Intrinsics.g(object2, (String)object4);
            ((ImagePreviewActivity$a)object3).a((Context)object2, 0, (List)object);
        }
    }

    private static final void r0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, View view) {
        Intrinsics.e(view);
        subjectDetailHeaderFragment.s0(view);
    }

    private final void s0(View object) {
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
            object2 = new SubjectInfoMoreDetailDialog();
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

    private final void t0(Integer n8) {
    }

    private final void u0(Integer n8) {
    }

    private final void v0(Subject object) {
        boolean bl;
        Object object2;
        int n8;
        Object object3;
        Object object4;
        Object object5 = null;
        this.c = object;
        Object object6 = this.getLogViewConfig();
        int n9 = 1;
        if (object6 != null) {
            ((b)object6).k(n9 != 0);
        }
        object6 = this.getLogViewConfig();
        Object object7 = "";
        if (object6 != null && (object6 = ((b)object6).g()) != null) {
            object4 = ((Subject)object).getSubjectId();
            if (object4 == null) {
                object4 = object7;
            }
            object3 = "subject_id";
            object6.put(object3, object4);
        }
        if ((object6 = this.getLogViewConfig()) != null && (object6 = ((b)object6).g()) != null) {
            object4 = String.valueOf(((Subject)object).getHasResource());
            object3 = "has_resource";
            object6.put(object3, object4);
        }
        object6 = this.c;
        object4 = null;
        if (object6 != null) {
            object6 = ((Subject)object6).getOps();
        } else {
            n8 = 0;
            object6 = null;
        }
        if ((object6 == null || (n8 = object6.length()) == 0) && (object6 = this.c) != null) {
            object3 = this.d;
            ((Subject)object6).setOps((String)object3);
        }
        object6 = ((Subject)object).getSubjectType();
        n8 = com.transsion.moviedetailapi.g.a((Integer)object6);
        object3 = (h)this.getMViewBinding();
        if (object3 != null && (object3 = ((h)object3).c) != null) {
            ((AppCompatImageView)object3).setImageResource(n8);
        }
        if ((object6 = (h)this.getMViewBinding()) != null && (object6 = ((h)object6).j) != null) {
            object3 = ((Subject)object).getTitle();
            ((TextView)object6).setText((CharSequence)object3);
        }
        if ((n8 = (int)(this.j ? 1 : 0)) != 0 && (object6 = (h)this.getMViewBinding()) != null && (object6 = ((h)object6).g) != null) {
            jg.c.g((View)object6);
        }
        if ((n8 = (int)(((Subject)object).isTvType() ? 1 : 0)) != 0) {
            object6 = ((Subject)object).getSeNum();
            if (object6 != null) {
                n8 = ((Number)object6).intValue();
                if (n8 <= 0) {
                    object6 = (h)this.getMViewBinding();
                    if (object6 != null && (object6 = ((h)object6).m) != null) {
                        ((CustomTextViewGroup)object6).setText((String)object7);
                    }
                } else {
                    int n10 = this.k ? 1 : 0;
                    if (n10 != 0 && ((object3 = this.c) == null || (n10 = ((Subject)object3).isFamilyModeIntercept()) != n9)) {
                        object3 = (h)this.getMViewBinding();
                        if (object3 != null && (object3 = ((h)object3).m) != null) {
                            jg.c.k((View)object3);
                        }
                        if ((object3 = (h)this.getMViewBinding()) != null && (object3 = ((h)object3).n) != null) {
                            jg.c.g((View)object3);
                        }
                        if ((object3 = (h)this.getMViewBinding()) != null && (object3 = ((h)object3).r) != null) {
                            jg.c.g((View)object3);
                        }
                    } else {
                        object3 = (h)this.getMViewBinding();
                        if (object3 != null && (object3 = ((h)object3).m) != null) {
                            jg.c.g((View)object3);
                        }
                        if ((object3 = (h)this.getMViewBinding()) != null && (object3 = ((h)object3).n) != null) {
                            jg.c.k((View)object3);
                        }
                        if ((object3 = (h)this.getMViewBinding()) != null && (object3 = ((h)object3).r) != null) {
                            jg.c.k((View)object3);
                        }
                    }
                    if ((object3 = this.getContext()) != null) {
                        int n11 = R$string.movie_detail_seasons;
                        object6 = n8;
                        object2 = new Object[n9];
                        object2[0] = object6;
                        object6 = ((Context)object3).getString(n11, (Object[])object2);
                    } else {
                        n8 = 0;
                        object6 = null;
                    }
                    object2 = (h)this.getMViewBinding();
                    if (object2 != null && (object2 = ((h)object2).m) != null) {
                        object3 = object6 == null ? object7 : object6;
                        ((CustomTextViewGroup)object2).setText((String)object3);
                    }
                    if ((object2 = (h)this.getMViewBinding()) != null && (object2 = ((h)object2).n) != null) {
                        if (object6 != null) {
                            object7 = object6;
                        }
                        ((TextView)object2).setText((CharSequence)object7);
                    }
                }
            }
        } else {
            object6 = (h)this.getMViewBinding();
            if (object6 != null && (object6 = ((h)object6).m) != null) {
                jg.c.g((View)object6);
            }
        }
        n8 = ((Subject)object).isMusicType() ? 1 : 0;
        object2 = ",";
        if (n8 != 0) {
            object6 = (h)this.getMViewBinding();
            if (object6 != null && (object6 = ((h)object6).f) != null) {
                jg.c.g((View)object6);
            }
            if ((object6 = (h)this.getMViewBinding()) != null && (object6 = ((h)object6).l) != null) {
                jg.c.g((View)object6);
            }
            if ((object6 = ((Subject)object).getCountryName()) != null && (object7 = (h)this.getMViewBinding()) != null && (object7 = ((h)object7).h) != null) {
                ((CustomTextViewGroup)object7).setText((String)object6);
            }
            if ((object3 = ((Subject)object).getGenre()) != null) {
                String[] stringArray = new String[]{object2};
                int n12 = 6;
                object5 = ((Object)StringsKt.n1((String)StringsKt.S0((CharSequence)object3, stringArray, false, 0, n12, null).get(0))).toString();
                object6 = (h)this.getMViewBinding();
                if (object6 != null && (object6 = ((h)object6).p) != null) {
                    ((CustomTextViewGroup)object6).setText((String)object5);
                }
            }
            if ((object = ((Subject)object).getReleaseDate()) != null && (object5 = (h)this.getMViewBinding()) != null && (object5 = ((h)object5).o) != null) {
                object = this.g0((String)object);
                ((CustomTextViewGroup)object5).setText((String)object);
            }
        } else {
            object6 = ((Subject)object).getRestrictLevel();
            if (object6 != null && (object7 = (h)this.getMViewBinding()) != null && (object7 = ((h)object7).k) != null) {
                ((CustomTextViewGroup)object7).setText((String)object6);
            }
            if ((object6 = ((Subject)object).getReleaseDate()) != null && (object7 = (h)this.getMViewBinding()) != null && (object7 = ((h)object7).o) != null) {
                object6 = this.g0((String)object6);
                ((CustomTextViewGroup)object7).setText((String)object6);
            }
            if ((object6 = ((Subject)object).getCountryName()) != null && (object7 = (h)this.getMViewBinding()) != null && (object7 = ((h)object7).h) != null) {
                ((CustomTextViewGroup)object7).setText((String)object6);
            }
            if ((object3 = ((Subject)object).getGenre()) != null) {
                String[] stringArray = new String[]{object2};
                int n13 = 6;
                object5 = ((Object)StringsKt.n1((String)StringsKt.S0((CharSequence)object3, stringArray, false, 0, n13, null).get(0))).toString();
                object6 = (h)this.getMViewBinding();
                if (object6 != null && (object6 = ((h)object6).p) != null) {
                    ((CustomTextViewGroup)object6).setText((String)object5);
                }
            }
            if ((object5 = (h)this.getMViewBinding()) != null && (object5 = ((h)object5).l) != null) {
                object = ((Subject)object).getImdbRate();
                ((TextView)object5).setText((CharSequence)object);
            }
        }
        if ((object = this.c) != null) {
            object = ((Subject)object).getSeenStatus();
        } else {
            bl = false;
            object = null;
        }
        this.u0((Integer)object);
        object = this.c;
        if (object != null) {
            object4 = ((Subject)object).getSeenStatus();
        }
        this.t0((Integer)object4);
        bl = this.i;
        if (bl) {
            object = (h)this.getMViewBinding();
            if (object != null && (object = ((h)object).b) != null) {
                jg.c.g((View)object);
            }
        } else {
            object = this.l;
            if (object == null) {
                object = this.getChildFragmentManager();
                Intrinsics.g(object, "getChildFragmentManager(...)");
                object = ((FragmentManager)object).p();
                Intrinsics.g(object, "beginTransaction()");
                object5 = new HeaderExtensionFragment();
                object6 = new Bundle();
                object7 = this.c;
                ((Bundle)object6).putSerializable("data_key_resource_detectors", (Serializable)object7);
                object7 = this.h;
                ((BaseBundle)object6).putString("module_name", (String)object7);
                int n14 = this.g;
                ((BaseBundle)object6).putInt("season", n14);
                object7 = this.d;
                ((BaseBundle)object6).putString("ops", (String)object7);
                object2 = "page_from";
                object7 = this.f;
                ((BaseBundle)object6).putString((String)object2, (String)object7);
                ((Fragment)object5).setArguments((Bundle)object6);
                n8 = R$id.extension_container;
                ((w)object).s(n8, (Fragment)object5);
                this.l = object5;
                ((w)object).j();
            }
        }
    }

    public void initData(View object, Bundle object2) {
        Object object3;
        int n8;
        Object object4 = "view";
        Intrinsics.h(object, (String)object4);
        super.initData((View)object, (Bundle)object2);
        object = this.getArguments();
        boolean bl = false;
        object2 = null;
        if (object != null) {
            object4 = "data_key_resource_detectors";
            object = ((Bundle)object).getSerializable((String)object4);
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = object instanceof Subject;
        if (n9 != 0) {
            object = (Subject)object;
        } else {
            n8 = 0;
            object = null;
        }
        this.c = object;
        object = this.getArguments();
        if (object != null) {
            object4 = "module_name";
            object = ((BaseBundle)object).getString((String)object4);
        } else {
            n8 = 0;
            object = null;
        }
        this.h = (String)object;
        object = this.getArguments();
        n9 = 1;
        if (object != null) {
            object3 = "season";
            n8 = ((BaseBundle)object).getInt((String)object3);
        } else {
            n8 = n9;
        }
        this.g = n8;
        object = this.getArguments();
        if (object != null) {
            object3 = "ops";
            object = ((BaseBundle)object).getString((String)object3);
        } else {
            n8 = 0;
            object = null;
        }
        this.d = (String)object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object3 = "page_from"))) == null) {
            object = "stream_detail";
        }
        this.f = object;
        object = this.getArguments();
        if (object != null) {
            object2 = ((BaseBundle)object).getString("id");
        }
        this.e = (String)object2;
        object = this.getArguments();
        bl = false;
        object2 = null;
        if (object != null) {
            object3 = "is_Intercept_detail";
            n8 = ((BaseBundle)object).getBoolean((String)object3) ? 1 : 0;
        } else {
            n8 = 0;
            object = null;
        }
        this.i = n8;
        object = this.getArguments();
        if (object != null) {
            object3 = "isOutsideVideo";
            n8 = ((BaseBundle)object).getBoolean((String)object3) ? 1 : 0;
        } else {
            n8 = 0;
            object = null;
        }
        this.j = n8;
        object = this.c;
        if (object != null) {
            object = ((Subject)object).getHasResource();
            object2 = Boolean.TRUE;
            bl = Intrinsics.c(object, object2);
        }
        this.k = bl;
        object = this.c;
        if (object != null) {
            Intrinsics.e(object);
            this.v0((Subject)object);
        }
        if ((n8 = (int)(this.i ? 1 : 0)) != 0 && (object = (h)this.getMViewBinding()) != null && (object = ((h)object).i) != null) {
            jg.c.g((View)object);
        }
        if ((n8 = (int)(this.k ? 1 : 0)) == 0 || (object = this.c) != null && (n8 = (int)(((Subject)object).isFamilyModeIntercept() ? 1 : 0)) == n9) {
            object = (h)this.getMViewBinding();
            if (object != null && (object = ((h)object).d) != null) {
                jg.c.k((View)object);
            }
            if ((object = (h)this.getMViewBinding()) != null && (object = ((h)object).e) != null) {
                jg.c.k((View)object);
            }
        }
        object = this.h0();
        object2 = ((MovieDetailViewModel)object).F();
        object4 = new d0(this);
        object3 = new SubjectDetailHeaderFragment$a((Function1)object4);
        ((LiveData)object2).j(this, (c0)object3);
        object = ((MovieDetailViewModel)object).K();
        object2 = new e0(this);
        object4 = new SubjectDetailHeaderFragment$a((Function1)object2);
        ((LiveData)object).j(this, (c0)object4);
        object = this.i0().z();
        object2 = new f0(this);
        object4 = new SubjectDetailHeaderFragment$a((Function1)object2);
        ((LiveData)object).j(this, (c0)object4);
        object = this.h0().K();
        object2 = new g0(this);
        object4 = new SubjectDetailHeaderFragment$a((Function1)object2);
        ((LiveData)object).j(this, (c0)object4);
        this.p0();
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (h)this.getMViewBinding();
        if (object != null) {
            object = ((h)object).q;
            object2 = new h0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public h j0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = jx.h.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void lazyLoadData() {
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}

