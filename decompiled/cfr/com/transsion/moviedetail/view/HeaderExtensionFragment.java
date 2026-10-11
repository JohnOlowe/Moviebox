/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import cn.w;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.edcation.CourseManager;
import com.transsion.moviedetail.R$drawable;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.enum.SeenStatus;
import com.transsion.moviedetail.view.HeaderExtensionFragment$a;
import com.transsion.moviedetail.view.HeaderExtensionFragment$addListeners$10;
import com.transsion.moviedetail.view.HeaderExtensionFragment$b;
import com.transsion.moviedetail.view.HeaderExtensionFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.moviedetail.view.HeaderExtensionFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.moviedetail.view.b;
import com.transsion.moviedetail.view.c;
import com.transsion.moviedetail.view.d;
import com.transsion.moviedetail.view.e;
import com.transsion.moviedetail.view.f;
import com.transsion.moviedetail.view.g;
import com.transsion.moviedetail.view.h;
import com.transsion.moviedetail.view.i;
import com.transsion.moviedetail.view.j;
import com.transsion.moviedetail.view.k;
import com.transsion.moviedetail.view.l;
import com.transsion.moviedetail.view.m;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.pushapi.NoticePermissionFrom;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.ShareDialogFragment$a;
import com.transsion.usercenterapi.ReportType;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.n0;
import lg.a$a;
import uh.b$a;

