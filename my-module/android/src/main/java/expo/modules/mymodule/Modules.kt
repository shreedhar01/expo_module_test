package expo.modules.mymodule

import android.util.Log
import expo.modules.kotlin.modules.Module
import expo.modules.kotlin.modules.ModuleDefinition

private const val TAG = "AnotherModule"

open class MyModule : Module() {
    override fun definition() = ModuleDefinition {
        Name("MyModule")
        Function("hello") { name: String ->
            "Hello $name from MyModule!"
        }
    }
}

class AnotherModule : MyModule() {
    // Load the native library built from my-module/cpp/native-lib.cpp
    // (-> libnative-lib.so). Runs when the module instance is created at
    // app startup. If the .so isn't built, this throws UnsatisfiedLinkError
    // (blue screen) — so always rebuild native (pnpm android) after editing
    // C++/Kotlin here.
    init {
        System.loadLibrary("native-lib")
    }

    // Declares the JNI entry point implemented in C++.
    // Symbol: Java_expo_modules_mymodule_AnotherModule_nativeAdd
    private external fun nativeAdd(a: Int, b: Int): Int

    override fun definition() = ModuleDefinition {
        Name("AnotherModule")

        // Pure-Kotlin add (existing, RN -> Kotlin only).
        Function("add") { a: Int, b: Int ->
            Log.d(TAG, "add (Kotlin) a=$a b=$b")
            addImpl(a, b)
        }

        // RN -> Kotlin -> C++ path.
        Function("nativeAdd") { a: Int, b: Int ->
            Log.d(TAG, "nativeAdd -> calling C++ with a=$a b=$b")
            val result = nativeAdd(a, b)
            Log.d(TAG, "nativeAdd <- back from C++, result=$result")
            result
        }
    }

    private fun addImpl(a: Int, b: Int): Int {
        return a + b
    }
}