package hx;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.t1;

/** Native launchers call here; their original coroutine bodies and lifecycle scopes stay in native DEX. */
public final class NativeListLoads {
    private static final String[] LAUNCHERS = {"hxLoadDownloaded", "hxLoadDownloading", "hxLoadLocalFiles"};
    private static volatile Handler handler;
    private static final NativeListLoadScheduler LOADS = new NativeListLoadScheduler(
            new NativeListLoadScheduler.Launcher() {
                @Override public void start(Object owner, int kind, boolean fromDb,
                        final NativeListLoadScheduler.Completion completion) throws Exception {
                    try {
                        Method method = kind == 1 ? owner.getClass().getDeclaredMethod(LAUNCHERS[kind])
                                : owner.getClass().getDeclaredMethod(LAUNCHERS[kind], boolean.class);
                        method.setAccessible(true);
                        t1 job = (t1) (kind == 1 ? method.invoke(owner) : method.invoke(owner, fromDb));
                        if (job == null) { completion.complete(false); return; }
                        job.invokeOnCompletion(new Function1<Throwable, Unit>() {
                            @Override public Unit invoke(Throwable cause) {
                                completion.complete(cause == null);
                                return Unit.a;
                            }
                        });
                    } catch (Exception error) {
                        Throwable cause = error instanceof InvocationTargetException && error.getCause() != null
                                ? error.getCause() : error;
                        completion.complete(false);
                        if (cause instanceof Error) throw (Error) cause; // do not hide fatal VM errors
                        // Do not log user titles, file paths or response/request credentials.
                        Log.w("MovieBoxLoads", "Native list " + kind + " could not start: " + cause.getClass().getSimpleName());
                    }
                }
            }, new Executor() {
                @Override public void execute(Runnable task) {
                    Handler main = handler;
                    if (main == null) { main = new Handler(Looper.getMainLooper()); handler = main; }
                    if (!main.post(task)) throw new RejectedExecutionException("Main loop stopped");
                }
            });

    private NativeListLoads() {}
    public static void downloaded(Object viewModel, boolean fromDb) { LOADS.request(viewModel, 0, fromDb); }
    public static void downloading(Object viewModel) { LOADS.request(viewModel, 1, false); }
    public static void localFiles(Object viewModel, boolean fromDb) { LOADS.request(viewModel, 2, fromDb); }
}