public final class HeaderExtensionFragment
extends PageStatusFragment {
    private Subject a;
    private String b;
    private int c = 1;
    private String d;
    private String e = "subjectdetail";
    private ShareDialogFragment f;
    private final Lazy g;

    public HeaderExtensionFragment() {
        Object object = Reflection.b(MovieDetailViewModel.class);
        HeaderExtensionFragment$special$$inlined$activityViewModels$default$1 headerExtensionFragment$special$$inlined$activityViewModels$default$1 = new HeaderExtensionFragment$special$$inlined$activityViewModels$default$1(this);
        HeaderExtensionFragment$special$$inlined$activityViewModels$default$2 headerExtensionFragment$special$$inlined$activityViewModels$default$2 = new HeaderExtensionFragment$special$$inlined$activityViewModels$default$2(this);
        this.g = object = FragmentViewModelLazyKt.a(this, (KClass)object, headerExtensionFragment$special$$inlined$activityViewModels$default$1, headerExtensionFragment$special$$inlined$activityViewModels$default$2);
    }

    private static final Unit A0(HeaderExtensionFragment object, BaseDto object2) {
        Object object3;
        boolean n8;
        if (object2 != null && (n8 = Intrinsics.c(object2 = ((BaseDto)object2).getCode(), object3 = "0"))) {
            object2 = ((HeaderExtensionFragment)object).a;
            long l8 = object2 != null && (object2 = ((Subject)object2).getWantToSeeCount()) != null ? (Long)object2 : 0L;
            boolean bl = super.L0();
            if (bl) {
                object2 = ((HeaderExtensionFragment)object).a;
                if (object2 != null) {
                    int n9 = SeenStatus.NOT_SEEN.ordinal();
                    Integer n10 = n9;
                    ((Subject)object2).setSeenStatus(n10);
                }
                int n11 = SeenStatus.NOT_SEEN.ordinal();
                object2 = n11;
                super.S0((Integer)object2);
                object2 = ((HeaderExtensionFragment)object).a;
                if (object2 != null) {
                    long l9 = -1;
                    object3 = l8 += l9;
                    ((Subject)object2).setWantToSeeCount((Long)object3);
                }
                if ((object = ((HeaderExtensionFragment)object).a) != null && (object = ((Subject)object).getSubjectId()) != null) {
                    object2 = ty.b.a.a();
                    object3 = null;
                    ((ty.b)object2).i(0, (String)object);
                }
            } else {
                object2 = com.transsion.mbwidget.d.a;
                int n12 = 0;
                Integer n13 = null;
                int n14 = 1;
                com.transsion.mbwidget.d.t((com.transsion.mbwidget.d)object2, null, n14, null);
                object2 = ((HeaderExtensionFragment)object).a;
                if (object2 != null) {
                    n12 = SeenStatus.WANT_TO_SEE.ordinal();
                    n13 = n12;
                    ((Subject)object2).setSeenStatus(n13);
                }
                int n15 = SeenStatus.WANT_TO_SEE.ordinal();
                object2 = n15;
                super.S0((Integer)object2);
                object2 = ((HeaderExtensionFragment)object).a;
                if (object2 != null) {
                    long l10 = 1L;
                    object3 = l8 += l10;
                    ((Subject)object2).setWantToSeeCount((Long)object3);
                }
                if ((object = ((HeaderExtensionFragment)object).a) != null && (object = ((Subject)object).getSubjectId()) != null) {
                    object2 = ty.b.a.a();
                    ((ty.b)object2).i(n14, (String)object);
                }
            }
        }
        return Unit.a;
    }

    private static final void B0(HeaderExtensionFragment headerExtensionFragment, View object) {
        object = new m(headerExtensionFragment);
        com.transsion.baseui.util.d.b(0L, (Function0)object, 1, null);
    }

    private static final Unit C0(HeaderExtensionFragment object) {
        Object object2 = CourseManager.a;
        Subject subject = ((HeaderExtensionFragment)object).a;
        CourseManager.v((CourseManager)object2, subject, null, 2, null);
        object2 = ((HeaderExtensionFragment)object).a;
        object = ((HeaderExtensionFragment)object).e;
        wk.a.b((Subject)object2, (String)object, "opt_detail_addcourse");
        return Unit.a;
    }

    private static final void D0(HeaderExtensionFragment headerExtensionFragment, View object) {
        object = new l(headerExtensionFragment);
        com.transsion.baseui.util.d.b(0L, (Function0)object, 1, null);
    }

    private static final Unit E0(HeaderExtensionFragment headerExtensionFragment) {
        headerExtensionFragment.T0();
        return Unit.a;
    }

    private static final void F0(HeaderExtensionFragment headerExtensionFragment, View object) {
        object = headerExtensionFragment.a;
        if (object != null && (object = ((Subject)object).getResourceDetector()) != null && (object = ((ResourceDetectors)object).getResolutionList()) != null) {
            object = (Collection)object;
            int n8 = object.isEmpty();
            int n9 = 1;
            if ((n8 ^= n9) == n9) {
                object = headerExtensionFragment.a;
                if (object != null && (object = ((Subject)object).getResourceDetector()) != null && (object = ((ResourceDetectors)object).getResolutionList()) != null) {
                    n8 = object.size();
                    object = n8;
                } else {
                    n8 = 0;
                    object = null;
                }
                Intrinsics.e(object);
                n8 = (Integer)object;
                if (n8 > n9 && (object = headerExtensionFragment.a) != null && (object = ((Subject)object).getResourceDetector()) != null) {
                    Integer n10 = n9;
                    ((ResourceDetectors)object).setType(n10);
                }
            }
        }
        headerExtensionFragment.I0();
    }

    private static final void G0(HeaderExtensionFragment object, View object2) {
        a a9 = com.transsion.baselib.helper.a.a;
        String string2 = ((HeaderExtensionFragment)object).e;
        object2 = ((HeaderExtensionFragment)object).a;
        Object object3 = object2 != null ? (object2 = ((Subject)object2).getSubjectId()) : null;
        String string3 = ((HeaderExtensionFragment)object).d;
        a9.h(string2, "view_download", "", (String)object3, null, string3);
        object2 = TheRouter.c("/download/panel_activity").F("extra_page_index", 0);
        object = ((Fragment)object).requireContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private static final Unit H0(HeaderExtensionFragment headerExtensionFragment, Integer n8) {
        int n9;
        Intrinsics.e(n8);
        headerExtensionFragment.c = n9 = n8.intValue();
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void I0() {
        String string2;
        int n8;
        Object object;
        int n9;
        Object object2;
        Object object3;
        Object object4;
        int n10;
        Object object5;
        HeaderExtensionFragment headerExtensionFragment;
        block11: {
            block7: {
                block10: {
                    block9: {
                        block8: {
                            headerExtensionFragment = this;
                            object5 = this.getContext();
                            if (object5 == null) {
                                return;
                            }
                            object5 = this.a;
                            n10 = 1;
                            object4 = "";
                            if (object5 == null || (object5 = ((Subject)object5).getResourceDetectors()) == null) break block7;
                            object3 = object5;
                            object3 = (Collection)object5;
                            boolean bl = object3.isEmpty();
                            if (bl) break block8;
                            object3 = ((ResourceDetectors)object5.get(0)).getResourceLink();
                            if (object3 == null) {
                                object3 = object4;
                            }
                            if ((object2 = ((ResourceDetectors)object5.get(0)).getResourceId()) != null) {
                                object4 = object2;
                            }
                            object5 = (ResourceDetectors)object5.get(0);
                            n9 = ((ResourceDetectors)object5).isMultiResolution();
                            if (n9 != n10) break block9;
                            n9 = n10;
                            break block10;
                        }
                        object3 = object4;
                    }
                    n9 = 0;
                    object5 = null;
                }
                object = object3;
                break block11;
            }
            object = object4;
            n9 = 0;
            object5 = null;
        }
        object3 = DownloadManagerApi.j;
        object2 = ((DownloadManagerApi$a)object3).a();
        Object object6 = headerExtensionFragment.a;
        String string3 = null;
        object6 = object6 != null ? ((Subject)object6).getSubjectId() : null;
        Object object7 = headerExtensionFragment.a;
        if (object7 == null || (n8 = ((Subject)object7).isSeries()) != n10) {
            n10 = 0;
            string2 = null;
        }
        ((DownloadManagerApi)object2).w0((String)object6, (String)object4, n10 != 0, n9 != 0);
        object5 = headerExtensionFragment.a;
        string2 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
        if (object5 != null) {
            object5 = ((Subject)object5).getSubjectType();
            object4 = SubjectType.SHORT_TV;
            int n11 = ((SubjectType)((Object)object4)).getValue();
            if (object5 != null && (n9 = ((Integer)object5).intValue()) == n11) {
                DownloadManagerApi downloadManagerApi = ((DownloadManagerApi$a)object3).a();
                object5 = this.getContext();
                Intrinsics.f(object5, string2);
                Object object8 = object5;
                object8 = (FragmentActivity)object5;
                String string4 = headerExtensionFragment.e;
                object5 = headerExtensionFragment.a;
                if (object5 != null) {
                    string3 = ((Subject)object5).getOps();
                }
                object5 = headerExtensionFragment.a;
                int n12 = 384;
                String string5 = "";
                String string6 = "download_subject";
                boolean bl = true;
                DownloadManagerApi.e0(downloadManagerApi, (FragmentActivity)object8, string4, string5, string3, string6, bl, (Subject)object5, null, null, n12, null);
                return;
            }
        }
        object3 = ((DownloadManagerApi$a)object3).a();
        object5 = this.getContext();
        Intrinsics.f(object5, string2);
        object2 = object5;
        object2 = (FragmentActivity)object5;
        object6 = headerExtensionFragment.a;
        string3 = headerExtensionFragment.e;
        String string7 = headerExtensionFragment.b;
        n9 = headerExtensionFragment.c;
        int n13 = 832;
        object7 = "";
        String string8 = "";
        Object var16_17 = null;
        Object var18_21 = null;
        Object var20_24 = null;
        Object var21_26 = null;
        DownloadManagerApi.N((DownloadManagerApi)object3, (FragmentActivity)object2, (Subject)object6, string3, (String)object7, string8, (String)object, null, string7, null, false, n9, false, n13, null);
    }

    private final MovieDetailViewModel J0() {
        return (MovieDetailViewModel)this.g.getValue();
    }

    private final boolean L0() {
        Serializable serializable = this.a;
        boolean bl = false;
        if (serializable != null) {
            int n8;
            serializable = ((Subject)serializable).getSeenStatus();
            SeenStatus seenStatus = SeenStatus.WANT_TO_SEE;
            int n9 = seenStatus.ordinal();
            if (serializable != null && (n8 = ((Integer)serializable).intValue()) == n9) {
                bl = true;
            }
        }
        return bl;
    }

    private final void M0(Staff object) {
        object = TheRouter.c("/movie/staff").J("staff", (Serializable)object);
        Context context = this.requireContext();
        Navigator.x((Navigator)object, context, null, 2, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void N0(String string2) {
        Exception exception2;
        block8: {
            HeaderExtensionFragment headerExtensionFragment = this;
            String string3 = "share";
            Object object = this.a;
            if (object == null) {
                return;
            }
            Object object2 = com.transsion.baselib.helper.a.a;
            String string4 = this.e;
            String string5 = null;
            Object object3 = object != null ? (object = ((Subject)object).getSubjectId()) : null;
            String string6 = headerExtensionFragment.d;
            int n8 = 16;
            String string7 = "share";
            String string8 = "";
            com.transsion.baselib.helper.a.j((a)object2, string4, string7, string8, (String)object3, null, string6, n8, null);
            object = headerExtensionFragment.f;
            if (object == null) {
                ShareDialogFragment$a shareDialogFragment$a = ShareDialogFragment.s;
                PostType postType = PostType.SUBJECT_TYPE;
                String string9 = ReportType.SUBJECT.getValue();
                object = headerExtensionFragment.a;
                Object object4 = object != null ? (object = ((Subject)object).getTitle()) : null;
                object = headerExtensionFragment.a;
                if (object != null) {
                    string5 = ((Subject)object).getImdbRate();
                }
                String string10 = String.valueOf(string5);
                object = headerExtensionFragment.e;
                int n9 = 3072;
                String string11 = "";
                headerExtensionFragment.f = object = ShareDialogFragment$a.b(shareDialogFragment$a, postType, string2, string11, string9, (String)object4, string10, false, false, false, (String)object, null, null, n9, null);
                if (object != null) {
                    object2 = new HeaderExtensionFragment$b();
                    ((ShareDialogFragment)object).G0((com.transsion.share.share.a)object2);
                }
            }
            try {
                boolean bl;
                boolean bl2;
                boolean bl3 = this.isAdded();
                if (!bl3) return;
                object = this.getChildFragmentManager();
                ((FragmentManager)object).g0();
                object2 = headerExtensionFragment.f;
                if (object2 != null && (bl2 = ((Fragment)object2).isAdded()) == (bl = true)) {
                    return;
                }
            }
            catch (Exception exception2) {
                break block8;
            }
            object2 = ((FragmentManager)object).k0(string3);
            if (object2 != null) {
                return;
            }
            object2 = headerExtensionFragment.f;
            if (object2 == null) return;
            ((DialogFragment)object2).show((FragmentManager)object, string3);
            return;
        }
        exception2.printStackTrace();
    }

    private final void O0(Integer n8) {
        Object object = (w)this.getMViewBinding();
        if (object != null && (object = ((w)object).c) != null) {
            int n9;
            SeenStatus seenStatus = SeenStatus.WANT_TO_SEE;
            int n10 = seenStatus.ordinal();
            if (n8 != null && n10 == (n9 = n8.intValue())) {
                n9 = 1;
            } else {
                n9 = 0;
                n8 = null;
            }
            ((View)object).setSelected(n9 != 0);
        }
    }

    private final void P0() {
        Object object = this.a;
        if (object != null && (object = ((Subject)object).getStaffList()) != null) {
            Object object2 = object;
            object2 = (Collection)object;
            boolean bl = object2.isEmpty();
            if (!bl) {
                object2 = ((Staff)(object = (Staff)object.get(0))).getAvatarUrl();
                bl = TextUtils.isEmpty((CharSequence)object2);
                if (bl) {
                    object = (w)this.getMViewBinding();
                    if (object != null && (object = ((w)object).g) != null) {
                        jg.c.g((View)object);
                    }
                } else {
                    Object object3;
                    object2 = (w)this.getMViewBinding();
                    if (object2 != null && (object2 = ((w)object2).g) != null) {
                        jg.c.k((View)object2);
                    }
                    if ((object2 = (w)this.getMViewBinding()) != null && (object2 = ((w)object2).b) != null) {
                        object3 = ej.f.a;
                        Object object4 = this.requireActivity();
                        String string2 = "requireActivity(...)";
                        Intrinsics.g(object4, string2);
                        object3 = ((f$a)object3).m((Context)object4);
                        object4 = ((Staff)object).getAvatarUrl();
                        if (object4 == null) {
                            object4 = "";
                        }
                        object3 = ((f$b)object3).g((String)object4);
                        ((f$b)object3).d((ImageView)object2);
                    }
                    if ((object2 = (w)this.getMViewBinding()) != null && (object2 = ((w)object2).b) != null) {
                        object3 = new c(this, (Staff)object);
                        ((View)object2).setOnClickListener((View.OnClickListener)object3);
                    }
                    if ((object2 = (w)this.getMViewBinding()) != null && (object2 = ((w)object2).d) != null) {
                        object3 = new d(this, (Staff)object);
                        ((View)object2).setOnClickListener((View.OnClickListener)object3);
                    }
                    if ((object2 = (w)this.getMViewBinding()) != null && (object2 = ((w)object2).d) != null) {
                        object = ((Staff)object).getName();
                        ((TextView)object2).setText((CharSequence)object);
                    }
                }
            } else {
                object = (w)this.getMViewBinding();
                if (object != null && (object = ((w)object).g) != null) {
                    jg.c.g((View)object);
                }
            }
        }
    }

    private static final void Q0(HeaderExtensionFragment headerExtensionFragment, Staff staff, View view) {
        headerExtensionFragment.M0(staff);
    }

    private static final void R0(HeaderExtensionFragment headerExtensionFragment, Staff staff, View view) {
        headerExtensionFragment.M0(staff);
    }

    private final void S0(Integer object) {
        int n8 = this.isAdded();
        if (n8 && !(n8 = this.isDetached()) && !(n8 = this.isRemoving())) {
            int n9;
            Object object2 = SeenStatus.WANT_TO_SEE;
            n8 = ((Enum)object2).ordinal();
            int n10 = 0;
            String string2 = null;
            if (object != null && (n9 = ((Integer)object).intValue()) == n8) {
                object = (w)this.getMViewBinding();
                if (object != null && (object = ((w)object).h) != null) {
                    n8 = 1;
                    ((View)object).setSelected(n8 != 0);
                }
                if ((object = (w)this.getMViewBinding()) != null && (object = ((w)object).h) != null) {
                    object2 = this.getContext();
                    if (object2 != null) {
                        n10 = R$string.movie_detail_added;
                        string2 = ((Context)object2).getString(n10);
                    }
                    ((TextView)object).setText(string2);
                }
            } else {
                object = (w)this.getMViewBinding();
                if (object != null && (object = ((w)object).h) != null) {
                    n8 = 0;
                    object2 = null;
                    ((View)object).setSelected(false);
                }
                if ((object = (w)this.getMViewBinding()) != null && (object = ((w)object).h) != null) {
                    object2 = this.getContext();
                    if (object2 != null) {
                        n10 = R$string.movie_detail_add_to_list;
                        string2 = ((Context)object2).getString(n10);
                    }
                    ((TextView)object).setText(string2);
                }
            }
        }
    }

    private final void T0() {
        String string2;
        Object object = this.a;
        if (object != null && (string2 = ((Subject)object).getSubjectId()) != null) {
            boolean bl = this.L0();
            if (bl) {
                this.J0().d0(string2, 0);
                object = uh.b.a;
                int n8 = R$string.movie_detail_favorite_cancel_toast;
                ((b$a)object).d(n8);
                a a9 = com.transsion.baselib.helper.a.a;
                String string3 = this.e;
                String string4 = this.d;
                int n9 = 16;
                String string5 = "want_to_see_cancel ";
                String string6 = "";
                com.transsion.baselib.helper.a.j(a9, string3, string5, string6, string2, null, string4, n9, null);
            } else {
                this.J0().d0(string2, 1);
                object = uh.b.a;
                int n10 = R$string.movie_detail_favorite_open_toast;
                ((b$a)object).d(n10);
                Object object2 = com.transsion.baselib.helper.a.a;
                String string7 = this.e;
                String string8 = this.d;
                int n11 = 16;
                String string9 = "want_to_see";
                String string10 = "";
                com.transsion.baselib.helper.a.j(object2, string7, string9, string10, string2, null, string8, n11, null);
                object = tp.e.a;
                object2 = NoticePermissionFrom.WANT_TO_SEE;
                ((tp.e)object).e(this, (NoticePermissionFrom)((Object)object2));
            }
        }
    }

    public static /* synthetic */ Unit j0(HeaderExtensionFragment headerExtensionFragment, BaseDto baseDto) {
        return HeaderExtensionFragment.A0(headerExtensionFragment, baseDto);
    }

    public static /* synthetic */ Unit k0(HeaderExtensionFragment headerExtensionFragment) {
        return HeaderExtensionFragment.C0(headerExtensionFragment);
    }

    public static /* synthetic */ void l0(HeaderExtensionFragment headerExtensionFragment, View view) {
        HeaderExtensionFragment.D0(headerExtensionFragment, view);
    }

    public static /* synthetic */ void m0(HeaderExtensionFragment headerExtensionFragment, View view) {
        HeaderExtensionFragment.B0(headerExtensionFragment, view);
    }

    public static /* synthetic */ Unit n0(HeaderExtensionFragment headerExtensionFragment, Pair pair) {
        return HeaderExtensionFragment.z0(headerExtensionFragment, pair);
    }

    public static /* synthetic */ Unit o0(HeaderExtensionFragment headerExtensionFragment) {
        return HeaderExtensionFragment.E0(headerExtensionFragment);
    }

    public static /* synthetic */ void p0(HeaderExtensionFragment headerExtensionFragment, Staff staff, View view) {
        HeaderExtensionFragment.Q0(headerExtensionFragment, staff, view);
    }

    public static /* synthetic */ void q0(HeaderExtensionFragment headerExtensionFragment, Staff staff, View view) {
        HeaderExtensionFragment.R0(headerExtensionFragment, staff, view);
    }

    public static /* synthetic */ void r0(HeaderExtensionFragment headerExtensionFragment, View view) {
        HeaderExtensionFragment.y0(headerExtensionFragment, view);
    }

    public static /* synthetic */ void s0(HeaderExtensionFragment headerExtensionFragment, View view) {
        HeaderExtensionFragment.G0(headerExtensionFragment, view);
    }

    public static /* synthetic */ void t0(HeaderExtensionFragment headerExtensionFragment, View view) {
        HeaderExtensionFragment.F0(headerExtensionFragment, view);
    }

    public static /* synthetic */ Unit u0(HeaderExtensionFragment headerExtensionFragment, Integer n8) {
        return HeaderExtensionFragment.H0(headerExtensionFragment, n8);
    }

    public static final /* synthetic */ Subject v0(HeaderExtensionFragment headerExtensionFragment) {
        return headerExtensionFragment.a;
    }

    public static final /* synthetic */ void w0(HeaderExtensionFragment headerExtensionFragment, Integer n8) {
        headerExtensionFragment.O0(n8);
    }

    private final void x0() {
        int n8;
        Boolean bl;
        int n9;
        Object object;
        Object object2;
        int n10;
        Object object3 = (w)this.getMViewBinding();
        if (object3 != null && (object3 = ((w)object3).i) != null) {
            b b9 = new b(this);
            ((View)object3).setOnClickListener(b9);
        }
        object3 = this.a;
        int n11 = 1;
        if (object3 != null && (n10 = ((Subject)object3).isEduType()) == n11) {
            object3 = (w)this.getMViewBinding();
            if (object3 != null && (object3 = ((w)object3).c) != null) {
                object2 = new e(this);
                ((View)object3).setOnClickListener((View.OnClickListener)object2);
            }
            object3 = this.a;
            object2 = this.e;
            object = "opt_detail_addcourse";
            wk.a.a((Subject)object3, (String)object2, (String)object);
            object3 = (w)this.getMViewBinding();
            if (object3 != null && (object3 = ((w)object3).c) != null) {
                jg.c.k((View)object3);
            }
            if ((object3 = (w)this.getMViewBinding()) != null && (object3 = ((w)object3).h) != null) {
                jg.c.g((View)object3);
            }
            if ((object3 = this.a) != null) {
                object3 = ((Subject)object3).getSeenStatus();
            } else {
                n10 = 0;
                object3 = null;
            }
            this.O0((Integer)object3);
        } else {
            object3 = this.a;
            if (object3 != null && (n10 = ((Subject)object3).isMusicType()) == n11) {
                object3 = (w)this.getMViewBinding();
                if (object3 != null && (object3 = ((w)object3).c) != null) {
                    jg.c.g((View)object3);
                }
                if ((object3 = (w)this.getMViewBinding()) != null && (object3 = ((w)object3).h) != null) {
                    jg.c.g((View)object3);
                }
                this.P0();
            } else {
                object3 = (w)this.getMViewBinding();
                if (object3 != null && (object3 = ((w)object3).h) != null) {
                    object2 = new f(this);
                    ((View)object3).setOnClickListener((View.OnClickListener)object2);
                }
                if ((object3 = this.a) != null) {
                    object3 = ((Subject)object3).getSeenStatus();
                } else {
                    n10 = 0;
                    object3 = null;
                }
                this.S0((Integer)object3);
            }
        }
        object3 = (w)this.getMViewBinding();
        if (object3 != null && (object3 = ((w)object3).e) != null) {
            object2 = this.a;
            n9 = 0;
            object = null;
            if (object2 != null) {
                object2 = ((Subject)object2).getHasResource();
                bl = Boolean.TRUE;
                n8 = Intrinsics.c(object2, bl) ? 1 : 0;
            } else {
                n8 = 0;
                object2 = null;
            }
            if (n8 == 0) {
                n9 = 8;
            }
            ((View)object3).setVisibility(n9);
        }
        if ((object3 = (w)this.getMViewBinding()) != null && (object3 = ((w)object3).e) != null) {
            object2 = this.a;
            if (object2 != null && (object2 = ((Subject)object2).getVipInfo()) != null && (object2 = ((VipInfo)object2).getRequireMemberType()) != null && (n8 = ((Integer)object2).intValue()) == n11) {
                n8 = com.transsion.baseui.R$drawable.p_v2_bg_info_icon;
                ((AppCompatTextView)object3).setBackgroundResource(n8);
                object2 = ((View)object3).getContext();
                n9 = R$mipmap.p_v2_premium_2;
                object2 = androidx.core.content.b.getDrawable((Context)object2, n9);
                ((AppCompatTextView)object3).setCompoundDrawablesWithIntrinsicBounds((Drawable)object2, null, null, null);
                object2 = "#FFDFB0";
                n8 = Color.parseColor((String)object2);
                ((TextView)object3).setTextColor(n8);
            } else {
                n8 = R$drawable.bg_info_icon;
                ((AppCompatTextView)object3).setBackgroundResource(n8);
                object2 = ((View)object3).getContext();
                n9 = R$mipmap.movie_detail_ic_info_download;
                object2 = androidx.core.content.b.getDrawable((Context)object2, n9);
                ((AppCompatTextView)object3).setCompoundDrawablesWithIntrinsicBounds((Drawable)object2, null, null, null);
                object2 = ((View)object3).getContext();
                n9 = R$color.white_80;
                n8 = androidx.core.content.b.getColor((Context)object2, n9);
                ((TextView)object3).setTextColor(n8);
            }
        }
        if ((object3 = (w)this.getMViewBinding()) != null && (object3 = ((w)object3).e) != null) {
            object2 = new g(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object3 = (w)this.getMViewBinding()) != null && (object3 = ((w)object3).f) != null) {
            object2 = new h(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        object3 = this.J0().K();
        object2 = new i(this);
        object = new HeaderExtensionFragment$a((Function1)object2);
        ((LiveData)object3).j(this, (c0)object);
        object3 = this.J0().F();
        object2 = new j(this);
        object = new HeaderExtensionFragment$a((Function1)object2);
        ((LiveData)object3).j(this, (c0)object);
        object3 = this.J0().Q();
        object2 = new k(this);
        object = new HeaderExtensionFragment$a((Function1)object2);
        ((LiveData)object3).j(this, (c0)object);
        object3 = this.a;
        if (object3 != null && (n10 = (int)(((Subject)object3).isEduType() ? 1 : 0)) == n11) {
            object2 = v.a(this);
            HeaderExtensionFragment$addListeners$10 headerExtensionFragment$addListeners$10 = new HeaderExtensionFragment$addListeners$10(this, null);
            int n12 = 3;
            n9 = 0;
            object = null;
            bl = null;
            kotlinx.coroutines.i.d((n0)object2, null, null, headerExtensionFragment$addListeners$10, n12, null);
        }
    }

    private static final void y0(HeaderExtensionFragment headerExtensionFragment, View object) {
        object = lg.a.a;
        int n8 = 2;
        String string2 = "HeaderExtensionFragment click -- share";
        a$a.g((a$a)object, string2, false, n8, null);
        object = headerExtensionFragment.a;
        if (object != null && (object = ((Subject)object).getSubjectId()) != null) {
            headerExtensionFragment.N0((String)object);
        }
    }

    private static final Unit z0(HeaderExtensionFragment object, Pair object2) {
        Object object3 = (Subject)((Pair)object2).getSecond();
        Object object4 = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        String string2 = "get movie detail data==";
        charSequence.append(string2);
        charSequence.append(object2);
        object2 = charSequence.toString();
        charSequence = "zxb_fragment";
        boolean bl = true;
        ((a$a)object4).c((String)charSequence, (String)object2, bl);
        if (object3 != null) {
            ((HeaderExtensionFragment)object).a = object3;
            object2 = ((PageStatusFragment)object).getLogViewConfig();
            if (object2 != null) {
                ((hj.b)object2).k(bl);
            }
            if ((object2 = ((PageStatusFragment)object).getLogViewConfig()) != null) {
                object4 = ((HeaderExtensionFragment)object).d;
                ((hj.b)object2).n((String)object4);
            }
            if ((object2 = ((PageStatusFragment)object).getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
                object4 = ((Subject)object3).getSubjectId();
                if (object4 == null) {
                    object4 = "";
                }
                charSequence = "subject_id";
                object2.put(charSequence, object4);
            }
            if ((object = ((PageStatusFragment)object).getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
                object2 = String.valueOf(((Subject)object3).getHasResource());
                object3 = "has_resource";
                object.put(object3, object2);
            }
        }
        return Unit.a;
    }

    public w K0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = w.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        this.x0();
    }

    public void initViewData() {
        Serializable serializable = this.a;
        Integer n8 = null;
        serializable = serializable != null ? ((Subject)serializable).getSeenStatus() : null;
        this.S0((Integer)serializable);
        serializable = this.a;
        if (serializable != null) {
            n8 = ((Subject)serializable).getSeenStatus();
        }
        this.O0(n8);
    }

    public void initViewModel() {
    }

    public void receiveArguments() {
        String string2;
        int n8;
        String string3;
        Object object = this.getArguments();
        String string4 = null;
        if (object != null) {
            string3 = "data_key_resource_detectors";
            object = ((Bundle)object).getSerializable(string3);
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
        this.a = object;
        object = this.getArguments();
        if (object != null) {
            string3 = "module_name";
            object = ((BaseBundle)object).getString(string3);
        } else {
            n8 = 0;
            object = null;
        }
        this.b = (String)object;
        object = this.getArguments();
        n9 = 1;
        if (object != null) {
            string2 = "season";
            n8 = ((BaseBundle)object).getInt(string2);
        } else {
            n8 = n9;
        }
        this.c = n8;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "page_from")) == null) {
            object = "subjectdetail";
        }
        this.e = object;
        object = this.getArguments();
        if (object != null) {
            string4 = ((BaseBundle)object).getString("ops");
        }
        this.d = string4;
        n8 = this.c;
        if (n8 <= 0) {
            this.c = n9;
        }
    }

    public void retryLoadData() {
    }
}

