.class public Landroidx/fragment/app/FragmentActivity;
.super Landroidx/activity/ComponentActivity;
.source "Dex2C"

# interfaces
.implements Landroidx/core/app/ActivityCompat$e;
.implements Landroidx/core/app/ActivityCompat$f;


# static fields
.field static final LIFECYCLE_TAG:Ljava/lang/String; = "android:support:lifecycle"


# instance fields
.field mCreated:Z

.field final mFragmentLifecycleRegistry:Landroidx/lifecycle/w;

.field final mFragments:Landroidx/fragment/app/g;

.field mResumed:Z

.field mStopped:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v0, 0x0

    const-class v1, Landroidx/fragment/app/FragmentActivity;

    invoke-static {v0, v1}, LActivity0/com/get/MainActivity;->registerNativesForClass(ILjava/lang/Class;)V

    invoke-static {v1}, LActivity0/hidden/Hidden0;->special_clinit_0_420(Ljava/lang/Class;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroidx/activity/ComponentActivity;-><init>()V

    new-instance v0, Landroidx/fragment/app/FragmentActivity$a;

    invoke-direct {v0, p0}, Landroidx/fragment/app/FragmentActivity$a;-><init>(Landroidx/fragment/app/FragmentActivity;)V

    invoke-static {v0}, Landroidx/fragment/app/g;->b(Landroidx/fragment/app/i;)Landroidx/fragment/app/g;

    move-result-object v0

    iput-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Landroidx/fragment/app/g;

    new-instance v0, Landroidx/lifecycle/w;

    invoke-direct {v0, p0}, Landroidx/lifecycle/w;-><init>(Landroidx/lifecycle/u;)V

    iput-object v0, p0, Landroidx/fragment/app/FragmentActivity;->mFragmentLifecycleRegistry:Landroidx/lifecycle/w;

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/fragment/app/FragmentActivity;->mStopped:Z

    invoke-direct {p0}, Landroidx/fragment/app/FragmentActivity;->init()V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/activity/ComponentActivity;-><init>(I)V

    new-instance p1, Landroidx/fragment/app/FragmentActivity$a;

    invoke-direct {p1, p0}, Landroidx/fragment/app/FragmentActivity$a;-><init>(Landroidx/fragment/app/FragmentActivity;)V

    invoke-static {p1}, Landroidx/fragment/app/g;->b(Landroidx/fragment/app/i;)Landroidx/fragment/app/g;

    move-result-object p1

    iput-object p1, p0, Landroidx/fragment/app/FragmentActivity;->mFragments:Landroidx/fragment/app/g;

    new-instance p1, Landroidx/lifecycle/w;

    invoke-direct {p1, p0}, Landroidx/lifecycle/w;-><init>(Landroidx/lifecycle/u;)V

    iput-object p1, p0, Landroidx/fragment/app/FragmentActivity;->mFragmentLifecycleRegistry:Landroidx/lifecycle/w;

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/fragment/app/FragmentActivity;->mStopped:Z

    invoke-direct {p0}, Landroidx/fragment/app/FragmentActivity;->init()V

    return-void
.end method

.method public static native synthetic F(Landroidx/fragment/app/FragmentActivity;Landroid/content/Context;)V
.end method

.method public static native synthetic G(Landroidx/fragment/app/FragmentActivity;Landroid/content/res/Configuration;)V
.end method

.method public static native synthetic H(Landroidx/fragment/app/FragmentActivity;)Landroid/os/Bundle;
.end method

.method public static native synthetic I(Landroidx/fragment/app/FragmentActivity;Landroid/content/Intent;)V
.end method

.method private native synthetic J()Landroid/os/Bundle;
.end method

.method private native synthetic K(Landroid/content/res/Configuration;)V
.end method

.method private native synthetic L(Landroid/content/Intent;)V
.end method

.method private native synthetic M(Landroid/content/Context;)V
.end method

.method private static native N(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle$State;)Z
.end method

.method private native init()V
.end method


# virtual methods
.method final native dispatchFragmentsOnCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
.end method

.method public native dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
.end method

.method public native getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;
.end method

.method public native getSupportLoaderManager()Landroidx/loader/app/a;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method native markFragmentsCreated()V
.end method

.method protected native onActivityResult(IILandroid/content/Intent;)V
.end method

.method public native onAttachFragment(Landroidx/fragment/app/Fragment;)V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method protected native onCreate(Landroid/os/Bundle;)V
.end method

.method public native onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
.end method

.method public native onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
.end method

.method protected native onDestroy()V
.end method

.method public native onMenuItemSelected(ILandroid/view/MenuItem;)Z
.end method

.method protected native onPause()V
.end method

.method protected native onPostResume()V
.end method

.method public native onRequestPermissionsResult(I[Ljava/lang/String;[I)V
.end method

.method protected native onResume()V
.end method

.method protected native onResumeFragments()V
.end method

.method protected native onStart()V
.end method

.method public native onStateNotSaved()V
.end method

.method protected native onStop()V
.end method

.method public native setEnterSharedElementCallback(Landroidx/core/app/a0;)V
.end method

.method public native setExitSharedElementCallback(Landroidx/core/app/a0;)V
.end method

.method public native startActivityFromFragment(Landroidx/fragment/app/Fragment;Landroid/content/Intent;I)V
.end method

.method public native startActivityFromFragment(Landroidx/fragment/app/Fragment;Landroid/content/Intent;ILandroid/os/Bundle;)V
.end method

.method public native startIntentSenderFromFragment(Landroidx/fragment/app/Fragment;Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/IntentSender$SendIntentException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public native supportFinishAfterTransition()V
.end method

.method public native supportInvalidateOptionsMenu()V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public native supportPostponeEnterTransition()V
.end method

.method public native supportStartPostponedEnterTransition()V
.end method

.method public final native validateRequestPermissionsRequestCode(I)V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method
