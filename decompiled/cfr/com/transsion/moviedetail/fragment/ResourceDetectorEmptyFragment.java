/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.b0;
import cn.k;
import com.blankj.utilcode.util.a0;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.c;
import com.transsion.baseui.widget.ResourcesRequestView;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.fragment.ResourceDetectorDialogFragment;
import com.transsion.moviedetail.fragment.ResourceDetectorDialogFragment$a;
import com.transsion.moviedetail.fragment.ResourceDetectorEmptyFragment$a;
import com.transsion.moviedetail.fragment.ResourceDetectorEmptyFragment$b;
import com.transsion.moviedetail.fragment.ResourceDetectorEmptyFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.moviedetail.fragment.ResourceDetectorEmptyFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.moviedetail.fragment.i0;
import com.transsion.moviedetail.fragment.j0;
import com.transsion.moviedetail.fragment.k0;
import com.transsion.moviedetail.fragment.l0;
import com.transsion.moviedetail.fragment.m0;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.publish.model.PostEntity;
import com.transsion.pushapi.NoticePermissionFrom;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a;
import lg.a$a;
import nh.m;
import tp.e;

public final class ResourceDetectorEmptyFragment
extends PageStatusFragment {
    public static final ResourceDetectorEmptyFragment$a d;
    private Subject a;
    private final Lazy b;
    private Integer c;

    static {
        ResourceDetectorEmptyFragment$a resourceDetectorEmptyFragment$a;
        d = resourceDetectorEmptyFragment$a = new ResourceDetectorEmptyFragment$a(null);
    }

    public ResourceDetectorEmptyFragment() {
        Object object = Reflection.b(MovieDetailViewModel.class);
        ResourceDetectorEmptyFragment$special$$inlined$activityViewModels$default$1 resourceDetectorEmptyFragment$special$$inlined$activityViewModels$default$1 = new ResourceDetectorEmptyFragment$special$$inlined$activityViewModels$default$1(this);
        ResourceDetectorEmptyFragment$special$$inlined$activityViewModels$default$2 resourceDetectorEmptyFragment$special$$inlined$activityViewModels$default$2 = new ResourceDetectorEmptyFragment$special$$inlined$activityViewModels$default$2(this);
        this.b = object = FragmentViewModelLazyKt.a(this, (KClass)object, resourceDetectorEmptyFragment$special$$inlined$activityViewModels$default$1, resourceDetectorEmptyFragment$special$$inlined$activityViewModels$default$2);
    }

    public static /* synthetic */ void j0(ResourceDetectorEmptyFragment resourceDetectorEmptyFragment, View view) {
        ResourceDetectorEmptyFragment.t0(resourceDetectorEmptyFragment, view);
    }

    public static /* synthetic */ void k0(ResourceDetectorEmptyFragment resourceDetectorEmptyFragment, View view) {
        ResourceDetectorEmptyFragment.r0(resourceDetectorEmptyFragment, view);
    }

    public static /* synthetic */ void l0(ResourceDetectorEmptyFragment resourceDetectorEmptyFragment, View view) {
        ResourceDetectorEmptyFragment.q0(resourceDetectorEmptyFragment, view);
    }

    public static /* synthetic */ void m0(ResourceDetectorEmptyFragment resourceDetectorEmptyFragment, View view) {
        ResourceDetectorEmptyFragment.s0(resourceDetectorEmptyFragment, view);
    }

    public static /* synthetic */ Unit n0(ResourceDetectorEmptyFragment resourceDetectorEmptyFragment, PostEntity postEntity) {
        return ResourceDetectorEmptyFragment.u0(resourceDetectorEmptyFragment, postEntity);
    }

    private final MovieDetailViewModel o0() {
        return (MovieDetailViewModel)this.b.getValue();
    }

    private static final void q0(ResourceDetectorEmptyFragment object, View object2) {
        object2 = ((ResourceDetectorEmptyFragment)object).a;
        if (object2 != null && (object2 = ((Subject)object2).getResourceDetectors()) != null) {
            Object object3 = object2;
            object3 = (Collection)object2;
            boolean bl = object3.isEmpty();
            if (!bl) {
                bl = false;
                object2 = (ResourceDetectors)object2.get(0);
                object3 = ResourceDetectorDialogFragment.e;
                Object object4 = ((ResourceDetectorEmptyFragment)object).a;
                if (object4 == null || (object4 = ((Subject)object4).getTitle()) == null) {
                    object4 = "";
                }
                object2 = ((ResourceDetectorDialogFragment$a)object3).a((String)object4, (ResourceDetectors)object2);
                object = ((Fragment)object).getChildFragmentManager();
                Intrinsics.g(object, "getChildFragmentManager(...)");
                object3 = "ResourceDetectorEmptyFragment --> ";
                ((BaseDialog)object2).show((FragmentManager)object, (String)object3);
            }
        }
    }

    private static final void r0(ResourceDetectorEmptyFragment object, View object2) {
        object2 = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_DETAIL");
        Object object3 = ((ResourceDetectorEmptyFragment)object).a;
        object3 = object3 != null ? ((Subject)object3).getSubjectId() : null;
        object2 = ((Navigator)object2).K("subject_id", (String)object3);
        object = ((Fragment)object).requireContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private static final void s0(ResourceDetectorEmptyFragment resourceDetectorEmptyFragment, View object) {
        object = e.a;
        NoticePermissionFrom noticePermissionFrom = NoticePermissionFrom.DETAIL_NO_RES;
        ((e)object).e(resourceDetectorEmptyFragment, noticePermissionFrom);
        resourceDetectorEmptyFragment.v0();
    }

    private static final void t0(ResourceDetectorEmptyFragment object, View object2) {
        object2 = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_DETAIL");
        Object object3 = ((ResourceDetectorEmptyFragment)object).a;
        object3 = object3 != null ? ((Subject)object3).getSubjectId() : null;
        object2 = ((Navigator)object2).K("subject_id", (String)object3);
        object = ((Fragment)object).requireContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private static final Unit u0(ResourceDetectorEmptyFragment object, PostEntity object2) {
        boolean bl;
        boolean bl2;
        Integer n8 = null;
        int n9 = 2;
        if (object2 != null && (bl2 = ((PostEntity)object2).getSuccess()) == (bl = true)) {
            a$a a$a = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            String string2 = "Post request succeed ";
            charSequence.append(string2);
            charSequence.append(object2);
            charSequence = charSequence.toString();
            a$a.g(a$a, (String)charSequence, false, n9, null);
            n8 = ((ResourceDetectorEmptyFragment)object).c;
            if (n8 == null) {
                if (object2 == null || (object2 = ((PostEntity)object2).getCount()) == null) {
                    object2 = 0;
                }
                ((ResourceDetectorEmptyFragment)object).c = object2;
                object2 = (k)((PageStatusFragment)object).getMViewBinding();
                if (object2 != null && (object2 = ((k)object2).e) != null) {
                    int n10;
                    object = ((ResourceDetectorEmptyFragment)object).c;
                    if (object != null) {
                        n10 = (Integer)object;
                    } else {
                        n10 = 0;
                        object = null;
                    }
                    ((ResourcesRequestView)object2).setCount(n10, false);
                }
            }
        } else {
            object = lg.a.a;
            object2 = "Submission fail";
            a$a.g((a$a)object, (String)object2, false, n9, null);
        }
        return Unit.a;
    }

    private final void v0() {
        Object object = m.a;
        boolean n8 = ((m)object).e();
        int n9 = 0;
        String string2 = null;
        if (n8) {
            object = com.transsion.baseui.util.c.a;
            int n10 = R$id.id_request_request;
            long l8 = 500L;
            boolean bl = ((c)object).a(n10, l8);
            if (bl) {
                return;
            }
            object = this.o0();
            Object object2 = this.a;
            boolean bl2 = false;
            if (object2 != null) {
                object2 = ((Subject)object2).getSubjectId();
            } else {
                n10 = 0;
                object2 = null;
                float f9 = 0.0f;
            }
            int n11 = 2;
            MovieDetailViewModel.W((MovieDetailViewModel)object, (String)object2, false, n11, null);
            object = this.c;
            if (object != null) {
                Intrinsics.e(object);
                int n12 = (Integer)object + 1;
                this.c = object = Integer.valueOf(n12);
                object = (k)this.getMViewBinding();
                if (object != null && (object = ((k)object).e) != null) {
                    object2 = this.c;
                    Intrinsics.e(object2);
                    n10 = (Integer)object2;
                    ResourcesRequestView.setCount$default((ResourcesRequestView)object, n10, false, n11, null);
                }
            }
        } else {
            object = h.a;
            float f10 = 20.0f;
            int n13 = -a0.a(f10);
            int n14 = 16;
            ((h)object).f(n14, 0, n13);
            n9 = com.transsion.baseui.R$string.base_network_fail;
            string2 = this.getString(n9);
            ((h)object).l(string2);
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        View.OnClickListener onClickListener;
        Object object = (k)this.getMViewBinding();
        if (object != null && (object = ((k)object).c) != null) {
            onClickListener = new j0(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (k)this.getMViewBinding()) != null && (object = ((k)object).b) != null) {
            onClickListener = new k0(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (k)this.getMViewBinding()) != null && (object = ((k)object).e) != null && (object = ((ResourcesRequestView)object).getIvCenterView()) != null) {
            onClickListener = new l0(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (k)this.getMViewBinding()) != null && (object = ((k)object).b) != null) {
            onClickListener = new m0(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    public void initViewData() {
        int n8;
        int n9 = 1;
        Object object = null;
        Object object2 = this.a;
        String string2 = "getString(...)";
        if (object2 != null && (object2 = ((Subject)object2).getResourceDetectors()) != null) {
            Object object3 = object2;
            object3 = (Collection)object2;
            int n10 = object3.isEmpty();
            if (n10 == 0) {
                n10 = R$string.movie_detail_source;
                object2 = ((ResourceDetectors)object2.get(0)).getSource();
                Object[] objectArray = new Object[n9];
                objectArray[0] = object2;
                object = this.getString(n10, objectArray);
                Intrinsics.g(object, string2);
                object2 = (k)this.getMViewBinding();
                if (object2 != null && (object2 = ((k)object2).c) != null) {
                    ((TextView)object2).setText((CharSequence)object);
                }
            }
        }
        if ((object = (k)this.getMViewBinding()) != null && (object = ((k)object).e) != null) {
            n8 = R$string.movie_detail_coming_soon;
            object2 = this.getString(n8);
            Intrinsics.g(object2, string2);
            ((ResourcesRequestView)object).set((String)object2);
        }
        object = this.o0();
        object2 = this.a;
        if (object2 != null) {
            object2 = ((Subject)object2).getSubjectId();
        } else {
            n8 = 0;
            object2 = null;
        }
        ((MovieDetailViewModel)object).V((String)object2, n9 != 0);
    }

    public void initViewModel() {
        b0 b02 = this.o0().H();
        i0 i02 = new i0(this);
        ResourceDetectorEmptyFragment$b resourceDetectorEmptyFragment$b = new ResourceDetectorEmptyFragment$b(i02);
        b02.j(this, resourceDetectorEmptyFragment$b);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public k p0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = k.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void receiveArguments() {
        Object object = this.getArguments();
        Object object2 = null;
        if (object != null) {
            String string2 = "data_key_resource_detectors";
            object = ((Bundle)object).getSerializable(string2);
        } else {
            object = null;
        }
        boolean bl = object instanceof Subject;
        if (bl) {
            object2 = object;
            object2 = (Subject)object;
        }
        this.a = object2;
    }

    public void retryLoadData() {
    }
}

