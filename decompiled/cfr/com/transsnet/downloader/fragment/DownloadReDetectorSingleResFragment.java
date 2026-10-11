/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.u;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.commercializationapi.ITaskCenterApi;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberSceneType;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorSingleResBaseFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorSingleResFragment$a;
import com.transsnet.downloader.fragment.DownloadReDetectorSingleResFragment$b;
import com.transsnet.downloader.fragment.DownloadReDetectorSingleResFragment$c;
import com.transsnet.downloader.fragment.t4;
import com.transsnet.downloader.fragment.u4;
import com.transsnet.downloader.fragment.v4;
import com.transsnet.downloader.fragment.w4;
import com.transsnet.downloader.fragment.x4;
import com.transsnet.downloader.fragment.y4;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import com.transsnet.downloader.viewmodel.a0;
import com.transsnet.downloader.widget.DownloadPathEntranceView;
import com.transsnet.downloader.widget.DownloadView;
import java.util.List;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import my.b;
import nh.m;
import py.g0;
import py.s0;
import uh.b$a;

public final class DownloadReDetectorSingleResFragment
extends DownloadReDetectorSingleResBaseFragment {
    public static final DownloadReDetectorSingleResFragment$a p;

    static {
        DownloadReDetectorSingleResFragment$a downloadReDetectorSingleResFragment$a;
        p = downloadReDetectorSingleResFragment$a = new DownloadReDetectorSingleResFragment$a(null);
    }

    public static /* synthetic */ void T0(DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment, View view) {
        DownloadReDetectorSingleResFragment.b1(downloadReDetectorSingleResFragment, view);
    }

    public static /* synthetic */ Unit U0(DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment, View view) {
        return DownloadReDetectorSingleResFragment.e1(downloadReDetectorSingleResFragment, view);
    }

    public static /* synthetic */ Unit V0(DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment, View view) {
        return DownloadReDetectorSingleResFragment.d1(downloadReDetectorSingleResFragment, view);
    }

    public static /* synthetic */ Unit W0(DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment, List list2) {
        return DownloadReDetectorSingleResFragment.g1(downloadReDetectorSingleResFragment, list2);
    }

    public static /* synthetic */ Unit X0(DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment, b b9) {
        return DownloadReDetectorSingleResFragment.f1(downloadReDetectorSingleResFragment, b9);
    }

    public static /* synthetic */ void Y0(DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment, View view) {
        DownloadReDetectorSingleResFragment.c1(downloadReDetectorSingleResFragment, view);
    }

    private final void Z0() {
        boolean bl = this.G0();
        if (bl) {
            Object object = (g0)this.getMViewBinding();
            if (object != null && (object = ((g0)object).i) != null) {
                ((DownloadPathEntranceView)object).onPermissionDenied();
            }
        } else {
            Object object = (g0)this.getMViewBinding();
            if (object != null && (object = ((g0)object).i) != null) {
                ((DownloadPathEntranceView)object).onPermissionRefresh();
            }
        }
    }

    private static final void b1(DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment, View view) {
        downloadReDetectorSingleResFragment.m0();
    }

    private static final void c1(DownloadReDetectorSingleResFragment object, View object2) {
        boolean bl;
        boolean bl2;
        object2 = m.a;
        boolean n8 = ((m)object2).e();
        if (!n8) {
            object = uh.b.a;
            int n9 = R$string.no_network_toast;
            ((b$a)object).d(n9);
            return;
        }
        object2 = DownloadManagerApi.j;
        Object object3 = ((DownloadManagerApi$a)object2).a();
        Object object4 = ((DownloadReDetectorSingleResBaseFragment)object).K0();
        String string2 = null;
        object4 = object4 != null ? ((DownloadBean)object4).getResourceId() : null;
        Object object5 = ((DownloadReDetectorSingleResBaseFragment)object).K0();
        String string3 = null;
        if (object5 == null || (bl2 = ((DownloadBean)object5).isMultiresolution()) != (bl = true)) {
            bl = false;
        }
        boolean bl3 = ((DownloadManagerApi)object3).w0(null, (String)object4, false, bl);
        if (bl3) {
            object3 = ((DownloadReDetectorSingleResBaseFragment)object).K0();
            if (object3 != null && (string2 = ((DownloadBean)object3).getSubjectId()) != null) {
                object4 = ((DownloadManagerApi$a)object2).a();
                object5 = ((Fragment)object).getContext();
                Intrinsics.e(object5);
                int n10 = 8;
                string3 = "Download_Dialog";
                bl = false;
                DownloadManagerApi.z0((DownloadManagerApi)object4, string2, (Context)object5, string3, null, n10, null);
            }
            return;
        }
        object3 = new Object[0];
        object2 = (ITaskCenterApi)TheRouter.d(ITaskCenterApi.class, (Object[])object3);
        if (object2 != null) {
            object3 = ((DownloadReDetectorSingleResBaseFragment)object).K0();
            if (object3 != null) {
                int n11 = ((DownloadBean)object3).getResolution();
                object3 = n11;
            } else {
                boolean bl4 = false;
                object3 = null;
            }
            object4 = ((DownloadReDetectorSingleResBaseFragment)object).K0();
            if (object4 != null) {
                string2 = ((DownloadBean)object4).getGenre();
            }
            object4 = new DownloadReDetectorSingleResFragment$b((DownloadReDetectorSingleResFragment)object);
            object = MemberSceneType.SCENE_HDDL;
            object2.f((Integer)object3, string2, (ok.b)object4, (MemberSceneType)((Object)object));
        }
    }

    private static final Unit d1(DownloadReDetectorSingleResFragment object, View object2) {
        String string2 = "it";
        Intrinsics.h(object2, string2);
        object = ((DownloadReDetectorBaseFragment)object).s0();
        if (object != null && (object = ((DownloadResourcesDetectorViewModel)object).p()) != null) {
            int n8 = 4;
            object2 = n8;
            ((b0)object).q(object2);
        }
        return Unit.a;
    }

    private static final Unit e1(DownloadReDetectorSingleResFragment object, View stringArray) {
        String string2 = "it";
        Intrinsics.h(stringArray, string2);
        stringArray = DownloadUtil.a;
        boolean bl = stringArray.D();
        if (bl) {
            boolean bl2 = ((DownloadReDetectorBaseFragment)object).G0();
            if (bl2) {
                ((DownloadReDetectorBaseFragment)object).F0();
            }
            return Unit.a;
        }
        bl = ((DownloadReDetectorBaseFragment)object).t0();
        if (bl) {
            ((DownloadReDetectorBaseFragment)object).C0(false);
            com.transsion.baselib.report.launch.b.a.b().putBoolean("download_root_path_permission_first", false);
            object = ((DownloadReDetectorBaseFragment)object).r0();
            stringArray = stringArray.v();
            ((androidx.activity.result.b)object).a(stringArray);
            return Unit.a;
        }
        bl = stringArray.F((Fragment)object);
        if (bl) {
            boolean bl3 = true;
            ((DownloadReDetectorBaseFragment)object).D0(bl3);
            object = a0.a;
            ((a0)object).x();
        } else {
            object = ((DownloadReDetectorBaseFragment)object).r0();
            stringArray = stringArray.v();
            ((androidx.activity.result.b)object).a(stringArray);
        }
        return Unit.a;
    }

    private static final Unit f1(DownloadReDetectorSingleResFragment object, b b9) {
        if (b9 == null) {
            return Unit.a;
        }
        ((DownloadReDetectorBaseFragment)object).B0(b9);
        Object object2 = a.a;
        String string2 = ((DownloadReDetectorBaseFragment)object).getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        String string3 = b9.d();
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = "path select path = ";
        stringBuilder.append(string4);
        stringBuilder.append(string3);
        stringBuilder.append(" ");
        string3 = stringBuilder.toString();
        int n8 = 4;
        stringBuilder = null;
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        object = (g0)((PageStatusFragment)object).getMViewBinding();
        if (object != null && (object = ((g0)object).i) != null) {
            object2 = b9.d();
            long l8 = b9.a();
            ((DownloadPathEntranceView)object).updatePathName((String)object2, l8);
        }
        return Unit.a;
    }

    private static final Unit g1(DownloadReDetectorSingleResFragment object, List object2) {
        boolean bl;
        object2 = object2.iterator();
        while (bl = object2.hasNext()) {
            b b9 = (b)object2.next();
            boolean bl2 = b9.f();
            if (!bl2) continue;
            ((DownloadReDetectorBaseFragment)object).B0(b9);
            Object object3 = a.a;
            String string2 = ((DownloadReDetectorBaseFragment)object).getTAG();
            Intrinsics.g(string2, "<get-TAG>(...)");
            object2 = b9.d();
            Object object4 = new StringBuilder();
            ((StringBuilder)object4).append("cur download path = ");
            ((StringBuilder)object4).append((String)object2);
            ((StringBuilder)object4).append(" ");
            String string3 = ((StringBuilder)object4).toString();
            int n8 = 4;
            a$a.f((a$a)object3, string2, string3, false, n8, null);
            object2 = com.transsion.baselib.report.launch.b.a;
            object4 = ((com.transsion.baselib.report.launch.b)object2).b();
            string2 = b9.b();
            ((MMKV)object4).putString("download_root_path", string2);
            object4 = ((com.transsion.baselib.report.launch.b)object2).b();
            object3 = "download_root_path_name";
            string2 = b9.d();
            ((MMKV)object4).putString((String)object3, string2);
            object2 = ((com.transsion.baselib.report.launch.b)object2).b();
            object4 = "download_root_path_type";
            int n9 = b9.e();
            ((MMKV)object2).putInt((String)object4, n9);
            object = (g0)((PageStatusFragment)object).getMViewBinding();
            if (object == null || (object = ((g0)object).i) == null) break;
            object2 = b9.d();
            long l8 = b9.a();
            ((DownloadPathEntranceView)object).updatePathName((String)object2, l8);
            break;
        }
        return Unit.a;
    }

    private final void h1() {
        DownloadView downloadView;
        Object object = (g0)this.getMViewBinding();
        if (object != null && (downloadView = ((g0)object).f) != null) {
            object = this.K0();
            object = object != null ? ((DownloadBean)object).getResourceId() : null;
            Boolean bl = Boolean.FALSE;
            int n8 = 24;
            DownloadView.setShowType$default(downloadView, null, (String)object, bl, false, 0, n8, null);
        }
    }

    public void Q0(DownloadBean object) {
        Object object2 = "item";
        Intrinsics.h(object, (String)object2);
        boolean bl = this.isAdded();
        if (bl && !(bl = this.isDetached()) && !(bl = this.isRemoving())) {
            int n8;
            long l8;
            object2 = (g0)this.getMViewBinding();
            if (object2 != null && (object2 = ((g0)object2).b) != null && (object2 = ((s0)object2).g) != null) {
                String string2 = ((DownloadBean)object).getTotalTitleName();
                ((TextView)object2).setText(string2);
            }
            if ((object2 = (g0)this.getMViewBinding()) != null && (object2 = ((g0)object2).b) != null && (object2 = ((s0)object2).d) != null) {
                c.g((View)object2);
            }
            object2 = ((DownloadBean)object).getSizeFormat();
            bl = TextUtils.isEmpty((CharSequence)object2);
            int n9 = 1;
            if (bl) {
                object2 = ((DownloadBean)object).getSize();
                if (object2 != null) {
                    l8 = ((Number)object2).longValue();
                    object2 = oh.b.a(l8, n9);
                } else {
                    bl = false;
                    object2 = null;
                }
            } else {
                object2 = ((DownloadBean)object).getSizeFormat();
            }
            Object object3 = ((DownloadBean)object).getDuration();
            l8 = object3 != null ? (Long)object3 : 0L;
            int n10 = 1000;
            long l9 = n10;
            object3 = TimeUtilKt.n(l8 *= l9);
            Object[] objectArray = new StringBuilder();
            objectArray.append((String)object2);
            objectArray.append(" \u00b7 ");
            objectArray.append((String)object3);
            object2 = objectArray.toString();
            object3 = (g0)this.getMViewBinding();
            if (object3 != null && (object3 = ((g0)object3).b) != null && (object3 = ((s0)object3).e) != null) {
                ((TextView)object3).setText((CharSequence)object2);
            }
            if ((object2 = (g0)this.getMViewBinding()) != null && (object2 = ((g0)object2).b) != null && (object2 = ((s0)object2).b) != null) {
                ((View)object2).setSelected(n9 != 0);
            }
            boolean bl2 = false;
            object3 = null;
            objectArray = new Object[0];
            object2 = (IMemberApi)TheRouter.d(IMemberApi.class, objectArray);
            if (object2 != null) {
                bl2 = object2.B();
            }
            if (bl2 && (object = ((DownloadBean)object).getRequireMemberType()) != null && (n8 = ((Integer)object).intValue()) == n9) {
                object = (g0)this.getMViewBinding();
                if (object != null && (object = ((g0)object).b) != null && (object = ((s0)object).c) != null) {
                    c.k((View)object);
                }
            } else {
                object = (g0)this.getMViewBinding();
                if (object != null && (object = ((g0)object).b) != null && (object = ((s0)object).c) != null) {
                    c.g((View)object);
                }
            }
            this.h1();
        }
    }

    public g0 a1(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = g0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        View.OnClickListener onClickListener;
        Object object = (g0)this.getMViewBinding();
        if (object != null && (object = ((g0)object).c) != null) {
            onClickListener = new v4(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (g0)this.getMViewBinding()) != null && (object = ((g0)object).f) != null) {
            onClickListener = new w4(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    public void initViewData() {
        Object object = a.a;
        int n8 = 4;
        Object object2 = "premium_d";
        String string2 = "DownloadReDetectorSingleResFragment --> initViewData()";
        a$a.f((a$a)object, (String)object2, string2, false, n8, null);
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "extra_module_name"))) == null) {
            object = "";
        }
        this.P0((String)object);
        boolean bl = true;
        this.O0(bl);
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            object2 = "type";
            string2 = "1";
            object.put(object2, string2);
        }
        if ((object = (g0)this.getMViewBinding()) != null && (object = ((g0)object).e) != null && (object = ((View)object).getLayoutParams()) != null) {
            int n9;
            ((ViewGroup.LayoutParams)object).height = n9 = this.q0();
        }
        if ((object = (g0)this.getMViewBinding()) != null && (object = ((g0)object).i) != null) {
            object2 = new x4(this);
            ((DownloadPathEntranceView)object).setChangeClickCallback((Function1)object2);
            object2 = new y4(this);
            ((DownloadPathEntranceView)object).setPermissionClickCallback((Function1)object2);
        }
        this.Z0();
    }

    public void initViewModel() {
        super.initViewModel();
        Object object = a.a;
        Object object2 = this.getTAG();
        Intrinsics.g(object2, "<get-TAG>(...)");
        int n8 = 4;
        Object object3 = "single\uff0c initViewModel  ";
        DownloadReDetectorSingleResFragment$c downloadReDetectorSingleResFragment$c = null;
        a$a.f((a$a)object, (String)object2, (String)object3, false, n8, null);
        object = this.getParentFragment();
        if (object != null) {
            object2 = this.s0();
            if (object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).B()) != null) {
                object3 = new t4(this);
                downloadReDetectorSingleResFragment$c = new DownloadReDetectorSingleResFragment$c((Function1)object3);
                ((LiveData)object2).j((u)object, downloadReDetectorSingleResFragment$c);
            }
            if ((object2 = this.s0()) != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).r()) != null) {
                object3 = new u4(this);
                downloadReDetectorSingleResFragment$c = new DownloadReDetectorSingleResFragment$c((Function1)object3);
                ((LiveData)object2).j((u)object, downloadReDetectorSingleResFragment$c);
            }
        }
        if ((object = this.s0()) != null) {
            ((DownloadResourcesDetectorViewModel)object).v();
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void onResume() {
        super.onResume();
        this.Z0();
    }

    public void retryLoadData() {
    }

    public void v0() {
        super.v0();
        Object object = (g0)this.getMViewBinding();
        if (object != null && (object = ((g0)object).i) != null) {
            ((DownloadPathEntranceView)object).onPermissionGranted();
        }
    }

    public void w0() {
        super.w0();
        Object object = (g0)this.getMViewBinding();
        if (object != null && (object = ((g0)object).i) != null) {
            ((DownloadPathEntranceView)object).onPermissionDenied();
        }
    }

    public void x0() {
        super.x0();
        boolean bl = this.G0();
        if (bl) {
            this.F0();
        } else {
            Object object = (g0)this.getMViewBinding();
            if (object != null && (object = ((g0)object).i) != null) {
                ((DownloadPathEntranceView)object).onPermissionGranted();
            }
        }
    }

    public void y0() {
        super.y0();
        Object object = (g0)this.getMViewBinding();
        if (object != null && (object = ((g0)object).i) != null) {
            ((DownloadPathEntranceView)object).onPermissionRefresh();
        }
    }
}

