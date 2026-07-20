#include <jni.h>
#include <android/log.h>

#define LOG_TAG "MyModuleNative"
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, LOG_TAG, __VA_ARGS__)

// RN -> Kotlin -> C++ bridge for AnotherModule.nativeAdd(a, b)
//
// The JNI symbol name is derived from the fully-qualified Kotlin class that
// declares the `external fun` and the function name:
//   package: expo.modules.mymodule
//   class:   AnotherModule
//   method: nativeAdd
// => Java_expo_modules_mymodule_AnotherModule_nativeAdd
extern "C" JNIEXPORT jint JNICALL
Java_expo_modules_mymodule_AnotherModule_nativeAdd(
    JNIEnv* /* env */,
    jobject /* thiz */,
    jint a,
    jint b) {
    LOGI("entered C++ nativeAdd with a=%d b=%d", a, b);
    jint result = a + b;
    LOGI("computed in C++ -> result=%d, returning to Kotlin", result);
    return result;
}
