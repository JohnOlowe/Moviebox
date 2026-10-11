.class final LX/2033;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final url:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x40

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 51

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2033;->activity:Landroid/app/Activity;

    iput-object v2, v0, LX/2033;->url:Ljava/lang/String;

    return-void
.end method

.method public static native ccnc(Ljava/lang/Object;)Ljava/lang/String;
.end method

.method public static native noco()V
.end method

.method public static native oono(Ljava/lang/Object;Ljava/lang/Object;)Z
.end method

.method public static native oooo(Ljava/lang/Object;)Landroid/app/Activity;
.end method

.method public static native snnn(Ljava/lang/Object;)Ljava/lang/String;
.end method

.method public static native snsc(Ljava/lang/Object;)Landroid/app/Activity;
.end method

.method public static native ssos(Ljava/lang/Object;Ljava/lang/Object;)Z
.end method


# virtual methods
.method public native run()V
.end method
