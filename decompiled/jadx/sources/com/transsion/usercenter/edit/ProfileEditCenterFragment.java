package com.transsion.usercenter.edit;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.KeyboardUtils;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.noober.background.view.BLConstraintLayout;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.baselib.kids.KidsProfile;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.publish.api.IPublishApi;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.edit.api.RequstUserEntity;
import com.transsion.usercenter.edit.dialog.EditNameDialog;
import com.transsion.usercenter.edit.u;
import com.transsion.usercenter.edit.widget.ProfileEditBar;
import com.transsion.usercenter.kids.DeleteKidsProfileDialog;
import com.transsion.usercenter.kids.PinInputDialog;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f;
import fw.n0;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.k;
import io.reactivex.rxjava3.core.o;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import nh.m;
import nw.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u0019\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\bJ\u000f\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\bJ\u000f\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\bJ\u000f\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\bJ\u001f\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u001cH\u0002¢\u0006\u0004\b%\u0010#J\u0017\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u001cH\u0002¢\u0006\u0004\b'\u0010#J\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010&\u001a\u00020\u001cH\u0002¢\u0006\u0004\b)\u0010*JA\u0010-\u001a\u00020\t2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010!\u001a\u00020\u001c2\b\b\u0002\u0010$\u001a\u00020(2\b\b\u0002\u0010&\u001a\u00020\u001c2\b\b\u0002\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u0010\bJ\u000f\u00100\u001a\u00020\tH\u0002¢\u0006\u0004\b0\u0010\bJ\u000f\u00101\u001a\u00020\tH\u0002¢\u0006\u0004\b1\u0010\bJ\u000f\u00102\u001a\u00020\tH\u0002¢\u0006\u0004\b2\u0010\bJ\u0017\u00104\u001a\u00020\t2\u0006\u00103\u001a\u00020\u001cH\u0002¢\u0006\u0004\b4\u0010#J\u0017\u00105\u001a\u00020\t2\u0006\u00103\u001a\u00020\u001cH\u0002¢\u0006\u0004\b5\u0010#J\u0017\u00106\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u001cH\u0002¢\u0006\u0004\b6\u0010#J\u001f\u00109\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u001c2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020(2\u0006\u0010$\u001a\u00020\u001cH\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\tH\u0002¢\u0006\u0004\b=\u0010\bJ!\u0010B\u001a\u00020\t2\u0006\u0010?\u001a\u00020>2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\tH\u0016¢\u0006\u0004\bD\u0010\bJ\u0015\u0010F\u001a\u00020\t2\u0006\u0010E\u001a\u00020\u001c¢\u0006\u0004\bF\u0010#J\r\u0010G\u001a\u00020\t¢\u0006\u0004\bG\u0010\bJ\r\u0010H\u001a\u00020\t¢\u0006\u0004\bH\u0010\bJ\u0015\u0010J\u001a\u00020\t2\u0006\u0010I\u001a\u00020+¢\u0006\u0004\bJ\u0010KJ'\u0010M\u001a\u00020\t2\u0006\u0010L\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020\t2\u0006\u0010O\u001a\u00020+H\u0016¢\u0006\u0004\bP\u0010KJ\u0019\u0010S\u001a\u00020\t2\b\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bS\u0010TJ#\u0010W\u001a\u00020\t2\b\u0010U\u001a\u0004\u0018\u00010\u001c2\b\u0010V\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\bW\u0010 J\u000f\u0010X\u001a\u00020\tH\u0016¢\u0006\u0004\bX\u0010\bJ\u001f\u0010[\u001a\u00020\t2\u0006\u0010Y\u001a\u00020(2\u0006\u0010Z\u001a\u00020\u001cH\u0016¢\u0006\u0004\b[\u0010\\J\u0019\u0010]\u001a\u00020\t2\b\u0010Z\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b]\u0010#J\u0017\u0010`\u001a\u00020\t2\u0006\u0010_\u001a\u00020^H\u0016¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\u00020\t2\u0006\u0010_\u001a\u00020^H\u0016¢\u0006\u0004\bb\u0010aJ\u0017\u0010e\u001a\u00020\u00022\u0006\u0010d\u001a\u00020cH\u0016¢\u0006\u0004\be\u0010fJ!\u0010\n\u001a\u00020\t2\u0006\u0010?\u001a\u00020>2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\b\n\u0010CR\u0014\u0010g\u001a\u00020(8\u0002XD¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010i\u001a\u00020(8\u0002XD¢\u0006\u0006\n\u0004\bi\u0010hR\u0014\u0010j\u001a\u00020(8\u0002XD¢\u0006\u0006\n\u0004\bj\u0010hR\u0014\u0010k\u001a\u00020(8\u0002XD¢\u0006\u0006\n\u0004\bk\u0010hR\u0014\u0010l\u001a\u00020(8\u0002XD¢\u0006\u0006\n\u0004\bl\u0010hR\u0016\u0010m\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010hR\u0016\u0010p\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u0016\u0010q\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bq\u0010nR\u0016\u0010r\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010nR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010nR\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010nR\u0016\u0010s\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010u\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010tR\u0016\u0010v\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010tR\u0016\u0010w\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bw\u0010tR\u0018\u0010y\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010|\u001a\u00020{8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0016\u0010~\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010tR\u0016\u0010\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010nR\u001b\u0010\u0001\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010tR\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R#\u0010\u0001\u001a\f\u0012\u0005\u0012\u00030\u0001\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R#\u0010\u0001\u001a\u0005\u0018\u00010\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsion/usercenter/edit/ProfileEditCenterFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lfw/n0;", "Lcom/transsion/usercenter/edit/b;", "Lnw/b$a;", "Lcom/transsion/usercenter/edit/dialog/EditNameDialog$a;", "Lcom/tn/lib/widget/dialog/TRDialogListener;", "<init>", "()V", "", "initView", "iniData", "Lcom/transsion/baselib/kids/KidsProfile;", "kidsProfile", "showKidsProfileData", "(Lcom/transsion/baselib/kids/KidsProfile;)V", "setOldData", "Landroid/graphics/Bitmap;", "bitmap", "showEntity", "(Landroid/graphics/Bitmap;)V", "defaultShow", "headPortrait", "headPortraitBitmap", "formattingGender", "nickNameShow", "genderShow", "birthDayShow", "", "avatarUrl", "bucket", "editAvatar", "(Ljava/lang/String;Ljava/lang/String;)V", "name", "editNickName", "(Ljava/lang/String;)V", "gender", "editGender", "birthday", "editBirthday", "", "calcAgeFromBirthday", "(Ljava/lang/String;)Ljava/lang/Integer;", "", "newAvatarPath", "editRequest", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Z)V", "showRequestLoading", "hideRequestLoading", "editTipsDialog", "showDeleteProfileOption", "localPath", "fastAvatar", "localAvatar", "showTimePicker", "Ljava/util/Calendar;", "calendar", "setCurrentBirthDay", "(Ljava/lang/String;Ljava/util/Calendar;)V", "buildGender", "(Ljava/lang/String;)I", "loadProfile", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "imagePath", "uploadImage", "checkBack", "confirmSubmit", "back", "checkEditSubmit", "(Z)V", "data", "onAvatarUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "status", "onEditProfile", "Lcom/transsnet/loginapi/bean/UserInfo;", "userInfo", "onUserInfo", "(Lcom/transsnet/loginapi/bean/UserInfo;)V", "code", "msg", "onError", "onDestroyView", "position", "result", "onDialogSelect", "(ILjava/lang/String;)V", "onDialogConfirm", "Lcom/tn/lib/widget/dialog/TRDialog;", "dialog", "onLeftButtonClick", "(Lcom/tn/lib/widget/dialog/TRDialog;)V", "onRightButtonClick", "Landroid/view/LayoutInflater;", "inflater", "getViewBinding", "(Landroid/view/LayoutInflater;)Lfw/n0;", "EDIT_AVATAR", "I", "EDIT_NAME", "EDIT_GENDER", "EDIT_REGION", "EDIT_BIRTHDAY", "editText", "Ljava/lang/String;", "editType", "oldNickName", "oldGender", "oldBirth", "isChangeAvatar", "Z", "isClearBirthday", "isClearGender", "isClearRegion", "Lcom/transsion/usercenter/edit/dialog/EditNameDialog;", "editDialog", "Lcom/transsion/usercenter/edit/dialog/EditNameDialog;", "", "respDuration", "J", "retry", "cropImage", "currentKidsProfile", "Lcom/transsion/baselib/kids/KidsProfile;", "isKidsMode", "Lcom/bigkoo/pickerview/view/a;", "timePickerView", "Lcom/bigkoo/pickerview/view/a;", "Lmw/b;", "presenter", "Lmw/b;", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "photoLaunch", "Landroidx/activity/result/b;", "Lcom/transsion/publish/api/IPublishApi;", "publishApi$delegate", "Lkotlin/Lazy;", "getPublishApi", "()Lcom/transsion/publish/api/IPublishApi;", "publishApi", "userEntity", "Lcom/transsnet/loginapi/bean/UserInfo;", "Companion", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ProfileEditCenterFragment extends BaseFragment<n0> implements b, b.a, EditNameDialog.a, TRDialogListener {
    private static final String ARG_KIDS_PROFILE = "arg_kids_profile";
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String TAG = "ProfileEditCenterFragment";
    private final int EDIT_AVATAR = 1;
    private final int EDIT_BIRTHDAY = 5;
    private final int EDIT_GENDER = 3;
    private final int EDIT_NAME = 2;
    private final int EDIT_REGION = 4;
    private String avatarUrl = "";
    private String bucket = "";
    /* access modifiers changed from: private */
    public String cropImage = "";
    private KidsProfile currentKidsProfile;
    private EditNameDialog editDialog;
    private String editText = "";
    private int editType;
    private boolean isChangeAvatar;
    private boolean isClearBirthday;
    private boolean isClearGender;
    private boolean isClearRegion;
    private boolean isKidsMode;
    private String oldBirth = "";
    private String oldGender = "";
    private String oldNickName = "";
    private androidx.activity.result.b photoLaunch;
    private mw.b presenter;
    private final Lazy publishApi$delegate = LazyKt.b(new q());
    private long respDuration;
    /* access modifiers changed from: private */
    public boolean retry;
    private com.bigkoo.pickerview.view.a timePickerView;
    private UserInfo userEntity;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ProfileEditCenterFragment a(UserInfo userInfo, KidsProfile kidsProfile) {
            ProfileEditCenterFragment profileEditCenterFragment = new ProfileEditCenterFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("user", userInfo);
            if (kidsProfile != null) {
                bundle.putParcelable(ProfileEditCenterFragment.ARG_KIDS_PROFILE, kidsProfile);
            }
            profileEditCenterFragment.setArguments(bundle);
            return profileEditCenterFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class c implements a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ProfileEditCenterFragment f68827a;

        c(ProfileEditCenterFragment profileEditCenterFragment) {
            this.f68827a = profileEditCenterFragment;
        }

        public void a(String str, String str2) {
            uh.b.f35468a.d(R$string.profile_saved_fail_retry);
            this.f68827a.hideRequestLoading();
        }

        /* renamed from: c */
        public void b(String str, boolean z10, String str2) {
            Intrinsics.h(str2, "bucket");
            if (str != null) {
                this.f68827a.retry = false;
                ProfileEditCenterFragment profileEditCenterFragment = this.f68827a;
                profileEditCenterFragment.onAvatarUrl(str, profileEditCenterFragment.cropImage, str2);
            }
        }
    }

    private final void birthDayShow() {
        String birthday;
        n0 n0Var;
        ProfileEditBar profileEditBar;
        UserInfo userInfo = this.userEntity;
        if (userInfo != null && (birthday = userInfo.getBirthday()) != null && (n0Var = (n0) getMViewBinding()) != null && (profileEditBar = n0Var.f73438b) != null) {
            profileEditBar.setBtnRight(birthday);
        }
    }

    private final int buildGender(String str) {
        if (Intrinsics.c(str, getString(R$string.profile_female))) {
            return 2;
        }
        if (Intrinsics.c(str, getString(R$string.profile_male))) {
            return 1;
        }
        Intrinsics.c(str, "");
        return 0;
    }

    private final Integer calcAgeFromBirthday(String str) {
        try {
            Date parse = new SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(str);
            if (parse == null) {
                return null;
            }
            Calendar instance = Calendar.getInstance();
            instance.setTime(parse);
            Calendar instance2 = Calendar.getInstance();
            int i11 = instance2.get(1) - instance.get(1);
            if (instance2.get(6) < instance.get(6)) {
                i11--;
            }
            return Integer.valueOf(RangesKt.f(i11, 0));
        } catch (Exception unused) {
            return null;
        }
    }

    private final void editAvatar(String str, String str2) {
        String str3;
        ProfileEditBar profileEditBar;
        this.avatarUrl = str;
        this.bucket = str2;
        this.editText = str;
        this.editType = this.EDIT_AVATAR;
        n0 n0Var = (n0) getMViewBinding();
        if (n0Var == null || (profileEditBar = n0Var.f73440d) == null) {
            str3 = null;
        } else {
            str3 = profileEditBar.getBtnTextValue();
        }
        String str4 = str;
        editRequest(str4, this.oldNickName, buildGender(String.valueOf(str3)), this.oldBirth, true);
    }

    private final void editBirthday(String str) {
        ProfileEditBar profileEditBar;
        this.editText = str;
        this.editType = this.EDIT_BIRTHDAY;
        n0 n0Var = (n0) getMViewBinding();
        if (n0Var != null && (profileEditBar = n0Var.f73438b) != null) {
            profileEditBar.setBtnRight(str);
        }
    }

    private final void editGender(String str) {
        ProfileEditBar profileEditBar;
        this.editText = str;
        this.editType = this.EDIT_GENDER;
        n0 n0Var = (n0) getMViewBinding();
        if (n0Var != null && (profileEditBar = n0Var.f73440d) != null) {
            profileEditBar.setBtnRight(str);
        }
    }

    private final void editNickName(String str) {
        TextView textView;
        this.editText = str;
        this.editType = this.EDIT_NAME;
        n0 n0Var = (n0) getMViewBinding();
        if (n0Var != null && (textView = n0Var.f73449m) != null) {
            textView.setText(str);
        }
    }

    private final void editRequest(String str, String str2, int i11, String str3, boolean z10) {
        String str4;
        ProgressBar progressBar;
        n0 n0Var = (n0) getMViewBinding();
        if (!(n0Var == null || (progressBar = n0Var.f73444h) == null)) {
            jg.c.k(progressBar);
        }
        this.respDuration = System.currentTimeMillis();
        RequstUserEntity requstUserEntity = new RequstUserEntity();
        UserInfo userInfo = this.userEntity;
        if (userInfo != null) {
            str4 = userInfo.getUserId();
        } else {
            str4 = null;
        }
        requstUserEntity.setUserId(str4);
        if (!TextUtils.isEmpty(str)) {
            if (z10) {
                requstUserEntity.setNewAvatarPath(str);
            } else {
                requstUserEntity.setAvatar(str);
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            requstUserEntity.setNickname(str2);
        }
        requstUserEntity.setGender(Integer.valueOf(i11));
        if (TextUtils.isEmpty(str3)) {
            requstUserEntity.setBirthday(this.oldBirth);
        } else if (TextUtils.equals(str3, "null")) {
            requstUserEntity.setBirthday("");
        } else {
            requstUserEntity.setBirthday(str3);
        }
        if (!TextUtils.isEmpty(this.bucket)) {
            requstUserEntity.setTempBucket(this.bucket);
        }
        mw.b bVar = this.presenter;
        if (bVar != null) {
            bVar.e(requstUserEntity);
        }
    }

    static /* synthetic */ void editRequest$default(ProfileEditCenterFragment profileEditCenterFragment, String str, String str2, int i11, String str3, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = "";
        }
        if ((i12 & 2) != 0) {
            str2 = "";
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        if ((i12 & 8) != 0) {
            str3 = "";
        }
        if ((i12 & 16) != 0) {
            z10 = false;
        }
        profileEditCenterFragment.editRequest(str, str2, i11, str3, z10);
    }

    private final void editTipsDialog() {
        try {
            TRDialog.a aVar = new TRDialog.a();
            String string = getString(R$string.profile_back_edit_tips);
            Intrinsics.g(string, "getString(...)");
            TRDialog.a g11 = aVar.g(string);
            String string2 = getString(R$string.profile_back_edit_yes);
            Intrinsics.g(string2, "getString(...)");
            TRDialog.a e11 = g11.e(string2);
            String string3 = getString(R$string.profile_back_edit_no);
            Intrinsics.g(string3, "getString(...)");
            e11.j(string3).d(androidx.core.content.b.getColor(requireContext(), R$color.text_01)).i(androidx.core.content.b.getColor(requireContext(), R$color.text_01)).h(R$drawable.libui_sub_btn2_normal).c(R$drawable.libui_sub_btn2_normal).f(this).a().d0(this, "edit_tips");
        } catch (Exception unused) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    private final void fastAvatar(String str) {
        try {
            localAvatar(str);
        } catch (Exception unused) {
        }
    }

    private final void formattingGender() {
        Integer num;
        UserInfo userInfo = this.userEntity;
        if (userInfo != null) {
            num = Integer.valueOf(userInfo.getGender());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 2) {
            String string = getString(R$string.profile_female);
            Intrinsics.g(string, "getString(...)");
            this.oldGender = string;
        } else if (num != null && num.intValue() == 1) {
            String string2 = getString(R$string.profile_male);
            Intrinsics.g(string2, "getString(...)");
            this.oldGender = string2;
        }
    }

    private final void genderShow() {
        String str;
        ProfileEditBar profileEditBar;
        UserInfo userInfo = this.userEntity;
        if (userInfo == null || userInfo.getGender() != 2) {
            UserInfo userInfo2 = this.userEntity;
            if (userInfo2 == null || userInfo2.getGender() != 1) {
                str = "";
            } else {
                str = getString(R$string.profile_male);
                Intrinsics.g(str, "getString(...)");
            }
        } else {
            str = getString(R$string.profile_female);
            Intrinsics.g(str, "getString(...)");
        }
        n0 n0Var = (n0) getMViewBinding();
        if (n0Var != null && (profileEditBar = n0Var.f73440d) != null) {
            profileEditBar.setBtnRight(str);
        }
    }

    private final IPublishApi getPublishApi() {
        return (IPublishApi) this.publishApi$delegate.getValue();
    }

    private final void headPortrait() {
        n0 n0Var;
        ShapeableImageView shapeableImageView;
        String str;
        FragmentActivity activity = getActivity();
        if (activity != null && (n0Var = (n0) getMViewBinding()) != null && (shapeableImageView = n0Var.f73450n) != null) {
            f.b m11 = f.f61182a.m(activity);
            UserInfo userInfo = this.userEntity;
            if (userInfo == null || (str = userInfo.getAvatar()) == null) {
                str = "";
            }
            m11.g(str).i(com.transsion.usercenter.R$color.color_ff999999).d(shapeableImageView);
        }
    }

    private final void headPortraitBitmap(Bitmap bitmap) {
        ShapeableImageView shapeableImageView;
        n0 n0Var = (n0) getMViewBinding();
        if (n0Var != null && (shapeableImageView = n0Var.f73450n) != null) {
            shapeableImageView.setImageBitmap(bitmap);
        }
    }

    /* access modifiers changed from: private */
    public final void hideRequestLoading() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new ProfileEditCenterFragment$hideRequestLoading$1(this, (Continuation<? super ProfileEditCenterFragment$hideRequestLoading$1>) null), 3, (Object) null);
    }

    private final void iniData() {
        KidsProfile kidsProfile;
        ProgressBar progressBar;
        Serializable serializable;
        ProgressBar progressBar2;
        ProfileEditBar profileEditBar;
        ProfileEditBar profileEditBar2;
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2;
        mw.b bVar = new mw.b();
        this.presenter = bVar;
        bVar.a(this);
        n0 n0Var = (n0) getMViewBinding();
        if (!(n0Var == null || (relativeLayout2 = n0Var.f73446j) == null)) {
            relativeLayout2.setOnClickListener(new s(this));
        }
        n0 n0Var2 = (n0) getMViewBinding();
        if (!(n0Var2 == null || (relativeLayout = n0Var2.f73445i) == null)) {
            relativeLayout.setOnClickListener(new f(this));
        }
        n0 n0Var3 = (n0) getMViewBinding();
        if (!(n0Var3 == null || (profileEditBar2 = n0Var3.f73440d) == null)) {
            profileEditBar2.setClickListener(new g(this));
        }
        n0 n0Var4 = (n0) getMViewBinding();
        if (!(n0Var4 == null || (profileEditBar = n0Var4.f73438b) == null)) {
            profileEditBar.setClickListener(new h(this));
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            kidsProfile = (KidsProfile) arguments.getParcelable(ARG_KIDS_PROFILE);
        } else {
            kidsProfile = null;
        }
        if (kidsProfile != null) {
            showKidsProfileData(kidsProfile);
            showDeleteProfileOption();
            return;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || !arguments2.containsKey("user")) {
            n0 n0Var5 = (n0) getMViewBinding();
            if (!(n0Var5 == null || (progressBar = n0Var5.f73444h) == null)) {
                jg.c.k(progressBar);
            }
            mw.b bVar2 = this.presenter;
            if (bVar2 != null) {
                bVar2.f();
                return;
            }
            return;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            serializable = arguments3.getSerializable("user");
        } else {
            serializable = null;
        }
        if (serializable instanceof UserInfo) {
            this.userEntity = (UserInfo) serializable;
            setOldData();
            formattingGender();
            u.a aVar = u.f68862b;
            Bitmap d11 = aVar.a().d();
            if (d11 != null) {
                aVar.a().e((Bitmap) null);
                showEntity(d11);
            } else {
                showEntity((Bitmap) null);
            }
            showDeleteProfileOption();
            return;
        }
        n0 n0Var6 = (n0) getMViewBinding();
        if (!(n0Var6 == null || (progressBar2 = n0Var6.f73444h) == null)) {
            jg.c.k(progressBar2);
        }
        mw.b bVar3 = this.presenter;
        if (bVar3 != null) {
            bVar3.f();
        }
    }

    /* access modifiers changed from: private */
    public static final void iniData$lambda$10(ProfileEditCenterFragment profileEditCenterFragment, View view) {
        Boolean bool;
        String birthday;
        ProfileEditBar profileEditBar;
        String setValue;
        ProfileEditBar profileEditBar2;
        ProfileEditBar profileEditBar3;
        String setValue2;
        if (profileEditCenterFragment.isClearBirthday) {
            n0 n0Var = (n0) profileEditCenterFragment.getMViewBinding();
            if (n0Var != null && (profileEditBar3 = n0Var.f73438b) != null && (setValue2 = profileEditBar3.getSetValue()) != null) {
                profileEditCenterFragment.showTimePicker(setValue2);
                return;
            }
            return;
        }
        n0 n0Var2 = (n0) profileEditCenterFragment.getMViewBinding();
        String str = null;
        if (n0Var2 == null || (profileEditBar2 = n0Var2.f73438b) == null) {
            bool = null;
        } else {
            bool = Boolean.valueOf(profileEditBar2.isEmpty());
        }
        Intrinsics.e(bool);
        if (!bool.booleanValue()) {
            n0 n0Var3 = (n0) profileEditCenterFragment.getMViewBinding();
            if (n0Var3 != null && (profileEditBar = n0Var3.f73438b) != null && (setValue = profileEditBar.getSetValue()) != null) {
                profileEditCenterFragment.showTimePicker(setValue);
                return;
            }
            return;
        }
        UserInfo userInfo = profileEditCenterFragment.userEntity;
        if (userInfo != null) {
            str = userInfo.getBirthday();
        }
        if (TextUtils.isEmpty(str)) {
            profileEditCenterFragment.showTimePicker("");
            return;
        }
        UserInfo userInfo2 = profileEditCenterFragment.userEntity;
        if (userInfo2 != null && (birthday = userInfo2.getBirthday()) != null) {
            profileEditCenterFragment.showTimePicker(birthday);
        }
    }

    /* access modifiers changed from: private */
    public static final void iniData$lambda$2(ProfileEditCenterFragment profileEditCenterFragment, View view) {
        FragmentActivity activity;
        EditNameDialog editNameDialog;
        CharSequence charSequence;
        TextView textView;
        if (profileEditCenterFragment.editDialog == null) {
            profileEditCenterFragment.editDialog = new EditNameDialog();
        }
        EditNameDialog editNameDialog2 = profileEditCenterFragment.editDialog;
        if ((editNameDialog2 == null || !editNameDialog2.isShow()) && (activity = profileEditCenterFragment.getActivity()) != null && (editNameDialog = profileEditCenterFragment.editDialog) != null) {
            n0 n0Var = (n0) profileEditCenterFragment.getMViewBinding();
            if (n0Var == null || (textView = n0Var.f73449m) == null) {
                charSequence = null;
            } else {
                charSequence = textView.getText();
            }
            editNameDialog.m0(activity, profileEditCenterFragment, String.valueOf(charSequence));
        }
    }

    /* access modifiers changed from: private */
    public static final void iniData$lambda$5(ProfileEditCenterFragment profileEditCenterFragment, View view) {
        Intent intent;
        androidx.activity.result.b bVar;
        FragmentActivity activity = profileEditCenterFragment.getActivity();
        if (activity != null) {
            IPublishApi publishApi = profileEditCenterFragment.getPublishApi();
            if (publishApi != null) {
                intent = publishApi.h(activity);
            } else {
                intent = null;
            }
            if (intent != null && (bVar = profileEditCenterFragment.photoLaunch) != null) {
                bVar.a(intent);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void iniData$lambda$6(ProfileEditCenterFragment profileEditCenterFragment, View view) {
        String str;
        ProfileEditBar profileEditBar;
        FragmentActivity activity = profileEditCenterFragment.getActivity();
        n0 n0Var = (n0) profileEditCenterFragment.getMViewBinding();
        if (n0Var == null || (profileEditBar = n0Var.f73440d) == null) {
            str = null;
        } else {
            str = profileEditBar.getBtnTextValue();
        }
        new nw.b(activity, profileEditCenterFragment, str).b();
    }

    private final void initView() {
    }

    /* access modifiers changed from: private */
    public static final void initView$lambda$39(ProfileEditCenterFragment profileEditCenterFragment, ActivityResult activityResult) {
        String str;
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            Intent data = activityResult.getData();
            if (data != null) {
                str = data.getStringExtra("clip_result");
            } else {
                str = null;
            }
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "photoLaunch", "result:" + str, false, 4, (Object) null);
            if (str != null) {
                profileEditCenterFragment.cropImage = str;
            }
            if (str == null) {
                return;
            }
            if (profileEditCenterFragment.isKidsMode) {
                profileEditCenterFragment.fastAvatar(str);
            } else {
                profileEditCenterFragment.uploadImage(str);
            }
        } else {
            a.C0299a.f(lg.a.f27369a, "photoLaunch", "fail", false, 4, (Object) null);
        }
    }

    private final void loadProfile() {
        n0 n0Var;
        ShapeableImageView shapeableImageView;
        String str = this.avatarUrl;
        if (!TextUtils.isEmpty(str)) {
            StringsKt.c0(str, "http:", false, 2, (Object) null);
            FragmentActivity activity = getActivity();
            if (activity != null && (n0Var = (n0) getMViewBinding()) != null && (shapeableImageView = n0Var.f73450n) != null) {
                f.f61182a.m(activity).g(str).d(shapeableImageView);
            }
        }
    }

    private final void localAvatar(String str) {
        j.g(new k(str)).v(io.reactivex.rxjava3.android.schedulers.b.c()).E(qz.a.c()).subscribe(new b(new Ref.ObjectRef(), this));
    }

    /* access modifiers changed from: private */
    public static final void localAvatar$lambda$28(String str, k kVar) {
        Intrinsics.h(kVar, "emitter");
        a.C0299a.f(lg.a.f27369a, " localAvatar", "start....", false, 4, (Object) null);
        Bitmap b11 = mp.a.b(str);
        if (!kVar.isDisposed()) {
            kVar.onNext(b11);
        }
    }

    private final void nickNameShow() {
        TextView textView;
        String str;
        n0 n0Var = (n0) getMViewBinding();
        if (n0Var != null && (textView = n0Var.f73449m) != null) {
            UserInfo userInfo = this.userEntity;
            if (userInfo != null) {
                str = userInfo.getNickname();
            } else {
                str = null;
            }
            textView.setText(str);
        }
    }

    /* access modifiers changed from: private */
    public static final void onAvatarUrl$lambda$27(String str, ProfileEditCenterFragment profileEditCenterFragment, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            profileEditCenterFragment.hideRequestLoading();
            uh.b.f35468a.d(R$string.profile_upload_fails);
            return;
        }
        profileEditCenterFragment.fastAvatar(str2);
        profileEditCenterFragment.isChangeAvatar = true;
        profileEditCenterFragment.editAvatar(str, str3);
    }

    /* access modifiers changed from: private */
    public static final void onDialogConfirm$lambda$34(ProfileEditCenterFragment profileEditCenterFragment) {
        FragmentActivity activity = profileEditCenterFragment.getActivity();
        if (activity != null) {
            KeyboardUtils.d(activity);
        }
    }

    /* access modifiers changed from: private */
    public static final void onError$lambda$31(ProfileEditCenterFragment profileEditCenterFragment, String str) {
        if (profileEditCenterFragment.isChangeAvatar) {
            profileEditCenterFragment.isChangeAvatar = false;
            profileEditCenterFragment.respDuration = 0;
            profileEditCenterFragment.hideRequestLoading();
            uh.b.f35468a.d(R$string.profile_upload_fails);
            return;
        }
        profileEditCenterFragment.respDuration = 0;
        profileEditCenterFragment.isChangeAvatar = false;
        profileEditCenterFragment.hideRequestLoading();
        uh.b.f35468a.e(str);
    }

    /* access modifiers changed from: private */
    public static final IPublishApi publishApi_delegate$lambda$0() {
        return (IPublishApi) TheRouter.d(IPublishApi.class, new Object[0]);
    }

    private final void setCurrentBirthDay(String str, Calendar calendar) {
        try {
            calendar.setTime(new SimpleDateFormat("yyyy-MM-dd").parse(str));
            com.bigkoo.pickerview.view.a aVar = this.timePickerView;
            if (aVar != null) {
                aVar.B(calendar);
            }
        } catch (ParseException e11) {
            e11.printStackTrace();
        }
    }

    private final void setOldData() {
        String str;
        UserInfo userInfo = this.userEntity;
        String str2 = null;
        if (userInfo != null) {
            str = userInfo.getNickname();
        } else {
            str = null;
        }
        this.oldNickName = String.valueOf(str);
        UserInfo userInfo2 = this.userEntity;
        if (userInfo2 != null) {
            str2 = userInfo2.getBirthday();
        }
        this.oldBirth = String.valueOf(str2);
    }

    private final void showDeleteProfileOption() {
        KidsProfile kidsProfile;
        BLConstraintLayout bLConstraintLayout;
        BLConstraintLayout bLConstraintLayout2;
        BLConstraintLayout bLConstraintLayout3;
        Bundle arguments = getArguments();
        if (arguments != null) {
            kidsProfile = (KidsProfile) arguments.getParcelable(ARG_KIDS_PROFILE);
        } else {
            kidsProfile = null;
        }
        if (kidsProfile == null) {
            n0 n0Var = (n0) getMViewBinding();
            if (n0Var != null && (bLConstraintLayout3 = n0Var.f73443g) != null) {
                bLConstraintLayout3.setVisibility(8);
                return;
            }
            return;
        }
        n0 n0Var2 = (n0) getMViewBinding();
        if (!(n0Var2 == null || (bLConstraintLayout2 = n0Var2.f73443g) == null)) {
            bLConstraintLayout2.setVisibility(0);
        }
        n0 n0Var3 = (n0) getMViewBinding();
        if (n0Var3 != null && (bLConstraintLayout = n0Var3.f73443g) != null) {
            bLConstraintLayout.setOnClickListener(new j(this, kidsProfile));
        }
    }

    /* access modifiers changed from: private */
    public static final void showDeleteProfileOption$lambda$26(ProfileEditCenterFragment profileEditCenterFragment, KidsProfile kidsProfile, View view) {
        a.C0299a.f(lg.a.f27369a, TAG, "click delete profile.", false, 4, (Object) null);
        FragmentActivity requireActivity = profileEditCenterFragment.requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        o oVar = new o(kidsProfile, requireActivity);
        if (KidsAccountManager.f52538a.i()) {
            PinInputDialog.f68901o.c(kidsProfile.getKidsId(), true, oVar).X(requireActivity, "PinInputDialog");
        } else {
            oVar.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit showDeleteProfileOption$lambda$26$lambda$25(KidsProfile kidsProfile, FragmentActivity fragmentActivity) {
        DeleteKidsProfileDialog.f68888b.a(kidsProfile.getKidsId(), new n(fragmentActivity)).X(fragmentActivity, "DeleteKidsProfileDialog");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit showDeleteProfileOption$lambda$26$lambda$25$lambda$24(FragmentActivity fragmentActivity) {
        fragmentActivity.finish();
        return Unit.f74408a;
    }

    private final void showEntity(Bitmap bitmap) {
        if (this.userEntity == null) {
            defaultShow();
            return;
        }
        if (bitmap == null) {
            headPortrait();
        } else {
            headPortraitBitmap(bitmap);
        }
        nickNameShow();
        genderShow();
        birthDayShow();
    }

    private final void showKidsProfileData(KidsProfile kidsProfile) {
        n0 n0Var;
        ProfileEditBar profileEditBar;
        n0 n0Var2;
        ProfileEditBar profileEditBar2;
        ProfileEditBar profileEditBar3;
        RelativeLayout relativeLayout;
        TextView textView;
        ShapeableImageView shapeableImageView;
        this.isKidsMode = true;
        this.currentKidsProfile = kidsProfile;
        this.oldNickName = kidsProfile.getName();
        String avatarLocalPath = kidsProfile.getAvatarLocalPath();
        if (avatarLocalPath == null || avatarLocalPath.length() == 0) {
            n0 n0Var3 = (n0) getMViewBinding();
            if (!(n0Var3 == null || (shapeableImageView = n0Var3.f73450n) == null)) {
                shapeableImageView.setImageResource(com.transsion.usercenter.R$drawable.ic_kids_avatar);
            }
        } else {
            fastAvatar(avatarLocalPath);
        }
        n0 n0Var4 = (n0) getMViewBinding();
        if (!(n0Var4 == null || (textView = n0Var4.f73449m) == null)) {
            textView.setText(kidsProfile.getName());
        }
        n0 n0Var5 = (n0) getMViewBinding();
        if (!(n0Var5 == null || (relativeLayout = n0Var5.f73445i) == null)) {
            relativeLayout.setOnClickListener(new i(this));
        }
        Integer gender = kidsProfile.getGender();
        if (gender != null && gender.intValue() == 1) {
            n0 n0Var6 = (n0) getMViewBinding();
            if (!(n0Var6 == null || (profileEditBar3 = n0Var6.f73440d) == null)) {
                String string = getString(R$string.profile_male);
                Intrinsics.g(string, "getString(...)");
                profileEditBar3.setBtnRight(string);
            }
        } else if (!(gender == null || gender.intValue() != 0 || (n0Var2 = (n0) getMViewBinding()) == null || (profileEditBar2 = n0Var2.f73440d) == null)) {
            String string2 = getString(R$string.profile_female);
            Intrinsics.g(string2, "getString(...)");
            profileEditBar2.setBtnRight(string2);
        }
        String birthday = kidsProfile.getBirthday();
        if (birthday != null) {
            if (birthday.length() <= 0) {
                birthday = null;
            }
            if (birthday != null && (n0Var = (n0) getMViewBinding()) != null && (profileEditBar = n0Var.f73438b) != null) {
                profileEditBar.setBtnRight(birthday);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void showKidsProfileData$lambda$13(ProfileEditCenterFragment profileEditCenterFragment, View view) {
        Intent intent;
        androidx.activity.result.b bVar;
        FragmentActivity activity = profileEditCenterFragment.getActivity();
        if (activity != null) {
            IPublishApi publishApi = profileEditCenterFragment.getPublishApi();
            if (publishApi != null) {
                intent = publishApi.h(activity);
            } else {
                intent = null;
            }
            if (intent != null && (bVar = profileEditCenterFragment.photoLaunch) != null) {
                bVar.a(intent);
            }
        }
    }

    private final void showRequestLoading() {
        ProgressBar progressBar;
        n0 n0Var = (n0) getMViewBinding();
        if (n0Var != null && (progressBar = n0Var.f73444h) != null) {
            jg.c.k(progressBar);
        }
    }

    private final void showTimePicker(String str) {
        com.bigkoo.pickerview.view.a aVar;
        if (getContext() != null) {
            Calendar instance = Calendar.getInstance();
            instance.set(1900, 0, 1);
            if (this.timePickerView == null) {
                this.timePickerView = new o5.a(getContext(), new l(this)).d(instance, Calendar.getInstance()).e(androidx.core.content.b.getColor(requireContext(), R$color.text_01)).f(androidx.core.content.b.getColor(requireContext(), R$color.text_03)).b(androidx.core.content.b.getColor(requireContext(), R$color.line_01)).c("", "", "", "", "", "").a();
            }
            if (TextUtils.isEmpty(str)) {
                com.bigkoo.pickerview.view.a aVar2 = this.timePickerView;
                if (aVar2 != null) {
                    aVar2.B(Calendar.getInstance());
                }
            } else {
                Intrinsics.e(instance);
                setCurrentBirthDay(str, instance);
            }
            com.bigkoo.pickerview.view.a aVar3 = this.timePickerView;
            if (aVar3 != null && !aVar3.q() && (aVar = this.timePickerView) != null) {
                aVar.v();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void showTimePicker$lambda$32(ProfileEditCenterFragment profileEditCenterFragment, Date date, View view) {
        if (date == null) {
            profileEditCenterFragment.isClearBirthday = true;
            profileEditCenterFragment.editBirthday("");
            return;
        }
        profileEditCenterFragment.isClearBirthday = false;
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        String format = new SimpleDateFormat("yyyy-MM-dd").format(instance.getTime());
        Intrinsics.e(format);
        profileEditCenterFragment.editBirthday(format);
    }

    public final void checkBack() {
        checkEditSubmit(true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002b, code lost:
        if (r4 == null) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x008d, code lost:
        if (r0 == null) goto L_0x0092;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void checkEditSubmit(boolean r20) {
        /*
            r19 = this;
            r6 = r19
            com.transsion.baselib.kids.KidsProfile r7 = r6.currentKidsProfile
            java.lang.String r0 = ""
            r1 = 1
            r2 = 0
            r3 = 0
            if (r7 == 0) goto L_0x00d1
            g4.a r4 = r19.getMViewBinding()
            fw.n0 r4 = (fw.n0) r4
            if (r4 == 0) goto L_0x0030
            android.widget.TextView r4 = r4.f73449m
            if (r4 == 0) goto L_0x0030
            java.lang.CharSequence r4 = r4.getText()
            if (r4 == 0) goto L_0x0030
            java.lang.String r4 = r4.toString()
            if (r4 == 0) goto L_0x0030
            int r5 = r4.length()
            if (r5 <= 0) goto L_0x002a
            goto L_0x002b
        L_0x002a:
            r4 = r3
        L_0x002b:
            if (r4 != 0) goto L_0x002e
            goto L_0x0030
        L_0x002e:
            r9 = r4
            goto L_0x0035
        L_0x0030:
            java.lang.String r4 = r7.getName()
            goto L_0x002e
        L_0x0035:
            g4.a r4 = r19.getMViewBinding()
            fw.n0 r4 = (fw.n0) r4
            if (r4 == 0) goto L_0x0046
            com.transsion.usercenter.edit.widget.ProfileEditBar r4 = r4.f73440d
            if (r4 == 0) goto L_0x0046
            java.lang.String r4 = r4.getBtnTextValue()
            goto L_0x0047
        L_0x0046:
            r4 = r3
        L_0x0047:
            if (r4 != 0) goto L_0x004a
            goto L_0x004b
        L_0x004a:
            r0 = r4
        L_0x004b:
            int r4 = com.transsion.usercenter.R$string.profile_male
            java.lang.String r4 = r6.getString(r4)
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r0, r4)
            if (r4 == 0) goto L_0x005d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
        L_0x005b:
            r11 = r0
            goto L_0x0073
        L_0x005d:
            int r1 = com.transsion.usercenter.R$string.profile_female
            java.lang.String r1 = r6.getString(r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
            if (r0 == 0) goto L_0x006e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            goto L_0x005b
        L_0x006e:
            java.lang.Integer r0 = r7.getGender()
            goto L_0x005b
        L_0x0073:
            g4.a r0 = r19.getMViewBinding()
            fw.n0 r0 = (fw.n0) r0
            if (r0 == 0) goto L_0x0092
            com.transsion.usercenter.edit.widget.ProfileEditBar r0 = r0.f73438b
            if (r0 == 0) goto L_0x0092
            java.lang.String r0 = r0.getSetValue()
            if (r0 == 0) goto L_0x0092
            int r1 = r0.length()
            if (r1 <= 0) goto L_0x008c
            goto L_0x008d
        L_0x008c:
            r0 = r3
        L_0x008d:
            if (r0 != 0) goto L_0x0090
            goto L_0x0092
        L_0x0090:
            r12 = r0
            goto L_0x0097
        L_0x0092:
            java.lang.String r0 = r7.getBirthday()
            goto L_0x0090
        L_0x0097:
            if (r12 == 0) goto L_0x00a3
            java.lang.Integer r0 = r6.calcAgeFromBirthday(r12)
            if (r0 != 0) goto L_0x00a0
            goto L_0x00a3
        L_0x00a0:
            r16 = r0
            goto L_0x00a8
        L_0x00a3:
            java.lang.Integer r0 = r7.getAge()
            goto L_0x00a0
        L_0x00a8:
            com.transsion.baselib.kids.KidsAccountManager r0 = com.transsion.baselib.kids.KidsAccountManager.f52538a
            java.lang.String r1 = r6.cropImage
            int r4 = r1.length()
            if (r4 != 0) goto L_0x00b6
            java.lang.String r1 = r7.getAvatarLocalPath()
        L_0x00b6:
            r14 = r1
            r17 = 165(0xa5, float:2.31E-43)
            r18 = 0
            r8 = 0
            r10 = 0
            r13 = 0
            r15 = 0
            com.transsion.baselib.kids.KidsProfile r1 = com.transsion.baselib.kids.KidsProfile.copy$default(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r4 = 2
            com.transsion.baselib.kids.KidsAccountManager.n(r0, r1, r2, r4, r3)
            androidx.fragment.app.FragmentActivity r0 = r19.getActivity()
            if (r0 == 0) goto L_0x00d0
            r0.finish()
        L_0x00d0:
            return
        L_0x00d1:
            java.lang.String r4 = r6.oldNickName
            g4.a r5 = r19.getMViewBinding()
            fw.n0 r5 = (fw.n0) r5
            if (r5 == 0) goto L_0x00e4
            android.widget.TextView r5 = r5.f73449m
            if (r5 == 0) goto L_0x00e4
            java.lang.CharSequence r5 = r5.getText()
            goto L_0x00e5
        L_0x00e4:
            r5 = r3
        L_0x00e5:
            java.lang.String r7 = r6.oldNickName
            boolean r5 = android.text.TextUtils.equals(r5, r7)
            if (r5 != 0) goto L_0x0103
            g4.a r4 = r19.getMViewBinding()
            fw.n0 r4 = (fw.n0) r4
            if (r4 == 0) goto L_0x00fe
            android.widget.TextView r4 = r4.f73449m
            if (r4 == 0) goto L_0x00fe
            java.lang.CharSequence r4 = r4.getText()
            goto L_0x00ff
        L_0x00fe:
            r4 = r3
        L_0x00ff:
            java.lang.String r4 = java.lang.String.valueOf(r4)
        L_0x0103:
            g4.a r5 = r19.getMViewBinding()
            fw.n0 r5 = (fw.n0) r5
            if (r5 == 0) goto L_0x0118
            com.transsion.usercenter.edit.widget.ProfileEditBar r5 = r5.f73438b
            if (r5 == 0) goto L_0x0118
            boolean r5 = r5.isEmpty()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            goto L_0x0119
        L_0x0118:
            r5 = r3
        L_0x0119:
            kotlin.jvm.internal.Intrinsics.e(r5)
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L_0x0152
            g4.a r5 = r19.getMViewBinding()
            fw.n0 r5 = (fw.n0) r5
            if (r5 == 0) goto L_0x0133
            com.transsion.usercenter.edit.widget.ProfileEditBar r5 = r5.f73438b
            if (r5 == 0) goto L_0x0133
            java.lang.String r5 = r5.getBtnTextValue()
            goto L_0x0134
        L_0x0133:
            r5 = r3
        L_0x0134:
            java.lang.String r7 = r6.oldBirth
            boolean r5 = android.text.TextUtils.equals(r5, r7)
            if (r5 != 0) goto L_0x0152
            g4.a r0 = r19.getMViewBinding()
            fw.n0 r0 = (fw.n0) r0
            if (r0 == 0) goto L_0x014d
            com.transsion.usercenter.edit.widget.ProfileEditBar r0 = r0.f73438b
            if (r0 == 0) goto L_0x014d
            java.lang.String r0 = r0.getBtnTextValue()
            goto L_0x014e
        L_0x014d:
            r0 = r3
        L_0x014e:
            java.lang.String r0 = java.lang.String.valueOf(r0)
        L_0x0152:
            g4.a r5 = r19.getMViewBinding()
            fw.n0 r5 = (fw.n0) r5
            if (r5 == 0) goto L_0x0163
            com.transsion.usercenter.edit.widget.ProfileEditBar r5 = r5.f73440d
            if (r5 == 0) goto L_0x0163
            java.lang.String r5 = r5.getBtnTextValue()
            goto L_0x0164
        L_0x0163:
            r5 = r3
        L_0x0164:
            java.lang.String r5 = java.lang.String.valueOf(r5)
            g4.a r7 = r19.getMViewBinding()
            fw.n0 r7 = (fw.n0) r7
            if (r7 == 0) goto L_0x0179
            com.transsion.usercenter.edit.widget.ProfileEditBar r7 = r7.f73438b
            if (r7 == 0) goto L_0x0179
            java.lang.String r7 = r7.getBtnTextValue()
            goto L_0x017a
        L_0x0179:
            r7 = r3
        L_0x017a:
            java.lang.String r8 = r6.oldBirth
            boolean r7 = android.text.TextUtils.equals(r7, r8)
            java.lang.String r8 = "null"
            if (r7 != 0) goto L_0x01b4
            boolean r7 = r6.isClearBirthday
            if (r7 == 0) goto L_0x01b4
            g4.a r7 = r19.getMViewBinding()
            fw.n0 r7 = (fw.n0) r7
            if (r7 == 0) goto L_0x0199
            com.transsion.usercenter.edit.widget.ProfileEditBar r7 = r7.f73438b
            if (r7 == 0) goto L_0x0199
            java.lang.String r7 = r7.getBtnTextValue()
            goto L_0x019a
        L_0x0199:
            r7 = r3
        L_0x019a:
            android.content.Context r9 = r19.getContext()
            if (r9 == 0) goto L_0x01a7
            int r10 = com.transsion.usercenter.R$string.profile_empty_select
            java.lang.String r9 = r9.getString(r10)
            goto L_0x01a8
        L_0x01a7:
            r9 = r3
        L_0x01a8:
            boolean r7 = android.text.TextUtils.equals(r7, r9)
            if (r7 == 0) goto L_0x01b1
            r0 = r1
            r7 = r8
            goto L_0x01b6
        L_0x01b1:
            r7 = r0
            r0 = r1
            goto L_0x01b6
        L_0x01b4:
            r7 = r0
            r0 = r2
        L_0x01b6:
            g4.a r9 = r19.getMViewBinding()
            fw.n0 r9 = (fw.n0) r9
            if (r9 == 0) goto L_0x01c7
            com.transsion.usercenter.edit.widget.ProfileEditBar r9 = r9.f73440d
            if (r9 == 0) goto L_0x01c7
            java.lang.String r9 = r9.getBtnTextValue()
            goto L_0x01c8
        L_0x01c7:
            r9 = r3
        L_0x01c8:
            java.lang.String r10 = r6.oldGender
            boolean r9 = android.text.TextUtils.equals(r9, r10)
            if (r9 != 0) goto L_0x01d7
            boolean r9 = r6.isClearGender
            if (r9 == 0) goto L_0x01d7
            r5 = r8
            r8 = r1
            goto L_0x01d8
        L_0x01d7:
            r8 = r2
        L_0x01d8:
            if (r8 != 0) goto L_0x01fa
            if (r0 != 0) goto L_0x01fa
            java.lang.String r0 = r6.oldNickName
            boolean r0 = android.text.TextUtils.equals(r4, r0)
            if (r0 == 0) goto L_0x01fa
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L_0x01fa
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L_0x01fa
            androidx.fragment.app.FragmentActivity r0 = r19.getActivity()
            if (r0 == 0) goto L_0x01f9
            r0.finish()
        L_0x01f9:
            return
        L_0x01fa:
            if (r20 == 0) goto L_0x0200
            r19.editTipsDialog()
            return
        L_0x0200:
            nh.m r0 = nh.m.f34545a
            boolean r0 = r0.e()
            if (r0 != 0) goto L_0x0210
            uh.b$a r0 = uh.b.f35468a
            int r1 = com.transsion.usercenter.R$string.network_fail
            r0.d(r1)
            return
        L_0x0210:
            java.lang.String r0 = r6.avatarUrl
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0227
            com.transsnet.loginapi.bean.UserInfo r0 = r6.userEntity
            if (r0 == 0) goto L_0x0220
            java.lang.String r3 = r0.getAvatar()
        L_0x0220:
            java.lang.String r0 = java.lang.String.valueOf(r3)
            r1 = r0
            r8 = r2
            goto L_0x022b
        L_0x0227:
            java.lang.String r0 = r6.avatarUrl
            r8 = r1
            r1 = r0
        L_0x022b:
            int r3 = r6.buildGender(r5)
            r0 = r19
            r2 = r4
            r4 = r7
            r5 = r8
            r0.editRequest(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.edit.ProfileEditCenterFragment.checkEditSubmit(boolean):void");
    }

    public final void confirmSubmit() {
        checkEditSubmit(false);
    }

    public void lazyLoadData() {
        initView();
        iniData();
    }

    public void onAvatarUrl(String str, String str2, String str3) {
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "localPath");
        Intrinsics.h(str3, "bucket");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new m(str, this, str2, str3));
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        mw.b bVar = this.presenter;
        if (bVar != null) {
            bVar.b();
        }
    }

    public void onDialogConfirm(String str) {
        RelativeLayout relativeLayout;
        if (TextUtils.isEmpty(str)) {
            n0 n0Var = (n0) getMViewBinding();
            if (n0Var != null && (relativeLayout = n0Var.f73446j) != null) {
                relativeLayout.postDelayed(new p(this), 100);
            }
        } else if (str != null) {
            editNickName(str);
        }
    }

    public void onDialogSelect(int i11, String str) {
        Intrinsics.h(str, "result");
        if (i11 == 2) {
            this.isClearGender = true;
            editGender("");
            return;
        }
        this.isClearGender = false;
        editGender(str);
    }

    public void onEditProfile(boolean z10) {
        UserInfo userInfo;
        FragmentActivity activity;
        ILoginApi iLoginApi;
        String str;
        String str2;
        ProfileEditBar profileEditBar;
        String btnTextValue;
        String str3;
        ProfileEditBar profileEditBar2;
        String btnTextValue2;
        TextView textView;
        CharSequence text;
        String str4;
        String userId;
        ILoginApi iLoginApi2;
        int o02;
        ProgressBar progressBar;
        hideRequestLoading();
        n0 n0Var = (n0) getMViewBinding();
        if (!(n0Var == null || (progressBar = n0Var.f73444h) == null)) {
            jg.c.g(progressBar);
        }
        if (z10) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                KeyboardUtils.d(activity2);
            }
            uh.b.f35468a.d(R$string.profile_saved_success);
            boolean z11 = this.isChangeAvatar;
            Class<ILoginApi> cls = ILoginApi.class;
            ILoginApi iLoginApi3 = (ILoginApi) TheRouter.d(cls, new Object[0]);
            if (iLoginApi3 != null) {
                userInfo = iLoginApi3.i();
            } else {
                userInfo = null;
            }
            String str5 = "";
            if (this.isChangeAvatar) {
                this.isChangeAvatar = false;
                String str6 = this.editText;
                if (userInfo == null || (str4 = userInfo.getAvatar()) == null) {
                    str4 = str5;
                }
                if (!StringsKt.W(str6, "http", false, 2, (Object) null) && StringsKt.W(str4, "http", false, 2, (Object) null) && (o02 = StringsKt.o0(str4, "image/", 0, false, 6, (Object) null)) > 0) {
                    String substring = str4.substring(0, o02);
                    Intrinsics.g(substring, "substring(...)");
                    str6 = substring + str6;
                }
                UserInfo userInfo2 = this.userEntity;
                if (userInfo2 != null) {
                    userInfo2.setAvatar(str6);
                }
                if (userInfo != null) {
                    userInfo.setAvatar(str6);
                }
                this.editText = str5;
                if (!(userInfo == null || (userId = userInfo.getUserId()) == null || (iLoginApi2 = (ILoginApi) TheRouter.d(cls, new Object[0])) == null)) {
                    iLoginApi2.f(userId);
                }
            } else {
                n0 n0Var2 = (n0) getMViewBinding();
                if (n0Var2 == null || (textView = n0Var2.f73449m) == null || (text = textView.getText()) == null || (str = text.toString()) == null) {
                    str = str5;
                }
                if (str.length() > 0) {
                    UserInfo userInfo3 = this.userEntity;
                    if (userInfo3 != null) {
                        userInfo3.setNickname(str);
                    }
                    if (userInfo != null) {
                        userInfo.setNickname(str);
                    }
                }
                n0 n0Var3 = (n0) getMViewBinding();
                if (n0Var3 == null || (profileEditBar2 = n0Var3.f73438b) == null || (btnTextValue2 = profileEditBar2.getBtnTextValue()) == null || (str2 = btnTextValue2.toString()) == null) {
                    str2 = str5;
                }
                if (Intrinsics.c(str2, getString(R$string.profile_empty_select))) {
                    str2 = str5;
                }
                UserInfo userInfo4 = this.userEntity;
                if (userInfo4 != null) {
                    userInfo4.setBirthday(str2);
                }
                if (userInfo != null) {
                    userInfo.setBirthday(str2);
                }
                n0 n0Var4 = (n0) getMViewBinding();
                if (!(n0Var4 == null || (profileEditBar = n0Var4.f73440d) == null || (btnTextValue = profileEditBar.getBtnTextValue()) == null || (str3 = btnTextValue.toString()) == null)) {
                    str5 = str3;
                }
                int buildGender = buildGender(str5);
                UserInfo userInfo5 = this.userEntity;
                if (userInfo5 != null) {
                    userInfo5.setGender(buildGender);
                }
                if (userInfo != null) {
                    userInfo.setGender(buildGender);
                }
            }
            if (!(userInfo == null || (iLoginApi = (ILoginApi) TheRouter.d(cls, new Object[0])) == null)) {
                iLoginApi.c(userInfo);
            }
            if (!z11 && (activity = getActivity()) != null) {
                activity.finish();
                return;
            }
            return;
        }
        this.isChangeAvatar = false;
    }

    public void onError(String str, String str2) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new r(this, str2));
        }
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public void onRightButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onUserInfo(UserInfo userInfo) {
        ProgressBar progressBar;
        this.userEntity = userInfo;
        n0 n0Var = (n0) getMViewBinding();
        if (!(n0Var == null || (progressBar = n0Var.f73444h) == null)) {
            jg.c.g(progressBar);
        }
        setOldData();
        formattingGender();
        showEntity((Bitmap) null);
        showDeleteProfileOption();
    }

    public void onViewCreated(View view, Bundle bundle) {
        Integer num;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Bundle arguments = getArguments();
        if (arguments != null) {
            num = Integer.valueOf(arguments.getInt("sourceType", 2));
        } else {
            num = null;
        }
        Intrinsics.e(num);
        num.intValue();
        super.onViewCreated(view, bundle);
    }

    public final void uploadImage(String str) {
        Intrinsics.h(str, "imagePath");
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.network_fail);
        } else if (!TextUtils.isEmpty(str)) {
            showRequestLoading();
            this.respDuration = System.currentTimeMillis();
            mw.b bVar = this.presenter;
            if (bVar != null) {
                bVar.g(str, new c(this));
            }
        }
    }

    public n0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        n0 c11 = n0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.photoLaunch = registerForActivityResult(new f.j(), new e(this));
    }

    /* compiled from: source */
    public static final class b implements o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f68825a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ProfileEditCenterFragment f68826b;

        b(Ref.ObjectRef objectRef, ProfileEditCenterFragment profileEditCenterFragment) {
            this.f68825a = objectRef;
            this.f68826b = profileEditCenterFragment;
        }

        /* renamed from: a */
        public void onNext(Bitmap bitmap) {
            ShapeableImageView shapeableImageView;
            Intrinsics.h(bitmap, OfflineConstantsKt.OFFLINE_DOWNLOAD_SEARCH_MODE_FILE);
            n0 n0Var = (n0) this.f68826b.getMViewBinding();
            if (n0Var != null && (shapeableImageView = n0Var.f73450n) != null) {
                shapeableImageView.setImageBitmap(bitmap);
            }
        }

        public void onError(Throwable th2) {
            Intrinsics.h(th2, "e");
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "localAvatar", "onError e:" + th2, false, 4, (Object) null);
        }

        public void onSubscribe(io.reactivex.rxjava3.disposables.c cVar) {
            Intrinsics.h(cVar, "d");
            this.f68825a.element = cVar;
        }

        public void onComplete() {
        }
    }

    private final void defaultShow() {
    }
}
