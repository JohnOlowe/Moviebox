package com.transsion.room.api;

import com.therouter.inject.Singleton;
import com.transsion.baselib.db.audio.AudioBean;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0001\bJ%\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H&¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0007H&¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\u0007H&¢\u0006\u0004\b\u0016\u0010\u000eJ\u000f\u0010\u0017\u001a\u00020\u0007H&¢\u0006\u0004\b\u0017\u0010\u000eJ\u000f\u0010\u0018\u001a\u00020\u0007H&¢\u0006\u0004\b\u0018\u0010\u000eJ\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/transsion/room/api/IFloatingApi;", "", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "refer", "Lcom/transsion/baselib/db/audio/AudioBean;", "audioBean", "", "a", "(Ljava/lang/ref/WeakReference;Lcom/transsion/baselib/db/audio/AudioBean;)V", "g", "(Ljava/lang/ref/WeakReference;)V", "i", "h", "()V", "b", "Lcom/transsion/room/api/IFloatingApi$a;", "listener", "d", "(Lcom/transsion/room/api/IFloatingApi$a;)V", "j", "hide", "show", "e", "c", "", "name", "f", "(Ljava/lang/String;)V", "AudioApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Singleton
/* compiled from: source */
public interface IFloatingApi {

    /* compiled from: source */
    public interface a {
        void onRemove();
    }

    void a(WeakReference weakReference, AudioBean audioBean);

    void b();

    void c();

    void d(a aVar);

    void e();

    void f(String str);

    void g(WeakReference weakReference);

    void h();

    void hide();

    void i(WeakReference weakReference);

    void j(a aVar);

    void show();
}
