package com.transsion.room.activity;

import ak.x;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import bq.b;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$id;
import com.transsion.room.fragment.RoomDetailFragmentNew;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u0014R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/transsion/room/activity/RoomDetailActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lbq/b;", "<init>", "()V", "", "G0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "F0", "()Lbq/b;", "", "isTranslucent", "()Z", "isStatusDark", "r0", "", "i0", "()Ljava/lang/String;", "o0", "p0", "n0", "s0", "retryLoadData", "getPageName", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "i", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "item", "j", "Ljava/lang/String;", "id", "k", "Z", "isNeedStartRoomHome", "Lcom/transsion/room/fragment/RoomDetailFragmentNew;", "l", "Lcom/transsion/room/fragment/RoomDetailFragmentNew;", "mFragment", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class RoomDetailActivity extends BaseNewActivity<b> {

    /* renamed from: i  reason: collision with root package name */
    public RoomItem f60222i;

    /* renamed from: j  reason: collision with root package name */
    public String f60223j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f60224k;

    /* renamed from: l  reason: collision with root package name */
    private RoomDetailFragmentNew f60225l;

    private final void G0() {
        if (this.f60225l == null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
            w p11 = supportFragmentManager.p();
            Intrinsics.g(p11, "beginTransaction()");
            RoomDetailFragmentNew a11 = RoomDetailFragmentNew.f60282z.a(this.f60222i, this.f60223j, this.f60224k);
            p11.s(R$id.container, a11);
            this.f60225l = a11;
            p11.j();
        }
    }

    /* renamed from: F0 */
    public b getViewBinding() {
        b c11 = b.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageName() {
        return "room_detail";
    }

    public String i0() {
        return "";
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    public void o0() {
        v0();
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
        z0();
        if (m.f34545a.e()) {
            x0();
            G0();
            return;
        }
        B0();
    }

    public void s0() {
        G0();
    }

    public void n0() {
    }

    public void p0() {
    }
}
